package com.channapatna.namma.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.channapatna.namma.R
import com.channapatna.namma.adapters.WorkshopAdapter
import com.channapatna.namma.databinding.FragmentMeetMakerBinding
import com.channapatna.namma.models.Workshop
import com.channapatna.namma.utils.FirebaseRepository
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import kotlinx.coroutines.launch

class MeetMakerFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentMeetMakerBinding? = null
    private val binding get() = _binding!!
    private var googleMap: GoogleMap? = null
    private var workshops: List<Workshop> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMeetMakerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize map
        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        // Setup RecyclerView for workshop list
        binding.rvWorkshops.layoutManager = LinearLayoutManager(requireContext())

        loadWorkshops()
    }

    private fun loadWorkshops() {
        lifecycleScope.launch {
            binding.progressBar.visibility = View.VISIBLE
            workshops = FirebaseRepository.getAllWorkshops()
            binding.progressBar.visibility = View.GONE

            binding.rvWorkshops.adapter = WorkshopAdapter(workshops) { workshop ->
                // Pan map to selected workshop
                googleMap?.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(
                        LatLng(workshop.latitude, workshop.longitude), 15f
                    )
                )
            }

            // Add map pins once both map and data are ready
            googleMap?.let { addMapPins(it) }
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        map.uiSettings.isZoomControlsEnabled = true
        map.uiSettings.isMapToolbarEnabled = false

        // Apply custom map style for a warm, earthy look
        try {
            map.setMapStyle(
                com.google.android.gms.maps.model.MapStyleOptions.loadRawResourceStyle(
                    requireContext(), R.raw.map_style_channapatna
                )
            )
        } catch (e: Exception) { /* Use default style if resource missing */ }

        if (workshops.isNotEmpty()) addMapPins(map)
    }

    private fun addMapPins(map: GoogleMap) {
        if (workshops.isEmpty()) return
        val boundsBuilder = LatLngBounds.Builder()

        workshops.forEach { workshop ->
            val pos = LatLng(workshop.latitude, workshop.longitude)
            boundsBuilder.include(pos)
            map.addMarker(
                MarkerOptions()
                    .position(pos)
                    .title(workshop.name)
                    .snippet(workshop.timings)
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
            )
        }

        // Zoom to show all 5 pins
        val bounds = boundsBuilder.build()
        map.moveCamera(CameraUpdateFactory.newLatLngBounds(bounds, 120))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

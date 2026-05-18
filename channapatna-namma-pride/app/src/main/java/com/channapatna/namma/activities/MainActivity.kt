package com.channapatna.namma.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.channapatna.namma.R
import com.channapatna.namma.databinding.ActivityMainBinding
import com.channapatna.namma.fragments.CatalogFragment
import com.channapatna.namma.fragments.HowMadeFragment
import com.channapatna.namma.fragments.MeetMakerFragment
import com.channapatna.namma.fragments.VerifyFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(VerifyFragment())
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_verify  -> VerifyFragment()
                R.id.nav_howmade -> HowMadeFragment()
                R.id.nav_makers  -> MeetMakerFragment()
                R.id.nav_catalog -> CatalogFragment()
                else             -> VerifyFragment()
            }
            loadFragment(fragment)
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                android.R.anim.fade_in,
                android.R.anim.fade_out
            )
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}

package com.example.molemiapplication2

import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import com.example.molemiapplication2.fragments.HomeFragment
import com.example.molemiapplication2.fragments.OrdersFragment
import com.example.molemiapplication2.fragments.ProduceListFragment
import com.example.molemiapplication2.fragments.ProfileFragment
import com.google.android.material.navigation.NavigationView

class BuyerDashboardActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navView: NavigationView
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buyer_dashboard)

        drawerLayout = findViewById(R.id.drawer_layout_buyer)
        navView = findViewById(R.id.nav_view_buyer)

        // Correct ActionBarDrawerToggle usage
        toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            R.string.open,
            R.string.close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "FarmConnect"

        navView.setNavigationItemSelectedListener(this)

        // Load default fragment
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
            navView.setCheckedItem(R.id.nav_home_buyer)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (toggle.onOptionsItemSelected(item)) return true
        return super.onOptionsItemSelected(item)
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when(item.itemId) {
            R.id.nav_home_buyer -> replaceFragment(HomeFragment())
            R.id.nav_browse_products -> replaceFragment(ProduceListFragment())
            R.id.nav_orders_buyer -> replaceFragment(OrdersFragment())
            R.id.nav_profile_buyer -> replaceFragment(ProfileFragment())
            R.id.nav_logout_buyer -> finish()
        }
        drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container_buyer, fragment)
            .commit()
    }
}

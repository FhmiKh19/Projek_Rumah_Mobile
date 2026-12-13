package com.example.projek_rumah_fahmi.Journal

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class JournalTabsAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> JournalListTabFragment()
            1 -> JournalReflectionTabFragment()
            2 -> JournalRelaxTabFragment()
            else -> throw IllegalStateException("Posisi tab tidak valid: $position")
        }
    }
}

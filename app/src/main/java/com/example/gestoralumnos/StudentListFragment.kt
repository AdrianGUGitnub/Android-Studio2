package com.example.gestoralumnos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.gestoralumnos.databinding.FragmentStudentListBinding
import com.example.login.UserRepository

class StudentListFragment : Fragment() {
    private var _binding: FragmentStudentListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStudentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCarousels()
        setupFAB()
    }

    private fun setupCarousels() {
        val students = UserRepository.getStudents()
        val namesAdapter = StudentNamesAdapter(students) { position ->binding.viewPagerCards.currentItem = position}

        binding.viewPagerNames.apply {
            adapter = namesAdapter
            offscreenPageLimit = 3
            val recyclerView = getChildAt(0) as RecyclerView
            //used .apply to set padding to recyclerview, I dont know if it is the best method of doing this but I could do this
            recyclerView.apply {
                setPadding(250, 0, 250, 0)
                clipToPadding = false
                overScrollMode = View.OVER_SCROLL_NEVER
            }
        }
        val cardsAdapter = StudentCardsAdapter(students)
        binding.viewPagerCards.adapter = cardsAdapter
        binding.viewPagerCards.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                namesAdapter.updateSelection(position)
                binding.viewPagerNames.setCurrentItem(position, true)
            }
        })
        binding.viewPagerNames.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                if (binding.viewPagerCards.currentItem != position) {
                    binding.viewPagerCards.setCurrentItem(position, true)
                }
            }
        })
    }
    private fun setupFAB() {
        binding.fabNavigation.setOnClickListener {
            findNavController().navigate(R.id.action_studentListFragment_to_studentDetailFragment)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

package com.example.gestoralumnos

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView
import com.example.gestoralumnos.databinding.FragmentStudentListBinding
import com.example.gestoralumnos.extensions.onPageSelected
import com.example.login.UserRepository

private const val PAGELIMIT = 3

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
//idk why it pop up with an error suggesting to put a constant with the wrong vale, it is trying to put a default value of ViewPager2.OFFSCREEN_PAGE_LIMIT_DEFAULT which value is -1 and we want 3
// so we need to add the @SupressLint("WrongConstant") annotation to the function so it doesnt give us an error for the new constant,
@SuppressLint("WrongConstant")
    private fun setupCarousels() {
        val students = UserRepository.getStudents()
        val namesAdapter = StudentNamesAdapter { position ->binding.viewPagerCards.currentItem = position }
        namesAdapter.submitList(students)
        binding.viewPagerNames.adapter = namesAdapter
        binding.viewPagerNames.apply {
            adapter = namesAdapter
            offscreenPageLimit = PAGELIMIT
            //explanation for the next line: as? is a safe cast operator that returns null if the cast is not possible. ?.let is a safe call operator that executes the code inside if the object is not null.
            (getChildAt(0) as? RecyclerView)?.let { recyclerView ->
                //used .apply to set padding to recyclerview, I dont know if it is the best method of doing this but I could do this
                recyclerView.apply {
                    setPadding(250, 0, 250, 0)
                    clipToPadding = false
                    overScrollMode = View.OVER_SCROLL_NEVER
                }
            }
        }
        binding.viewPagerCards.apply {
            adapter = StudentCardsAdapter(students)
            offscreenPageLimit = 1
            (getChildAt(0) as? RecyclerView)?.let { recyclerView ->
                recyclerView.apply {
                    setPadding(0, 0, 0, 0)
                    clipToPadding = false
                    overScrollMode = View.OVER_SCROLL_NEVER
                }
            }
        }
        binding.viewPagerCards.onPageSelected { position ->namesAdapter.updateSelection(position)
            binding.viewPagerNames.setCurrentItem(position, true)
        }
        binding.viewPagerNames.onPageSelected { position ->if (binding.viewPagerCards.currentItem != position) {
                binding.viewPagerCards.setCurrentItem(position, true)
            }
        }
    }
    private fun setupFAB() {
        binding.fabNavigation.setOnClickListener {
            val students = UserRepository.getStudents()
            val selectedStudent = students[binding.viewPagerCards.currentItem]
            val action = StudentListFragmentDirections.actionStudentListFragmentToStudentDetailFragment(selectedStudent)
            findNavController().navigate(action)
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
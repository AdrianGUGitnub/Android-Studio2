package com.example.gestoralumnos.extensions

import androidx.viewpager2.widget.ViewPager2

fun ViewPager2.onPageSelected(action: (Int) -> Unit) {
    this.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
        override fun onPageSelected(position: Int) {
            super.onPageSelected(position)
            action(position)
        }
    })
}
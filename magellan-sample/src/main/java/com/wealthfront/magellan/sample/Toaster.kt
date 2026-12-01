package com.wealthfront.magellan.sample

import android.content.Context
import android.widget.Toast
import dev.zacsweers.metro.Inject

@Inject
class Toaster(private val context: Context) {

  fun showToast(text: String) {
    Toast.makeText(context, text, Toast.LENGTH_LONG).show()
  }
}

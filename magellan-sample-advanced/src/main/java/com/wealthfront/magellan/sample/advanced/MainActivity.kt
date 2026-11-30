package com.wealthfront.magellan.sample.advanced

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.wealthfront.magellan.lifecycle.setContentScreen
import com.wealthfront.magellan.sample.advanced.SampleApplication.Companion.app
import dev.zacsweers.metro.Inject

class MainActivity : AppCompatActivity() {

  @Inject lateinit var rootJourney: RootJourney
  @Inject lateinit var toolbarHelper: ToolbarHelper

  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    app(this).injector().inject(this)
    setContentScreen(rootJourney, R.layout.activity_main)
    lifecycle.addObserver(toolbarHelper)
    onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
      override fun handleOnBackPressed() {
        if (!rootJourney.backPressed()) {
          isEnabled = false
          onBackPressedDispatcher.onBackPressed()
          isEnabled = true
        }
      }
    })
  }

  override fun onDestroy() {
    super.onDestroy()
    lifecycle.removeObserver(toolbarHelper)
  }

  override fun onOptionsItemSelected(item: MenuItem): Boolean {
    return when {
      (item.itemId == android.R.id.home) -> {
        onBackPressedDispatcher.onBackPressed()
        true
      }
      else -> false
    }
  }
}

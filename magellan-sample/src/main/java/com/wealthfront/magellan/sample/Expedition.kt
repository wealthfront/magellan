package com.wealthfront.magellan.sample

import android.content.Context
import com.wealthfront.magellan.core.Journey
import com.wealthfront.magellan.lifecycle.attachLateinitFieldToLifecycle
import com.wealthfront.magellan.navigation.LoggingNavigableListener
import com.wealthfront.magellan.sample.App.Provider.appGraph
import com.wealthfront.magellan.sample.databinding.ExpeditionBinding
import com.wealthfront.magellan.transitions.ShowTransition
import dev.zacsweers.metro.Inject

class Expedition : Journey<ExpeditionBinding>(
  ExpeditionBinding::inflate,
  ExpeditionBinding::container
) {

  var navListener: LoggingNavigableListener by attachLateinitFieldToLifecycle()

  @Inject
  private fun injectNavListener(navListener: LoggingNavigableListener) {
    this.navListener = navListener
  }

  override fun onCreate(context: Context) {
    appGraph.inject(this)
    navigator.goTo(FirstJourney(::goToSecondJourney))
  }

  private fun goToSecondJourney() {
    navigator.goTo(SecondJourney(), ShowTransition())
  }
}

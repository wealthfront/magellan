package com.wealthfront.magellan.sample

import android.app.AlertDialog
import android.content.Context
import android.view.View
import com.wealthfront.magellan.DialogCreator
import com.wealthfront.magellan.core.Step
import com.wealthfront.magellan.lifecycle.attachLateinitFieldToLifecycle
import com.wealthfront.magellan.sample.App.Provider.appGraph
import com.wealthfront.magellan.sample.databinding.DetailBinding
import com.wealthfront.magellan.view.DialogComponent
import dev.zacsweers.metro.Inject

class DetailStep(
  private val startSecondJourney: (clickedView: View) -> Unit,
  private val startDialogStep: () -> Unit
) : Step<DetailBinding>(DetailBinding::inflate) {

  var dialogComponent: DialogComponent by attachLateinitFieldToLifecycle()

  @Inject
  private fun injectDialogComponent(dialogComponent: DialogComponent) {
    this.dialogComponent = dialogComponent
  }

  override fun onCreate(context: Context) {
    appGraph.inject(this)
  }

  override fun onShow(context: Context, binding: DetailBinding) {
    binding.dialog1.setOnClickListener {
      dialogComponent.showDialog(DialogCreator { activity -> getHelloDialog(activity) })
    }

    binding.dialog2.setOnClickListener {
      dialogComponent.showDialog(DialogCreator { activity -> getOrderDialog(activity) })
    }
    binding.dialog3.setOnClickListener {
      startDialogStep()
    }
    binding.nextJourney.setOnClickListener {
      startSecondJourney(it)
    }
  }

  private fun getHelloDialog(context: Context): AlertDialog {
    return AlertDialog.Builder(context)
      .setTitle("Hello")
      .setMessage("Are you sure about this?")
      .create()
  }

  private fun getOrderDialog(context: Context): AlertDialog {
    return AlertDialog.Builder(context)
      .setTitle("Can I take your order?")
      .setMessage("Would you like fries with that?")
      .setPositiveButton(R.string.response_affirmative, null)
      .setNegativeButton(R.string.response_negative, null)
      .create()
  }
}

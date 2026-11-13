package com.app.edgekitcmp.core.ui.component.snackbar

import androidx.compose.material3.SnackbarDuration
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.app.edgekitcmp.core.ui.model.event.BaseEvent
import com.app.edgekitcmp.core.ui.model.event.OneTimeEvent
import com.app.edgekitcmp.core.ui.model.text.UiText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.getString

@Composable
fun CustomSnackBarEffect(
    snackbarEventFlow: Flow<OneTimeEvent>?,
    snackBarHostState: CustomSnackBarHostState,
    onEvent: ((OneTimeEvent) -> Unit)? = null,
) {
    if (snackbarEventFlow != null) {
        val lifecycleOwner = LocalLifecycleOwner.current

        LaunchedEffect(snackbarEventFlow, lifecycleOwner) {
            lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                snackbarEventFlow.collect { event ->
                    onEvent?.invoke(event)

                    this@repeatOnLifecycle.launch {
                        snackBarHostState.snackBarHostState.currentSnackbarData?.dismiss()

                        if (event is BaseEvent) {
                            val message = when (val msg = when (event) {
                                is BaseEvent.ShowMessage -> event.message
                                is BaseEvent.ShowError -> event.message
                                is BaseEvent.ShowSuccess -> event.message
                            }) {
                                is UiText.Plain -> msg.value
                                is UiText.Resource -> getString(msg.res, *msg.args)
                                else -> ""
                            }

                            when (event) {
                                is BaseEvent.ShowMessage -> {
                                    snackBarHostState.showSnackBar(
                                        message = message,
                                        type = event.type
                                    )
                                }

                                is BaseEvent.ShowError -> {
                                    snackBarHostState.showSnackBar(
                                        message = message,
                                        type = SnackBarType.ERROR
                                    )
                                }

                                is BaseEvent.ShowSuccess -> {
                                    snackBarHostState.showSnackBar(
                                        message = message,
                                        type = SnackBarType.SUCCESS,
                                        duration = SnackbarDuration.Short
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

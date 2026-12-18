package com.jetnsync.testeragp9.ultra_ship.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jetnsync.testeragp9.ultra_ship.data.decodeSdui
import com.jetnsync.testeragp9.ultra_ship.presentation.ui_models.ServerUiModel
import com.jetnsync.testeragp9.ultra_ship.presentation.util.toUiModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

private val response1 = """
        {
            "type" : "col",
            "id" : 2,
            "padding" : 16,
            "children": [
                {
                    "type": "text",
                    "id": 1,
                    "h" : 0,
                    "w" : 0,
                    "p" : 0,
                    "action": "welcome",
                    "text": "Welcome!",
                    "color": "#202124",
                    "fontWeight": "BOLD",
                    "fontSize": 24
                },
                {
                    "type": "button",
                    "id": 2,
                    "action": "continue",
                    "h" : 0,
                    "w" : 0,
                    "p" : 0,
                    "text": "Continue",
                    "contentColor": "#FFFFFF",
                    "fontWeight": "BOLD",
                    "fontSize": 16,
                    "containerColor": "#1565C0"
                }
            ]
        }
    """.trimIndent()
val response2 = """
    {
      "type": "col",
      "id": 2,
      "padding": 16,
      "children": [
        {
          "type": "col",
          "id": 2,
          "weight": 1,
          "alignment": 2,
          "arrangement": 2,
          "padding": 16,
          "children": [
            {
          "type": "text",
          "id": 1,
          "h": 0,
          "w": 0,
          "p": 0,
          "action": "welcome",
          "text": "Welcome!",
          "color": "#202124",
          "fontWeight": "BOLD",
          "fontSize": 24
        },
        {
          "type": "button",
          "id": 2,
          "action": "continue",
          "h": 0,
          "w": 0,
          "p": 0,
          "text": "Continue",
          "contentColor": "#FFFFFF",
          "fontWeight": "BOLD",
          "fontSize": 16,
          "containerColor": "#1565C0"
        }
          ]
        },
        {
          "type": "text",
          "id": 1,
          "h": 0,
          "w": 0,
          "p": 0,
          "action": "welcome",
          "text": "Welcome!",
          "color": "#202124",
          "fontWeight": "BOLD",
          "fontSize": 24
        },
        {
          "type": "button",
          "id": 2,
          "action": "continue",
          "h": 0,
          "w": 0,
          "p": 0,
          "text": "Continue",
          "contentColor": "#FFFFFF",
          "fontWeight": "BOLD",
          "fontSize": 16,
          "containerColor": "#1565C0"
        }
      ]
    }
""".trimIndent()


val response3 = """
{
  "type": "col",
  "id": 1,
  "padding": 24,
  "children": [
    {
      "type": "col",
      "id": 2,
      "weight": 1,
      "alignment": 3,
      "arrangement": 3,
      "padding": 16,
      "children": [
        {
          "type": "text",
          "id": 3,
          "h": 0,
          "w": 0,
          "p": 0,
          "action": null,
          "text": "Heyy there!",
          "color": "#202124",
          "fontWeight": "BOLD",
          "fontSize": 28
        },
        {
          "type": "text",
          "id": 4,
          "h": 0,
          "w": 0,
          "p": 0,
          "action": null,
          "text": "A little space to organise your thoughts, get things done, and make every day count.",
          "color": "#5F6368",
          "fontWeight": "NORMAL",
          "fontSize": 16
        },
        {
          "type": "col",
          "id": 5,
          "weight": 1,
          "alignment": 1,
          "arrangement": 1,
          "padding": 12,
          "children": [
            {
              "type": "text",
              "id": 6,
              "h": 0,
              "w": 0,
              "p": 0,
              "action": "chapter",
              "text": "YOUR NEXT CHAPTER STARTS HERE",
              "color": "#1565C0",
              "fontWeight": "BOLD",
              "fontSize": 12
            },
            {
              "type": "text",
              "id": 7,
              "h": 0,
              "w": 0,
              "p": 0,
              "action": null,
              "text": "Less chaos. More clarity.",
              "color": "#202124",
              "fontWeight": "BOLD",
              "fontSize": 20
            },
            {
              "type": "text",
              "id": 8,
              "h": 0,
              "w": 0,
              "p": 0,
              "action": null,
              "text": "Everything you need, right where you need it.",
              "color": "#5F6368",
              "fontWeight": "NORMAL",
              "fontSize": 14
            }
          ]
        }
      ]
    },
    {
      "type": "button",
      "id": 9,
      "action": "get_started",
      "h": 0,
      "w": 0,
      "p": 0,
      "text": "Let's get started →",
      "contentColor": "#FFFFFF",
      "fontWeight": "BOLD",
      "fontSize": 16,
      "containerColor": "#1565C0"
    },
    {
      "type": "text",
      "id": 10,
      "h": 0,
      "w": 0,
      "p": 0,
      "action": "privacy-policy",
      "text": "By continuing, you agree to make today a good one.",
      "color": "#80868B",
      "fontWeight": "NORMAL",
      "fontSize": 12
    }
  ]
}
""".trimIndent()


class SduiViewModel : ViewModel() {
    private val _state = MutableStateFlow<ServerUiModel?>(null)
    val state = _state.asStateFlow()

    init {
        mockFetch()
    }
    fun setSchema(schema : String){
        viewModelScope.launch {
            val decoded = decodeSdui(response3)
            if(decoded == null){
                Log.e("SduiViewModel" , "setSchema: failed to get schema" , )
            }
            val mapped = decoded?.toUiModel()
            println("mapped ui $mapped")
            _state.update { mapped }
        }
    }
    private fun mockFetch() {

    }


}
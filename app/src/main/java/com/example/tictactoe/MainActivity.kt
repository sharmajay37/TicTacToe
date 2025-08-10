package com.example.tictactoe

import android.media.MediaPlayer
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var buttons: Array<Button>
    private lateinit var statusText: TextView
    private var currentPlayer = "X"
    private var board = Array(9) { "" }
    private var gameOver = false

    private lateinit var clickSound: MediaPlayer
    private lateinit var winSound: MediaPlayer
    private lateinit var drawSound: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        buttons = Array(9) { i ->
            findViewById(resources.getIdentifier("btn$i", "id", packageName))
        }

        statusText = findViewById(R.id.statusText)

        clickSound = MediaPlayer.create(this, R.raw.click)
        winSound = MediaPlayer.create(this, R.raw.win)
        drawSound = MediaPlayer.create(this, R.raw.draw)

        for (i in buttons.indices) {
            buttons[i].setOnClickListener {
                onButtonClick(i)
            }
        }

        findViewById<Button>(R.id.resetButton).setOnClickListener {
            resetGame()
        }
    }

    private fun onButtonClick(index: Int) {
        if (board[index].isNotEmpty() || gameOver) return

        clickSound.start()

        board[index] = currentPlayer
        buttons[index].text = currentPlayer

       buttons[index].startAnimation(AnimationUtils.loadAnimation(this, R.anim.bounce))

        if (checkWin()) {
            statusText.text = "Player $currentPlayer Wins!"
            gameOver = true
            winSound.start()
            return
        }

        if (board.all { it.isNotEmpty() }) {
            statusText.text = "It's a Draw!"
            drawSound.start()
            gameOver = true
            return
        }

        currentPlayer = if (currentPlayer == "X") "O" else "X"
        statusText.text = "Player $currentPlayer Turn"
    }

    private fun checkWin(): Boolean {
        val winPositions = arrayOf(
            intArrayOf(0, 1, 2), intArrayOf(3, 4, 5), intArrayOf(6, 7, 8),
            intArrayOf(0, 3, 6), intArrayOf(1, 4, 7), intArrayOf(2, 5, 8),
            intArrayOf(0, 4, 8), intArrayOf(2, 4, 6)
        )
        for (positions in winPositions) {
            if (board[positions[0]] == currentPlayer &&
                board[positions[1]] == currentPlayer &&
                board[positions[2]] == currentPlayer
            ) return true
        }
        return false
    }

    private fun resetGame() {
        board = Array(9) { "" }
        for (button in buttons) {
            button.text = ""
        }
        currentPlayer = "X"
        statusText.text = "Player $currentPlayer Turn"
        gameOver = false

    }

    override fun onDestroy() {
        super.onDestroy()
        clickSound.release()
        winSound.release()
        drawSound.release()
    }
}

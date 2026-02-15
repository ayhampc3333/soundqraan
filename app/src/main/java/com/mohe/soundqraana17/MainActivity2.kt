package com.mohe.soundqraana17

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.KeyEvent
import kotlinx.android.synthetic.main.activity_main2.*

class MainActivity2 : AppCompatActivity() {
    var media = MediaPlayer()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)
        var m=intent.extras
        var r2=m!!["mass"].toString()

        button.setOnClickListener {
            if (button.text=="تشغيل"){
                media.reset()
                media.setDataSource("https://server11.mp3quran.net/qari/$r2.mp3")
                media.prepare()
                media.start()
                button.text="ايقاف"

            }else if (button.text=="ايقاف"){
                media.stop()
                button.text="تشغيل"
            }
        }

    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        return if (keyCode==KeyEvent.KEYCODE_BACK  ){
            media.stop()
            finish()
            true
        }else super.onKeyDown(keyCode, event)
    }
}
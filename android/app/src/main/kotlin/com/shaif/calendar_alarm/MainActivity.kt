package com.shaif.calendar_alarm

import android.Manifest
import android.app.AlarmManager
import android.content.Intent
import android.content.pm.PackageManager
import android.media.MediaPlayer
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.net.Uri
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    private val channelName = "calendar_alarm/platform"
    private var channel: MethodChannel? = null
    private var pendingAlarm: String? = null
    private var preview: MediaPlayer? = null
    override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); pendingAlarm = intent?.getStringExtra("alarm_id"); AlarmCore.channels(this) }
    override fun onNewIntent(intent: Intent) { super.onNewIntent(intent); setIntent(intent); pendingAlarm = intent.getStringExtra("alarm_id"); pendingAlarm?.let { channel?.invokeMethod("alarmOpened", it) } }
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        channel = MethodChannel(flutterEngine.dartExecutor.binaryMessenger, channelName)
        channel!!.setMethodCallHandler { call, result ->
            try {
                when (call.method) {
                    "loadState" -> result.success(AlarmCore.state(this).toString())
                    "saveState" -> { AlarmCore.save(this, call.arguments as String); result.success(null) }
                    "initialAlarm" -> result.success(pendingAlarm)
                    "stopAlarm" -> { stopService(Intent(this, AlarmSoundService::class.java)); pendingAlarm?.let { AlarmCore.clear(this, it) }; pendingAlarm = null; result.success(null) }
                    "previewSound" -> { preview?.release(); preview = MediaPlayer.create(this, AlarmCore.soundResource(this, call.arguments as String)); preview?.start(); result.success(null) }
                    "stopPreview" -> { preview?.release(); preview = null; result.success(null) }
                    "requestPermissions" -> { askPermissions(); result.success(null) }
                    "openEmail" -> { startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:shaifali789@gmail.com"))); result.success(null) }
                    "openInstagram" -> { startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com/shaifali890/?hl=en"))); result.success(null) }
                    else -> result.notImplemented()
                }
            } catch (e: Exception) { result.error("PLATFORM", e.message, null) }
        }
    }
    private fun askPermissions() {
        if (Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 20)
            return
        }
        if (Build.VERSION.SDK_INT >= 31 && !getSystemService(AlarmManager::class.java).canScheduleExactAlarms()) {
            startActivity(Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM, Uri.parse("package:$packageName")))
        }
    }
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 20 && grantResults.firstOrNull() == PackageManager.PERMISSION_GRANTED) askPermissions()
    }
    override fun onDestroy() { preview?.release(); channel = null; super.onDestroy() }
}

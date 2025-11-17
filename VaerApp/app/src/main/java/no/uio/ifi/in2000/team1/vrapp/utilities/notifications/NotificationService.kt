package no.uio.ifi.in2000.team1.vrapp.utilities.notifications


import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager

import androidx.core.app.NotificationCompat


import no.uio.ifi.in2000.team1.vrapp.MainActivity
import no.uio.ifi.in2000.team1.vrapp.R
import no.uio.ifi.in2000.team1.vrapp.model.metalertsData.Properties


class NotificationService(
    private val context: Context
) {
    private val notificationManager =
        context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

    fun showNotification(property: Properties) {
        //synchronized(this) {
        //property.awareness_level, decide icon/emojies here, have to import icons first and call the Strings
        val activityIntent = Intent(context, MainActivity::class.java) //
        val activityPendingIntent = PendingIntent.getActivity(
            context,
            1,
            activityIntent,
            PendingIntent.FLAG_IMMUTABLE
        )

        val bilde = when (property.awarenessLevel
            .split("; ").getOrNull(1) ?: R.drawable.ic_warning_black) {
            "yellow" -> R.drawable.yellow_tri
            "red" -> R.drawable.red_tri
            "orange" -> R.drawable.orange_t
            "green" -> R.drawable.ic_warning_black
            else -> R.drawable.ic_warning_black
        }
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(bilde)
            .setContentTitle("Varsel")
            .setContentText(property.title) //edit
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText(property.consequences)
            )
            .setContentIntent(activityPendingIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH) // high priority
            .setCategory(NotificationCompat.CATEGORY_ALARM)
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            .setVibrate(longArrayOf(1000, 1000))
            .build()
        val notificationId = System.currentTimeMillis().toInt()
        notificationManager.notify(notificationId, notification)
        // }
    }

    companion object {
        const val CHANNEL_ID = "vær_channel"
    }
}
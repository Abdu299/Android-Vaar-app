package no.uio.ifi.in2000.team1.vrapp.utilities.notifications

import android.annotation.SuppressLint
import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import no.uio.ifi.in2000.team1.vrapp.data.repository.MetalertsRepository
import no.uio.ifi.in2000.team1.vrapp.utilities.PreferencesManager

class NotificationWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {
    private val id = "notifiedIds"


    @SuppressLint("MutatingSharedPrefs", "SuspiciousIndentation")
    override suspend fun doWork(): Result {


        // convert to list, null if not exsited
        val coordinates = listOf(
            PreferencesManager.getValue("lat", 0.0f),
            PreferencesManager.getValue("lon", 0.0f)
        )

        val alerts = MetalertsRepository().getAlertsHappendToday(cord = coordinates)

        val notifiedIds = PreferencesManager.getValue(id, mutableSetOf<String>())



        if (alerts.isNotEmpty()) {

            alerts.forEach { alert ->
                if (alert.id !in notifiedIds) {
                    notifiedIds.add(alert.id)
                    NotificationService(applicationContext).showNotification(alert)
                    PreferencesManager.setValue(id, mutableSetOf<String>())
                    return Result.success()
                }
            }
        }

        // Store the updated list of notified IDs back to SharedPreferences
        PreferencesManager.setValue(id, notifiedIds)

        return Result.success()
    }


}
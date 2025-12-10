package com.webengage.sdk.android;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
class x2 {

    /* renamed from: a, reason: collision with root package name */
    Context f20426a;

    public x2(Context context) {
        this.f20426a = null;
        this.f20426a = context.getApplicationContext();
    }

    private int c() {
        return (this.f20426a.getPackageName() + WebEngage.get().getWebEngageConfig().getWebEngageKey()).hashCode();
    }

    public void a() {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntentFactory.e(this.f20426a));
    }

    public void b() {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(PendingIntentFactory.f(this.f20426a));
    }

    public void d(long j6) {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).setAndAllowWhileIdle(0, j6, PendingIntentFactory.e(this.f20426a));
    }

    public void e(long j6) {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, j6, PendingIntentFactory.f(this.f20426a));
    }

    @SuppressLint({"MissingPermission"})
    public void a(long j6) {
        int c6 = c();
        int i = Build.VERSION.SDK_INT;
        JobScheduler jobScheduler = (JobScheduler) this.f20426a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            JobInfo.Builder builder = new JobInfo.Builder(c6, new ComponentName(this.f20426a, (Class<?>) WebEngageJobService.class));
            builder.setMinimumLatency(j6);
            builder.setRequiredNetworkType(1);
            builder.setRequiresCharging(false);
            if (i >= 26) {
                builder.setRequiresBatteryNotLow(true);
            }
            if (i >= 28) {
                builder.setPrefetch(true);
            }
            if (v1.a("android.permission.RECEIVE_BOOT_COMPLETED", this.f20426a)) {
                builder.setPersisted(true);
            } else {
                Logger.d("WebEngage", "For WebEngage push amplification to work even after boot-up, add RECEIVE_BOOT_COMPLETED permission in the AndroidManifest.");
            }
            jobScheduler.schedule(builder.build());
        }
    }

    public void b(long j6) {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).set(1, j6, PendingIntentFactory.a(this.f20426a));
    }

    public void c(long j6) {
        ((AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM)).setAndAllowWhileIdle(1, j6, PendingIntentFactory.d(this.f20426a));
    }

    public void d(List<Object> list) {
        b("we_wk_session_delay", list);
    }

    private void a(String str, List<Object> list) {
        PendingIntent a6;
        if (list != null) {
            AlarmManager alarmManager = (AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            for (int i = 0; i < list.size(); i++) {
                Long l = (Long) list.get(i);
                if (l != null && (a6 = PendingIntentFactory.a(str, l.longValue(), this.f20426a)) != null) {
                    alarmManager.cancel(a6);
                }
            }
        }
    }

    private void b(String str, List<Object> list) {
        PendingIntent a6;
        if (list != null) {
            AlarmManager alarmManager = (AlarmManager) this.f20426a.getSystemService(NotificationCompat.CATEGORY_ALARM);
            for (int i = 0; i < list.size(); i++) {
                Long l = (Long) list.get(i);
                if (l != null && (a6 = PendingIntentFactory.a(str, l.longValue(), this.f20426a)) != null) {
                    alarmManager.setAndAllowWhileIdle(0, l.longValue() + System.currentTimeMillis(), a6);
                }
            }
        }
    }

    public void c(List<Object> list) {
        b("we_wk_page_delay", list);
    }

    public boolean d() {
        int c6 = c();
        JobScheduler jobScheduler = (JobScheduler) this.f20426a.getSystemService("jobscheduler");
        if (jobScheduler == null) {
            return false;
        }
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == c6) {
                return true;
            }
        }
        return false;
    }

    public void a(List<Object> list) {
        a("we_wk_page_delay", list);
    }

    public void b(List<Object> list) {
        a("we_wk_session_delay", list);
    }
}

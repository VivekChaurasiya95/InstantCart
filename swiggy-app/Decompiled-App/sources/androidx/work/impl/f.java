package androidx.work.impl;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class f extends androidx.room.migration.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12588c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f12589d;

    public f(Context context) {
        super(9, 10);
        this.f12589d = context;
    }

    @Override // androidx.room.migration.a
    public final void a(androidx.sqlite.db.framework.b bVar) {
        int i2 = this.f12588c;
        Context context = this.f12589d;
        bVar.getClass();
        switch (i2) {
            case 0:
                if (this.b >= 10) {
                    bVar.r(new Object[]{"reschedule_needed", 1});
                    return;
                } else {
                    context.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
                    return;
                }
            default:
                bVar.q("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
                SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
                if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                    long j2 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                    long j3 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                    bVar.a();
                    try {
                        bVar.r(new Object[]{"last_cancel_all_time_ms", Long.valueOf(j2)});
                        bVar.r(new Object[]{"reschedule_needed", Long.valueOf(j3)});
                        sharedPreferences.edit().clear().apply();
                        bVar.v();
                        bVar.k();
                    } catch (Throwable th) {
                        bVar.k();
                        throw th;
                    }
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
                if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                    int i3 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                    int i4 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                    bVar.a();
                    try {
                        bVar.r(new Object[]{"next_job_scheduler_id", Integer.valueOf(i3)});
                        bVar.r(new Object[]{"next_alarm_manager_id", Integer.valueOf(i4)});
                        sharedPreferences2.edit().clear().apply();
                        bVar.v();
                        return;
                    } finally {
                        bVar.k();
                    }
                }
                return;
        }
    }

    public f(Context context, int i2, int i3) {
        super(i2, i3);
        this.f12589d = context;
    }
}

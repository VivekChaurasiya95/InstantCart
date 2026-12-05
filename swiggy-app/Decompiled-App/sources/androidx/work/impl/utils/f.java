package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.room.x;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f12731e = androidx.work.r.g("ForceStopRunnable");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f12732f = 315360000000L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12733a;
    public final androidx.work.impl.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.v f12734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f12735d = 0;

    public f(Context context, androidx.work.impl.q qVar) {
        this.f12733a = context.getApplicationContext();
        this.b = qVar;
        this.f12734c = qVar.f12705g;
    }

    public static void c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i2 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i2);
        long jCurrentTimeMillis = System.currentTimeMillis() + f12732f;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0224  */
    /* JADX WARN: Code duplicated, block: B:147:? A[RETURN, SYNTHETIC] */
    public final void a() {
        boolean z;
        androidx.appcompat.app.v vVar = this.f12734c;
        androidx.work.impl.q qVar = this.b;
        WorkDatabase workDatabase = qVar.f12701c;
        androidx.work.b bVar = qVar.b;
        androidx.appcompat.app.v vVar2 = qVar.f12705g;
        WorkDatabase workDatabase2 = qVar.f12701c;
        String str = androidx.work.impl.background.systemjob.d.f12495f;
        Context context = this.f12733a;
        JobScheduler jobSchedulerB = androidx.work.impl.background.systemjob.a.b(context);
        ArrayList<JobInfo> arrayListE = androidx.work.impl.background.systemjob.d.e(context, jobSchedulerB);
        androidx.work.impl.model.j jVarA = workDatabase.A();
        jVarA.getClass();
        x xVarA = x.a(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) jVarA.f12629a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                arrayList.add(cursorG.getString(0));
            }
            cursorG.close();
            xVarA.k();
            HashSet hashSet = new HashSet(arrayListE != null ? arrayListE.size() : 0);
            if (arrayListE != null && !arrayListE.isEmpty()) {
                for (JobInfo jobInfo : arrayListE) {
                    androidx.work.impl.model.k kVarF = androidx.work.impl.background.systemjob.d.f(jobInfo);
                    if (kVarF != null) {
                        hashSet.add(kVarF.f12632a);
                    } else {
                        androidx.work.impl.background.systemjob.d.c(jobSchedulerB, jobInfo.getId());
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (!hashSet.contains((String) it.next())) {
                        androidx.work.r.e().a(androidx.work.impl.background.systemjob.d.f12495f, "Reconciling jobs");
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            if (z) {
                workDatabase.c();
                try {
                    androidx.work.impl.model.x xVarD = workDatabase.D();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        xVarD.l(-1L, (String) it2.next());
                    }
                    workDatabase.v();
                    workDatabase.r();
                } catch (Throwable th) {
                    workDatabase.r();
                    throw th;
                }
            }
            androidx.work.impl.model.x xVarD2 = workDatabase2.D();
            androidx.work.impl.model.o oVarC = workDatabase2.C();
            workDatabase2.c();
            try {
                ArrayList<androidx.work.impl.model.s> arrayListG = xVarD2.g();
                boolean zIsEmpty = arrayListG.isEmpty();
                if (!zIsEmpty) {
                    for (androidx.work.impl.model.s sVar : arrayListG) {
                        WorkInfo$State workInfo$State = WorkInfo$State.ENQUEUED;
                        String str2 = sVar.f12654a;
                        xVarD2.p(workInfo$State, str2);
                        xVarD2.q(-512, str2);
                        xVarD2.l(-1L, str2);
                    }
                }
                WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) oVarC.b;
                workDatabase_Impl2.b();
                androidx.work.impl.model.i iVar = (androidx.work.impl.model.i) oVarC.f12639e;
                androidx.sqlite.db.framework.h hVarG = iVar.g();
                try {
                    workDatabase_Impl2.c();
                    try {
                        hVarG.a();
                        workDatabase_Impl2.v();
                        workDatabase_Impl2.r();
                        iVar.p(hVarG);
                        workDatabase2.v();
                        workDatabase2.r();
                        boolean z2 = !zIsEmpty || z;
                        Long lI = ((WorkDatabase) vVar2.b).y().i("reschedule_needed");
                        String str3 = f12731e;
                        if (lI != null && lI.longValue() == 1) {
                            androidx.work.r.e().a(str3, "Rescheduling Workers.");
                            qVar.i();
                            vVar2.getClass();
                            ((WorkDatabase) vVar2.b).y().k(new androidx.work.impl.model.d("reschedule_needed", 0L));
                            return;
                        }
                        try {
                            int i2 = Build.VERSION.SDK_INT;
                            int i3 = i2 >= 31 ? 570425344 : 536870912;
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                            intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                            PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i3);
                            if (i2 < 30) {
                                if (broadcast == null) {
                                    c(context);
                                    androidx.work.r.e().a(str3, "Application was force-stopped, rescheduling.");
                                    qVar.i();
                                    bVar.f12353d.getClass();
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    vVar.getClass();
                                    ((WorkDatabase) vVar.b).y().k(new androidx.work.impl.model.d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis)));
                                    return;
                                }
                                if (z2) {
                                    androidx.work.r.e().a(str3, "Found unfinished work, scheduling it.");
                                    androidx.work.impl.j.b(bVar, workDatabase2, qVar.f12703e);
                                }
                            }
                            if (broadcast != null) {
                                broadcast.cancel();
                            }
                            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                            if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                                Long lI2 = ((WorkDatabase) vVar.b).y().i("last_force_stop_ms");
                                long jLongValue = lI2 != null ? lI2.longValue() : 0L;
                                for (int i4 = 0; i4 < historicalProcessExitReasons.size(); i4++) {
                                    ApplicationExitInfo applicationExitInfoA = androidx.work.impl.model.p.a(historicalProcessExitReasons.get(i4));
                                    if (applicationExitInfoA.getReason() == 10 && applicationExitInfoA.getTimestamp() >= jLongValue) {
                                        androidx.work.r.e().a(str3, "Application was force-stopped, rescheduling.");
                                        qVar.i();
                                        bVar.f12353d.getClass();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                                        vVar.getClass();
                                        ((WorkDatabase) vVar.b).y().k(new androidx.work.impl.model.d("last_force_stop_ms", Long.valueOf(jCurrentTimeMillis2)));
                                        return;
                                    }
                                }
                            }
                            if (z2) {
                                androidx.work.r.e().a(str3, "Found unfinished work, scheduling it.");
                                androidx.work.impl.j.b(bVar, workDatabase2, qVar.f12703e);
                            }
                        } catch (IllegalArgumentException e2) {
                            e = e2;
                            if (androidx.work.r.e().f12906a <= 5) {
                                Log.w(str3, "Ignoring exception", e);
                            }
                        } catch (SecurityException e3) {
                            e = e3;
                            if (androidx.work.r.e().f12906a <= 5) {
                                Log.w(str3, "Ignoring exception", e);
                            }
                        }
                    } catch (Throwable th2) {
                        workDatabase_Impl2.r();
                        throw th2;
                    }
                } catch (Throwable th3) {
                    iVar.p(hVarG);
                    throw th3;
                }
            } catch (Throwable th4) {
                workDatabase2.r();
                throw th4;
            }
        } catch (Throwable th5) {
            cursorG.close();
            xVarA.k();
            throw th5;
        }
    }

    public final boolean b() {
        androidx.work.b bVar = this.b.b;
        boolean zIsEmpty = TextUtils.isEmpty(bVar.f12359j);
        String str = f12731e;
        if (zIsEmpty) {
            androidx.work.r.e().a(str, "The default process name was not specified.");
            return true;
        }
        boolean zA = m.a(this.f12733a, bVar);
        androidx.work.r.e().a(str, "Is default app process = " + zA);
        return zA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f12733a;
        String str = f12731e;
        androidx.work.impl.q qVar = this.b;
        try {
            if (!b()) {
                qVar.h();
                return;
            }
            while (true) {
                try {
                    com.facebook.appevents.j.F(context);
                    androidx.work.r.e().a(str, "Performing cleanup operations.");
                    try {
                        a();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e2) {
                        int i2 = this.f12735d + 1;
                        this.f12735d = i2;
                        if (i2 >= 3) {
                            String str2 = com.google.android.play.core.appupdate.b.y0(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            androidx.work.r.e().d(str, str2, e2);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e2);
                            in.swiggy.android.h hVar = qVar.b.f12357h;
                            if (hVar == null) {
                                throw illegalStateException;
                            }
                            androidx.work.r.e().b(str, "Routing exception to the specified exception handler", illegalStateException);
                            hVar.accept(illegalStateException);
                            break;
                        }
                        androidx.work.r.e().b(str, "Retrying after " + (((long) i2) * 300), e2);
                        try {
                            Thread.sleep(((long) this.f12735d) * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e3) {
                    androidx.work.r.e().c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e3);
                    in.swiggy.android.h hVar2 = qVar.b.f12357h;
                    if (hVar2 == null) {
                        throw illegalStateException2;
                    }
                    hVar2.accept(illegalStateException2);
                }
            }
            qVar.h();
        } catch (Throwable th) {
            qVar.h();
            throw th;
        }
    }
}

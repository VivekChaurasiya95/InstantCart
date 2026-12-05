package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.room.x;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.g;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.j;
import androidx.work.impl.model.m;
import androidx.work.impl.model.s;
import androidx.work.impl.model.z;
import androidx.work.impl.q;
import androidx.work.impl.utils.k;
import androidx.work.p;
import androidx.work.r;
import com.bumptech.glide.e;
import in.juspay.hyper.constants.LogCategory;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/work/impl/workers/DiagnosticsWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroidx/work/WorkerParameters;", "parameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final p doWork() throws Throwable {
        x xVar;
        j jVar;
        m mVar;
        z zVar;
        q qVarE = q.e(getApplicationContext());
        qVarE.getClass();
        WorkDatabase workDatabase = qVarE.f12701c;
        workDatabase.getClass();
        androidx.work.impl.model.x xVarD = workDatabase.D();
        m mVarB = workDatabase.B();
        z zVarE = workDatabase.E();
        j jVarA = workDatabase.A();
        qVarE.b.f12353d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() - 86400000;
        xVarD.getClass();
        x xVarA = x.a(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        xVarA.b(1, jCurrentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            int iT = com.facebook.appevents.cloudbridge.c.t(cursorG, "id");
            int iT2 = com.facebook.appevents.cloudbridge.c.t(cursorG, "state");
            int iT3 = com.facebook.appevents.cloudbridge.c.t(cursorG, "worker_class_name");
            int iT4 = com.facebook.appevents.cloudbridge.c.t(cursorG, "input_merger_class_name");
            int iT5 = com.facebook.appevents.cloudbridge.c.t(cursorG, "input");
            int iT6 = com.facebook.appevents.cloudbridge.c.t(cursorG, "output");
            int iT7 = com.facebook.appevents.cloudbridge.c.t(cursorG, "initial_delay");
            int iT8 = com.facebook.appevents.cloudbridge.c.t(cursorG, "interval_duration");
            int iT9 = com.facebook.appevents.cloudbridge.c.t(cursorG, "flex_duration");
            int iT10 = com.facebook.appevents.cloudbridge.c.t(cursorG, "run_attempt_count");
            int iT11 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_policy");
            xVar = xVarA;
            try {
                int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
                int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
                int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
                int iT15 = com.facebook.appevents.cloudbridge.c.t(cursorG, "schedule_requested_at");
                int iT16 = com.facebook.appevents.cloudbridge.c.t(cursorG, "run_in_foreground");
                int iT17 = com.facebook.appevents.cloudbridge.c.t(cursorG, "out_of_quota_policy");
                int iT18 = com.facebook.appevents.cloudbridge.c.t(cursorG, "period_count");
                int iT19 = com.facebook.appevents.cloudbridge.c.t(cursorG, "generation");
                int iT20 = com.facebook.appevents.cloudbridge.c.t(cursorG, "next_schedule_time_override");
                int iT21 = com.facebook.appevents.cloudbridge.c.t(cursorG, "next_schedule_time_override_generation");
                int iT22 = com.facebook.appevents.cloudbridge.c.t(cursorG, "stop_reason");
                int iT23 = com.facebook.appevents.cloudbridge.c.t(cursorG, "trace_tag");
                int iT24 = com.facebook.appevents.cloudbridge.c.t(cursorG, "required_network_type");
                int iT25 = com.facebook.appevents.cloudbridge.c.t(cursorG, "required_network_request");
                int iT26 = com.facebook.appevents.cloudbridge.c.t(cursorG, "requires_charging");
                int iT27 = com.facebook.appevents.cloudbridge.c.t(cursorG, "requires_device_idle");
                int iT28 = com.facebook.appevents.cloudbridge.c.t(cursorG, "requires_battery_not_low");
                int iT29 = com.facebook.appevents.cloudbridge.c.t(cursorG, "requires_storage_not_low");
                int iT30 = com.facebook.appevents.cloudbridge.c.t(cursorG, "trigger_content_update_delay");
                int iT31 = com.facebook.appevents.cloudbridge.c.t(cursorG, "trigger_max_content_delay");
                int iT32 = com.facebook.appevents.cloudbridge.c.t(cursorG, "content_uri_triggers");
                int i2 = iT14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iT);
                    WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(iT2));
                    String string2 = cursorG.getString(iT3);
                    String string3 = cursorG.getString(iT4);
                    byte[] blob = cursorG.getBlob(iT5);
                    g gVar = g.b;
                    g gVarJ = e.j(blob);
                    g gVarJ2 = e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i3 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i4 = i2;
                    long j7 = cursorG.getLong(i4);
                    int i5 = iT9;
                    int i6 = iT15;
                    long j8 = cursorG.getLong(i6);
                    iT15 = i6;
                    int i7 = iT16;
                    boolean z = cursorG.getInt(i7) != 0;
                    iT16 = i7;
                    int i8 = iT17;
                    OutOfQuotaPolicy outOfQuotaPolicyH0 = com.facebook.internal.x.h0(cursorG.getInt(i8));
                    iT17 = i8;
                    int i9 = iT18;
                    int i10 = cursorG.getInt(i9);
                    iT18 = i9;
                    int i11 = iT19;
                    int i12 = cursorG.getInt(i11);
                    iT19 = i11;
                    int i13 = iT20;
                    long j9 = cursorG.getLong(i13);
                    iT20 = i13;
                    int i14 = iT21;
                    int i15 = cursorG.getInt(i14);
                    iT21 = i14;
                    int i16 = iT22;
                    int i17 = cursorG.getInt(i16);
                    iT22 = i16;
                    int i18 = iT23;
                    String string4 = cursorG.isNull(i18) ? null : cursorG.getString(i18);
                    iT23 = i18;
                    int i19 = iT24;
                    NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i19));
                    iT24 = i19;
                    int i20 = iT25;
                    k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i20));
                    iT25 = i20;
                    int i21 = iT26;
                    boolean z2 = cursorG.getInt(i21) != 0;
                    iT26 = i21;
                    int i22 = iT27;
                    boolean z3 = cursorG.getInt(i22) != 0;
                    iT27 = i22;
                    int i23 = iT28;
                    boolean z4 = cursorG.getInt(i23) != 0;
                    iT28 = i23;
                    int i24 = iT29;
                    boolean z5 = cursorG.getInt(i24) != 0;
                    iT29 = i24;
                    int i25 = iT30;
                    long j10 = cursorG.getLong(i25);
                    iT30 = i25;
                    int i26 = iT31;
                    long j11 = cursorG.getLong(i26);
                    iT31 = i26;
                    int i27 = iT32;
                    iT32 = i27;
                    arrayList.add(new s(string, workInfo$StateI0, string2, string3, gVarJ, gVarJ2, j2, j3, j4, new androidx.work.e(kVarJ0, networkTypeG0, z2, z3, z4, z5, j10, j11, com.facebook.internal.x.x(cursorG.getBlob(i27))), i3, backoffPolicyF0, j5, j6, j7, j8, z, outOfQuotaPolicyH0, i10, i12, j9, i15, i17, string4));
                    iT9 = i5;
                    i2 = i4;
                }
                cursorG.close();
                xVar.k();
                ArrayList arrayListG = xVarD.g();
                ArrayList arrayListD = xVarD.d();
                if (arrayList.isEmpty()) {
                    jVar = jVarA;
                    mVar = mVarB;
                    zVar = zVarE;
                } else {
                    r rVarE = r.e();
                    String str = c.f12821a;
                    rVarE.f(str, "Recently completed work:\n\n");
                    jVar = jVarA;
                    mVar = mVarB;
                    zVar = zVarE;
                    r.e().f(str, c.a(mVar, zVar, jVar, arrayList));
                }
                if (!arrayListG.isEmpty()) {
                    r rVarE2 = r.e();
                    String str2 = c.f12821a;
                    rVarE2.f(str2, "Running work:\n\n");
                    r.e().f(str2, c.a(mVar, zVar, jVar, arrayListG));
                }
                if (!arrayListD.isEmpty()) {
                    r rVarE3 = r.e();
                    String str3 = c.f12821a;
                    rVarE3.f(str3, "Enqueued work:\n\n");
                    r.e().f(str3, c.a(mVar, zVar, jVar, arrayListD));
                }
                return p.b();
            } catch (Throwable th) {
                th = th;
                cursorG.close();
                xVar.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            xVar = xVarA;
        }
    }
}

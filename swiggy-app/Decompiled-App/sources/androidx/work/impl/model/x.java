package androidx.work.impl.model;

import android.database.Cursor;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WorkDatabase_Impl f12671a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f12672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f12673d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f12674e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f12675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f12676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f12677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i f12678i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final i f12679j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final i f12680k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final i f12681l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f12682m;
    public final i n;
    public final i o;

    public x(WorkDatabase_Impl workDatabase_Impl) {
        this.f12671a = workDatabase_Impl;
        int i2 = 5;
        this.b = new b(workDatabase_Impl, i2);
        this.f12672c = new i(workDatabase_Impl, 12);
        this.f12673d = new i(workDatabase_Impl, 13);
        this.f12674e = new i(workDatabase_Impl, 14);
        this.f12675f = new i(workDatabase_Impl, 15);
        this.f12676g = new i(workDatabase_Impl, 16);
        this.f12677h = new i(workDatabase_Impl, 17);
        this.f12678i = new i(workDatabase_Impl, 18);
        this.f12679j = new i(workDatabase_Impl, 19);
        this.f12680k = new i(workDatabase_Impl, 4);
        new i(workDatabase_Impl, i2);
        this.f12681l = new i(workDatabase_Impl, 6);
        this.f12682m = new i(workDatabase_Impl, 7);
        this.n = new i(workDatabase_Impl, 8);
        new i(workDatabase_Impl, 9);
        new i(workDatabase_Impl, 10);
        this.o = new i(workDatabase_Impl, 11);
    }

    public final void a(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            coil3.network.g.S(map, new u(this, 1));
            return;
        }
        StringBuilder sbI = coil3.svg.internal.a.I();
        sbI.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        coil3.svg.internal.a.f(size, sbI);
        sbI.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbI.toString());
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            xVarA.n0(i2, (String) it.next());
            i2++;
        }
        Cursor cursorG = androidx.room.util.a.g(this.f12671a, xVarA, false);
        try {
            int iS = com.facebook.appevents.cloudbridge.c.s(cursorG, "work_spec_id");
            if (iS == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorG.getString(iS));
                if (arrayList != null) {
                    byte[] blob = cursorG.getBlob(0);
                    androidx.work.g gVar = androidx.work.g.b;
                    arrayList.add(com.bumptech.glide.e.j(blob));
                }
            }
            cursorG.close();
        } catch (Throwable th) {
            cursorG.close();
            throw th;
        }
    }

    public final void b(HashMap map) {
        Set setKeySet = map.keySet();
        if (setKeySet.isEmpty()) {
            return;
        }
        if (map.size() > 999) {
            coil3.network.g.S(map, new u(this, 0));
            return;
        }
        StringBuilder sbI = coil3.svg.internal.a.I();
        sbI.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = setKeySet.size();
        coil3.svg.internal.a.f(size, sbI);
        sbI.append(")");
        androidx.room.x xVarA = androidx.room.x.a(size, sbI.toString());
        Iterator it = setKeySet.iterator();
        int i2 = 1;
        while (it.hasNext()) {
            xVarA.n0(i2, (String) it.next());
            i2++;
        }
        Cursor cursorG = androidx.room.util.a.g(this.f12671a, xVarA, false);
        try {
            int iS = com.facebook.appevents.cloudbridge.c.s(cursorG, "work_spec_id");
            if (iS == -1) {
                cursorG.close();
                return;
            }
            while (cursorG.moveToNext()) {
                ArrayList arrayList = (ArrayList) map.get(cursorG.getString(iS));
                if (arrayList != null) {
                    arrayList.add(cursorG.getString(0));
                }
            }
            cursorG.close();
        } catch (Throwable th) {
            cursorG.close();
            throw th;
        }
    }

    public final void c(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12673d;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.n0(1, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final ArrayList d() throws Throwable {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        xVarA.b(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                    androidx.work.g gVar = androidx.work.g.b;
                    androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                    androidx.work.g gVarJ2 = com.bumptech.glide.e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i3 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i4 = i2;
                    long j7 = cursorG.getLong(i4);
                    int i5 = iT13;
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
                    androidx.work.impl.utils.k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i20));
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
                    iT13 = i5;
                    i2 = i4;
                }
                cursorG.close();
                xVar.k();
                return arrayList;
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

    public final ArrayList e(int i2) throws Throwable {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        xVarA.b(1, i2);
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                int i3 = iT14;
                ArrayList arrayList = new ArrayList(cursorG.getCount());
                while (cursorG.moveToNext()) {
                    String string = cursorG.getString(iT);
                    WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(iT2));
                    String string2 = cursorG.getString(iT3);
                    String string3 = cursorG.getString(iT4);
                    byte[] blob = cursorG.getBlob(iT5);
                    androidx.work.g gVar = androidx.work.g.b;
                    androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                    androidx.work.g gVarJ2 = com.bumptech.glide.e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i4 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i5 = i3;
                    long j7 = cursorG.getLong(i5);
                    int i6 = iT13;
                    int i7 = iT15;
                    long j8 = cursorG.getLong(i7);
                    iT15 = i7;
                    int i8 = iT16;
                    boolean z = cursorG.getInt(i8) != 0;
                    iT16 = i8;
                    int i9 = iT17;
                    OutOfQuotaPolicy outOfQuotaPolicyH0 = com.facebook.internal.x.h0(cursorG.getInt(i9));
                    iT17 = i9;
                    int i10 = iT18;
                    int i11 = cursorG.getInt(i10);
                    iT18 = i10;
                    int i12 = iT19;
                    int i13 = cursorG.getInt(i12);
                    iT19 = i12;
                    int i14 = iT20;
                    long j9 = cursorG.getLong(i14);
                    iT20 = i14;
                    int i15 = iT21;
                    int i16 = cursorG.getInt(i15);
                    iT21 = i15;
                    int i17 = iT22;
                    int i18 = cursorG.getInt(i17);
                    iT22 = i17;
                    int i19 = iT23;
                    String string4 = cursorG.isNull(i19) ? null : cursorG.getString(i19);
                    iT23 = i19;
                    int i20 = iT24;
                    NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i20));
                    iT24 = i20;
                    int i21 = iT25;
                    androidx.work.impl.utils.k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i21));
                    iT25 = i21;
                    int i22 = iT26;
                    boolean z2 = cursorG.getInt(i22) != 0;
                    iT26 = i22;
                    int i23 = iT27;
                    boolean z3 = cursorG.getInt(i23) != 0;
                    iT27 = i23;
                    int i24 = iT28;
                    boolean z4 = cursorG.getInt(i24) != 0;
                    iT28 = i24;
                    int i25 = iT29;
                    boolean z5 = cursorG.getInt(i25) != 0;
                    iT29 = i25;
                    int i26 = iT30;
                    long j10 = cursorG.getLong(i26);
                    iT30 = i26;
                    int i27 = iT31;
                    long j11 = cursorG.getLong(i27);
                    iT31 = i27;
                    int i28 = iT32;
                    iT32 = i28;
                    arrayList.add(new s(string, workInfo$StateI0, string2, string3, gVarJ, gVarJ2, j2, j3, j4, new androidx.work.e(kVarJ0, networkTypeG0, z2, z3, z4, z5, j10, j11, com.facebook.internal.x.x(cursorG.getBlob(i28))), i4, backoffPolicyF0, j5, j6, j7, j8, z, outOfQuotaPolicyH0, i11, i13, j9, i16, i18, string4));
                    iT13 = i6;
                    i3 = i5;
                }
                cursorG.close();
                xVar.k();
                return arrayList;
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

    public final ArrayList f() throws Throwable {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                    androidx.work.g gVar = androidx.work.g.b;
                    androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                    androidx.work.g gVarJ2 = com.bumptech.glide.e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i3 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i4 = i2;
                    long j7 = cursorG.getLong(i4);
                    i2 = i4;
                    int i5 = iT15;
                    long j8 = cursorG.getLong(i5);
                    iT15 = i5;
                    int i6 = iT16;
                    boolean z = cursorG.getInt(i6) != 0;
                    iT16 = i6;
                    int i7 = iT17;
                    OutOfQuotaPolicy outOfQuotaPolicyH0 = com.facebook.internal.x.h0(cursorG.getInt(i7));
                    iT17 = i7;
                    int i8 = iT18;
                    int i9 = cursorG.getInt(i8);
                    iT18 = i8;
                    int i10 = iT19;
                    int i11 = cursorG.getInt(i10);
                    iT19 = i10;
                    int i12 = iT20;
                    long j9 = cursorG.getLong(i12);
                    iT20 = i12;
                    int i13 = iT21;
                    int i14 = cursorG.getInt(i13);
                    iT21 = i13;
                    int i15 = iT22;
                    int i16 = cursorG.getInt(i15);
                    iT22 = i15;
                    int i17 = iT23;
                    String string4 = cursorG.isNull(i17) ? null : cursorG.getString(i17);
                    iT23 = i17;
                    int i18 = iT24;
                    NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i18));
                    iT24 = i18;
                    int i19 = iT25;
                    androidx.work.impl.utils.k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i19));
                    iT25 = i19;
                    int i20 = iT26;
                    boolean z2 = cursorG.getInt(i20) != 0;
                    iT26 = i20;
                    int i21 = iT27;
                    boolean z3 = cursorG.getInt(i21) != 0;
                    iT27 = i21;
                    int i22 = iT28;
                    boolean z4 = cursorG.getInt(i22) != 0;
                    iT28 = i22;
                    int i23 = iT29;
                    boolean z5 = cursorG.getInt(i23) != 0;
                    iT29 = i23;
                    int i24 = iT30;
                    long j10 = cursorG.getLong(i24);
                    iT30 = i24;
                    int i25 = iT31;
                    long j11 = cursorG.getLong(i25);
                    iT31 = i25;
                    int i26 = iT32;
                    iT32 = i26;
                    arrayList.add(new s(string, workInfo$StateI0, string2, string3, gVarJ, gVarJ2, j2, j3, j4, new androidx.work.e(kVarJ0, networkTypeG0, z2, z3, z4, z5, j10, j11, com.facebook.internal.x.x(cursorG.getBlob(i26))), i3, backoffPolicyF0, j5, j6, j7, j8, z, outOfQuotaPolicyH0, i9, i11, j9, i14, i16, string4));
                }
                cursorG.close();
                xVar.k();
                return arrayList;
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

    public final ArrayList g() throws Throwable {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                    androidx.work.g gVar = androidx.work.g.b;
                    androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                    androidx.work.g gVarJ2 = com.bumptech.glide.e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i3 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i4 = i2;
                    long j7 = cursorG.getLong(i4);
                    i2 = i4;
                    int i5 = iT15;
                    long j8 = cursorG.getLong(i5);
                    iT15 = i5;
                    int i6 = iT16;
                    boolean z = cursorG.getInt(i6) != 0;
                    iT16 = i6;
                    int i7 = iT17;
                    OutOfQuotaPolicy outOfQuotaPolicyH0 = com.facebook.internal.x.h0(cursorG.getInt(i7));
                    iT17 = i7;
                    int i8 = iT18;
                    int i9 = cursorG.getInt(i8);
                    iT18 = i8;
                    int i10 = iT19;
                    int i11 = cursorG.getInt(i10);
                    iT19 = i10;
                    int i12 = iT20;
                    long j9 = cursorG.getLong(i12);
                    iT20 = i12;
                    int i13 = iT21;
                    int i14 = cursorG.getInt(i13);
                    iT21 = i13;
                    int i15 = iT22;
                    int i16 = cursorG.getInt(i15);
                    iT22 = i15;
                    int i17 = iT23;
                    String string4 = cursorG.isNull(i17) ? null : cursorG.getString(i17);
                    iT23 = i17;
                    int i18 = iT24;
                    NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i18));
                    iT24 = i18;
                    int i19 = iT25;
                    androidx.work.impl.utils.k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i19));
                    iT25 = i19;
                    int i20 = iT26;
                    boolean z2 = cursorG.getInt(i20) != 0;
                    iT26 = i20;
                    int i21 = iT27;
                    boolean z3 = cursorG.getInt(i21) != 0;
                    iT27 = i21;
                    int i22 = iT28;
                    boolean z4 = cursorG.getInt(i22) != 0;
                    iT28 = i22;
                    int i23 = iT29;
                    boolean z5 = cursorG.getInt(i23) != 0;
                    iT29 = i23;
                    int i24 = iT30;
                    long j10 = cursorG.getLong(i24);
                    iT30 = i24;
                    int i25 = iT31;
                    long j11 = cursorG.getLong(i25);
                    iT31 = i25;
                    int i26 = iT32;
                    iT32 = i26;
                    arrayList.add(new s(string, workInfo$StateI0, string2, string3, gVarJ, gVarJ2, j2, j3, j4, new androidx.work.e(kVarJ0, networkTypeG0, z2, z3, z4, z5, j10, j11, com.facebook.internal.x.x(cursorG.getBlob(i26))), i3, backoffPolicyF0, j5, j6, j7, j8, z, outOfQuotaPolicyH0, i9, i11, j9, i14, i16, string4));
                }
                cursorG.close();
                xVar.k();
                return arrayList;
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

    public final ArrayList h() {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                    androidx.work.g gVar = androidx.work.g.b;
                    androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                    androidx.work.g gVarJ2 = com.bumptech.glide.e.j(cursorG.getBlob(iT6));
                    long j2 = cursorG.getLong(iT7);
                    long j3 = cursorG.getLong(iT8);
                    long j4 = cursorG.getLong(iT9);
                    int i3 = cursorG.getInt(iT10);
                    BackoffPolicy backoffPolicyF0 = com.facebook.internal.x.f0(cursorG.getInt(iT11));
                    long j5 = cursorG.getLong(iT12);
                    long j6 = cursorG.getLong(iT13);
                    int i4 = i2;
                    long j7 = cursorG.getLong(i4);
                    i2 = i4;
                    int i5 = iT15;
                    long j8 = cursorG.getLong(i5);
                    iT15 = i5;
                    int i6 = iT16;
                    boolean z = cursorG.getInt(i6) != 0;
                    iT16 = i6;
                    int i7 = iT17;
                    OutOfQuotaPolicy outOfQuotaPolicyH0 = com.facebook.internal.x.h0(cursorG.getInt(i7));
                    iT17 = i7;
                    int i8 = iT18;
                    int i9 = cursorG.getInt(i8);
                    iT18 = i8;
                    int i10 = iT19;
                    int i11 = cursorG.getInt(i10);
                    iT19 = i10;
                    int i12 = iT20;
                    long j9 = cursorG.getLong(i12);
                    iT20 = i12;
                    int i13 = iT21;
                    int i14 = cursorG.getInt(i13);
                    iT21 = i13;
                    int i15 = iT22;
                    int i16 = cursorG.getInt(i15);
                    iT22 = i15;
                    int i17 = iT23;
                    String string4 = cursorG.isNull(i17) ? null : cursorG.getString(i17);
                    iT23 = i17;
                    int i18 = iT24;
                    NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i18));
                    iT24 = i18;
                    int i19 = iT25;
                    androidx.work.impl.utils.k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i19));
                    iT25 = i19;
                    int i20 = iT26;
                    boolean z2 = cursorG.getInt(i20) != 0;
                    iT26 = i20;
                    int i21 = iT27;
                    boolean z3 = cursorG.getInt(i21) != 0;
                    iT27 = i21;
                    int i22 = iT28;
                    boolean z4 = cursorG.getInt(i22) != 0;
                    iT28 = i22;
                    int i23 = iT29;
                    boolean z5 = cursorG.getInt(i23) != 0;
                    iT29 = i23;
                    int i24 = iT30;
                    long j10 = cursorG.getLong(i24);
                    iT30 = i24;
                    int i25 = iT31;
                    long j11 = cursorG.getLong(i25);
                    iT31 = i25;
                    int i26 = iT32;
                    iT32 = i26;
                    arrayList.add(new s(string, workInfo$StateI0, string2, string3, gVarJ, gVarJ2, j2, j3, j4, new androidx.work.e(kVarJ0, networkTypeG0, z2, z3, z4, z5, j10, j11, com.facebook.internal.x.x(cursorG.getBlob(i26))), i3, backoffPolicyF0, j5, j6, j7, j8, z, outOfQuotaPolicyH0, i9, i11, j9, i14, i16, string4));
                }
                cursorG.close();
                xVar.k();
                return arrayList;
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

    public final WorkInfo$State i(String str) {
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT state FROM workspec WHERE id=?");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            WorkInfo$State workInfo$StateI0 = null;
            if (cursorG.moveToFirst()) {
                Integer numValueOf = cursorG.isNull(0) ? null : Integer.valueOf(cursorG.getInt(0));
                if (numValueOf != null) {
                    workInfo$StateI0 = com.facebook.internal.x.i0(numValueOf.intValue());
                }
            }
            return workInfo$StateI0;
        } finally {
            cursorG.close();
            xVarA.k();
        }
    }

    public final s j(String str) throws Throwable {
        androidx.room.x xVar;
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT * FROM workspec WHERE id=?");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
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
            int iT12 = com.facebook.appevents.cloudbridge.c.t(cursorG, "backoff_delay_duration");
            int iT13 = com.facebook.appevents.cloudbridge.c.t(cursorG, "last_enqueue_time");
            int iT14 = com.facebook.appevents.cloudbridge.c.t(cursorG, "minimum_retention_duration");
            xVar = xVarA;
            try {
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
                s sVar = null;
                if (cursorG.moveToFirst()) {
                    String string = cursorG.getString(iT);
                    WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(iT2));
                    String string2 = cursorG.getString(iT3);
                    String string3 = cursorG.getString(iT4);
                    byte[] blob = cursorG.getBlob(iT5);
                    androidx.work.g gVar = androidx.work.g.b;
                    sVar = new s(string, workInfo$StateI0, string2, string3, com.bumptech.glide.e.j(blob), com.bumptech.glide.e.j(cursorG.getBlob(iT6)), cursorG.getLong(iT7), cursorG.getLong(iT8), cursorG.getLong(iT9), new androidx.work.e(com.facebook.internal.x.J0(cursorG.getBlob(iT25)), com.facebook.internal.x.g0(cursorG.getInt(iT24)), cursorG.getInt(iT26) != 0, cursorG.getInt(iT27) != 0, cursorG.getInt(iT28) != 0, cursorG.getInt(iT29) != 0, cursorG.getLong(iT30), cursorG.getLong(iT31), com.facebook.internal.x.x(cursorG.getBlob(iT32))), cursorG.getInt(iT10), com.facebook.internal.x.f0(cursorG.getInt(iT11)), cursorG.getLong(iT12), cursorG.getLong(iT13), cursorG.getLong(iT14), cursorG.getLong(iT15), cursorG.getInt(iT16) != 0, com.facebook.internal.x.h0(cursorG.getInt(iT17)), cursorG.getInt(iT18), cursorG.getInt(iT19), cursorG.getLong(iT20), cursorG.getInt(iT21), cursorG.getInt(iT22), cursorG.isNull(iT23) ? null : cursorG.getString(iT23));
                }
                cursorG.close();
                xVar.k();
                return sVar;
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

    public final ArrayList k(String str) {
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            ArrayList arrayList = new ArrayList(cursorG.getCount());
            while (cursorG.moveToNext()) {
                String string = cursorG.getString(0);
                WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(1));
                string.getClass();
                workInfo$StateI0.getClass();
                q qVar = new q();
                qVar.f12641a = string;
                qVar.b = workInfo$StateI0;
                arrayList.add(qVar);
            }
            cursorG.close();
            xVarA.k();
            return arrayList;
        } catch (Throwable th) {
            cursorG.close();
            xVarA.k();
            throw th;
        }
    }

    public final void l(long j2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12682m;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.b(1, j2);
        hVarG.n0(2, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final void m(int i2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12681l;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.n0(1, str);
        hVarG.b(2, i2);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final void n(long j2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12678i;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.b(1, j2);
        hVarG.n0(2, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final void o(String str, androidx.work.g gVar) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12677h;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        androidx.work.g gVar2 = androidx.work.g.b;
        hVarG.G0(1, com.bumptech.glide.e.V(gVar));
        hVarG.n0(2, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final void p(WorkInfo$State workInfo$State, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.f12674e;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.b(1, com.facebook.internal.x.H0(workInfo$State));
        hVarG.n0(2, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public final void q(int i2, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f12671a;
        workDatabase_Impl.b();
        i iVar = this.o;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.b(1, i2);
        hVarG.n0(2, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }
}

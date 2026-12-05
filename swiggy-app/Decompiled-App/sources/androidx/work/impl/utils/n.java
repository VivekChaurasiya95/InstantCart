package androidx.work.impl.utils;

import android.database.Cursor;
import android.net.NetworkRequest;
import android.os.Build;
import androidx.compose.foundation.text.contextmenu.internal.z;
import androidx.compose.ui.graphics.v0;
import androidx.lifecycle.MediatorLiveData;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkInfo$State;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class n {
    public static MediatorLiveData a(androidx.room.o oVar, com.moengage.core.internal.utils.a aVar, androidx.work.impl.utils.taskexecutor.a aVar2) {
        Object obj = new Object();
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(oVar, new i(aVar2, obj, aVar, mediatorLiveData));
        return mediatorLiveData;
    }

    public static final androidx.concurrent.futures.m b(WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.a aVar, final String str) {
        workDatabase.getClass();
        aVar.getClass();
        return g(workDatabase, aVar, new Function1<WorkDatabase, List<? extends d0>>() { // from class: androidx.work.impl.utils.StatusRunnable$forTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WorkDatabase workDatabase2 = (WorkDatabase) obj;
                workDatabase2.getClass();
                androidx.work.impl.model.p pVar = androidx.work.impl.model.s.z;
                x xVarD = workDatabase2.D();
                xVarD.getClass();
                androidx.room.x xVarA = androidx.room.x.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
                xVarA.n0(1, str);
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                workDatabase_Impl.c();
                try {
                    Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorG.moveToNext()) {
                            String string = cursorG.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorG.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorG.moveToPosition(-1);
                        xVarD.b(map);
                        xVarD.a(map2);
                        ArrayList arrayList = new ArrayList(cursorG.getCount());
                        while (cursorG.moveToNext()) {
                            String string3 = cursorG.getString(0);
                            WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(1));
                            byte[] blob = cursorG.getBlob(2);
                            androidx.work.g gVar = androidx.work.g.b;
                            androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                            int i2 = cursorG.getInt(3);
                            int i3 = cursorG.getInt(4);
                            arrayList.add(new androidx.work.impl.model.r(string3, workInfo$StateI0, gVarJ, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.work.e(com.facebook.internal.x.J0(cursorG.getBlob(6)), com.facebook.internal.x.g0(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), com.facebook.internal.x.x(cursorG.getBlob(13))), i2, com.facebook.internal.x.f0(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i3, cursorG.getLong(21), cursorG.getInt(22), (ArrayList) map.get(cursorG.getString(0)), (ArrayList) map2.get(cursorG.getString(0))));
                        }
                        workDatabase_Impl.v();
                        cursorG.close();
                        xVarA.k();
                        workDatabase_Impl.r();
                        Object objMo2apply = pVar.mo2apply(arrayList);
                        objMo2apply.getClass();
                        return (List) objMo2apply;
                    } catch (Throwable th) {
                        cursorG.close();
                        xVarA.k();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.r();
                    throw th2;
                }
            }
        });
    }

    public static final androidx.concurrent.futures.m c(WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.a aVar, final String str) {
        workDatabase.getClass();
        aVar.getClass();
        return g(workDatabase, aVar, new Function1<WorkDatabase, List<? extends d0>>() { // from class: androidx.work.impl.utils.StatusRunnable$forUniqueWork$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                WorkDatabase workDatabase2 = (WorkDatabase) obj;
                workDatabase2.getClass();
                androidx.work.impl.model.p pVar = androidx.work.impl.model.s.z;
                x xVarD = workDatabase2.D();
                xVarD.getClass();
                androidx.room.x xVarA = androidx.room.x.a(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                xVarA.n0(1, str);
                WorkDatabase_Impl workDatabase_Impl = xVarD.f12671a;
                workDatabase_Impl.b();
                workDatabase_Impl.c();
                try {
                    Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, true);
                    try {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        while (cursorG.moveToNext()) {
                            String string = cursorG.getString(0);
                            if (!map.containsKey(string)) {
                                map.put(string, new ArrayList());
                            }
                            String string2 = cursorG.getString(0);
                            if (!map2.containsKey(string2)) {
                                map2.put(string2, new ArrayList());
                            }
                        }
                        cursorG.moveToPosition(-1);
                        xVarD.b(map);
                        xVarD.a(map2);
                        ArrayList arrayList = new ArrayList(cursorG.getCount());
                        while (cursorG.moveToNext()) {
                            String string3 = cursorG.getString(0);
                            WorkInfo$State workInfo$StateI0 = com.facebook.internal.x.i0(cursorG.getInt(1));
                            byte[] blob = cursorG.getBlob(2);
                            androidx.work.g gVar = androidx.work.g.b;
                            androidx.work.g gVarJ = com.bumptech.glide.e.j(blob);
                            int i2 = cursorG.getInt(3);
                            int i3 = cursorG.getInt(4);
                            arrayList.add(new androidx.work.impl.model.r(string3, workInfo$StateI0, gVarJ, cursorG.getLong(14), cursorG.getLong(15), cursorG.getLong(16), new androidx.work.e(com.facebook.internal.x.J0(cursorG.getBlob(6)), com.facebook.internal.x.g0(cursorG.getInt(5)), cursorG.getInt(7) != 0, cursorG.getInt(8) != 0, cursorG.getInt(9) != 0, cursorG.getInt(10) != 0, cursorG.getLong(11), cursorG.getLong(12), com.facebook.internal.x.x(cursorG.getBlob(13))), i2, com.facebook.internal.x.f0(cursorG.getInt(17)), cursorG.getLong(18), cursorG.getLong(19), cursorG.getInt(20), i3, cursorG.getLong(21), cursorG.getInt(22), (ArrayList) map.get(cursorG.getString(0)), (ArrayList) map2.get(cursorG.getString(0))));
                        }
                        workDatabase_Impl.v();
                        cursorG.close();
                        xVarA.k();
                        workDatabase_Impl.r();
                        Object objMo2apply = pVar.mo2apply(arrayList);
                        objMo2apply.getClass();
                        return (List) objMo2apply;
                    } catch (Throwable th) {
                        cursorG.close();
                        xVarA.k();
                        throw th;
                    }
                } catch (Throwable th2) {
                    workDatabase_Impl.r();
                    throw th2;
                }
            }
        });
    }

    public static final androidx.concurrent.futures.m d(WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.a aVar, final androidx.appcompat.view.f fVar) {
        workDatabase.getClass();
        aVar.getClass();
        fVar.getClass();
        return g(workDatabase, aVar, new Function1<WorkDatabase, List<? extends d0>>() { // from class: androidx.work.impl.utils.StatusRunnable$forWorkQuerySpec$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str;
                androidx.work.g gVarJ;
                int i2;
                int i3;
                int i4;
                int i5;
                long j2;
                int i6;
                int i7;
                int i8;
                int i9;
                NetworkType networkType;
                int i10;
                k kVar;
                int i11;
                boolean z;
                int i12;
                boolean z2;
                int i13;
                boolean z3;
                int i14;
                boolean z4;
                long j3;
                int i15;
                WorkDatabase workDatabase2 = (WorkDatabase) obj;
                workDatabase2.getClass();
                androidx.work.impl.model.p pVar = androidx.work.impl.model.s.z;
                androidx.work.impl.model.g gVarZ = workDatabase2.z();
                androidx.appcompat.view.f fVar2 = fVar;
                fVar2.getClass();
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder("SELECT * FROM workspec");
                ArrayList arrayList2 = (ArrayList) fVar2.f371e;
                ArrayList arrayList3 = (ArrayList) fVar2.b;
                ArrayList arrayList4 = (ArrayList) fVar2.f369c;
                ArrayList arrayList5 = (ArrayList) fVar2.f370d;
                String str2 = " AND";
                if (arrayList2.isEmpty()) {
                    str = " WHERE";
                } else {
                    ArrayList arrayList6 = new ArrayList(b0.q(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(Integer.valueOf(com.facebook.internal.x.H0((WorkInfo$State) it.next())));
                    }
                    sb.append(" WHERE state IN (");
                    in.swiggy.android.accounts.utils.b.c(arrayList6.size(), sb);
                    sb.append(")");
                    arrayList.addAll(arrayList6);
                    str = " AND";
                }
                if (!arrayList5.isEmpty()) {
                    ArrayList arrayList7 = new ArrayList(b0.q(arrayList5, 10));
                    Iterator it2 = arrayList5.iterator();
                    while (it2.hasNext()) {
                        arrayList7.add(((UUID) it2.next()).toString());
                    }
                    sb.append(str.concat(" id IN ("));
                    in.swiggy.android.accounts.utils.b.c(arrayList5.size(), sb);
                    sb.append(")");
                    arrayList.addAll(arrayList7);
                    str = " AND";
                }
                if (arrayList4.isEmpty()) {
                    str2 = str;
                } else {
                    sb.append(str.concat(" id IN (SELECT work_spec_id FROM worktag WHERE tag IN ("));
                    in.swiggy.android.accounts.utils.b.c(arrayList4.size(), sb);
                    sb.append("))");
                    arrayList.addAll(arrayList4);
                }
                if (!arrayList3.isEmpty()) {
                    sb.append(str2.concat(" id IN (SELECT work_spec_id FROM workname WHERE name IN ("));
                    in.swiggy.android.accounts.utils.b.c(arrayList3.size(), sb);
                    sb.append("))");
                    arrayList.addAll(arrayList3);
                }
                sb.append(";");
                androidx.work.impl.model.c cVar = new androidx.work.impl.model.c(sb.toString(), arrayList.toArray(new Object[0]));
                WorkDatabase_Impl workDatabase_Impl = gVarZ.f12625a;
                workDatabase_Impl.b();
                Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, cVar, true);
                try {
                    int iS = com.facebook.appevents.cloudbridge.c.s(cursorG, "id");
                    int iS2 = com.facebook.appevents.cloudbridge.c.s(cursorG, "state");
                    int iS3 = com.facebook.appevents.cloudbridge.c.s(cursorG, "output");
                    int iS4 = com.facebook.appevents.cloudbridge.c.s(cursorG, "initial_delay");
                    int iS5 = com.facebook.appevents.cloudbridge.c.s(cursorG, "interval_duration");
                    int iS6 = com.facebook.appevents.cloudbridge.c.s(cursorG, "flex_duration");
                    int iS7 = com.facebook.appevents.cloudbridge.c.s(cursorG, "run_attempt_count");
                    int iS8 = com.facebook.appevents.cloudbridge.c.s(cursorG, "backoff_policy");
                    int iS9 = com.facebook.appevents.cloudbridge.c.s(cursorG, "backoff_delay_duration");
                    int iS10 = com.facebook.appevents.cloudbridge.c.s(cursorG, "last_enqueue_time");
                    int iS11 = com.facebook.appevents.cloudbridge.c.s(cursorG, "period_count");
                    int iS12 = com.facebook.appevents.cloudbridge.c.s(cursorG, "generation");
                    int iS13 = com.facebook.appevents.cloudbridge.c.s(cursorG, "next_schedule_time_override");
                    int iS14 = com.facebook.appevents.cloudbridge.c.s(cursorG, "stop_reason");
                    int iS15 = com.facebook.appevents.cloudbridge.c.s(cursorG, "required_network_type");
                    int iS16 = com.facebook.appevents.cloudbridge.c.s(cursorG, "required_network_request");
                    int iS17 = com.facebook.appevents.cloudbridge.c.s(cursorG, "requires_charging");
                    int iS18 = com.facebook.appevents.cloudbridge.c.s(cursorG, "requires_device_idle");
                    int iS19 = com.facebook.appevents.cloudbridge.c.s(cursorG, "requires_battery_not_low");
                    int iS20 = com.facebook.appevents.cloudbridge.c.s(cursorG, "requires_storage_not_low");
                    int iS21 = com.facebook.appevents.cloudbridge.c.s(cursorG, "trigger_content_update_delay");
                    int iS22 = com.facebook.appevents.cloudbridge.c.s(cursorG, "trigger_max_content_delay");
                    int iS23 = com.facebook.appevents.cloudbridge.c.s(cursorG, "content_uri_triggers");
                    HashMap map = new HashMap();
                    int i16 = iS13;
                    HashMap map2 = new HashMap();
                    while (cursorG.moveToNext()) {
                        int i17 = iS12;
                        String string = cursorG.getString(iS);
                        if (!map.containsKey(string)) {
                            map.put(string, new ArrayList());
                        }
                        String string2 = cursorG.getString(iS);
                        if (!map2.containsKey(string2)) {
                            map2.put(string2, new ArrayList());
                        }
                        iS12 = i17;
                        iS11 = iS11;
                    }
                    int i18 = iS12;
                    int i19 = iS11;
                    int i20 = -1;
                    cursorG.moveToPosition(-1);
                    gVarZ.b(map);
                    gVarZ.a(map2);
                    ArrayList arrayList8 = new ArrayList(cursorG.getCount());
                    while (cursorG.moveToNext()) {
                        String string3 = iS == i20 ? null : cursorG.getString(iS);
                        WorkInfo$State workInfo$StateI0 = iS2 == i20 ? null : com.facebook.internal.x.i0(cursorG.getInt(iS2));
                        if (iS3 == i20) {
                            gVarJ = null;
                        } else {
                            byte[] blob = cursorG.getBlob(iS3);
                            androidx.work.g gVar = androidx.work.g.b;
                            gVarJ = com.bumptech.glide.e.j(blob);
                        }
                        long j4 = iS4 == i20 ? 0L : cursorG.getLong(iS4);
                        long j5 = iS5 == i20 ? 0L : cursorG.getLong(iS5);
                        long j6 = iS6 == i20 ? 0L : cursorG.getLong(iS6);
                        int i21 = iS7 == i20 ? 0 : cursorG.getInt(iS7);
                        BackoffPolicy backoffPolicyF0 = iS8 == i20 ? null : com.facebook.internal.x.f0(cursorG.getInt(iS8));
                        long j7 = iS9 == i20 ? 0L : cursorG.getLong(iS9);
                        long j8 = iS10 == i20 ? 0L : cursorG.getLong(iS10);
                        int i22 = i19;
                        if (i22 == i20) {
                            i2 = i18;
                            i3 = 0;
                        } else {
                            i2 = i18;
                            i3 = cursorG.getInt(i22);
                        }
                        if (i2 == i20) {
                            i4 = i16;
                            i5 = 0;
                        } else {
                            int i23 = cursorG.getInt(i2);
                            i4 = i16;
                            i5 = i23;
                        }
                        if (i4 == i20) {
                            i6 = iS14;
                            j2 = 0;
                        } else {
                            j2 = cursorG.getLong(i4);
                            i6 = iS14;
                        }
                        if (i6 == i20) {
                            i7 = iS15;
                            i8 = 0;
                        } else {
                            int i24 = cursorG.getInt(i6);
                            i7 = iS15;
                            i8 = i24;
                        }
                        if (i7 == i20) {
                            i9 = iS16;
                            networkType = null;
                        } else {
                            NetworkType networkTypeG0 = com.facebook.internal.x.g0(cursorG.getInt(i7));
                            i9 = iS16;
                            networkType = networkTypeG0;
                        }
                        if (i9 == i20) {
                            i10 = iS17;
                            kVar = null;
                        } else {
                            k kVarJ0 = com.facebook.internal.x.J0(cursorG.getBlob(i9));
                            i10 = iS17;
                            kVar = kVarJ0;
                        }
                        if (i10 == i20) {
                            i11 = iS18;
                            z = false;
                        } else {
                            boolean z5 = cursorG.getInt(i10) != 0;
                            i11 = iS18;
                            z = z5;
                        }
                        if (i11 == i20) {
                            i12 = iS19;
                            z2 = false;
                        } else {
                            boolean z6 = cursorG.getInt(i11) != 0;
                            i12 = iS19;
                            z2 = z6;
                        }
                        if (i12 == i20) {
                            i13 = iS20;
                            z3 = false;
                        } else {
                            boolean z7 = cursorG.getInt(i12) != 0;
                            i13 = iS20;
                            z3 = z7;
                        }
                        if (i13 == i20) {
                            i14 = iS21;
                            z4 = false;
                        } else {
                            boolean z8 = cursorG.getInt(i13) != 0;
                            i14 = iS21;
                            z4 = z8;
                        }
                        if (i14 == i20) {
                            i15 = iS22;
                            j3 = 0;
                        } else {
                            j3 = cursorG.getLong(i14);
                            i15 = iS22;
                        }
                        int i25 = iS23;
                        int i26 = i15;
                        HashMap map3 = map;
                        arrayList8.add(new androidx.work.impl.model.r(string3, workInfo$StateI0, gVarJ, j4, j5, j6, new androidx.work.e(kVar, networkType, z, z2, z3, z4, j3, i15 != i20 ? cursorG.getLong(i15) : 0L, i25 == i20 ? null : com.facebook.internal.x.x(cursorG.getBlob(i25))), i21, backoffPolicyF0, j7, j8, i3, i5, j2, i8, (ArrayList) map.get(cursorG.getString(iS)), (ArrayList) map2.get(cursorG.getString(iS))));
                        iS23 = i25;
                        iS2 = iS2;
                        i18 = i2;
                        i16 = i4;
                        iS14 = i6;
                        iS15 = i7;
                        iS16 = i9;
                        iS17 = i10;
                        iS18 = i11;
                        iS19 = i12;
                        iS20 = i13;
                        iS21 = i14;
                        iS22 = i26;
                        i19 = i22;
                        map = map3;
                        i20 = -1;
                    }
                    cursorG.close();
                    Object objMo2apply = pVar.mo2apply(arrayList8);
                    objMo2apply.getClass();
                    return (List) objMo2apply;
                } catch (Throwable th) {
                    cursorG.close();
                    throw th;
                }
            }
        });
    }

    public static final int[] e(NetworkRequest networkRequest) {
        networkRequest.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            return v0.d(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 29; i2++) {
            int i3 = iArr[i2];
            if (z.z(networkRequest, i3)) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        return CollectionsKt.D0(arrayList);
    }

    public static final int[] f(NetworkRequest networkRequest) {
        networkRequest.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            return v0.q(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = iArr[i2];
            if (z.B(networkRequest, i3)) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        return CollectionsKt.D0(arrayList);
    }

    public static final androidx.concurrent.futures.m g(final WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.a aVar, final Function1 function1) {
        androidx.appcompat.app.r rVar = ((androidx.work.impl.utils.taskexecutor.c) aVar).f12776a;
        rVar.getClass();
        return com.facebook.appevents.cloudbridge.c.m(rVar, "loadStatusFuture", new Function0<Object>() { // from class: androidx.work.impl.utils.StatusRunnable$loadStatusFuture$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return function1.invoke(workDatabase);
            }
        });
    }
}

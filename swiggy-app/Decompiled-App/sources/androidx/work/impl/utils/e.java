package androidx.work.impl.utils;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.core.view.d2;
import androidx.room.x;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo$State;
import androidx.work.g0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.model.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12730a = androidx.work.r.g("EnqueueRunnable");

    public static void a(androidx.work.impl.n nVar) {
        androidx.work.impl.q qVar = nVar.f12688a;
        if (androidx.work.impl.n.b(nVar, new HashSet())) {
            d2.o(nVar, "WorkContinuation has cycles (", ")");
            return;
        }
        WorkDatabase workDatabase = qVar.f12701c;
        androidx.work.b bVar = qVar.b;
        workDatabase.c();
        try {
            com.bumptech.glide.d.z(workDatabase, bVar, nVar);
            boolean zB = b(nVar);
            workDatabase.v();
            workDatabase.r();
            if (zB) {
                androidx.work.impl.j.b(bVar, qVar.f12701c, qVar.f12703e);
            }
        } catch (Throwable th) {
            workDatabase.r();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01f3  */
    public static boolean b(androidx.work.impl.n nVar) throws Throwable {
        boolean zB;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        List<androidx.work.impl.n> list = nVar.f12693g;
        String str = f12730a;
        if (list != null) {
            zB = false;
            for (androidx.work.impl.n nVar2 : list) {
                if (nVar2.f12694h) {
                    androidx.work.r.e().h(str, "Already enqueued work ids (" + TextUtils.join(", ", nVar2.f12691e) + ")");
                } else {
                    zB |= b(nVar2);
                }
            }
        } else {
            zB = false;
        }
        HashSet hashSetC = androidx.work.impl.n.c(nVar);
        androidx.work.impl.q qVar = nVar.f12688a;
        List list2 = nVar.f12690d;
        String[] strArr = (String[]) hashSetC.toArray(new String[0]);
        String str2 = nVar.b;
        ExistingWorkPolicy existingWorkPolicy = nVar.f12689c;
        androidx.work.b bVar = qVar.b;
        WorkDatabase workDatabase = qVar.f12701c;
        bVar.f12353d.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z8 = strArr != null && strArr.length > 0;
        if (z8) {
            int length = strArr.length;
            int i2 = 0;
            z2 = false;
            z3 = false;
            z = true;
            while (true) {
                if (i2 < length) {
                    String str3 = strArr[i2];
                    androidx.work.impl.model.s sVarJ = workDatabase.D().j(str3);
                    if (sVarJ == null) {
                        androidx.work.r.e().c(str, "Prerequisite " + str3 + " doesn't exist; not enqueuing");
                    } else {
                        WorkInfo$State workInfo$State = sVarJ.b;
                        z &= workInfo$State == WorkInfo$State.SUCCEEDED;
                        if (workInfo$State == WorkInfo$State.FAILED) {
                            z3 = true;
                        } else if (workInfo$State == WorkInfo$State.CANCELLED) {
                            z2 = true;
                        }
                        i2++;
                    }
                }
                z7 = true;
                z6 = false;
                nVar.f12694h = z7;
                return zB | z6;
            }
        }
        z = true;
        z2 = false;
        z3 = false;
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        if (zIsEmpty || z8) {
            z4 = zIsEmpty;
            z5 = false;
        } else {
            ArrayList arrayListK = workDatabase.D().k(str2);
            if (arrayListK.isEmpty()) {
                z4 = zIsEmpty;
            } else if (existingWorkPolicy == ExistingWorkPolicy.APPEND || existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE) {
                androidx.work.impl.model.c cVarX = workDatabase.x();
                ArrayList arrayList = new ArrayList();
                Iterator it = arrayListK.iterator();
                while (it.hasNext()) {
                    androidx.work.impl.model.q qVar2 = (androidx.work.impl.model.q) it.next();
                    String str4 = qVar2.f12641a;
                    cVarX.getClass();
                    boolean z9 = zIsEmpty;
                    Iterator it2 = it;
                    x xVarA = x.a(1, "SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                    xVarA.n0(1, str4);
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) cVarX.f12620a;
                    workDatabase_Impl.b();
                    Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
                    try {
                        boolean z10 = cursorG.moveToFirst() && cursorG.getInt(0) != 0;
                        cursorG.close();
                        xVarA.k();
                        if (!z10) {
                            WorkInfo$State workInfo$State2 = qVar2.b;
                            boolean z11 = z & (workInfo$State2 == WorkInfo$State.SUCCEEDED);
                            if (workInfo$State2 == WorkInfo$State.FAILED) {
                                z3 = true;
                            } else if (workInfo$State2 == WorkInfo$State.CANCELLED) {
                                z2 = true;
                            }
                            arrayList.add(qVar2.f12641a);
                            z = z11;
                        }
                        zIsEmpty = z9;
                        it = it2;
                    } catch (Throwable th) {
                        cursorG.close();
                        xVarA.k();
                        throw th;
                    }
                }
                z4 = zIsEmpty;
                List list3 = arrayList;
                list3 = arrayList;
                if (existingWorkPolicy == ExistingWorkPolicy.APPEND_OR_REPLACE && (z2 || z3)) {
                    androidx.work.impl.model.x xVarD = workDatabase.D();
                    Iterator it3 = xVarD.k(str2).iterator();
                    while (it3.hasNext()) {
                        xVarD.c(((androidx.work.impl.model.q) it3.next()).f12641a);
                    }
                    z2 = false;
                    z3 = false;
                    list3 = Collections.EMPTY_LIST;
                }
                strArr = (String[]) list3.toArray(strArr);
                z8 = strArr.length > 0;
            } else {
                if (existingWorkPolicy == ExistingWorkPolicy.KEEP) {
                    Iterator it4 = arrayListK.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            WorkInfo$State workInfo$State3 = ((androidx.work.impl.model.q) it4.next()).b;
                            if (workInfo$State3 == WorkInfo$State.ENQUEUED || workInfo$State3 == WorkInfo$State.RUNNING) {
                                z7 = true;
                                z6 = false;
                                nVar.f12694h = z7;
                                return zB | z6;
                            }
                        }
                    }
                }
                workDatabase.getClass();
                workDatabase.u(new androidx.compose.foundation.relocation.b(new b(workDatabase, str2, qVar, 0), 16));
                androidx.work.impl.model.x xVarD2 = workDatabase.D();
                Iterator it5 = arrayListK.iterator();
                while (it5.hasNext()) {
                    xVarD2.c(((androidx.work.impl.model.q) it5.next()).f12641a);
                }
                z4 = zIsEmpty;
                z5 = true;
            }
            z5 = false;
        }
        Iterator it6 = list2.iterator();
        z6 = z5;
        while (it6.hasNext()) {
            g0 g0Var = (g0) it6.next();
            androidx.work.impl.model.s sVar = g0Var.b;
            UUID uuid = g0Var.f12391a;
            if (!z8 || z) {
                sVar.n = jCurrentTimeMillis;
            } else if (z3) {
                sVar.b = WorkInfo$State.FAILED;
            } else if (z2) {
                sVar.b = WorkInfo$State.CANCELLED;
            } else {
                sVar.b = WorkInfo$State.BLOCKED;
            }
            if (sVar.b == WorkInfo$State.ENQUEUED) {
                z6 = true;
            }
            androidx.work.impl.model.x xVarD3 = workDatabase.D();
            androidx.work.impl.model.s sVarH0 = com.bumptech.glide.d.H0(qVar.f12703e, sVar);
            WorkDatabase_Impl workDatabase_Impl2 = xVarD3.f12671a;
            workDatabase_Impl2.b();
            workDatabase_Impl2.c();
            try {
                xVarD3.b.s(sVarH0);
                workDatabase_Impl2.v();
                workDatabase_Impl2.r();
                if (z8) {
                    int length2 = strArr.length;
                    int i3 = 0;
                    while (i3 < length2) {
                        String str5 = strArr[i3];
                        String[] strArr2 = strArr;
                        Iterator it7 = it6;
                        String string = uuid.toString();
                        string.getClass();
                        androidx.work.impl.model.a aVar = new androidx.work.impl.model.a(string, str5);
                        androidx.work.impl.model.c cVarX2 = workDatabase.x();
                        WorkDatabase_Impl workDatabase_Impl3 = (WorkDatabase_Impl) cVarX2.f12620a;
                        workDatabase_Impl3.b();
                        workDatabase_Impl3.c();
                        try {
                            ((androidx.work.impl.model.b) cVarX2.b).s(aVar);
                            workDatabase_Impl3.v();
                            workDatabase_Impl3.r();
                            i3++;
                            strArr = strArr2;
                            it6 = it7;
                        } catch (Throwable th2) {
                            workDatabase_Impl3.r();
                            throw th2;
                        }
                    }
                }
                String[] strArr3 = strArr;
                Iterator it8 = it6;
                z zVarE = workDatabase.E();
                String string2 = uuid.toString();
                string2.getClass();
                zVarE.H(string2, g0Var.f12392c);
                if (!z4) {
                    androidx.work.impl.model.m mVarB = workDatabase.B();
                    String string3 = uuid.toString();
                    string3.getClass();
                    androidx.work.impl.model.l lVar = new androidx.work.impl.model.l(str2, string3);
                    WorkDatabase_Impl workDatabase_Impl4 = (WorkDatabase_Impl) mVarB.f12634a;
                    workDatabase_Impl4.b();
                    workDatabase_Impl4.c();
                    try {
                        ((androidx.work.impl.model.b) mVarB.b).s(lVar);
                        workDatabase_Impl4.v();
                        workDatabase_Impl4.r();
                    } catch (Throwable th3) {
                        workDatabase_Impl4.r();
                        throw th3;
                    }
                }
                strArr = strArr3;
                it6 = it8;
            } catch (Throwable th4) {
                workDatabase_Impl2.r();
                throw th4;
            }
        }
        z7 = true;
        nVar.f12694h = z7;
        return zB | z6;
    }
}

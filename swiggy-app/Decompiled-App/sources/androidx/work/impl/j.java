package androidx.work.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12609a = androidx.work.r.g("Schedulers");

    public static void a(androidx.work.impl.model.x xVar, androidx.work.s sVar, ArrayList arrayList) {
        if (arrayList.size() > 0) {
            sVar.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                xVar.l(jCurrentTimeMillis, ((androidx.work.impl.model.s) it.next()).f12654a);
            }
        }
    }

    public static void b(androidx.work.b bVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        androidx.work.impl.model.x xVarD = workDatabase.D();
        workDatabase.c();
        try {
            ArrayList arrayListF = xVarD.f();
            a(xVarD, bVar.f12353d, arrayListF);
            ArrayList arrayListE = xVarD.e(bVar.n);
            a(xVarD, bVar.f12353d, arrayListE);
            arrayListE.addAll(arrayListF);
            ArrayList arrayListD = xVarD.d();
            workDatabase.v();
            workDatabase.r();
            if (arrayListE.size() > 0) {
                androidx.work.impl.model.s[] sVarArr = (androidx.work.impl.model.s[]) arrayListE.toArray(new androidx.work.impl.model.s[arrayListE.size()]);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    g gVar = (g) it.next();
                    if (gVar.d()) {
                        gVar.b(sVarArr);
                    }
                }
            }
            if (arrayListD.size() > 0) {
                androidx.work.impl.model.s[] sVarArr2 = (androidx.work.impl.model.s[]) arrayListD.toArray(new androidx.work.impl.model.s[arrayListD.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    g gVar2 = (g) it2.next();
                    if (!gVar2.d()) {
                        gVar2.b(sVarArr2);
                    }
                }
            }
        } catch (Throwable th) {
            workDatabase.r();
            throw th;
        }
    }
}

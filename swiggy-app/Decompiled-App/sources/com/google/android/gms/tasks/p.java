package com.google.android.gms.tasks;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class p extends com.google.android.gms.common.api.internal.k {
    public final ArrayList b;

    public p(com.google.android.gms.common.api.internal.l lVar) {
        super(lVar);
        this.b = new ArrayList();
        lVar.g("TaskOnStopCallback", this);
    }

    public static p i(Activity activity) {
        p pVar;
        com.google.android.gms.common.api.internal.l lVarB = com.google.android.gms.common.api.internal.k.b(activity);
        synchronized (lVarB) {
            try {
                pVar = (p) lVarB.P(p.class, "TaskOnStopCallback");
                if (pVar == null) {
                    pVar = new p(lVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return pVar;
    }

    @Override // com.google.android.gms.common.api.internal.k
    public final void h() {
        ArrayList arrayList = this.b;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    o oVar = (o) ((WeakReference) it.next()).get();
                    if (oVar != null) {
                        oVar.zzb();
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(o oVar) {
        ArrayList arrayList = this.b;
        synchronized (arrayList) {
            arrayList.add(new WeakReference(oVar));
        }
    }
}

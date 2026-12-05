package androidx.camera.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f1851c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f1852a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new androidx.camera.core.impl.s0(0));
        b = new q(linkedHashSet);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new androidx.camera.core.impl.s0(1));
        f1851c = new q(linkedHashSet2);
    }

    public q(LinkedHashSet linkedHashSet) {
        this.f1852a = linkedHashSet;
    }

    public final ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        for (p pVar : this.f1852a) {
            List<androidx.camera.core.impl.u> listUnmodifiableList = Collections.unmodifiableList(arrayList2);
            androidx.camera.core.impl.s0 s0Var = (androidx.camera.core.impl.s0) pVar;
            s0Var.getClass();
            ArrayList arrayList3 = new ArrayList();
            for (androidx.camera.core.impl.u uVar : listUnmodifiableList) {
                in.swiggy.android.feature.logout.a.j(uVar instanceof androidx.camera.core.impl.u, "The camera info doesn't contain internal implementation.");
                if (uVar.c() == s0Var.b) {
                    arrayList3.add(uVar);
                }
            }
            arrayList2 = arrayList3;
        }
        arrayList2.retainAll(arrayList);
        return arrayList2;
    }

    public final Integer b() {
        Integer num = null;
        for (p pVar : this.f1852a) {
            if (pVar instanceof androidx.camera.core.impl.s0) {
                Integer numValueOf = Integer.valueOf(((androidx.camera.core.impl.s0) pVar).b);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    defpackage.e.f("Multiple conflicting lens facing requirements exist.");
                    return null;
                }
            }
        }
        return num;
    }

    public final androidx.camera.core.impl.v c(LinkedHashSet linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(((androidx.camera.core.impl.v) it.next()).h());
        }
        ArrayList arrayListA = a(arrayList);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            androidx.camera.core.impl.v vVar = (androidx.camera.core.impl.v) it2.next();
            if (arrayListA.contains(vVar.h())) {
                linkedHashSet2.add(vVar);
            }
        }
        Iterator it3 = linkedHashSet2.iterator();
        if (it3.hasNext()) {
            return (androidx.camera.core.impl.v) it3.next();
        }
        com.google.gson.internal.c.t("No available camera can be found");
        return null;
    }
}

package androidx.camera.core.impl;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class n1 extends j1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.camera.camera2.internal.compat.workaround.f f1512i = new androidx.camera.camera2.internal.compat.workaround.f(4);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1513j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1514k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f1515l = new ArrayList();

    public final void a(o1 o1Var) {
        Object objE;
        c0 c0Var = o1Var.f1522g;
        int i2 = c0Var.f1431c;
        a1 a1Var = c0Var.b;
        androidx.camera.camera2.internal.d1 d1Var = this.b;
        if (i2 != -1) {
            this.f1514k = true;
            int i3 = d1Var.f1047a;
            List list = o1.f1516i;
            if (list.indexOf(Integer.valueOf(i2)) < list.indexOf(Integer.valueOf(i3))) {
                i2 = i3;
            }
            d1Var.f1047a = i2;
        }
        c cVar = c0.f1429k;
        Object objE2 = g.f1451f;
        try {
            objE2 = a1Var.e(cVar);
        } catch (IllegalArgumentException unused) {
        }
        Range range = (Range) objE2;
        Objects.requireNonNull(range);
        Range range2 = g.f1451f;
        if (!range.equals(range2)) {
            v0 v0Var = (v0) d1Var.f1050e;
            c cVar2 = c0.f1429k;
            v0Var.getClass();
            try {
                objE = v0Var.e(cVar2);
            } catch (IllegalArgumentException unused2) {
                objE = range2;
            }
            if (((Range) objE).equals(range2)) {
                ((v0) d1Var.f1050e).r(c0.f1429k, range);
            } else {
                v0 v0Var2 = (v0) d1Var.f1050e;
                c cVar3 = c0.f1429k;
                Object objE3 = g.f1451f;
                v0Var2.getClass();
                try {
                    objE3 = v0Var2.e(cVar3);
                } catch (IllegalArgumentException unused3) {
                }
                if (!((Range) objE3).equals(range)) {
                    this.f1513j = false;
                    in.swiggy.android.instamart_widgets.di.b.s("ValidatingBuilder", "Different ExpectedFrameRateRange values");
                }
            }
        }
        int iB = c0Var.b();
        if (iB != 0) {
            d1Var.getClass();
            if (iB != 0) {
                ((v0) d1Var.f1050e).r(w1.G0, Integer.valueOf(iB));
            }
        }
        int iC = c0Var.c();
        if (iC != 0) {
            d1Var.getClass();
            if (iC != 0) {
                ((v0) d1Var.f1050e).r(w1.H0, Integer.valueOf(iC));
            }
        }
        s1 s1Var = c0Var.f1435g;
        x0 x0Var = (x0) d1Var.f1052g;
        HashSet hashSet = (HashSet) d1Var.f1049d;
        x0Var.f1534a.putAll((Map) s1Var.f1534a);
        this.f1485c.addAll(o1Var.f1518c);
        this.f1486d.addAll(o1Var.f1519d);
        d1Var.a(c0Var.f1433e);
        this.f1487e.addAll(o1Var.f1520e);
        m1 m1Var = o1Var.f1521f;
        if (m1Var != null) {
            this.f1515l.add(m1Var);
        }
        InputConfiguration inputConfiguration = o1Var.f1523h;
        if (inputConfiguration != null) {
            this.f1489g = inputConfiguration;
        }
        ArrayList arrayList = o1Var.f1517a;
        LinkedHashSet<e> linkedHashSet = this.f1484a;
        linkedHashSet.addAll(arrayList);
        hashSet.addAll(Collections.unmodifiableList(c0Var.f1430a));
        ArrayList arrayList2 = new ArrayList();
        for (e eVar : linkedHashSet) {
            arrayList2.add(eVar.f1441a);
            Iterator it = eVar.b.iterator();
            while (it.hasNext()) {
                arrayList2.add((h0) it.next());
            }
        }
        if (!arrayList2.containsAll(hashSet)) {
            in.swiggy.android.instamart_widgets.di.b.s("ValidatingBuilder", "Invalid configuration due to capture request surfaces are not a subset of surfaces");
            this.f1513j = false;
        }
        e eVar2 = o1Var.b;
        if (eVar2 != null) {
            e eVar3 = this.f1490h;
            if (eVar3 == eVar2 || eVar3 == null) {
                this.f1490h = eVar2;
            } else {
                in.swiggy.android.instamart_widgets.di.b.s("ValidatingBuilder", "Invalid configuration due to that two different postview output configs are set");
                this.f1513j = false;
            }
        }
        d1Var.c(a1Var);
    }

    public final o1 b() {
        if (!this.f1513j) {
            com.google.gson.internal.c.t("Unsupported session configuration combination");
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f1484a);
        androidx.camera.camera2.internal.compat.workaround.f fVar = this.f1512i;
        if (fVar.f1037a) {
            Collections.sort(arrayList, new androidx.camera.core.internal.compat.workaround.a(fVar, 0));
        }
        return new o1(arrayList, new ArrayList(this.f1485c), new ArrayList(this.f1486d), new ArrayList(this.f1487e), this.b.d(), this.f1515l.isEmpty() ? null : new androidx.camera.core.c0(this, 3), this.f1489g, this.f1490h);
    }
}

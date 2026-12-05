package androidx.compose.foundation.lazy.grid;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.k0;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3825a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3828e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f3829f;

    public l(int i2, in.swiggy.android.mxn.grid.nativemxn.q qVar, in.swiggy.android.menupage.service.a aVar, in.swiggy.android.mxn.grid.nativemxn.t tVar) {
        this.f3825a = i2;
        this.f3826c = qVar;
        this.f3827d = aVar;
        this.f3828e = tVar;
        this.f3829f = new LinkedHashSet();
    }

    public long a(int i2, int i3) {
        int i4;
        com.airbnb.lottie.network.f fVar = (com.airbnb.lottie.network.f) this.f3826c;
        int[] iArr = (int[]) fVar.b;
        if (i3 == 1) {
            i4 = iArr[i2];
        } else {
            int i5 = (i3 + i2) - 1;
            int[] iArr2 = (int[]) fVar.f14457c;
            i4 = (iArr2[i5] + iArr[i5]) - iArr2[i2];
        }
        if (i4 < 0) {
            i4 = 0;
        }
        if (i4 < 0) {
            androidx.compose.ui.unit.j.a("width must be >= 0");
        }
        return androidx.compose.ui.unit.c.h(i4, i4, 0, Integer.MAX_VALUE);
    }

    public void b(int i2) {
        ((LinkedHashSet) this.f3829f).add(Integer.valueOf(i2));
    }

    public void c(int i2, boolean z) {
        IntRange intRange;
        ArrayList arrayList;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.f3829f;
        if (i2 >= this.f3825a && (intRange = (IntRange) ((in.swiggy.android.mxn.grid.nativemxn.q) this.f3826c).invoke()) != null) {
            f0.z(linkedHashSet, new in.swiggy.android.menupage.service.a(intRange, 14));
            if (z) {
                in.swiggy.android.menupage.service.a aVar = (in.swiggy.android.menupage.service.a) this.f3827d;
                arrayList = new ArrayList();
                Iterator it = intRange.iterator();
                while (((kotlin.ranges.j) it).f87490c) {
                    Object next = ((k0) it).next();
                    if (((Boolean) aVar.invoke(next)).booleanValue()) {
                        arrayList.add(next);
                    }
                }
            } else {
                arrayList = new ArrayList();
                for (Object obj : linkedHashSet) {
                    int iIntValue = ((Number) obj).intValue();
                    int i3 = intRange.f87487a;
                    if (iIntValue <= intRange.b && i3 <= iIntValue) {
                        arrayList.add(obj);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.remove(Integer.valueOf(((Number) it2.next()).intValue()));
            }
            in.swiggy.android.mxn.grid.nativemxn.t tVar = (in.swiggy.android.mxn.grid.nativemxn.t) this.f3828e;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                tVar.invoke(it3.next());
            }
        }
    }

    public r d(int i2) {
        w wVarB = ((x) this.f3829f).b(i2);
        int i3 = wVarB.f3871a;
        int size = wVarB.b.size();
        int i4 = 0;
        q[] qVarArr = new q[size];
        int i5 = 0;
        int i6 = (size == 0 || i3 + size == this.f3825a) ? 0 : this.b;
        while (true) {
            List list = wVarB.b;
            if (i4 >= size) {
                return new r(i2, qVarArr, (com.airbnb.lottie.network.f) this.f3827d, list, i6);
            }
            int i7 = (int) ((b) list.get(i4)).f3789a;
            int i8 = i6;
            q qVarJ = ((k) this.f3828e).J(i3 + i4, i5, i7, i8, a(i5, i7));
            i6 = i8;
            i5 += i7;
            qVarArr[i4] = qVarJ;
            i4++;
        }
    }

    public void e() {
        boolean z = this.b < this.f3825a;
        this.b = 100;
        c(100, z);
    }

    public void f(int i2) {
        int i3 = this.b;
        int i4 = this.f3825a;
        boolean z = i3 < i4 && i2 >= i4;
        this.b = i2;
        c(i2, z);
    }

    public boolean g(int i2) {
        return i2 < this.f3825a;
    }

    public l(com.airbnb.lottie.network.f fVar, int i2, int i3, k kVar, x xVar) {
        this.f3827d = fVar;
        this.f3826c = fVar;
        this.f3825a = i2;
        this.b = i3;
        this.f3828e = kVar;
        this.f3829f = xVar;
    }
}

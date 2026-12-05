package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public class f extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f6486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f6487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6489g;

    public f(e eVar, r[] rVarArr) {
        super(eVar.f6482c, rVarArr);
        this.f6486d = eVar;
        this.f6489g = eVar.f6484e;
    }

    public final void c(int i2, q qVar, Object obj, int i3) {
        int i4 = i3 * 5;
        r[] rVarArr = this.f6479a;
        if (i4 <= 30) {
            int iB = 1 << com.facebook.appevents.j.B(i2, i4);
            if (qVar.h(iB)) {
                rVarArr[i3].a(qVar.f6498d, Integer.bitCount(qVar.f6496a) * 2, qVar.f(iB));
                this.b = i3;
                return;
            } else {
                int iT = qVar.t(iB);
                q qVarS = qVar.s(iT);
                rVarArr[i3].a(qVar.f6498d, Integer.bitCount(qVar.f6496a) * 2, iT);
                c(i2, qVarS, obj, i3 + 1);
                return;
            }
        }
        r rVar = rVarArr[i3];
        Object[] objArr = qVar.f6498d;
        rVar.a(objArr, objArr.length, 0);
        while (true) {
            r rVar2 = rVarArr[i3];
            if (Intrinsics.e(rVar2.f6499a[rVar2.f6500c], obj)) {
                this.b = i3;
                return;
            } else {
                rVarArr[i3].f6500c += 2;
            }
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, java.util.Iterator
    public final Object next() {
        if (this.f6486d.f6484e != this.f6489g) {
            defpackage.e.h();
            return null;
        }
        if (!this.f6480c) {
            retrofit2.b.a();
            return null;
        }
        r rVar = this.f6479a[this.b];
        this.f6487e = rVar.f6499a[rVar.f6500c];
        this.f6488f = true;
        return super.next();
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d, java.util.Iterator
    public final void remove() {
        if (!this.f6488f) {
            kotlinx.io.a.z();
            return;
        }
        boolean z = this.f6480c;
        e eVar = this.f6486d;
        if (!z) {
            kotlin.jvm.internal.u.k(eVar).remove(this.f6487e);
        } else {
            if (!z) {
                retrofit2.b.a();
                return;
            }
            r rVar = this.f6479a[this.b];
            Object obj = rVar.f6499a[rVar.f6500c];
            kotlin.jvm.internal.u.k(eVar).remove(this.f6487e);
            c(obj != null ? obj.hashCode() : 0, eVar.f6482c, obj, 0);
        }
        this.f6487e = null;
        this.f6488f = false;
        this.f6489g = eVar.f6484e;
    }
}

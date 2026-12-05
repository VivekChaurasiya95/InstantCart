package kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes8.dex */
public class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f87642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f87643e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f87644f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f87645g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d dVar, k[] kVarArr) {
        super(dVar.f87638c, kVarArr);
        dVar.getClass();
        this.f87642d = dVar;
        this.f87645g = dVar.f87640e;
    }

    public final void c(int i2, j jVar, Object obj, int i3) {
        int i4 = i3 * 5;
        k[] kVarArr = this.f87635a;
        if (i4 <= 30) {
            int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i4);
            if (jVar.i(iC)) {
                int iF = jVar.f(iC);
                k kVar = kVarArr[i3];
                Object[] objArr = jVar.f87651d;
                int iBitCount = Integer.bitCount(jVar.f87649a) * 2;
                kVar.getClass();
                objArr.getClass();
                kVar.f87652a = objArr;
                kVar.b = iBitCount;
                kVar.f87653c = iF;
                this.b = i3;
                return;
            }
            int iU = jVar.u(iC);
            j jVarT = jVar.t(iU);
            k kVar2 = kVarArr[i3];
            Object[] objArr2 = jVar.f87651d;
            int iBitCount2 = Integer.bitCount(jVar.f87649a) * 2;
            kVar2.getClass();
            objArr2.getClass();
            kVar2.f87652a = objArr2;
            kVar2.b = iBitCount2;
            kVar2.f87653c = iU;
            c(i2, jVarT, obj, i3 + 1);
            return;
        }
        k kVar3 = kVarArr[i3];
        Object[] objArr3 = jVar.f87651d;
        int length = objArr3.length;
        kVar3.getClass();
        kVar3.f87652a = objArr3;
        kVar3.b = length;
        kVar3.f87653c = 0;
        while (true) {
            k kVar4 = kVarArr[i3];
            if (Intrinsics.e(kVar4.f87652a[kVar4.f87653c], obj)) {
                this.b = i3;
                return;
            } else {
                kVarArr[i3].f87653c += 2;
            }
        }
    }

    @Override // kotlinx.collections.immutable.implementations.immutableMap.c, java.util.Iterator
    public final Object next() {
        if (this.f87642d.f87640e != this.f87645g) {
            defpackage.e.h();
            return null;
        }
        if (!this.f87636c) {
            retrofit2.b.a();
            return null;
        }
        k kVar = this.f87635a[this.b];
        this.f87643e = kVar.f87652a[kVar.f87653c];
        this.f87644f = true;
        return super.next();
    }

    @Override // kotlinx.collections.immutable.implementations.immutableMap.c, java.util.Iterator
    public final void remove() {
        if (!this.f87644f) {
            kotlinx.io.a.z();
            return;
        }
        boolean z = this.f87636c;
        d dVar = this.f87642d;
        if (!z) {
            u.k(dVar).remove(this.f87643e);
        } else {
            if (!z) {
                retrofit2.b.a();
                return;
            }
            k kVar = this.f87635a[this.b];
            Object obj = kVar.f87652a[kVar.f87653c];
            u.k(dVar).remove(this.f87643e);
            c(obj != null ? obj.hashCode() : 0, dVar.f87638c, obj, 0);
        }
        this.f87643e = null;
        this.f87644f = false;
        this.f87645g = dVar.f87640e;
    }
}

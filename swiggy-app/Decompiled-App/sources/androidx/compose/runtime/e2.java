package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class e2 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.a0 f6443a = new androidx.collection.a0();
    public final androidx.collection.l0 b = new androidx.collection.l0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6444c;

    public e2(Object obj) {
        this.f6444c = obj;
    }

    @Override // androidx.compose.runtime.b
    public final void a(int i2, int i3, int i4) {
        androidx.collection.a0 a0Var = this.f6443a;
        a0Var.a(3);
        a0Var.a(i2);
        a0Var.a(i3);
        a0Var.a(i4);
    }

    @Override // androidx.compose.runtime.b
    public final void b(int i2, int i3) {
        androidx.collection.a0 a0Var = this.f6443a;
        a0Var.a(2);
        a0Var.a(i2);
        a0Var.a(i3);
    }

    @Override // androidx.compose.runtime.b
    public final void c(Object obj, Function2 function2) {
        this.f6443a.a(7);
        androidx.collection.l0 l0Var = this.b;
        l0Var.a(function2);
        l0Var.a(obj);
    }

    @Override // androidx.compose.runtime.b
    public final void d(int i2, Object obj) {
        androidx.collection.a0 a0Var = this.f6443a;
        a0Var.a(6);
        a0Var.a(i2);
        this.b.a(obj);
    }

    @Override // androidx.compose.runtime.b
    public final Object f() {
        return this.f6444c;
    }

    public final void g() {
        this.f6443a.a(9);
    }

    @Override // androidx.compose.runtime.b
    public final void h(int i2, Object obj) {
        androidx.collection.a0 a0Var = this.f6443a;
        a0Var.a(5);
        a0Var.a(i2);
        this.b.a(obj);
    }

    @Override // androidx.compose.runtime.b
    public final void i(Object obj) {
        this.f6443a.a(1);
        this.b.a(obj);
    }

    @Override // androidx.compose.runtime.b
    public final void j() {
        this.f6443a.a(8);
    }

    public final void k(a aVar, androidx.compose.runtime.internal.l lVar) {
        Exception exc;
        int i2;
        androidx.collection.a0 a0Var = this.f6443a;
        int i3 = a0Var.b;
        androidx.collection.l0 l0Var = new androidx.collection.l0();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            androidx.collection.l0 l0Var2 = this.b;
            if (i4 >= i3) {
                if (i5 != l0Var2.b) {
                    o.a("Applier operation size mismatch");
                }
                l0Var2.d();
                a0Var.b = 0;
                aVar.e();
                return;
            }
            int i6 = i4 + 1;
            try {
                try {
                    switch (a0Var.c(i4)) {
                        case 0:
                            aVar.l();
                            i4 = i6;
                            break;
                        case 1:
                            int i7 = i5 + 1;
                            aVar.i(l0Var2.f(i5));
                            i5 = i7;
                            i4 = i6;
                            break;
                        case 2:
                            int i8 = i4 + 2;
                            i4 += 3;
                            aVar.b(a0Var.c(i6), a0Var.c(i8));
                            break;
                        case 3:
                            int i9 = i4 + 2;
                            try {
                                int i10 = i4 + 3;
                                try {
                                    i4 += 4;
                                    aVar.a(a0Var.c(i6), a0Var.c(i9), a0Var.c(i10));
                                } catch (Exception e2) {
                                    exc = e2;
                                    i4 = i10;
                                }
                            } catch (Exception e3) {
                                exc = e3;
                                i4 = i9;
                            }
                            break;
                        case 4:
                            aVar.k();
                            i4 = i6;
                            break;
                        case 5:
                            i4 += 2;
                            i2 = i5 + 1;
                            aVar.h(a0Var.c(i6), l0Var2.f(i5));
                            i5 = i2;
                            break;
                        case 6:
                            i4 += 2;
                            try {
                                i2 = i5 + 1;
                                aVar.d(a0Var.c(i6), l0Var2.f(i5));
                                i5 = i2;
                            } catch (Exception e4) {
                                exc = e4;
                            }
                            break;
                        case 7:
                            int i11 = i5 + 1;
                            Object objF = l0Var2.f(i5);
                            objF.getClass();
                            kotlin.jvm.internal.u.m(2, objF);
                            i5 += 2;
                            aVar.c(l0Var2.f(i11), (Function2) objF);
                            i4 = i6;
                            break;
                        case 8:
                            Object obj = aVar.b;
                            if (obj instanceof k) {
                                k kVar = (k) obj;
                                if (lVar.f6583f.j(kVar)) {
                                    kVar.a();
                                }
                            }
                            l0Var.a(obj);
                            aVar.j();
                            i4 = i6;
                            break;
                        default:
                            i4 = i6;
                            break;
                    }
                } catch (Throwable th) {
                    aVar.e();
                    throw th;
                }
            } catch (Exception e5) {
                exc = e5;
                i4 = i6;
            }
            exc = e4;
            throw new ComposePausableCompositionException(l0Var2, l0Var, a0Var, i4 - 1, exc);
        }
    }

    @Override // androidx.compose.runtime.b
    public final void l() {
        this.f6443a.a(0);
    }
}

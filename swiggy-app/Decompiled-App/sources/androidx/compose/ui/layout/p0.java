package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7688a;
    public final /* synthetic */ a1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f7689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f7690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f7691e;

    public /* synthetic */ p0(a1 a1Var, t0 t0Var, int i2, a1 a1Var2, int i3) {
        this.f7688a = i3;
        this.f7689c = t0Var;
        this.f7690d = i2;
        this.f7691e = a1Var2;
        this.b = a1Var;
    }

    @Override // androidx.compose.ui.layout.a1
    public final Map a() {
        switch (this.f7688a) {
            case 0:
                break;
        }
        return this.b.a();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008b A[LOOP:0: B:11:0x002f->B:30:0x008b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x008e A[SYNTHETIC] */
    @Override // androidx.compose.ui.layout.a1
    public final void b() {
        int i2 = this.f7688a;
        a1 a1Var = this.f7691e;
        int i3 = this.f7690d;
        t0 t0Var = this.f7689c;
        switch (i2) {
            case 0:
                t0Var.f7702e = i3;
                a1Var.b();
                androidx.compose.runtime.collection.c cVar = t0Var.f7710m;
                androidx.collection.p0 p0Var = t0Var.f7709l;
                long[] jArr = p0Var.f2182a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i4 = 0;
                    while (true) {
                        long j2 = jArr[i4];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i5 = 8 - ((~(i4 - length)) >>> 31);
                            for (int i6 = 0; i6 < i5; i6++) {
                                if ((255 & j2) < 128) {
                                    int i7 = (i4 << 3) + i6;
                                    Object obj = p0Var.b[i7];
                                    z1 z1Var = (z1) p0Var.f2183c[i7];
                                    int i8 = cVar.i(obj);
                                    if (i8 < 0 || i8 >= t0Var.f7702e) {
                                        if (i8 >= 0) {
                                            Object[] objArr = cVar.f6310a;
                                            Object obj2 = objArr[i8];
                                            objArr[i8] = f0.b;
                                        }
                                        if (t0Var.f7707j.b(obj)) {
                                            z1Var.dispose();
                                        }
                                        p0Var.l(i7);
                                    }
                                }
                                j2 >>= 8;
                            }
                            if (i5 == 8) {
                                if (i4 != length) {
                                    i4++;
                                }
                            }
                        } else if (i4 != length) {
                            i4++;
                        }
                    }
                }
                t0Var.g(t0Var.f7701d);
                break;
            default:
                t0Var.f7701d = i3;
                a1Var.b();
                if (t0Var.f7699a.f7809i == null) {
                    t0Var.g(t0Var.f7701d);
                }
                break;
        }
    }

    @Override // androidx.compose.ui.layout.a1
    public final Function1 c() {
        switch (this.f7688a) {
            case 0:
                break;
        }
        return this.b.c();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getHeight() {
        switch (this.f7688a) {
            case 0:
                break;
        }
        return this.b.getHeight();
    }

    @Override // androidx.compose.ui.layout.a1
    public final int getWidth() {
        switch (this.f7688a) {
            case 0:
                break;
        }
        return this.b.getWidth();
    }
}

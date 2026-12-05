package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.p0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.i0 f6318a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6319c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6323g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6328l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f6320d = new p0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6321e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f6324h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6325i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f6326j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6327k = -1;

    public b(androidx.compose.runtime.i0 i0Var, a aVar) {
        this.f6318a = i0Var;
        this.b = aVar;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.f6324h;
        if (arrayList.isEmpty()) {
            this.f6323g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i2 = this.f6323g;
        if (i2 > 0) {
            n0 n0Var = this.b.b;
            n0Var.T(i0.f6344c);
            n0Var.f6357f[n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a] = i2;
            this.f6323g = 0;
        }
        ArrayList arrayList = this.f6324h;
        if (arrayList.isEmpty()) {
            return;
        }
        a aVar = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i3] = arrayList.get(i3);
        }
        aVar.getClass();
        if (size != 0) {
            n0 n0Var2 = aVar.b;
            n0Var2.T(k.f6347c);
            com.facebook.appevents.internal.e.R(n0Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i2 = this.f6328l;
        if (i2 > 0) {
            int i3 = this.f6325i;
            if (i3 >= 0) {
                b();
                n0 n0Var = this.b.b;
                n0Var.T(a0.f6317c);
                int i4 = n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a;
                int[] iArr = n0Var.f6357f;
                iArr[i4] = i3;
                iArr[i4 + 1] = i2;
                this.f6325i = -1;
            } else {
                int i5 = this.f6327k;
                int i6 = this.f6326j;
                b();
                n0 n0Var2 = this.b.b;
                n0Var2.T(v.f6372c);
                int i7 = n0Var2.f6358g - n0Var2.f6355d[n0Var2.f6356e - 1].f6348a;
                int[] iArr2 = n0Var2.f6357f;
                iArr2[i7 + 1] = i5;
                iArr2[i7] = i6;
                iArr2[i7 + 2] = i2;
                this.f6326j = -1;
                this.f6327k = -1;
            }
            this.f6328l = 0;
        }
    }

    public final void d(boolean z) {
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.f6318a.G;
        int i2 = z ? gVar.f6392i : gVar.f6390g;
        int i3 = i2 - this.f6322f;
        if (i3 < 0) {
            androidx.compose.runtime.o.a("Tried to seek backward");
        }
        if (i3 > 0) {
            n0 n0Var = this.b.b;
            n0Var.T(d.f6333c);
            n0Var.f6357f[n0Var.f6358g - n0Var.f6355d[n0Var.f6356e - 1].f6348a] = i3;
            this.f6322f = i2;
        }
    }

    public final void e() {
        androidx.compose.runtime.composer.gapbuffer.g gVar = this.f6318a.G;
        if (gVar.f6386c > 0) {
            int i2 = gVar.f6392i;
            p0 p0Var = this.f6320d;
            if (p0Var.a(-2) != i2) {
                if (!this.f6319c && this.f6321e) {
                    d(false);
                    this.b.b.T(q.f6363c);
                    this.f6319c = true;
                }
                if (i2 > 0) {
                    androidx.compose.runtime.composer.gapbuffer.b bVarA = gVar.a(i2);
                    p0Var.c(i2);
                    d(false);
                    n0 n0Var = this.b.b;
                    n0Var.T(p.f6362c);
                    com.facebook.appevents.internal.e.R(n0Var, 0, bVarA);
                    this.f6319c = true;
                }
            }
        }
    }

    public final void f(int i2, int i3) {
        if (i3 > 0) {
            if (!(i2 >= 0)) {
                androidx.compose.runtime.o.a("Invalid remove index " + i2);
            }
            if (this.f6325i == i2) {
                this.f6328l += i3;
                return;
            }
            c();
            this.f6325i = i2;
            this.f6328l = i3;
        }
    }
}

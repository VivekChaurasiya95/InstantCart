package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.t0;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.w0;
import androidx.compose.ui.text.x;
import androidx.compose.ui.text.x0;
import androidx.compose.ui.unit.LayoutDirection;
import in.swiggy.android.network.interceptors.v;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.compose.ui.text.h f4931a;
    public androidx.compose.ui.text.font.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4935f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public List f4936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b f4937h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.compose.ui.unit.d f4939j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b1 f4940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.compose.runtime.internal.b f4941l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LayoutDirection f4942m;
    public x0 n;
    public long q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4938i = a.f4922a;
    public int o = -1;
    public int p = -1;

    public d(androidx.compose.ui.text.h hVar, b1 b1Var, androidx.compose.ui.text.font.h hVar2, int i2, boolean z, int i3, int i4, List list) {
        this.f4931a = hVar;
        this.b = hVar2;
        this.f4932c = i2;
        this.f4933d = z;
        this.f4934e = i3;
        this.f4935f = i4;
        this.f4936g = list;
        this.f4940k = b1Var;
    }

    public final int a(int i2, LayoutDirection layoutDirection) {
        int i3 = this.o;
        int i4 = this.p;
        if (i2 == i3 && i3 != -1) {
            return i4;
        }
        long jA = androidx.compose.ui.unit.c.a(0, i2, 0, Integer.MAX_VALUE);
        if (this.f4935f > 1) {
            b bVar = this.f4937h;
            b1 b1Var = this.f4940k;
            androidx.compose.ui.unit.d dVar = this.f4939j;
            dVar.getClass();
            b bVarM = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.m(bVar, layoutDirection, b1Var, dVar, this.b);
            this.f4937h = bVarM;
            jA = bVarM.a(this.f4935f, jA);
        }
        int iM = t0.m(b(jA, layoutDirection).f8696e);
        int iJ = androidx.compose.ui.unit.b.j(jA);
        if (iM < iJ) {
            iM = iJ;
        }
        this.o = i2;
        this.p = iM;
        return iM;
    }

    public final x b(long j2, LayoutDirection layoutDirection) {
        androidx.compose.runtime.internal.b bVarE = e(layoutDirection);
        long jM = v.m(bVarE.b(), this.f4932c, j2, this.f4933d);
        boolean z = this.f4933d;
        int i2 = this.f4932c;
        int i3 = this.f4934e;
        return new x(bVarE, jM, ((z || !(i2 == 2 || i2 == 4 || i2 == 5)) && i3 >= 1) ? i3 : 1, i2);
    }

    public final boolean c(long j2, LayoutDirection layoutDirection) {
        this.q = (this.q << 2) | 3;
        if (this.f4935f > 1) {
            b bVar = this.f4937h;
            b1 b1Var = this.f4940k;
            androidx.compose.ui.unit.d dVar = this.f4939j;
            dVar.getClass();
            b bVarM = in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.m(bVar, layoutDirection, b1Var, dVar, this.b);
            this.f4937h = bVarM;
            j2 = bVarM.a(this.f4935f, j2);
        }
        x0 x0Var = this.n;
        if (x0Var != null) {
            x xVar = x0Var.b;
            w0 w0Var = x0Var.f8700a;
            if (!xVar.f8693a.a()) {
                LayoutDirection layoutDirection2 = w0Var.f8690h;
                long j3 = w0Var.f8692j;
                if (layoutDirection == layoutDirection2 && (androidx.compose.ui.unit.b.c(j2, j3) || (androidx.compose.ui.unit.b.i(j2) == androidx.compose.ui.unit.b.i(j3) && androidx.compose.ui.unit.b.k(j2) == androidx.compose.ui.unit.b.k(j3) && androidx.compose.ui.unit.b.h(j2) >= xVar.f8696e && !xVar.f8694c))) {
                    x0 x0Var2 = this.n;
                    x0Var2.getClass();
                    if (androidx.compose.ui.unit.b.c(j2, x0Var2.f8700a.f8692j)) {
                        return false;
                    }
                    x0 x0Var3 = this.n;
                    x0Var3.getClass();
                    this.n = f(layoutDirection, j2, x0Var3.b);
                    return true;
                }
            }
        }
        this.n = f(layoutDirection, j2, b(j2, layoutDirection));
        return true;
    }

    public final void d(androidx.compose.ui.unit.d dVar) {
        long jA;
        androidx.compose.ui.unit.d dVar2 = this.f4939j;
        if (dVar != null) {
            int i2 = a.b;
            jA = a.a(dVar.l0(), dVar.s0());
        } else {
            jA = a.f4922a;
        }
        if (dVar2 == null) {
            this.f4939j = dVar;
            this.f4938i = jA;
        } else if (dVar == null || this.f4938i != jA) {
            this.f4939j = dVar;
            this.f4938i = jA;
            this.q = (this.q << 2) | 1;
            this.f4941l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final androidx.compose.runtime.internal.b e(LayoutDirection layoutDirection) {
        androidx.compose.runtime.internal.b bVar = this.f4941l;
        if (bVar == null || layoutDirection != this.f4942m || bVar.a()) {
            this.f4942m = layoutDirection;
            androidx.compose.ui.text.h hVar = this.f4931a;
            b1 b1VarS = com.facebook.appevents.c.S(this.f4940k, layoutDirection);
            androidx.compose.ui.unit.d dVar = this.f4939j;
            dVar.getClass();
            androidx.compose.ui.text.font.h hVar2 = this.b;
            List list = this.f4936g;
            if (list == null) {
                list = EmptyList.f87280a;
            }
            bVar = new androidx.compose.runtime.internal.b(hVar, b1VarS, list, dVar, hVar2);
        }
        this.f4941l = bVar;
        return bVar;
    }

    public final x0 f(LayoutDirection layoutDirection, long j2, x xVar) {
        float fMin = Math.min(xVar.f8693a.b(), xVar.f8695d);
        androidx.compose.ui.text.h hVar = this.f4931a;
        b1 b1Var = this.f4940k;
        List list = this.f4936g;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        int i2 = this.f4934e;
        boolean z = this.f4933d;
        int i3 = this.f4932c;
        androidx.compose.ui.unit.d dVar = this.f4939j;
        dVar.getClass();
        return new x0(new w0(hVar, b1Var, list, i2, z, i3, dVar, layoutDirection, this.b, j2), xVar, androidx.compose.ui.unit.c.d(j2, (((long) t0.m(fMin)) << 32) | (((long) t0.m(xVar.f8696e)) & 4294967295L)));
    }

    public final void g(androidx.compose.ui.text.h hVar, b1 b1Var, androidx.compose.ui.text.font.h hVar2, int i2, boolean z, int i3, int i4, List list) {
        this.f4931a = hVar;
        boolean zD = b1Var.d(this.f4940k);
        this.f4940k = b1Var;
        if (!zD) {
            this.q <<= 2;
            this.f4941l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
        this.b = hVar2;
        this.f4932c = i2;
        this.f4933d = z;
        this.f4934e = i3;
        this.f4935f = i4;
        this.f4936g = list;
        this.q = (this.q << 2) | 2;
        this.f4941l = null;
        this.n = null;
        this.p = -1;
        this.o = -1;
    }

    public final String toString() {
        w0 w0Var;
        StringBuilder sb = new StringBuilder("MultiParagraphLayoutCache(textLayoutResult=");
        Object bVar = "null";
        sb.append(this.n != null ? "<TextLayoutResult>" : "null");
        sb.append(", lastDensity=");
        sb.append((Object) a.b(this.f4938i));
        sb.append(", history=");
        sb.append(this.q);
        sb.append(", constraints=");
        x0 x0Var = this.n;
        if (x0Var != null && (w0Var = x0Var.f8700a) != null) {
            bVar = new androidx.compose.ui.unit.b(w0Var.f8692j);
        }
        return androidx.camera.camera2.internal.l.s(sb, bVar, ')');
    }
}

package androidx.compose.ui.draw;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.y0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/m;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/draw/o;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class m extends y0 {
    public final androidx.compose.ui.graphics.painter.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f6927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.ui.c f6928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f6929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f6930f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b0 f6931g;

    public m(androidx.compose.ui.graphics.painter.c cVar, boolean z, androidx.compose.ui.c cVar2, androidx.compose.ui.layout.p pVar, float f2, b0 b0Var) {
        this.b = cVar;
        this.f6927c = z;
        this.f6928d = cVar2;
        this.f6929e = pVar;
        this.f6930f = f2;
        this.f6931g = b0Var;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        o oVar = new o();
        oVar.o = this.b;
        oVar.p = this.f6927c;
        oVar.q = this.f6928d;
        oVar.r = this.f6929e;
        oVar.s = this.f6930f;
        oVar.t = this.f6931g;
        return oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.b, mVar.b) && this.f6927c == mVar.f6927c && Intrinsics.e(this.f6928d, mVar.f6928d) && Intrinsics.e(this.f6929e, mVar.f6929e) && Float.compare(this.f6930f, mVar.f6930f) == 0 && Intrinsics.e(this.f6931g, mVar.f6931g);
    }

    public final int hashCode() {
        int iC = a1.c(this.f6930f, (this.f6929e.hashCode() + ((this.f6928d.hashCode() + w.c(this.b.hashCode() * 31, 31, this.f6927c)) * 31)) * 31, 31);
        b0 b0Var = this.f6931g;
        return iC + (b0Var == null ? 0 : b0Var.hashCode());
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        o oVar = (o) pVar;
        boolean z = oVar.p;
        androidx.compose.ui.graphics.painter.c cVar = this.b;
        boolean z2 = this.f6927c;
        boolean z3 = z != z2 || (z2 && !androidx.compose.ui.geometry.e.a(oVar.o.i(), cVar.i()));
        oVar.o = cVar;
        oVar.p = z2;
        oVar.q = this.f6928d;
        oVar.r = this.f6929e;
        oVar.s = this.f6930f;
        oVar.t = this.f6931g;
        if (z3) {
            c0.d(oVar);
        }
        androidx.compose.ui.node.k.f(oVar);
    }

    public final String toString() {
        return "PainterElement(painter=" + this.b + ", sizeToIntrinsics=" + this.f6927c + ", alignment=" + this.f6928d + ", contentScale=" + this.f6929e + ", alpha=" + this.f6930f + ", colorFilter=" + this.f6931g + ')';
    }
}

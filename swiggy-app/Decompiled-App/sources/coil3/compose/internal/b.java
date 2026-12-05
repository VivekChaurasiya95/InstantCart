package coil3.compose.internal;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.layout.p;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.y0;
import coil3.compose.l;
import coil3.compose.m;
import coil3.o;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcoil3/compose/internal/b;", "Landroidx/compose/ui/node/y0;", "Lcoil3/compose/internal/c;", "io.coil-kt.coil3:coil-compose-core"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b extends y0 {
    public final coil3.request.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f13489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final coil3.compose.b f13490d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f13491e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function1 f13492f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.c f13493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p f13494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b0 f13495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f13496j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f13497k;

    public b(coil3.request.f fVar, o oVar, coil3.compose.b bVar, Function1 function1, Function1 function2, androidx.compose.ui.c cVar, p pVar, b0 b0Var, l lVar, String str) {
        this.b = fVar;
        this.f13489c = oVar;
        this.f13490d = bVar;
        this.f13491e = function1;
        this.f13492f = function2;
        this.f13493g = cVar;
        this.f13494h = pVar;
        this.f13495i = b0Var;
        this.f13496j = lVar;
        this.f13497k = str;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        coil3.compose.b bVar = this.f13490d;
        o oVar = this.f13489c;
        coil3.request.f fVar = this.b;
        coil3.compose.c cVar = new coil3.compose.c(oVar, bVar, fVar);
        coil3.compose.i iVar = new coil3.compose.i(cVar);
        iVar.f13486m = this.f13491e;
        iVar.n = this.f13492f;
        iVar.o = this.f13494h;
        iVar.p = 1;
        iVar.q = this.f13496j;
        iVar.o(cVar);
        coil3.size.g gVar = fVar.p;
        return new c(iVar, this.f13493g, this.f13494h, this.f13495i, this.f13497k, gVar instanceof m ? (m) gVar : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.b.equals(bVar.b) && this.f13489c.equals(bVar.f13489c) && Intrinsics.e(this.f13490d, bVar.f13490d) && this.f13491e.equals(bVar.f13491e) && Intrinsics.e(this.f13492f, bVar.f13492f) && Intrinsics.e(this.f13493g, bVar.f13493g) && Intrinsics.e(this.f13494h, bVar.f13494h) && Float.compare(1.0f, 1.0f) == 0 && Intrinsics.e(this.f13495i, bVar.f13495i) && Intrinsics.e(this.f13496j, bVar.f13496j) && Intrinsics.e(this.f13497k, bVar.f13497k);
    }

    public final int hashCode() {
        int iB = androidx.activity.a.b((this.f13490d.hashCode() + ((this.f13489c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31, 31, this.f13491e);
        Function1 function1 = this.f13492f;
        int iC = a1.c(1.0f, (this.f13494h.hashCode() + ((this.f13493g.hashCode() + androidx.camera.camera2.internal.l.b(1, (iB + (function1 == null ? 0 : function1.hashCode())) * 31, 31)) * 31)) * 31, 31);
        b0 b0Var = this.f13495i;
        int iC2 = w.c((iC + (b0Var == null ? 0 : b0Var.hashCode())) * 31, 31, true);
        l lVar = this.f13496j;
        int iHashCode = (iC2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        String str = this.f13497k;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        c cVar = (c) pVar;
        long jI = cVar.v.i();
        m mVar = cVar.u;
        coil3.compose.b bVar = this.f13490d;
        o oVar = this.f13489c;
        coil3.request.f fVar = this.b;
        coil3.compose.c cVar2 = new coil3.compose.c(oVar, bVar, fVar);
        coil3.compose.i iVar = cVar.v;
        iVar.f13486m = this.f13491e;
        iVar.n = this.f13492f;
        p pVar2 = this.f13494h;
        iVar.o = pVar2;
        iVar.p = 1;
        iVar.q = this.f13496j;
        iVar.o(cVar2);
        boolean zA = androidx.compose.ui.geometry.e.a(jI, iVar.i());
        cVar.o = this.f13493g;
        coil3.size.g gVar = fVar.p;
        cVar.u = gVar instanceof m ? (m) gVar : null;
        cVar.p = pVar2;
        cVar.q = 1.0f;
        cVar.r = this.f13495i;
        cVar.s = true;
        String str = cVar.t;
        String str2 = this.f13497k;
        if (!Intrinsics.e(str, str2)) {
            cVar.t = str2;
            c0.e(cVar);
        }
        boolean zE = Intrinsics.e(mVar, cVar.u);
        if (!zA || !zE) {
            c0.d(cVar);
        }
        k.f(cVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContentPainterElement(request=");
        sb.append(this.b);
        sb.append(", imageLoader=");
        sb.append(this.f13489c);
        sb.append(", modelEqualityDelegate=");
        sb.append(this.f13490d);
        sb.append(", transform=");
        sb.append(this.f13491e);
        sb.append(", onState=");
        sb.append(this.f13492f);
        sb.append(", filterQuality=");
        sb.append("Low");
        sb.append(", alignment=");
        sb.append(this.f13493g);
        sb.append(", contentScale=");
        sb.append(this.f13494h);
        sb.append(", alpha=1.0, colorFilter=");
        sb.append(this.f13495i);
        sb.append(", clipToBounds=true, previewHandler=");
        sb.append(this.f13496j);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f13497k, ")");
    }
}

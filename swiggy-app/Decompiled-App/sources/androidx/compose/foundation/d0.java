package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/d0;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/g0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class d0 extends androidx.compose.ui.node.y0 {
    public final androidx.compose.foundation.interaction.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h1 f3015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f3018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.semantics.k f3019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f3020h;

    public d0(androidx.compose.foundation.interaction.l lVar, h1 h1Var, boolean z, boolean z2, String str, androidx.compose.ui.semantics.k kVar, Function0 function0) {
        this.b = lVar;
        this.f3015c = h1Var;
        this.f3016d = z;
        this.f3017e = z2;
        this.f3018f = str;
        this.f3019g = kVar;
        this.f3020h = function0;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new g0(this.b, this.f3015c, this.f3016d, this.f3017e, this.f3018f, this.f3019g, this.f3020h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.b, d0Var.b) && Intrinsics.e(this.f3015c, d0Var.f3015c) && this.f3016d == d0Var.f3016d && this.f3017e == d0Var.f3017e && Intrinsics.e(this.f3018f, d0Var.f3018f) && Intrinsics.e(this.f3019g, d0Var.f3019g) && this.f3020h == d0Var.f3020h;
    }

    public final int hashCode() {
        androidx.compose.foundation.interaction.l lVar = this.b;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        h1 h1Var = this.f3015c;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode + (h1Var != null ? h1Var.hashCode() : 0)) * 31, 31, this.f3016d), 31, this.f3017e);
        String str = this.f3018f;
        int iHashCode2 = (iC + (str != null ? str.hashCode() : 0)) * 31;
        androidx.compose.ui.semantics.k kVar = this.f3019g;
        return this.f3020h.hashCode() + ((iHashCode2 + (kVar != null ? Integer.hashCode(kVar.f8227a) : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((g0) pVar).o1(this.b, this.f3015c, this.f3016d, this.f3017e, this.f3018f, this.f3019g, this.f3020h);
    }
}

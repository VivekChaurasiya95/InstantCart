package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/m2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/layout/o2;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class m2 extends androidx.compose.ui.node.y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f3604g;

    public /* synthetic */ m2(float f2, float f3, float f4, float f5, boolean z, Function1 function1, int i2) {
        this((i2 & 1) != 0 ? Float.NaN : f2, (i2 & 2) != 0 ? Float.NaN : f3, (i2 & 4) != 0 ? Float.NaN : f4, (i2 & 8) != 0 ? Float.NaN : f5, z, function1);
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        o2 o2Var = new o2();
        o2Var.o = this.b;
        o2Var.p = this.f3600c;
        o2Var.q = this.f3601d;
        o2Var.r = this.f3602e;
        o2Var.s = this.f3603f;
        return o2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) obj;
        return androidx.compose.ui.unit.g.c(this.b, m2Var.b) && androidx.compose.ui.unit.g.c(this.f3600c, m2Var.f3600c) && androidx.compose.ui.unit.g.c(this.f3601d, m2Var.f3601d) && androidx.compose.ui.unit.g.c(this.f3602e, m2Var.f3602e) && this.f3603f == m2Var.f3603f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3603f) + androidx.appcompat.widget.a1.c(this.f3602e, androidx.appcompat.widget.a1.c(this.f3601d, androidx.appcompat.widget.a1.c(this.f3600c, Float.hashCode(this.b) * 31, 31), 31), 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        o2 o2Var = (o2) pVar;
        o2Var.o = this.b;
        o2Var.p = this.f3600c;
        o2Var.q = this.f3601d;
        o2Var.r = this.f3602e;
        o2Var.s = this.f3603f;
    }

    public m2(float f2, float f3, float f4, float f5, boolean z, Function1 function1) {
        this.b = f2;
        this.f3600c = f3;
        this.f3601d = f4;
        this.f3602e = f5;
        this.f3603f = z;
        this.f3604g = function1;
    }
}

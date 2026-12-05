package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/o2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/i2;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class o2 extends androidx.compose.ui.node.y0 {
    public final l2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4310c;

    public o2(l2 l2Var, boolean z) {
        this.b = l2Var;
        this.f4310c = z;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        i2 i2Var = new i2();
        i2Var.o = this.b;
        i2Var.p = this.f4310c;
        return i2Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return Intrinsics.e(this.b, o2Var.b) && this.f4310c == o2Var.f4310c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4310c) + defpackage.w.c(this.b.hashCode() * 31, 31, false);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        i2 i2Var = (i2) pVar;
        i2Var.o = this.b;
        i2Var.p = this.f4310c;
    }
}

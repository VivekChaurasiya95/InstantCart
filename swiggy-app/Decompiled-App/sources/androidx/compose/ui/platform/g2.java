package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/platform/g2;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/platform/i2;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class g2 extends androidx.compose.ui.node.y0 {
    public final String b;

    public g2(String str) {
        this.b = str;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        i2 i2Var = new i2();
        i2Var.o = this.b;
        return i2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g2)) {
            return false;
        }
        return Intrinsics.e(this.b, ((g2) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        ((i2) pVar).o = this.b;
    }
}

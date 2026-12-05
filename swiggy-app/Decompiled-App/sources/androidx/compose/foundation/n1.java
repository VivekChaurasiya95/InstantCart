package androidx.compose.foundation;

import androidx.compose.runtime.w2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/n1;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/foundation/r1;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* data */ class n1 extends androidx.compose.ui.node.y0 {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.appcompat.app.c0 f4301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4302d;

    public n1(int i2, androidx.appcompat.app.c0 c0Var, float f2) {
        this.b = i2;
        this.f4301c = c0Var;
        this.f4302d = f2;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new r1(this.b, this.f4301c, this.f4302d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return this.b == n1Var.b && Intrinsics.e(this.f4301c, n1Var.f4301c) && androidx.compose.ui.unit.g.c(this.f4302d, n1Var.f4302d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4302d) + ((this.f4301c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, androidx.camera.camera2.internal.l.b(1200, androidx.camera.camera2.internal.l.b(0, Integer.hashCode(Integer.MAX_VALUE) * 31, 31), 31), 31)) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        r1 r1Var = (r1) pVar;
        ((w2) r1Var.v).setValue(this.f4301c);
        ((w2) r1Var.w).setValue(new m1());
        int i2 = r1Var.o;
        int i3 = this.b;
        float f2 = this.f4302d;
        if (i2 == i3 && androidx.compose.ui.unit.g.c(r1Var.p, f2)) {
            return;
        }
        r1Var.o = i3;
        r1Var.p = f2;
        r1Var.d1();
    }

    public final String toString() {
        return "MarqueeModifierElement(iterations=2147483647, animationMode=Immediately, delayMillis=1200, initialDelayMillis=" + this.b + ", spacing=" + this.f4301c + ", velocity=" + ((Object) androidx.compose.ui.unit.g.d(this.f4302d)) + ')';
    }
}

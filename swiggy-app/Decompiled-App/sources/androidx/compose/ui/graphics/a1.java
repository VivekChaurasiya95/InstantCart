package androidx.compose.ui.graphics;

import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.node.x1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class a1 extends androidx.compose.ui.p implements androidx.compose.ui.node.w, x1 {
    public int A;
    public Function1 B;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public long u;
    public z0 v;
    public boolean w;
    public long x;
    public long y;
    public int z;

    @Override // androidx.compose.ui.node.x1
    public final void I0(androidx.compose.ui.semantics.b0 b0Var) {
        if (this.w) {
            androidx.compose.ui.semantics.y.n(b0Var, this.v);
        }
    }

    @Override // androidx.compose.ui.p
    public final boolean P0() {
        return false;
    }

    @Override // androidx.compose.ui.node.w
    public final androidx.compose.ui.layout.a1 i(androidx.compose.ui.layout.b1 b1Var, androidx.compose.ui.layout.y0 y0Var, long j2) {
        final t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.graphics.SimpleGraphicsLayerModifier$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1.y((s1) obj, t1VarR, 0, 0, this.B, 4);
                return Unit.f87273a;
            }
        });
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean k() {
        return false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb.append(this.o);
        sb.append(", scaleY=");
        sb.append(this.p);
        sb.append(", alpha = ");
        sb.append(this.q);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb.append(this.r);
        sb.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb.append(this.s);
        sb.append(", cameraDistance=");
        sb.append(this.t);
        sb.append(", transformOrigin=");
        sb.append((Object) f1.b(this.u));
        sb.append(", shape=");
        sb.append(this.v);
        sb.append(", clip=");
        sb.append(this.w);
        sb.append(", renderEffect=null, ambientShadowColor=");
        androidx.appcompat.widget.a1.u(this.x, ", spotShadowColor=", sb);
        androidx.appcompat.widget.a1.u(this.y, ", compositingStrategy=", sb);
        sb.append((Object) ("CompositingStrategy(value=" + this.z + ')'));
        sb.append(", blendMode=");
        sb.append((Object) com.facebook.appevents.cloudbridge.c.h0(this.A));
        sb.append(", colorFilter=null)");
        return sb.toString();
    }
}

package androidx.compose.ui.draw;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.u;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.node.g1;
import androidx.compose.ui.node.y0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.v;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/draw/q;", "Landroidx/compose/ui/node/y0;", "Landroidx/compose/ui/graphics/u;", "ui"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class q extends y0 {
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z0 f6932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f6933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f6934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f6935f;

    public q(float f2, z0 z0Var, boolean z, long j2, long j3) {
        this.b = f2;
        this.f6932c = z0Var;
        this.f6933d = z;
        this.f6934e = j2;
        this.f6935f = j3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        return new u(new ShadowGraphicsLayerElement$createBlock$1(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return androidx.compose.ui.unit.g.c(this.b, qVar.b) && Intrinsics.e(this.f6932c, qVar.f6932c) && this.f6933d == qVar.f6933d && a0.d(this.f6934e, qVar.f6934e) && a0.d(this.f6935f, qVar.f6935f);
    }

    public final int hashCode() {
        int iC = w.c((this.f6932c.hashCode() + (Float.hashCode(this.b) * 31)) * 31, 31, this.f6933d);
        int i2 = a0.f7016l;
        kotlin.u uVar = v.b;
        return Long.hashCode(this.f6935f) + androidx.camera.camera2.internal.l.c(iC, 31, this.f6934e);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        g1 g1Var;
        u uVar = (u) pVar;
        ShadowGraphicsLayerElement$createBlock$1 shadowGraphicsLayerElement$createBlock$1 = new ShadowGraphicsLayerElement$createBlock$1(this);
        uVar.o = shadowGraphicsLayerElement$createBlock$1;
        if (uVar.f7911a.n && (g1Var = androidx.compose.ui.node.k.g(uVar, 2).s) != null) {
            g1Var.G1(shadowGraphicsLayerElement$createBlock$1, true);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) androidx.compose.ui.unit.g.d(this.b));
        sb.append(", shape=");
        sb.append(this.f6932c);
        sb.append(", clip=");
        sb.append(this.f6933d);
        sb.append(", ambientColor=");
        a1.u(this.f6934e, ", spotColor=", sb);
        sb.append((Object) a0.j(this.f6935f));
        sb.append(')');
        return sb.toString();
    }
}

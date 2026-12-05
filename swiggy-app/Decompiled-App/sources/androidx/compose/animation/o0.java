package androidx.compose.animation;

/* JADX INFO: loaded from: classes3.dex */
public final class o0 implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.graphics.layer.b f2821a;
    public final /* synthetic */ p0 b;

    public o0(p0 p0Var, androidx.compose.ui.graphics.layer.b bVar) {
        this.b = p0Var;
        this.f2821a = bVar;
    }

    @Override // androidx.compose.animation.l0
    public final float a() {
        return this.b.q.i();
    }

    @Override // androidx.compose.animation.l0
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        p0 p0Var = this.b;
        if (p0Var.r) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (p0Var.s >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (p0Var.s & 4294967295L));
            ((androidx.appcompat.app.v) bVar.b.b).B(fIntBitsToFloat, fIntBitsToFloat2);
            try {
                com.facebook.appevents.internal.e.o(h0Var, this.f2821a);
            } finally {
                ((androidx.appcompat.app.v) bVar.b.b).B(-fIntBitsToFloat, -fIntBitsToFloat2);
            }
        }
    }
}

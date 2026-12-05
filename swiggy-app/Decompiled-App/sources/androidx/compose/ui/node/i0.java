package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.ui.unit.e f7816a = com.bumptech.glide.d.a();

    public static final o1 a(f0 f0Var) {
        o1 o1Var = f0Var.o;
        if (o1Var != null) {
            return o1Var;
        }
        throw androidx.camera.camera2.internal.l.A("LayoutNode should be attached to an owner");
    }
}

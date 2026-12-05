package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements androidx.compose.ui.focus.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f7790a = new e();
    public static Boolean b;

    public static boolean f() {
        return b != null;
    }

    public static void g() {
        b = null;
    }

    @Override // androidx.compose.ui.focus.o
    public final void a(boolean z) {
        b = Boolean.valueOf(z);
    }

    @Override // androidx.compose.ui.focus.o
    public final boolean c() {
        Boolean bool = b;
        if (bool != null) {
            return bool.booleanValue();
        }
        throw androidx.camera.camera2.internal.l.A("canFocus is read before it is written");
    }
}

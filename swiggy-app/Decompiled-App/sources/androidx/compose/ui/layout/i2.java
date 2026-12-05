package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.collection.b0 f7648a;
    public static final g2[] b;

    static {
        androidx.collection.b0 b0Var = new androidx.collection.b0(8);
        g2.f7638a.getClass();
        h2 h2Var = f2.f7634g;
        b0Var.i(1, h2Var);
        h2 h2Var2 = f2.f7633f;
        b0Var.i(2, h2Var2);
        h2 h2Var3 = f2.b;
        b0Var.i(4, h2Var3);
        h2 h2Var4 = f2.f7631d;
        b0Var.i(8, h2Var4);
        h2 h2Var5 = f2.f7635h;
        b0Var.i(16, h2Var5);
        h2 h2Var6 = f2.f7632e;
        b0Var.i(32, h2Var6);
        h2 h2Var7 = f2.f7636i;
        b0Var.i(64, h2Var7);
        h2 h2Var8 = f2.f7630c;
        b0Var.i(128, h2Var8);
        f7648a = b0Var;
        b = new g2[]{h2Var, h2Var2, h2Var3, h2Var7, h2Var5, h2Var6, h2Var4, f2.f7637j, h2Var8};
    }

    public static final void a(androidx.compose.ui.node.l0 l0Var, u uVar, long j2, int i2, int i3) {
        if (in.swiggy.android.network.interceptors.v.j(j2, -1L)) {
            return;
        }
        l0Var.a(uVar.b(), (int) ((j2 >>> 48) & 65535));
        l0Var.a(uVar.d(), (int) ((j2 >>> 32) & 65535));
        l0Var.a(uVar.c(), i2 - ((int) ((j2 >>> 16) & 65535)));
        l0Var.a(uVar.a(), i3 - ((int) (j2 & 65535)));
    }
}

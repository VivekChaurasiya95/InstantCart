package androidx.datastore.preferences.protobuf;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class j0 {
    public static final w b = new w(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10433a;

    public j0() {
        n0 n0Var;
        v0 v0Var = v0.f10478c;
        try {
            n0Var = (n0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            n0Var = b;
        }
        n0[] n0VarArr = {w.b, n0Var};
        i0 i0Var = new i0();
        i0Var.f10431a = n0VarArr;
        Charset charset = c0.f10402a;
        this.f10433a = i0Var;
    }

    public void a(int i2, ByteString byteString) {
        ((m) this.f10433a).p(i2, byteString);
    }

    public void b(int i2, Object obj, y0 y0Var) {
        m mVar = (m) this.f10433a;
        mVar.B(i2, 3);
        y0Var.b((a) obj, mVar.f10442a);
        mVar.B(i2, 4);
    }

    public j0(m mVar) {
        c0.a(mVar, "output");
        this.f10433a = mVar;
        mVar.f10442a = this;
    }
}

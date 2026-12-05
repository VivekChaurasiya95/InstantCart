package androidx.camera.core;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w0 implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1952a;
    public final /* synthetic */ x0 b;

    public /* synthetic */ w0(x0 x0Var, x0 x0Var2, int i2) {
        this.f1952a = i2;
        this.b = x0Var2;
    }

    @Override // androidx.camera.core.z
    public final void c(a0 a0Var) throws Exception {
        int i2 = this.f1952a;
        x0 x0Var = this.b;
        switch (i2) {
            case 0:
                int i3 = ImageProcessingUtil.f1291a;
                if (x0Var != null) {
                    x0Var.close();
                }
                break;
            default:
                int i4 = ImageProcessingUtil.f1291a;
                x0Var.close();
                break;
        }
    }
}

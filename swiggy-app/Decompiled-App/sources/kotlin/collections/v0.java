package kotlin.collections;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f87353c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f87354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f87355e;

    public v0(w0 w0Var) {
        this.f87355e = w0Var;
        this.f87353c = w0Var.size();
        this.f87354d = w0Var.f87358c;
    }

    @Override // kotlin.collections.b
    public final void a() {
        int i2 = this.f87353c;
        if (i2 == 0) {
            this.f87294a = 2;
            return;
        }
        w0 w0Var = this.f87355e;
        Object[] objArr = w0Var.f87357a;
        int i3 = this.f87354d;
        this.b = objArr[i3];
        this.f87294a = 1;
        this.f87354d = (i3 + 1) % w0Var.b;
        this.f87353c = i2 - 1;
    }
}

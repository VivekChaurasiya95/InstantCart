package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6533a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h0(Object obj, int i2) {
        this.f6533a = i2;
        this.b = obj;
    }

    public final void a() {
        int i2 = this.f6533a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((i0) obj).A--;
                break;
            default:
                ((androidx.compose.runtime.snapshots.u) obj).f6775k--;
                break;
        }
    }

    public final void b() {
        int i2 = this.f6533a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((i0) obj).A++;
                break;
            default:
                ((androidx.compose.runtime.snapshots.u) obj).f6775k++;
                break;
        }
    }
}

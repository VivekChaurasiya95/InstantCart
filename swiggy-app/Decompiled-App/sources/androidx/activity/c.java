package androidx.activity;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f122a;
    public final /* synthetic */ ComponentActivity b;

    public /* synthetic */ c(ComponentActivity componentActivity, int i2) {
        this.f122a = i2;
        this.b = componentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f122a;
        ComponentActivity componentActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = ComponentActivity.f114h;
                componentActivity.invalidateMenu();
                break;
            default:
                ComponentActivity.v0(componentActivity);
                break;
        }
    }
}

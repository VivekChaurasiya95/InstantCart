package com.newrelic.agent.android.instrumentation.androidx.navigation;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24902a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ b(boolean z, int i2) {
        this.f24902a = i2;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24902a;
        boolean z = this.b;
        switch (i2) {
            case 0:
                NavigationController.lambda$navigateUp$3(z);
                break;
            default:
                NavigationController.lambda$popBackStack$7(z);
                break;
        }
    }
}

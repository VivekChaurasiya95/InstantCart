package in.juspay.hypersdk.core;

import android.webkit.PermissionRequest;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27688a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i2) {
        this.f27688a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27688a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((InflateView) obj).lambda$dismissPopUp$14();
                break;
            case 1:
                ((PermissionRequest) obj).deny();
                break;
            default:
                SdkTracker.lambda$addToBootLogs$1((String) obj);
                break;
        }
    }
}

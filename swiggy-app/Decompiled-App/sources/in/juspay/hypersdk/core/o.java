package in.juspay.hypersdk.core;

import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27630a;
    public final /* synthetic */ JuspayServices b;

    public /* synthetic */ o(JuspayServices juspayServices, int i2) {
        this.f27630a = i2;
        this.b = juspayServices;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        int i2 = this.f27630a;
        JuspayServices juspayServices = this.b;
        switch (i2) {
            case 0:
                juspayServices.terminate();
                break;
            case 1:
                juspayServices.lambda$removeFragment$12();
                break;
            case 2:
                juspayServices.lambda$setBundleParameter$3();
                break;
            case 3:
                juspayServices.lambda$reset$9();
                break;
            default:
                juspayServices.lambda$initiate$6();
                break;
        }
    }
}

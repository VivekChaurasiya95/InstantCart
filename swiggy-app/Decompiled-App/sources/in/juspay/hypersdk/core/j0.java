package in.juspay.hypersdk.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27614a;
    public final /* synthetic */ JuspayServices b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f27615c;

    public /* synthetic */ j0(JuspayServices juspayServices, JSONObject jSONObject, int i2) {
        this.f27614a = i2;
        this.b = juspayServices;
        this.f27615c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27614a;
        JSONObject jSONObject = this.f27615c;
        JuspayServices juspayServices = this.b;
        switch (i2) {
            case 0:
                juspayServices.lambda$new$0(jSONObject);
                break;
            default:
                juspayServices.lambda$setBundleParameter$2(jSONObject);
                break;
        }
    }
}

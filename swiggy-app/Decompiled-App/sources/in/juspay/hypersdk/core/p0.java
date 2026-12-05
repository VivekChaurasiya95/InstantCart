package in.juspay.hypersdk.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class p0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27638a;
    public final /* synthetic */ SdkTracker b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ JSONObject f27639c;

    public /* synthetic */ p0(SdkTracker sdkTracker, JSONObject jSONObject, int i2) {
        this.f27638a = i2;
        this.b = sdkTracker;
        this.f27639c = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27638a;
        JSONObject jSONObject = this.f27639c;
        SdkTracker sdkTracker = this.b;
        switch (i2) {
            case 0:
                sdkTracker.lambda$addLogToPersistedQueue$14(jSONObject);
                break;
            default:
                sdkTracker.lambda$track$17(jSONObject);
                break;
        }
    }
}

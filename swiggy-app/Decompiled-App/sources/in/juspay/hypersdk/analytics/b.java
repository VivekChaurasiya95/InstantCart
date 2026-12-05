package in.juspay.hypersdk.analytics;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27547a;
    public final /* synthetic */ LogPusher b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f27549d;

    public /* synthetic */ b(LogPusher logPusher, String str, JSONObject jSONObject, int i2) {
        this.f27547a = i2;
        this.b = logPusher;
        this.f27548c = str;
        this.f27549d = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27547a;
        JSONObject jSONObject = this.f27549d;
        String str = this.f27548c;
        LogPusher logPusher = this.b;
        switch (i2) {
            case 0:
                logPusher.lambda$setHeaders$3(str, jSONObject);
                break;
            default:
                logPusher.lambda$setLogHeaderValues$4(str, jSONObject);
                break;
        }
    }
}

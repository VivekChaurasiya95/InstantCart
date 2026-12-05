package in.juspay.hypersdk.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27559a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f27563f;

    public /* synthetic */ b(AndroidInterface androidInterface, JSONObject jSONObject, String str, String str2, String str3) {
        this.f27559a = 1;
        this.b = androidInterface;
        this.f27563f = jSONObject;
        this.f27560c = str;
        this.f27561d = str2;
        this.f27562e = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27559a;
        Object obj = this.f27563f;
        String str = this.f27562e;
        String str2 = this.f27561d;
        String str3 = this.f27560c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj2).lambda$runInUI$7(str3, str2, str, (String) obj);
                break;
            case 1:
                ((AndroidInterface) obj2).lambda$render$0((JSONObject) obj, str3, str2, str);
                break;
            case 2:
                SdkTracker.lambda$trackBootException$4(str3, str2, str, (String) obj, (Throwable) obj2);
                break;
            case 3:
                ((SdkTracker) obj2).lambda$trackLifecycle$7(str3, str2, str, (JSONObject) obj);
                break;
            default:
                ((SdkTracker) obj2).lambda$trackContext$12(str3, str2, str, obj);
                break;
        }
    }

    public /* synthetic */ b(Object obj, String str, String str2, String str3, Object obj2, int i2) {
        this.f27559a = i2;
        this.b = obj;
        this.f27560c = str;
        this.f27561d = str2;
        this.f27562e = str3;
        this.f27563f = obj2;
    }

    public /* synthetic */ b(String str, String str2, String str3, String str4, Throwable th) {
        this.f27559a = 2;
        this.f27560c = str;
        this.f27561d = str2;
        this.f27562e = str3;
        this.f27563f = str4;
        this.b = th;
    }
}

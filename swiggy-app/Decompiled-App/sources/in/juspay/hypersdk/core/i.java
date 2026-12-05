package in.juspay.hypersdk.core;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27599a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f27603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f27604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f27605h;

    public /* synthetic */ i(AndroidInterface androidInterface, String str, JSONObject jSONObject, int i2, boolean z, String str2, String str3) {
        this.f27604g = androidInterface;
        this.b = str;
        this.f27605h = jSONObject;
        this.f27601d = i2;
        this.f27603f = z;
        this.f27600c = str2;
        this.f27602e = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27599a;
        Object obj = this.f27605h;
        Object obj2 = this.f27604g;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj2).lambda$addViewToParent$1(this.b, (JSONObject) obj, this.f27601d, this.f27603f, this.f27600c, this.f27602e);
                break;
            default:
                boolean z = this.f27603f;
                ((JBridge) obj2).lambda$startDatePicker$5(this.b, this.f27600c, this.f27601d, this.f27602e, (String) obj, z);
                break;
        }
    }

    public /* synthetic */ i(JBridge jBridge, String str, String str2, int i2, String str3, String str4, boolean z) {
        this.f27604g = jBridge;
        this.b = str;
        this.f27600c = str2;
        this.f27601d = i2;
        this.f27602e = str3;
        this.f27605h = str4;
        this.f27603f = z;
    }
}

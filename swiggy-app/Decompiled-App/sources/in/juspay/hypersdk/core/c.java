package in.juspay.hypersdk.core;

import android.graphics.drawable.Drawable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27565a = 0;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f27567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27568e;

    public /* synthetic */ c(AndroidInterface androidInterface, String str, int i2, JSONArray jSONArray) {
        this.b = androidInterface;
        this.f27566c = str;
        this.f27567d = i2;
        this.f27568e = jSONArray;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27565a;
        Object obj = this.f27568e;
        Object obj2 = this.f27566c;
        int i3 = this.f27567d;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj3).lambda$updateAnim$19((String) obj2, i3, (JSONArray) obj);
                break;
            case 1:
                ((AndroidInterface) obj3).lambda$replaceView$4((String) obj2, (JSONObject) obj, i3);
                break;
            default:
                ((JBridge) obj3).lambda$drawIcon$2(i3, (Drawable) obj2, (SdkTracker) obj);
                break;
        }
    }

    public /* synthetic */ c(AndroidInterface androidInterface, String str, JSONObject jSONObject, int i2) {
        this.b = androidInterface;
        this.f27566c = str;
        this.f27568e = jSONObject;
        this.f27567d = i2;
    }

    public /* synthetic */ c(JBridge jBridge, int i2, Drawable drawable, SdkTracker sdkTracker) {
        this.b = jBridge;
        this.f27567d = i2;
        this.f27566c = drawable;
        this.f27568e = sdkTracker;
    }
}

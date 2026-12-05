package in.juspay.hypersdk.core;

import android.animation.ObjectAnimator;
import android.util.Pair;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27594a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27595c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27596d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27597e;

    public /* synthetic */ h(AndroidInterface androidInterface, String str, JSONObject jSONObject, String str2) {
        this.f27594a = 2;
        this.b = androidInterface;
        this.f27595c = str;
        this.f27597e = jSONObject;
        this.f27596d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27594a;
        Object obj = this.f27597e;
        String str = this.f27596d;
        String str2 = this.f27595c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj2).lambda$moveView$5(str2, str, (String) obj);
                break;
            case 1:
                ((AndroidInterface) obj2).lambda$startAnim$17((Pair) obj, str2, str);
                break;
            case 2:
                ((AndroidInterface) obj2).lambda$prepareAndStoreView$2(str2, (JSONObject) obj, str);
                break;
            case 3:
                ((AndroidInterface) obj2).lambda$cancelAnim$18((ObjectAnimator) obj, str2, str);
                break;
            default:
                ((DuiInterface) obj2).lambda$runInJuspayBrowser$4(str2, str, (SdkTracker) obj);
                break;
        }
    }

    public /* synthetic */ h(AndroidInterface androidInterface, Object obj, String str, String str2, int i2) {
        this.f27594a = i2;
        this.b = androidInterface;
        this.f27597e = obj;
        this.f27595c = str;
        this.f27596d = str2;
    }

    public /* synthetic */ h(Object obj, String str, String str2, Object obj2, int i2) {
        this.f27594a = i2;
        this.b = obj;
        this.f27595c = str;
        this.f27596d = str2;
        this.f27597e = obj2;
    }
}

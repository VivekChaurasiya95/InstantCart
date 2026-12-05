package in.juspay.hypersdk.core;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import in.juspay.hypersdk.safe.JuspayWebView;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27640a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27642d;

    public /* synthetic */ q(String str, JuspayWebView juspayWebView, String str2) {
        this.f27640a = 1;
        this.b = str;
        this.f27641c = juspayWebView;
        this.f27642d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27640a;
        Object obj = this.b;
        Object obj2 = this.f27642d;
        Object obj3 = this.f27641c;
        switch (i2) {
            case 0:
                ((DynamicUI) obj3).lambda$addJavascriptInterface$2(obj2, (String) obj);
                break;
            case 1:
                DuiInterface.lambda$loadUrl$6((String) obj, (JuspayWebView) obj3, (String) obj2);
                break;
            case 2:
                ((DuiInterface) obj3).lambda$runInJuspayWebView$5((String) obj, (JuspayWebView) obj2);
                break;
            case 3:
                ((DuiInterface) obj3).lambda$runInJuspayBrowser$3((String) obj, (SdkTracker) obj2);
                break;
            case 4:
                ((JsInterface) obj3).lambda$requestPendingLogs$2((String) obj, (String) obj2);
                break;
            case 5:
                ((JsInterface) obj3).lambda$setAnalyticsHeader$1((JSONObject) obj2, (String) obj);
                break;
            case 6:
                ((JuspayServices) obj3).lambda$process$8((ViewGroup) obj2, (FragmentActivity) obj);
                break;
            default:
                ((JuspayServices) obj3).lambda$logMemoryInfo$1((Context) obj2, (SdkTracker) obj);
                break;
        }
    }

    public /* synthetic */ q(JsInterface jsInterface, String str, Object obj, int i2) {
        this.f27640a = i2;
        this.f27641c = jsInterface;
        this.b = str;
        this.f27642d = obj;
    }

    public /* synthetic */ q(int i2, Object obj, Object obj2, Object obj3) {
        this.f27640a = i2;
        this.f27641c = obj;
        this.f27642d = obj2;
        this.b = obj3;
    }
}

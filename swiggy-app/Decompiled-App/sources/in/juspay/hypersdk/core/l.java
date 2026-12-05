package in.juspay.hypersdk.core;

import android.app.Activity;
import android.webkit.PermissionRequest;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27619a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27620c;

    public /* synthetic */ l(int i2, Object obj, Object obj2) {
        this.f27619a = i2;
        this.f27620c = obj;
        this.b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f27619a;
        Object obj = this.b;
        Object obj2 = this.f27620c;
        switch (i2) {
            case 0:
                ((AndroidInterface) obj2).lambda$processPendingAddScreen$21((String) obj);
                break;
            case 1:
                ((DynamicUI) obj2).lambda$addJsToWebView$1((String) obj);
                break;
            case 2:
                ((DuiInterface) obj2).lambda$clearMerchantViews$0((Activity) obj);
                break;
            case 3:
                ((DuiInterface) obj2).lambda$requestKeyboardShow$7((String) obj);
                break;
            case 4:
                ((PermissionRequest) obj2).grant((String[]) obj);
                break;
            case 5:
                ((JsInterface) obj2).lambda$addLogProperties$0((String) obj);
                break;
            case 6:
                ((JuspayServices) obj2).lambda$addFragment$11((FragmentActivity) obj);
                break;
            case 7:
                ((JuspayServices) obj2).lambda$initiate$4((String) obj);
                break;
            case 8:
                ((JuspayServices) obj2).lambda$initiate$5((Runnable) obj);
                break;
            case 9:
                ((Renderer) obj2).lambda$initCache$0((String[]) obj);
                break;
            case 10:
                ((Renderer) obj2).lambda$replenishCache$1((String) obj);
                break;
            default:
                ((SdkTracker) obj2).lambda$setEndPointSandbox$18((Boolean) obj);
                break;
        }
    }
}

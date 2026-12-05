package in.swiggy.android.swiggylynx.ui;

import android.webkit.ValueCallback;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66019a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f66020c;

    public /* synthetic */ r(int i2, SwiggyLynxWebView swiggyLynxWebView, String str) {
        this.f66019a = i2;
        this.b = str;
        this.f66020c = swiggyLynxWebView;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2;
        if (!Intrinsics.e(((String) obj).toString(), in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT) || (i2 = this.f66019a) <= 0) {
            return;
        }
        int i3 = i2 - 1;
        String str = this.b;
        str.getClass();
        SwiggyLynxWebView swiggyLynxWebView = this.f66020c;
        if (swiggyLynxWebView != null) {
            String strD = defpackage.w.D("globalJSBridgeHandler('", str, "')");
            swiggyLynxWebView.evaluateJavascript("javascript:try{" + strD + "}catch(error){}", new r(i3, swiggyLynxWebView, str));
        }
    }
}

package in.swiggy.android.feature.web;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import androidx.activity.d0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements ValueCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50670a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ KeyEvent.Callback f50671c;

    public /* synthetic */ c(Object obj, KeyEvent.Callback callback, int i2) {
        this.f50670a = i2;
        this.b = obj;
        this.f50671c = callback;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        int i2 = this.f50670a;
        KeyEvent.Callback callback = this.f50671c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                WebviewActivity.K0((d0) obj2, (WebviewActivity) callback, (String) obj);
                break;
            default:
                String str = (String) obj2;
                WebView webView = (WebView) callback;
                if (Intrinsics.e((String) obj, "true")) {
                    try {
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setData(Uri.parse(str));
                        Context context = webView.getContext();
                        if (context instanceof Activity) {
                            ((Activity) context).startActivityForResult(intent, 2001);
                        }
                    } catch (ActivityNotFoundException unused) {
                        return;
                    }
                }
                break;
        }
    }
}

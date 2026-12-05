package in.swiggy.android.feature.web.jsinterface;

import android.webkit.JavascriptInterface;
import in.swiggy.android.CommonAppApplication;

/* JADX INFO: loaded from: classes6.dex */
public final class c {
    @JavascriptInterface
    public final void updateConversationId(String str) {
        String str2 = CommonAppApplication.c0;
        CommonAppApplication.c0 = str;
    }
}

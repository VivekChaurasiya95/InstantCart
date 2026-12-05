package in.swiggy.android.swiggylynx.webviewclient;

import android.webkit.WebResourceRequest;
import in.swiggy.android.web.k;

/* JADX INFO: loaded from: classes.dex */
public interface b extends k {
    static /* synthetic */ void e(b bVar, boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar, int i2) {
        if ((i2 & 4) != 0) {
            webResourceRequest = null;
        }
        if ((i2 & 8) != 0) {
            eVar = null;
        }
        bVar.x0(z, z2, webResourceRequest, eVar, false);
    }

    default void B0() {
    }

    /* JADX INFO: renamed from: Q0 */
    boolean getO2();

    void b1(boolean z);

    default void i(boolean z) {
    }

    default void n1(boolean z) {
    }

    void o0(String str);

    void o1(String str);

    void x0(boolean z, boolean z2, WebResourceRequest webResourceRequest, com.swiggy.lynx.webinterface.e eVar, boolean z3);
}

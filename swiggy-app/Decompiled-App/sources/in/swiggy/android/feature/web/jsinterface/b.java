package in.swiggy.android.feature.web.jsinterface;

import android.content.Intent;
import android.net.Uri;
import android.webkit.JavascriptInterface;
import androidx.work.impl.utils.g;
import com.facebook.internal.x;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.feature.web.service.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f50673a;

    @JavascriptInterface
    public final void clearWebHistory() {
        x.E(new g(this.f50673a, 8), io.reactivex.android.schedulers.b.a());
    }

    @JavascriptInterface
    public final void handleDeeplink(@NotNull String str) {
        str.getClass();
        in.swiggy.android.base.services.uicomponent.a aVar = this.f50673a.f50677e;
        if (aVar.getActivity() != null) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            aVar.getActivity().startActivity(intent);
        }
    }

    @JavascriptInterface
    public final void openMenu() {
        this.f50673a.f50677e.getActivity().finish();
    }

    @JavascriptInterface
    public final void setStatusBarColor(@NotNull String str) {
        str.getClass();
        if (kotlin.text.x.x(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, false)) {
            x.E(new com.airbnb.lottie.e(10, this.f50673a, str), io.reactivex.android.schedulers.b.a());
        }
    }

    @JavascriptInterface
    public final void share(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        in.swiggy.android.base.services.uicomponent.a aVar = this.f50673a.f50677e;
        if (aVar.getActivity() != null) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.TEXT", str2 + "\n" + str3);
            intent.setType("text/plain");
            aVar.getActivity().startActivity(Intent.createChooser(intent, str));
        }
    }

    @JavascriptInterface
    public final void showLoader(boolean z) {
        this.f50673a.f50682j.F.U.f(z);
    }
}

package in.swiggy.android.feature.web.jsinterface;

import android.app.Activity;
import android.content.Intent;
import android.webkit.JavascriptInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.web.service.e;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f50672a;

    @JavascriptInterface
    public final void updateGameState(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        e eVar = this.f50672a;
        in.swiggy.android.base.services.uicomponent.a aVar = eVar.f50677e;
        androidx.compose.ui.unit.a.u(str, str2, str3);
        try {
            if (str3.length() > 0) {
                JSONObject jSONObject = new JSONObject(str3);
                String string = jSONObject.getString("type");
                if (x.q(string, FirebaseAnalytics.Event.SHARE, true)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                    jSONObject2.getClass();
                    eVar.K(jSONObject2);
                    return;
                }
                String strOptString = jSONObject.optString("data");
                Intent intent = new Intent();
                intent.putExtra(".gameStatus", str);
                intent.putExtra(".gameReward", str2);
                intent.putExtra(".deepLink", string);
                intent.putExtra(".deepLinkData", strOptString);
                Activity activity = aVar.getActivity();
                if (activity != null) {
                    activity.setResult(-1, intent);
                    activity.finish();
                }
            }
        } catch (Throwable th) {
            Intent intent2 = new Intent();
            intent2.putExtra(".gameStatus", str);
            intent2.putExtra(".gameReward", str2);
            intent2.putExtra(".deepLink", str3);
            Activity activity2 = aVar.getActivity();
            if (activity2 != null) {
                activity2.setResult(-1, intent2);
                activity2.finish();
            }
            w.e("GamificationJSInterface", th.getMessage());
        }
    }

    @JavascriptInterface
    public final void vibrate(long j2, Integer num) {
        this.f50672a.M(j2, num);
    }
}

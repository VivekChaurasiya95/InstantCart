package com.payu.threedsui.webivew;

import android.os.Handler;
import android.os.Looper;
import android.webkit.JavascriptInterface;
import androidx.camera.camera2.internal.i;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsui.view.activities.FallbackActivity;
import com.payu.threedsui.view.activities.d;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FallbackActivity f25309a;
    public final FallbackActivity b;

    public a(FallbackActivity fallbackActivity, FallbackActivity fallbackActivity2) {
        this.f25309a = fallbackActivity;
        this.b = fallbackActivity2;
    }

    @JavascriptInterface
    public final void convertToNative(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        if (new JSONObject(str2).getBoolean(APIConstants.HAS_SUBMIT_BUTTON)) {
            new Handler(Looper.getMainLooper()).post(new d(this.b, 1));
        }
    }

    @JavascriptInterface
    public final void onCancel(@NotNull String str) {
        str.getClass();
        FallbackActivity fallbackActivity = this.f25309a;
        if (fallbackActivity.isFinishing() || Boolean.valueOf(fallbackActivity.isDestroyed()).booleanValue()) {
            return;
        }
        fallbackActivity.runOnUiThread(new i(this, 22));
    }

    @JavascriptInterface
    public final void onFailure(String str) {
        this.f25309a.runOnUiThread(new i(23));
        throw null;
    }

    @JavascriptInterface
    public final void onPayuFailure(@NotNull String str) {
        str.getClass();
        this.f25309a.runOnUiThread(new i(23));
        throw null;
    }

    @JavascriptInterface
    public final void onSuccess(@NotNull String str) {
        str.getClass();
        this.f25309a.runOnUiThread(new i(23));
        throw null;
    }

    @JavascriptInterface
    public final void onCancel() {
        onCancel("");
    }
}

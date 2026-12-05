package d;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.appid.AppIdentifier;
import com.amazon.identity.auth.device.authorization.AuthorizationHelper;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.amazon.identity.auth.device.authorization.api.AuthorizationListener;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.endpoint.TokenVendor;
import defpackage.e;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f27346a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f27348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TokenVendor f27349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f27350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ AuthorizationListener f27351g;

    public b(Context context, Bundle bundle, Bundle bundle2, AppIdentifier appIdentifier, AuthorizationHelper authorizationHelper, AuthorizationListener authorizationListener, TokenVendor tokenVendor, String str, String str2) {
        this.f27346a = bundle;
        this.b = context;
        this.f27347c = str;
        this.f27348d = str2;
        this.f27349e = tokenVendor;
        this.f27350f = bundle2;
        this.f27351g = authorizationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f27348d;
        TokenVendor tokenVendor = this.f27349e;
        Bundle bundle = this.f27350f;
        int i2 = j.a.f87218a;
        if (Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper()) {
            e.f("authorize started on main thread");
            return;
        }
        Bundle bundle2 = this.f27346a;
        String string = bundle2.getString("code");
        boolean zIsEmpty = TextUtils.isEmpty(string);
        AuthorizationListener authorizationListener = this.f27351g;
        if (zIsEmpty) {
            authorizationListener.onError(new AuthError("Response bundle from Authorization was empty", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE));
            return;
        }
        bundle2.getString("clientId");
        String string2 = bundle2.getString(AuthorizationResponseParser.REDIRECT_URI_STATE);
        String[] stringArray = bundle2.getStringArray(AuthorizationResponseParser.SCOPE);
        bundle2.getString(AuthorizationResponseParser.RESPONSE_URL);
        Arrays.toString(stringArray);
        Context context = this.b;
        AppInfo appInfoA = AppIdentifier.a(context, this.f27347c);
        if (appInfoA == null) {
            authorizationListener.onError(new AuthError("Unable to extract AppInfo", AuthError.ERROR_TYPE.ERROR_UNKNOWN));
            return;
        }
        try {
            authorizationListener.onSuccess(tokenVendor.a(string, str, string2, stringArray, context, appInfoA, bundle));
        } catch (AuthError e2) {
            e2.getMessage();
            authorizationListener.onError(e2);
        } catch (IOException e3) {
            authorizationListener.onError(new AuthError("Failed to exchange code for token", e3, AuthError.ERROR_TYPE.ERROR_IO));
        }
    }
}

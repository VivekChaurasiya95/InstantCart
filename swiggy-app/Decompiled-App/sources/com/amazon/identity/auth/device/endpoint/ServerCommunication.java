package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.net.ConnectivityManager;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.token.RefreshAtzToken;
import f.f;
import g.m;
import g.n;
import java.io.IOException;
import java.util.Arrays;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes3.dex */
public class ServerCommunication {
    public static AuthorizationToken[] a(RefreshAtzToken refreshAtzToken, String[] strArr, Context context, AppInfo appInfo) throws AuthError, IOException {
        Arrays.toString(strArr);
        String str = appInfo.b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            a.B("Network is unavailable");
            return null;
        }
        try {
            n nVar = (n) new m(context, refreshAtzToken, appInfo).k();
            nVar.f();
            return new AuthorizationToken[]{nVar.f27473e, nVar.f27474f};
        } catch (AuthError e2) {
            if (AuthError.ERROR_TYPE.ERROR_INVALID_GRANT.equals(e2.getType())) {
                f.e(context);
            }
            throw e2;
        }
    }
}

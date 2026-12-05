package com.amazon.identity.auth.device.endpoint;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.ThirdPartyServiceHelper;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.token.AccessAtzToken;
import com.amazon.identity.auth.device.token.RefreshAtzToken;
import com.google.mlkit.common.MlKitException;
import f.d;
import f.h;
import f.i;
import g.k;
import g.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Objects;
import kotlinx.io.a;

/* JADX INFO: loaded from: classes3.dex */
public class TokenVendor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ServerCommunication f14820a = new ServerCommunication();

    public static AccessAtzToken b(RequestedScope[] requestedScopeArr, Context context) {
        if (requestedScopeArr == null || requestedScopeArr.length == 0) {
            return null;
        }
        d dVarJ = d.J(context);
        AccessAtzToken accessAtzToken = (AccessAtzToken) ((AuthorizationToken) dVarJ.g(requestedScopeArr[0].f14816e));
        if (accessAtzToken == null) {
            return null;
        }
        for (int i2 = 1; i2 < requestedScopeArr.length; i2++) {
            AuthorizationToken authorizationToken = (AuthorizationToken) dVarJ.g(requestedScopeArr[i2].f14816e);
            if (authorizationToken == null || authorizationToken.f14793a != accessAtzToken.f14793a) {
                return null;
            }
        }
        return accessAtzToken;
    }

    public static void e(String str, String[] strArr, Context context, AccessAtzToken accessAtzToken, RefreshAtzToken refreshAtzToken) {
        for (RequestedScope requestedScope : f(context, str, strArr)) {
            if (requestedScope.f14793a == -1) {
                requestedScope.f14816e = accessAtzToken.f14793a;
                requestedScope.f14817f = refreshAtzToken.f14793a;
                requestedScope.toString();
                i.J(context).f(requestedScope, context);
            } else {
                AuthorizationToken authorizationToken = (AuthorizationToken) d.J(context).g(requestedScope.f14816e);
                if (authorizationToken != null) {
                    authorizationToken.a(context);
                }
                requestedScope.f14816e = accessAtzToken.f14793a;
                refreshAtzToken.getClass();
                AuthorizationToken authorizationToken2 = (AuthorizationToken) d.J(context).g(requestedScope.f14817f);
                if (authorizationToken2 != null) {
                    authorizationToken2.a(context);
                }
                requestedScope.f14817f = refreshAtzToken.f14793a;
                requestedScope.toString();
                requestedScope.f(context);
            }
        }
    }

    public static RequestedScope[] f(Context context, String str, String[] strArr) {
        int length = strArr.length;
        RequestedScope[] requestedScopeArr = new RequestedScope[length];
        for (int i2 = 0; i2 < length; i2++) {
            i iVarJ = i.J(context);
            String str2 = strArr[i2];
            iVarJ.getClass();
            String[] strArr2 = RequestedScope.f14813g;
            RequestedScope requestedScope = (RequestedScope) iVarJ.o(new String[]{strArr2[1], strArr2[2], strArr2[3]}, new String[]{str2, str, null});
            if (requestedScope != null) {
                requestedScopeArr[i2] = requestedScope;
            } else {
                Objects.toString(requestedScope);
                requestedScopeArr[i2] = new RequestedScope(strArr[i2], str, null);
            }
        }
        return requestedScopeArr;
    }

    public final Bundle a(String str, String str2, String str3, String[] strArr, Context context, AppInfo appInfo, Bundle bundle) throws AuthError, IOException {
        if (strArr == null || strArr.length == 0) {
            throw new AuthError("No scopes provided in parameters", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
        }
        this.f14820a.getClass();
        Arrays.toString(strArr);
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            a.B("Network is unavailable");
            return null;
        }
        l lVar = (l) new k(str, str2, str3, appInfo, context).k();
        lVar.f();
        AccessAtzToken accessAtzToken = lVar.f27473e;
        AuthorizationToken[] authorizationTokenArr = {accessAtzToken, lVar.f27474f};
        if (accessAtzToken == null) {
            throw new AuthError("Access Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        if (d.J(context).f(accessAtzToken, context) == -1) {
            throw new AuthError("Unable to insert " + coil3.svg.internal.a.e(accessAtzToken.f14808g) + " token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
        }
        RefreshAtzToken refreshAtzToken = (RefreshAtzToken) authorizationTokenArr[1];
        if (refreshAtzToken == null) {
            throw new AuthError("Refresh Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        if (d.J(context).f(refreshAtzToken, context) == -1) {
            throw new AuthError("Unable to insert " + coil3.svg.internal.a.e(refreshAtzToken.f14808g) + " token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
        }
        e(appInfo.b, strArr, context, accessAtzToken, refreshAtzToken);
        Bundle bundle2 = new Bundle();
        bundle2.putString(AuthzConstants.BUNDLE_KEY.AUTHORIZE.val, "authorized");
        if (bundle.getBoolean("com.amazon.identity.auth.device.authorization.returnAccessToken")) {
            bundle2.putString(AuthzConstants.BUNDLE_KEY.TOKEN.val, accessAtzToken.f14804c);
        }
        return bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004d  */
    public final String c(Context context, String[] strArr, AppInfo appInfo, Bundle bundle) {
        RefreshAtzToken refreshAtzToken;
        AuthorizationToken authorizationToken;
        boolean z;
        String str = appInfo.b;
        Arrays.toString(strArr);
        RequestedScope[] requestedScopeArrF = f(context, appInfo.b, strArr);
        AccessAtzToken accessAtzTokenB = b(requestedScopeArrF, context);
        boolean zF = false;
        if (requestedScopeArrF.length == 0) {
            refreshAtzToken = null;
            break;
        }
        d dVarJ = d.J(context);
        refreshAtzToken = (RefreshAtzToken) ((AuthorizationToken) dVarJ.g(requestedScopeArrF[0].f14817f));
        if (refreshAtzToken == null) {
            refreshAtzToken = null;
            break;
        }
        for (int i2 = 1; i2 < requestedScopeArrF.length; i2++) {
            AuthorizationToken authorizationToken2 = (AuthorizationToken) dVarJ.g(requestedScopeArrF[i2].f14817f);
            if (authorizationToken2 == null || authorizationToken2.f14793a != refreshAtzToken.f14793a) {
                refreshAtzToken = null;
                break;
            }
        }
        int i3 = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
        if (bundle != null) {
            i3 = bundle.getInt(AuthzConstants.BUNDLE_KEY.MINIMUM_TOKEN_LIFETIME.val, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        }
        if (accessAtzTokenB != null && accessAtzTokenB.f14806e.getTime() - Calendar.getInstance().getTimeInMillis() >= ((long) i3) * 1000) {
            return accessAtzTokenB.f14804c;
        }
        Objects.toString(accessAtzTokenB);
        if (refreshAtzToken != null) {
            try {
                if (strArr.length == 0) {
                    ThirdPartyServiceHelper.unbind(context);
                    return null;
                }
                this.f14820a.getClass();
                AuthorizationToken[] authorizationTokenArrA = ServerCommunication.a(refreshAtzToken, strArr, context, appInfo);
                authorizationToken = authorizationTokenArrA[0];
                AuthorizationToken authorizationToken3 = authorizationTokenArrA[1];
                if (authorizationToken3 != null) {
                    authorizationToken3.f14793a = refreshAtzToken.f14793a;
                    if (!authorizationToken3.f(context)) {
                        throw new IOException("Updating token failed unexpectedly!");
                    }
                    refreshAtzToken = (RefreshAtzToken) authorizationTokenArrA[1];
                }
                if (authorizationToken != null) {
                    Objects.toString(accessAtzTokenB);
                    if (accessAtzTokenB != null) {
                        authorizationToken.f14793a = accessAtzTokenB.f14793a;
                        z = false;
                    } else {
                        z = true;
                    }
                    h.J(context).j();
                    if (authorizationToken.f14793a != -1) {
                        zF = authorizationToken.f(context);
                    } else if (d.J(context).f(authorizationToken, context) != -1) {
                        zF = true;
                    }
                    if (!zF) {
                        throw new IOException("Updating token failed unexpectedly!");
                    }
                    if (z) {
                        e(appInfo.b, strArr, context, (AccessAtzToken) authorizationToken, refreshAtzToken);
                    }
                }
            } catch (Throwable th) {
                ThirdPartyServiceHelper.unbind(context);
                throw th;
            }
        } else {
            authorizationToken = null;
        }
        ThirdPartyServiceHelper.unbind(context);
        if (authorizationToken != null) {
            return authorizationToken.f14804c;
        }
        return null;
    }

    public final void d(Context context, AppInfo appInfo) throws AuthError, IOException {
        AccessAtzToken accessAtzTokenB;
        ArrayList arrayListI = i.J(context).i(null, null);
        if (arrayListI.isEmpty() || (accessAtzTokenB = b((RequestedScope[]) arrayListI.toArray(new RequestedScope[arrayListI.size()]), context)) == null) {
            return;
        }
        g.i iVar = new g.i(context, appInfo, accessAtzTokenB.f14804c);
        this.f14820a.getClass();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            a.B("Network is unavailable");
            return;
        }
        g.a aVar = (g.a) iVar.k();
        aVar.f();
    }
}

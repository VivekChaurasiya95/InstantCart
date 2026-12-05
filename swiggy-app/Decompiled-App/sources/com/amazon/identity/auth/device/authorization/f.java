package com.amazon.identity.auth.device.authorization;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.authorization.api.AuthzConstants;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.Profile;
import com.amazon.identity.auth.device.endpoint.ServerCommunication;
import com.amazon.identity.auth.device.shared.APIListener;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements APIListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f14770a;
    public final /* synthetic */ Bundle b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ APIListener f14771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppInfo f14772d;

    public f(Context context, Bundle bundle, APIListener aPIListener, AppInfo appInfo) {
        this.f14770a = context;
        this.b = bundle;
        this.f14771c = aPIListener;
        this.f14772d = appInfo;
    }

    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public final void onError(AuthError authError) {
        this.f14771c.onError(authError);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Code duplicated, block: B:20:0x0078  */
    @Override // com.amazon.identity.auth.device.shared.APIListener, com.amazon.identity.auth.device.api.Listener
    public final void onSuccess(Bundle bundle) {
        Bundle bundleG;
        String string = bundle.getString(AuthzConstants.BUNDLE_KEY.TOKEN.val);
        boolean zIsEmpty = TextUtils.isEmpty(string);
        Bundle bundle2 = this.b;
        APIListener aPIListener = this.f14771c;
        Context context = this.f14770a;
        if (zIsEmpty) {
            f.h.J(context).j();
            if (ProfileHelper.a(bundle2)) {
                aPIListener.onError(new AuthError("Profile request not valid for authorized scopes", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM));
                return;
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val, null);
            aPIListener.onSuccess(bundle3);
            return;
        }
        AppInfo appInfo = this.f14772d;
        String str = appInfo.b;
        ServerCommunication serverCommunication = ProfileHelper.f14746a;
        f.h hVarJ = f.h.J(context);
        hVarJ.getClass();
        Profile profile = (Profile) hVarJ.o(new String[]{"AppId"}, new String[]{str});
        if (profile == null) {
            bundleG = null;
        } else {
            Date date = profile.f14812d;
            if (date != null ? date.before(Calendar.getInstance().getTime()) : true) {
                bundleG = null;
            } else {
                try {
                    bundleG = profile.g();
                } catch (AuthError unused) {
                    bundleG = null;
                }
            }
        }
        if (bundleG != null) {
            ServerCommunication serverCommunication2 = ProfileHelper.f14746a;
            bundleG.toString();
            Bundle bundle4 = new Bundle();
            bundle4.putBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val, bundleG);
            aPIListener.onSuccess(bundle4);
            return;
        }
        try {
            JSONObject jSONObjectA = ProfileHelper.a(context, bundle2, appInfo, string);
            Bundle bundleA = ProfileHelper.a(jSONObjectA);
            Bundle bundle5 = new Bundle();
            bundle5.putBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val, bundleA);
            aPIListener.onSuccess(bundle5);
            ProfileHelper.a(context, appInfo.b, jSONObjectA);
        } catch (AuthError e2) {
            if (AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM.equals(e2.getType())) {
                ServerCommunication serverCommunication3 = ProfileHelper.f14746a;
                e2.getMessage();
                if (ProfileHelper.a(bundle2)) {
                    aPIListener.onError(e2);
                    return;
                }
                Bundle bundle6 = new Bundle();
                bundle6.putBundle(AuthzConstants.BUNDLE_KEY.PROFILE.val, null);
                aPIListener.onSuccess(bundle6);
                return;
            }
            if (AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN.equals(e2.getType())) {
                ServerCommunication serverCommunication4 = ProfileHelper.f14746a;
                f.f.e(context);
                aPIListener.onError(e2);
            } else {
                ServerCommunication serverCommunication5 = ProfileHelper.f14746a;
                e2.getMessage();
                aPIListener.onError(e2);
            }
        } catch (IOException e3) {
            ServerCommunication serverCommunication6 = ProfileHelper.f14746a;
            e3.getMessage();
            aPIListener.onError(new AuthError(e3.getMessage(), AuthError.ERROR_TYPE.ERROR_IO));
        } catch (JSONException e4) {
            ServerCommunication serverCommunication7 = ProfileHelper.f14746a;
            e4.getMessage();
            aPIListener.onError(new AuthError(e4.getMessage(), AuthError.ERROR_TYPE.ERROR_JSON));
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.amazon.identity.auth.device.shared.APIListener
    public final void onError(AuthError authError) {
        this.f14771c.onError(authError);
    }
}

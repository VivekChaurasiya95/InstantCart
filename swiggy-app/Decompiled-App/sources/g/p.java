package g;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.SDKInfo;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import defpackage.w;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public JSONObject f27477d;

    @Override // g.a
    public final void c(JSONObject jSONObject) {
        this.f27477d = jSONObject;
    }

    @Override // g.a
    public final String d() {
        return SDKInfo.VERSION;
    }

    @Override // g.a
    public final JSONObject e(JSONObject jSONObject) {
        return jSONObject;
    }

    @Override // g.a
    public final void h(JSONObject jSONObject) throws AuthError {
        String string;
        try {
            string = jSONObject.getString("error");
            try {
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                String string2 = jSONObject.getString(AuthorizationResponseParser.ERROR_DESCRIPTION);
                if ("insufficient_scope".equals(string)) {
                    jSONObject.toString();
                    throw new AuthError("Profile request not valid for authorized scopes", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
                }
                if (!"invalid_token".equals(string) && (!"invalid_request".equals(string) || TextUtils.isEmpty(string2) || !string2.contains("access_token"))) {
                    jSONObject.toString();
                    throw new AuthError("Server error doing authorization exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                }
                jSONObject.toString();
                throw new AuthError("Invalid Token in exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
            } catch (JSONException unused) {
                if (!TextUtils.isEmpty(string)) {
                    throw new AuthError(w.k("Server Error : ", string), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                }
            }
        } catch (JSONException unused2) {
            string = null;
        }
    }
}

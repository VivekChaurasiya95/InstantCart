package g;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.SDKInfo;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import com.amazon.identity.auth.device.token.AccessAtzToken;
import com.amazon.identity.auth.device.token.RefreshAtzToken;
import defpackage.w;
import java.util.Date;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class n extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f27472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AccessAtzToken f27473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RefreshAtzToken f27474f;

    public n(androidx.compose.foundation.lazy.staggeredgrid.j jVar, String str) {
        super(jVar);
        this.f27474f = null;
        this.f27472d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [g.n] */
    /* JADX WARN: Type inference failed for: r11v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r11v5, types: [com.amazon.identity.auth.device.token.RefreshAtzToken] */
    @Override // g.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(JSONObject jSONObject) throws AuthError {
        long j2;
        try {
            if (!jSONObject.has("access_token")) {
                throw new AuthError("JSON response did not contain an AccessAtzToken", AuthError.ERROR_TYPE.ERROR_JSON);
            }
            String string = jSONObject.getString("access_token");
            try {
                if (jSONObject.has("token_expires_in")) {
                    j2 = jSONObject.getLong("token_expires_in");
                } else {
                    j2 = jSONObject.has("expires_in") ? jSONObject.getLong("expires_in") : 0L;
                }
            } catch (JSONException unused) {
            }
            Date date = new Date();
            this.f27473e = new AccessAtzToken(this.f27472d, string, date, new Date(date.getTime() + (j2 * 1000)), 1);
            jSONObject = j(jSONObject);
            this.f27474f = jSONObject;
        } catch (JSONException unused2) {
            throw new AuthError("Error reading JSON response", AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }

    @Override // g.a
    public final String d() {
        return SDKInfo.VERSION;
    }

    @Override // g.a
    public final JSONObject e(JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject("response");
        } catch (JSONException unused) {
            return jSONObject;
        }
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
                if ("invalid_grant".equals(string) || "unsupported_grant_type".equals(string)) {
                    jSONObject.toString();
                    throw new AuthError("Invalid source authorization in exchange." + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_GRANT);
                }
                if (i(string, string2)) {
                    Objects.toString(jSONObject);
                    throw new AuthError("Invalid Token in exchange." + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
                }
                if ("invalid_client".equals(string)) {
                    jSONObject.toString();
                    throw new AuthError("Invalid Client. ApiKey is invalid " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_CLIENT);
                }
                if ("invalid_scope".equals(string) || "insufficient_scope".equals(string)) {
                    jSONObject.toString();
                    throw new AuthError("Invalid Scope. Authorization not valid for the requested scopes " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_SCOPE);
                }
                if ("unauthorized_client".equals(string)) {
                    jSONObject.toString();
                    throw new AuthError("Unauthorized Client.  The authenticated client is not authorized to use this authorization grant type. " + jSONObject, AuthError.ERROR_TYPE.ERROR_UNAUTHORIZED_CLIENT);
                }
                jSONObject.toString();
                throw new AuthError("Server error doing authorization exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            } catch (JSONException unused) {
                if (!TextUtils.isEmpty(string)) {
                    throw new AuthError(w.k("Server Error : ", string), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
                }
            }
        } catch (JSONException unused2) {
            string = null;
        }
    }

    public boolean i(String str, String str2) {
        if ("invalid_token".equals(str)) {
            return true;
        }
        return "invalid_request".equals(str) && !TextUtils.isEmpty(str2) && str2.contains("access_token");
    }

    public RefreshAtzToken j(JSONObject jSONObject) throws AuthError {
        try {
            if (!jSONObject.has("refresh_token")) {
                return null;
            }
            String string = jSONObject.getString("refresh_token");
            String str = this.f27472d;
            Date date = new Date();
            return new RefreshAtzToken(str, string, date, date, 2);
        } catch (JSONException unused) {
            throw new AuthError("Error reading JSON response", AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }
}

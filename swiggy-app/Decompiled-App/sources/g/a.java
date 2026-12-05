package g;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import defpackage.w;
import java.io.IOException;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27449a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f27450c;

    public a(androidx.compose.foundation.lazy.staggeredgrid.j jVar) {
        this.b = jVar.f4173a;
        this.f27449a = (String) jVar.b;
        this.f27450c = (HashMap) jVar.f4174c;
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject(this.f27449a);
        JSONObject jSONObjectE = e(jSONObject);
        try {
            jSONObject.getString(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID);
        } catch (JSONException unused) {
        }
        return jSONObjectE;
    }

    public final void b(String str) throws AuthError {
        throw new AuthError("Server Error : ".concat(w.n("Error code: ", str, " Server response: ", this.f27449a)), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
    }

    public abstract void c(JSONObject jSONObject);

    public String d() {
        return "3.5.9";
    }

    public JSONObject e(JSONObject jSONObject) {
        return jSONObject.getJSONObject("response");
    }

    public final void f() throws AuthError {
        try {
            if (this.b >= 500) {
            }
            JSONObject jSONObjectA = a();
            h(jSONObjectA);
            c(jSONObjectA);
            g(jSONObjectA);
        } catch (IOException e2) {
            e2.toString();
            throw new AuthError(e2.getMessage(), e2, AuthError.ERROR_TYPE.ERROR_COM);
        } catch (JSONException e3) {
            String str = this.f27449a;
            if (!TextUtils.isEmpty(str) && str.contains("!DOCTYPE html")) {
                throw new AuthError("Server sending back default error page - BAD request", e3, AuthError.ERROR_TYPE.ERROR_JSON);
            }
            e3.toString();
            throw new AuthError(e3.getMessage(), e3, AuthError.ERROR_TYPE.ERROR_JSON);
        }
    }

    public final void g(JSONObject jSONObject) throws AuthError {
        String str = null;
        try {
            String string = jSONObject.getString("force_update");
            if (string != null) {
                try {
                    if (string.equals("1")) {
                        throw new AuthError("Server denied request, requested Force Update ver:".concat(d()), null, AuthError.ERROR_TYPE.ERROR_FORCE_UPDATE);
                    }
                } catch (JSONException e2) {
                    e = e2;
                    str = string;
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    e.toString();
                    throw new AuthError(e.getMessage(), e, AuthError.ERROR_TYPE.ERROR_JSON);
                }
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }

    public void h(JSONObject jSONObject) throws AuthError {
        JSONObject jSONObject2 = null;
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject("error");
            try {
                String string = jSONObject3.getString("code");
                if ("ServerError".equalsIgnoreCase(string)) {
                    if (jSONObject3.getString("message").startsWith("INVALID_TOKEN")) {
                        throw new AuthError("Invalid Exchange parameter - SERVER_ERROR.", AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
                    }
                    b(string);
                    throw null;
                }
                if ("InvalidSourceToken".equalsIgnoreCase(string)) {
                    throw new AuthError("Invalid Source Token in exchange parameter", AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
                }
                if ("InvalidToken".equals(string)) {
                    throw new AuthError("Token used is invalid.", AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
                }
                int i2 = this.b;
                if (i2 < 500 || i2 >= 600) {
                    b(string);
                    throw null;
                }
                b("500 error (status=" + i2 + ")" + string);
                throw null;
            } catch (JSONException e2) {
                e = e2;
                jSONObject2 = jSONObject3;
                if (jSONObject2 != null) {
                    throw new AuthError("JSON exception parsing json error response:", e, AuthError.ERROR_TYPE.ERROR_JSON);
                }
            }
        } catch (JSONException e3) {
            e = e3;
        }
    }
}

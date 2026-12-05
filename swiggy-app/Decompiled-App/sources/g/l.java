package g;

import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.token.RefreshAtzToken;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends n {
    @Override // g.n
    public final boolean i(String str, String str2) {
        return false;
    }

    @Override // g.n
    public final RefreshAtzToken j(JSONObject jSONObject) throws AuthError {
        RefreshAtzToken refreshAtzTokenJ = super.j(jSONObject);
        if (refreshAtzTokenJ != null) {
            return refreshAtzTokenJ;
        }
        throw new AuthError("JSON response did not contain an AccessAtzToken", AuthError.ERROR_TYPE.ERROR_JSON);
    }
}

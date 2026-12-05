package g;

import android.util.Pair;
import com.amazon.identity.auth.device.AuthError;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b extends e {
    @Override // g.e
    public final ArrayList m() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Pair(Constants.Network.CONTENT_TYPE_HEADER, "application/json"));
        return arrayList;
    }

    @Override // g.e
    public final String p() throws AuthError {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Pair pair : this.f27454d) {
                jSONObject.put((String) pair.first, pair.second);
            }
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (JSONException e2) {
            throw new AuthError("Received JSONException while building request", e2, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }
}

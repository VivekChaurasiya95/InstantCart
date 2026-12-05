package in.juspay.hypersdk.core;

import androidx.annotation.Keep;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CallbackHandler implements InvocationHandler {
    private final InflateJSON infl;
    private final JSONObject obj;

    public CallbackHandler(InflateJSON inflateJSON, JSONObject jSONObject) {
        this.obj = jSONObject;
        this.infl = inflateJSON;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            String name = method.getName();
            if (!this.obj.has(name)) {
                return method.invoke(this, objArr);
            }
            this.infl.putInState("proxy", obj);
            this.infl.putInState(FirebaseAnalytics.Param.METHOD, method);
            this.infl.putInState("args", objArr);
            return this.infl.runProps(this.obj, name, obj);
        } catch (Throwable th) {
            this.infl.getDUI().getLogger().e("ERROR", "error in callback handler" + th.getMessage());
            return new Object();
        }
    }
}

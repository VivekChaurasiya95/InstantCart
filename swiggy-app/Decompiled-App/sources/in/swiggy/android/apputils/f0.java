package in.swiggy.android.apputils;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Lazy f30325a = LazyKt.lazy(new in.swiggy.android.accounts.servicelines.o(27));

    public static e0 a(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("toing_price_comparison_config");
        Lazy lazy = f30325a;
        if (value == null) {
            return (e0) lazy.getF87262a();
        }
        return StringsKt.T(value) ? (e0) lazy.getF87262a() : b(value, (e0) lazy.getF87262a());
    }

    public static e0 b(String str, e0 e0Var) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("strip_flip_max_count", e0Var.f30322a);
            if (iOptInt < 0) {
                iOptInt = 0;
            }
            String strOptString = jSONObject.optString("tooltip_image_asset", e0Var.b);
            strOptString.getClass();
            failure = new e0(iOptInt, strOptString, jSONObject.optInt("tooltip_max_lifetime_shows", e0Var.f30323c));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = e0Var;
        if (!(failure instanceof Result.Failure)) {
            obj = failure;
        }
        return (e0) obj;
    }
}

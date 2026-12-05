package in.swiggy.android.partialcart;

import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.Map;
import kotlin.Result;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final kotlinx.serialization.json.r f61710a = kotlinx.serialization.json.s.a(new in.swiggy.android.mxn.feature.reels.analytics.a(28));

    public static u a(IFeatureFlags iFeatureFlags, String str) {
        String value;
        Object failure;
        iFeatureFlags.getClass();
        if (str == null || str.length() == 0 || (value = iFeatureFlags.getValue("android_collection_exit_dialog_config")) == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            kotlinx.serialization.json.r rVar = f61710a;
            rVar.getClass();
            failure = (u) ((Map) rVar.b(value, new r0(z1.f88597a, u.Companion.serializer()))).get(str);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            LogInstrumentation.e("CollectionExitConfig", "Failed to parse WP config: " + thA.getMessage());
        }
        return (u) (failure instanceof Result.Failure ? null : failure);
    }
}

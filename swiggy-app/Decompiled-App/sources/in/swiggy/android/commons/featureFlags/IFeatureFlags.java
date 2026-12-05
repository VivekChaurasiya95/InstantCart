package in.swiggy.android.commons.featureFlags;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H¦@¢\u0006\u0004\b\b\u0010\tJ$\u0010\f\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\nH¦@¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "", "", PayU3DS2Constants.KEY, "getValue", "(Ljava/lang/String;)Ljava/lang/String;", "value", "", "setValue", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "map", "setValues", "(Ljava/util/Map;Lkotlin/coroutines/d;)Ljava/lang/Object;", "init", "()V", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IFeatureFlags {
    String getValue(@NotNull String key);

    void init();

    Object setValue(@NotNull String str, @NotNull String str2, @NotNull d<? super Unit> dVar);

    Object setValues(@NotNull Map<String, String> map, @NotNull d<? super Unit> dVar);
}

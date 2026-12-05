package in.swiggy.android.commons.featureFlags;

import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H&J\u001c\u0010\t\u001a\u00020\u00072\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000bH&J\u0012\u0010\f\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0003H&¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lin/swiggy/android/commons/featureFlags/IFeatureFlagStorage;", "", "getValue", "", PayU3DS2Constants.KEY, "defaultValue", "setValue", "", "value", "setValues", "map", "", "validateKillSwitch", "", "commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IFeatureFlagStorage {
    String getValue(@NotNull String key, @NotNull String defaultValue);

    void setValue(@NotNull String key, @NotNull String value);

    void setValues(@NotNull Map<String, String> map);

    boolean validateKillSwitch(String value);
}

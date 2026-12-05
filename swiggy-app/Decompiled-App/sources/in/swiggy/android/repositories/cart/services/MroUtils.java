package in.swiggy.android.repositories.cart.services;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0011\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\r¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroUtils;", "", "featureFlags", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "<init>", "(Lin/swiggy/android/commons/featureFlags/IFeatureFlags;)V", "mroConfig", "Lin/swiggy/android/repositories/cart/services/MroConfig;", "getMroConfig", "()Lin/swiggy/android/repositories/cart/services/MroConfig;", "mroXp", "", "getMroXp", "()Z", "isMroXpEnabled", "xpValue", "", "isFoodMultiCartEnabled", "isPrefetchEnabledForGlobalScope", "Companion", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MroUtils {

    @NotNull
    private static final String ANDROID_MRO_CONFIG = "android_mro_config";

    @NotNull
    private static final String ANDROID_MRO_CONFIG_DEFAULT = "{\"android_food_multi_cart_enabled\":false,\"mro_scope_prefetch_enabled\":false}";

    @NotNull
    private static final String TAG = "MroUtils";

    @NotNull
    private static final String XP_ENABLE_CART_UPDATE_MRO_PREFETCH = "app_mro";

    @NotNull
    private static final String XP_ENABLE_CART_UPDATE_MRO_PREFETCH_DEFAULT = "control";

    @NotNull
    private static final String XP_ENABLE_CART_UPDATE_MRO_PREFETCH_VALUE = "mro";

    @NotNull
    private final IFeatureFlags featureFlags;

    public MroUtils(@NotNull IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.featureFlags = iFeatureFlags;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    private final MroConfig getMroConfig() {
        String value = this.featureFlags.getValue(ANDROID_MRO_CONFIG);
        if (value == null) {
            value = ANDROID_MRO_CONFIG_DEFAULT;
        } else {
            if (StringsKt.T(value)) {
                value = null;
            }
            if (value == null) {
                value = ANDROID_MRO_CONFIG_DEFAULT;
            }
        }
        try {
            r rVar = t.f32023a;
            rVar.getClass();
            return (MroConfig) rVar.b(value, MroConfig.INSTANCE.serializer());
        } catch (Exception e2) {
            w.l(TAG, e2);
            return new MroConfig(false, false, 3, (DefaultConstructorMarker) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    private final boolean getMroXp() {
        String value = this.featureFlags.getValue(XP_ENABLE_CART_UPDATE_MRO_PREFETCH);
        if (value == null) {
            value = XP_ENABLE_CART_UPDATE_MRO_PREFETCH_DEFAULT;
        } else {
            if (StringsKt.T(value)) {
                value = null;
            }
            if (value == null) {
                value = XP_ENABLE_CART_UPDATE_MRO_PREFETCH_DEFAULT;
            }
        }
        return isMroXpEnabled(StringsKt.u0(value).toString());
    }

    private final boolean isMroXpEnabled(String xpValue) {
        return Intrinsics.e(xpValue, "mro");
    }

    public final boolean isFoodMultiCartEnabled() {
        return getMroConfig().isFoodMultiCartEnabled() && getMroXp();
    }

    public final boolean isPrefetchEnabledForGlobalScope() {
        return getMroConfig().isPrefetchEnabledForGlobalScope();
    }
}

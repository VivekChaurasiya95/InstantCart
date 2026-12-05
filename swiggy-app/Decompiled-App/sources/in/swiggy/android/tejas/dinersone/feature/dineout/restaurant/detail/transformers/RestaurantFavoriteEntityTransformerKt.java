package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.presentation.dinersone.v1.DineoutEntityLottie;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.RxLottieType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"mapLottieType", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/RxLottieType;", "type", "Lcom/swiggy/presentation/dinersone/v1/DineoutEntityLottie$LottieType;", "tejas"}, k = 2, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantFavoriteEntityTransformerKt {
    @NotNull
    public static final RxLottieType mapLottieType(@NotNull DineoutEntityLottie.LottieType lottieType) {
        lottieType.getClass();
        if (Intrinsics.e(lottieType, DineoutEntityLottie.LottieType.LOTTIE_TYPE_SHARE.INSTANCE)) {
            return RxLottieType.LOTTIE_TYPE_SHARE;
        }
        if (Intrinsics.e(lottieType, DineoutEntityLottie.LottieType.LOTTIE_TYPE_FAVOURITE.INSTANCE)) {
            return RxLottieType.LOTTIE_TYPE_FAVOURITE;
        }
        return Intrinsics.e(lottieType, DineoutEntityLottie.LottieType.LOTTIE_TYPE_NON_FAVOURITE.INSTANCE) ? RxLottieType.LOTTIE_TYPE_NON_FAVOURITE : RxLottieType.LOTTIE_TYPE_INVALID;
    }
}

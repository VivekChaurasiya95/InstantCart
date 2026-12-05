package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.detail.transformers;

import com.swiggy.presentation.dinersone.v1.DineoutEntityLottie;
import com.swiggy.presentation.dinersone.v1.FavouriteEntity;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.FavouriteData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/detail/transformers/RestaurantFavoriteEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/FavouriteEntity;)Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/FavouriteData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantFavoriteEntityTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public FavouriteData transform(@NotNull FavouriteEntity t) {
        List<DineoutEntityLottie.Lottie> lotte_files;
        t.getClass();
        if (Intrinsics.e(t, new FavouriteEntity(null, false, null, null, 15, null))) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DineoutEntityLottie entity_lotte = t.getEntity_lotte();
        if (entity_lotte != null && (lotte_files = entity_lotte.getLotte_files()) != null) {
            for (DineoutEntityLottie.Lottie lottie : lotte_files) {
                linkedHashMap.put(RestaurantFavoriteEntityTransformerKt.mapLottieType(lottie.getType()), lottie.getLotte());
            }
        }
        boolean is_favourite = t.getIs_favourite();
        DineoutEntityLottie entity_lotte2 = t.getEntity_lotte();
        int frequency_capping = entity_lotte2 != null ? entity_lotte2.getFrequency_capping() : 0;
        DineoutEntityLottie entity_lotte3 = t.getEntity_lotte();
        String image = entity_lotte3 != null ? entity_lotte3.getImage() : null;
        if (image == null) {
            image = "";
        }
        return new FavouriteData(is_favourite, frequency_capping, image, linkedHashMap);
    }
}

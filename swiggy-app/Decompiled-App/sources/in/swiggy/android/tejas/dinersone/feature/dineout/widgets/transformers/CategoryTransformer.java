package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.presentation.food.v2.Category;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.CategoryType;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VegClassifier;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/CategoryTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/Category;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "<init>", "()V", "Lcom/swiggy/presentation/food/v2/Category$CategoryType;", "category", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;", "mapCategoryType", "(Lcom/swiggy/presentation/food/v2/Category$CategoryType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/CategoryType;", "Lcom/swiggy/presentation/food/v2/VegClassifier;", "vegClassifier", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VegClassifier;", "mapVegClassifier", "(Lcom/swiggy/presentation/food/v2/VegClassifier;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VegClassifier;", "t", "transform", "(Lcom/swiggy/presentation/food/v2/Category;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Category;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryTransformer implements c {
    private final CategoryType mapCategoryType(Category.CategoryType category) {
        if (Intrinsics.e(category, Category.CategoryType.CATEGORY_TYPE_FOOD.INSTANCE)) {
            return CategoryType.CATEGORY_TYPE_FOOD;
        }
        return Intrinsics.e(category, Category.CategoryType.CATEGORY_TYPE_DINECASH_OFFER.INSTANCE) ? CategoryType.CATEGORY_TYPE_DINECASH_OFFER : CategoryType.CATEGORY_TYPE_INVALID;
    }

    private final VegClassifier mapVegClassifier(com.swiggy.presentation.food.v2.VegClassifier vegClassifier) {
        if (Intrinsics.e(vegClassifier, com.swiggy.presentation.food.v2.VegClassifier.VEG_CLASSIFIER_PURE_VEG.INSTANCE)) {
            return VegClassifier.VEG_CLASSIFIER_PURE_VEG;
        }
        if (Intrinsics.e(vegClassifier, com.swiggy.presentation.food.v2.VegClassifier.VEG_CLASSIFIER_PURE_NONVEG.INSTANCE)) {
            return VegClassifier.VEG_CLASSIFIER_PURE_NONVEG;
        }
        return Intrinsics.e(vegClassifier, com.swiggy.presentation.food.v2.VegClassifier.VEG_CLASSIFIER_NOT_APPLICABLE.INSTANCE) ? VegClassifier.VEG_CLASSIFIER_NOT_APPLICABLE : VegClassifier.VEG_CLASSIFIER_INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category transform(@NotNull Category t) {
        t.getClass();
        if (Intrinsics.e(t, new Category(null, null, null, 7, null))) {
            return null;
        }
        return new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Category(mapCategoryType(t.getType()), mapVegClassifier(t.getVeg_classifier()));
    }
}

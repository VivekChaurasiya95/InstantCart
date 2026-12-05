package in.swiggy.android.tejas.feature.menu.reviews.transformer;

import com.swiggy.presentation.food.v2.ReviewsSummary;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        ReviewsSummary reviewsSummary = (ReviewsSummary) obj;
        reviewsSummary.getClass();
        if (Intrinsics.e(reviewsSummary, new ReviewsSummary(0, null, null, false, null, 31, null))) {
            return null;
        }
        return new ReviewSummary(Integer.valueOf(reviewsSummary.getReview_count()), reviewsSummary.getSummary_title(), reviewsSummary.getSummary_text(), Boolean.valueOf(reviewsSummary.getDisable_rating()));
    }
}

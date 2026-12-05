package in.swiggy.android.tejas.feature.restaurant.transformer;

import com.swiggy.gandalf.widgets.v2.CategoryBenefitTracker;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CategoryBenefitTracker categoryBenefitTracker = (CategoryBenefitTracker) obj;
        categoryBenefitTracker.getClass();
        if (categoryBenefitTracker.equals(new CategoryBenefitTracker(null, null, 0, 0, null, null, null, null, null, 511, null))) {
            return null;
        }
        String benefit_name = categoryBenefitTracker.getBenefit_name();
        String category_name = categoryBenefitTracker.getCategory_name();
        int total_benefit_count = categoryBenefitTracker.getTotal_benefit_count();
        int remaining_benefit_count = categoryBenefitTracker.getRemaining_benefit_count();
        String tracker_color = categoryBenefitTracker.getTracker_color();
        return new in.swiggy.android.tejas.feature.restaurant.model.l(total_benefit_count, remaining_benefit_count, category_name, benefit_name, categoryBenefitTracker.getTracker_start_color(), categoryBenefitTracker.getTracker_end_color(), tracker_color);
    }
}

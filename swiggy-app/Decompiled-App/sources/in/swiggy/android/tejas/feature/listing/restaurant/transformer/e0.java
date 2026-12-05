package in.swiggy.android.tejas.feature.listing.restaurant.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.presentation.food.v2.DiscountInfo;
import com.swiggy.presentation.food.v2.NudgeBanner;
import com.swiggy.presentation.food.v2.NudgeBannerStyling;
import com.swiggy.presentation.food.v2.NudgeTagInfo;
import com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeBannerStyling;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuNudgeTagInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e0 implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c movComputationTypeTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.dish.transformer.m nudgeBannerStylingTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.dish.transformer.n nudgeTagInfoTransformer;

    public e0(in.swiggy.android.tejas.feature.listing.dish.transformer.n nVar, in.swiggy.android.tejas.feature.listing.dish.transformer.m mVar, d0 d0Var) {
        this.nudgeTagInfoTransformer = nVar;
        this.nudgeBannerStylingTransformer = mVar;
        this.movComputationTypeTransformer = d0Var;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        NudgeBanner nudgeBanner = (NudgeBanner) obj;
        nudgeBanner.getClass();
        double min_value = nudgeBanner.getMin_value();
        double max_value = nudgeBanner.getMax_value();
        int priority = nudgeBanner.getPriority();
        String coupon_code = nudgeBanner.getCoupon_code();
        String locked_message = nudgeBanner.getLocked_message();
        String unlocked_message = nudgeBanner.getUnlocked_message();
        in.swiggy.android.tejas.feature.listing.dish.transformer.n nVar = this.nudgeTagInfoTransformer;
        NudgeTagInfo nudge_tag_info = nudgeBanner.getNudge_tag_info();
        if (nudge_tag_info == null) {
            nudge_tag_info = new NudgeTagInfo(null, null, null, null, null, null, 63, null);
        }
        MenuNudgeTagInfo menuNudgeTagInfoTransform = nVar.transform(nudge_tag_info);
        in.swiggy.android.tejas.feature.listing.dish.transformer.m mVar = this.nudgeBannerStylingTransformer;
        NudgeBannerStyling styling = nudgeBanner.getStyling();
        if (styling == null) {
            styling = new NudgeBannerStyling(null, null, null, 7, null);
        }
        mVar.getClass();
        MenuNudgeBannerStyling menuNudgeBannerStyling = new MenuNudgeBannerStyling(styling.getBackground_color(), styling.getText_color());
        in.swiggy.android.tejas.feature.listing.dish.transformer.m mVar2 = this.nudgeBannerStylingTransformer;
        NudgeBannerStyling unlocked_styling = nudgeBanner.getUnlocked_styling();
        if (unlocked_styling == null) {
            unlocked_styling = new NudgeBannerStyling(null, null, null, 7, null);
        }
        mVar2.getClass();
        MenuNudgeBannerStyling menuNudgeBannerStyling2 = new MenuNudgeBannerStyling(unlocked_styling.getBackground_color(), unlocked_styling.getText_color());
        LogoCtx logo_ctx = nudgeBanner.getLogo_ctx();
        String logo = logo_ctx != null ? logo_ctx.getLogo() : null;
        if (logo == null) {
            logo = "";
        }
        int min_item_count = nudgeBanner.getMin_item_count();
        int max_item_count = nudgeBanner.getMax_item_count();
        String discount_type = null;
        String type = nudgeBanner.getType();
        DiscountInfo discount_info = nudgeBanner.getDiscount_info();
        if (discount_info != null) {
            discount_type = discount_info.getDiscount_type();
        }
        String str = discount_type == null ? "" : discount_type;
        DiscountInfo discount_info2 = nudgeBanner.getDiscount_info();
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo discountInfo = new in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo(str, Double.valueOf(discount_info2 != null ? discount_info2.getValue_() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        Integer numValueOf = Integer.valueOf(nudgeBanner.getBadge_type().getF26884a());
        MovComputationType movComputationType = (MovComputationType) this.movComputationTypeTransformer.transform(nudgeBanner.getMov_computation_type());
        if (movComputationType == null) {
            movComputationType = MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;
        }
        return new MenuOfferNudge(min_value, max_value, priority, coupon_code, locked_message, unlocked_message, menuNudgeTagInfoTransform, menuNudgeBannerStyling, menuNudgeBannerStyling2, logo, min_item_count, max_item_count, type, discountInfo, numValueOf, movComputationType);
    }
}

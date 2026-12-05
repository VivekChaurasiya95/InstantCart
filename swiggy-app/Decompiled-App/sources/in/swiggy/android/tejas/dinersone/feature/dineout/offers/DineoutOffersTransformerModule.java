package in.swiggy.android.tejas.dinersone.feature.dineout.offers;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DayWiseOfferInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealAndOfferInfoEntityTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DealAndOfferInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.DineoutOfferTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OfferTermsAndConditionsTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OffersInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.OffersTabTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.SegmentInfoTransformer;
import in.swiggy.android.tejas.dinersone.feature.dineout.offers.transformer.TabsOfferInfoTransformer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0003\u001a\u00020\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0003\u001a\u00020\u0012H'¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00042\u0006\u0010\u0003\u001a\u00020\u0017H'¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u00042\u0006\u0010\u0003\u001a\u00020\u001cH'¢\u0006\u0004\b\u001f\u0010 J#\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00042\u0006\u0010\u0003\u001a\u00020!H'¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0\u00042\u0006\u0010\u0003\u001a\u00020&H'¢\u0006\u0004\b)\u0010*J#\u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020-0\u00042\u0006\u0010\u0003\u001a\u00020+H'¢\u0006\u0004\b.\u0010/¨\u00060À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/DineoutOffersTransformerModule;", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DayWiseOfferInfoTransformer;", "transformer", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DayWiseOfferInfo;", "providesDayWiseOfferInfoTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DayWiseOfferInfoTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealAndOfferInfoEntityTransformer;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealAndOfferInfoEntity;", "providesDealAndOfferInfoEntityTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealAndOfferInfoEntityTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealAndOfferInfoTransformer;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DealAndOfferInfo;", "providesDealAndOfferInfoTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DealAndOfferInfoTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DineoutOfferTransformer;", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/DineoutOffer;", "providesDineoutOfferTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/DineoutOfferTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersInfoTransformer;", "Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersInfo;", "providesOffersInfoTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersInfoTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersTabTransformer;", "Lcom/swiggy/presentation/dinersone/v1/OffersTab;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OffersTab;", "providesOffersTabTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OffersTabTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/SegmentInfoTransformer;", "Lcom/swiggy/presentation/dinersone/v1/SegmentInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/SegmentInfo;", "providesSegmentInfoTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/SegmentInfoTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/TabsOfferInfoTransformer;", "Lcom/swiggy/presentation/dinersone/v1/TabsOfferInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/TabsOfferInfo;", "providesTabsOfferInfoTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/TabsOfferInfoTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OfferTermsAndConditionsTransformer;", "Lcom/swiggy/presentation/dinersone/v1/TermsAndConditions;", "Lin/swiggy/android/tejas/commons/feature/dineout/offers/model/OfferTermsAndConditions;", "providesOfferTermsAndConditionsTransformer", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/offers/transformer/OfferTermsAndConditionsTransformer;)Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface DineoutOffersTransformerModule {
    @NotNull
    c providesDayWiseOfferInfoTransformer(@NotNull DayWiseOfferInfoTransformer transformer);

    @NotNull
    c providesDealAndOfferInfoEntityTransformer(@NotNull DealAndOfferInfoEntityTransformer transformer);

    @NotNull
    c providesDealAndOfferInfoTransformer(@NotNull DealAndOfferInfoTransformer transformer);

    @NotNull
    c providesDineoutOfferTransformer(@NotNull DineoutOfferTransformer transformer);

    @NotNull
    c providesOfferTermsAndConditionsTransformer(@NotNull OfferTermsAndConditionsTransformer transformer);

    @NotNull
    c providesOffersInfoTransformer(@NotNull OffersInfoTransformer transformer);

    @NotNull
    c providesOffersTabTransformer(@NotNull OffersTabTransformer transformer);

    @NotNull
    c providesSegmentInfoTransformer(@NotNull SegmentInfoTransformer transformer);

    @NotNull
    c providesTabsOfferInfoTransformer(@NotNull TabsOfferInfoTransformer transformer);
}

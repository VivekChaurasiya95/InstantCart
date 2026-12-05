package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import in.swiggy.android.tejas.commons.container.transformers.ContainerAnimationTransformer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersData;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersInfoEntity;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffersList;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/commons/container/transformers/ContainerAnimationTransformer;", "containerAnimationTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersListTransformer;", "payBillRestaurantOffersListTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/commons/container/transformers/ContainerAnimationTransformer;Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersListTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffersInfoEntity;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/commons/container/transformers/ContainerAnimationTransformer;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersListTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillRestaurantOffersEntityTransformer implements c {

    @NotNull
    private final ContainerAnimationTransformer containerAnimationTransformer;

    @NotNull
    private final PayBillRestaurantOffersListTransformer payBillRestaurantOffersListTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public PayBillRestaurantOffersEntityTransformer(@NotNull g gVar, @NotNull ContainerAnimationTransformer containerAnimationTransformer, @NotNull PayBillRestaurantOffersListTransformer payBillRestaurantOffersListTransformer) {
        gVar.getClass();
        containerAnimationTransformer.getClass();
        payBillRestaurantOffersListTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.containerAnimationTransformer = containerAnimationTransformer;
        this.payBillRestaurantOffersListTransformer = payBillRestaurantOffersListTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public RestaurantOffersInfoEntity transform(@NotNull PayAtRestaurantOffers t) {
        t.getClass();
        if (Intrinsics.e(t, new PayAtRestaurantOffers(null, null, null, null, null, 31, null))) {
            return null;
        }
        List<RestaurantOffersList> listTransform = this.payBillRestaurantOffersListTransformer.transform(t.getOffers());
        g gVar = this.textInfoV2Transformer;
        TextInfo additional_info = t.getAdditional_info();
        if (additional_info == null) {
            additional_info = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(additional_info);
        ContainerAnimationTransformer containerAnimationTransformer = this.containerAnimationTransformer;
        AnimationConfig animation_config = t.getAnimation_config();
        if (animation_config == null) {
            animation_config = new AnimationConfig(null, 0, 0, null, 0, null, 63, null);
        }
        return new RestaurantOffersInfoEntity(new RestaurantOffersData(textInfoV2Transform, containerAnimationTransformer.transform(animation_config), listTransform, t.getCelebratory_offer_lottie_url()));
    }
}

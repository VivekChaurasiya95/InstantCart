package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.VendorInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorType;
import in.swiggy.android.tejas.commons.listing.cta.transformer.CtaTransformer;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.RatingTransformer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/VendorInfo;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "ratingTransformer", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "ctaTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;)V", "Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;", "vendorType", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;", "mapVendorType", "(Lcom/swiggy/presentation/food/v2/VendorInfo$VendorType;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorType;", "t", "transform", "(Lcom/swiggy/presentation/food/v2/VendorInfo;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/VendorInfo;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/RatingTransformer;", "Lin/swiggy/android/tejas/commons/listing/cta/transformer/CtaTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VendorInfoTransformer implements c {

    @NotNull
    private final CtaTransformer ctaTransformer;

    @NotNull
    private final RatingTransformer ratingTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    public VendorInfoTransformer(@NotNull g gVar, @NotNull RatingTransformer ratingTransformer, @NotNull CtaTransformer ctaTransformer) {
        gVar.getClass();
        ratingTransformer.getClass();
        ctaTransformer.getClass();
        this.textInfoV2Transformer = gVar;
        this.ratingTransformer = ratingTransformer;
        this.ctaTransformer = ctaTransformer;
    }

    private final VendorType mapVendorType(VendorInfo.VendorType vendorType) {
        return Intrinsics.e(vendorType, VendorInfo.VendorType.VENDOR_TYPE_RX_BRAND.INSTANCE) ? VendorType.VENDOR_TYPE_RX_BRAND : VendorType.VENDOR_TYPE_INVALID;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo transform(@NotNull VendorInfo t) {
        t.getClass();
        if (Intrinsics.e(t, new VendorInfo(null, null, null, null, null, null, null, null, null, 511, null))) {
            return null;
        }
        g gVar = this.textInfoV2Transformer;
        TextInfo name = t.getName();
        if (name == null) {
            name = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform = gVar.transform(name);
        VendorType vendorTypeMapVendorType = mapVendorType(t.getType());
        RatingTransformer ratingTransformer = this.ratingTransformer;
        Rating rating = t.getRating();
        if (rating == null) {
            rating = new Rating(null, null, 0, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Rating ratingTransform = ratingTransformer.transform(rating);
        String logo = t.getLogo();
        g gVar2 = this.textInfoV2Transformer;
        TextInfo display_address = t.getDisplay_address();
        if (display_address == null) {
            display_address = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        TextInfoV2 textInfoV2Transform2 = gVar2.transform(display_address);
        CtaTransformer ctaTransformer = this.ctaTransformer;
        Cta cta = t.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.tejas.commons.feature.dineout.widgets.model.VendorInfo(textInfoV2Transform, vendorTypeMapVendorType, ratingTransform, logo, textInfoV2Transform2, ctaTransformer.transform(cta));
    }
}

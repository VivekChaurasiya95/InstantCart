package in.swiggy.android.tejas.feature.menuprogressbar.transformer;

import com.swiggy.presentation.food.v2.OfferNudgePresentationInfo;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImagePosition;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    public static InlineImage a(com.swiggy.presentation.food.v2.InlineImage inlineImage) {
        String url = inlineImage.getUrl();
        InlineImagePosition inlineImagePosition = null;
        if (StringsKt.T(url)) {
            url = null;
        }
        String placeholder_text = inlineImage.getPlaceholder_text();
        if (StringsKt.T(placeholder_text)) {
            placeholder_text = null;
        }
        com.swiggy.presentation.food.v2.InlineImagePosition image_position = inlineImage.getImage_position();
        if (Intrinsics.e(image_position, com.swiggy.presentation.food.v2.InlineImagePosition.INLINE_IMAGE_POSITION_PREFIX.INSTANCE)) {
            inlineImagePosition = InlineImagePosition.PREFIX;
        } else if (Intrinsics.e(image_position, com.swiggy.presentation.food.v2.InlineImagePosition.INLINE_IMAGE_POSITION_SUFFIX.INSTANCE)) {
            inlineImagePosition = InlineImagePosition.SUFFIX;
        }
        return new InlineImage(url, placeholder_text, inlineImagePosition);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        OfferNudgePresentationInfo offerNudgePresentationInfo = (OfferNudgePresentationInfo) obj;
        offerNudgePresentationInfo.getClass();
        String header_ = offerNudgePresentationInfo.getHeader_();
        String subheader = offerNudgePresentationInfo.getSubheader();
        Integer numValueOf = Integer.valueOf(offerNudgePresentationInfo.getProgress());
        boolean show_unlock_animation = offerNudgePresentationInfo.getShow_unlock_animation();
        com.swiggy.presentation.food.v2.InlineImage header_image = offerNudgePresentationInfo.getHeader_image();
        InlineImage inlineImageA = header_image != null ? a(header_image) : null;
        com.swiggy.presentation.food.v2.InlineImage subheader_image = offerNudgePresentationInfo.getSubheader_image();
        return new in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo(header_, subheader, numValueOf, show_unlock_animation, inlineImageA, subheader_image != null ? a(subheader_image) : null, 16);
    }
}

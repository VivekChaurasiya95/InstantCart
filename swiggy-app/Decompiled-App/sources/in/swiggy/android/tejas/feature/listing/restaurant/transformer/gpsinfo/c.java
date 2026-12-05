package in.swiggy.android.tejas.feature.listing.restaurant.transformer.gpsinfo;

import com.swiggy.presentation.food.v2.GeneralPurposeInfo;
import com.swiggy.presentation.food.v2.GeneralPurposeOuterInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CtaData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GpInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c ctaDataTransformer;

    public c(a aVar) {
        this.ctaDataTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        String text;
        GeneralPurposeOuterInfo generalPurposeOuterInfo = (GeneralPurposeOuterInfo) obj;
        generalPurposeOuterInfo.getClass();
        if (generalPurposeOuterInfo.equals(new GeneralPurposeOuterInfo(null, null, null, null, null, 31, null)) || (text = generalPurposeOuterInfo.getText()) == null || text.length() == 0) {
            return null;
        }
        String image_id = generalPurposeOuterInfo.getImage_id();
        String text2 = generalPurposeOuterInfo.getText();
        String font_color = generalPurposeOuterInfo.getFont_color();
        in.swiggy.android.tejas.commons.transformers.c cVar = this.ctaDataTransformer;
        GeneralPurposeInfo cta = generalPurposeOuterInfo.getCta();
        if (cta == null) {
            cta = new GeneralPurposeInfo(null, null, null, null, null, null, 63, null);
        }
        return new GpInfo(image_id, text2, font_color, (CtaData) cVar.transform(cta));
    }
}

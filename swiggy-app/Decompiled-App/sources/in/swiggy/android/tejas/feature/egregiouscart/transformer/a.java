package in.swiggy.android.tejas.feature.egregiouscart.transformer;

import androidx.work.impl.model.p;
import com.swiggy.presentation.food.v2.CTAType;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonCtaType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        CTAType cTAType = (CTAType) obj;
        cTAType.getClass();
        if ((cTAType instanceof CTAType.Unrecognized) || Intrinsics.e(cTAType, CTAType.CTA_TYPE_INVALID.INSTANCE)) {
            return ButtonCtaType.CTA_TYPE_INVALID;
        }
        if (Intrinsics.e(cTAType, CTAType.CTA_TYPE_CART.INSTANCE)) {
            return ButtonCtaType.CTA_TYPE_CART;
        }
        if (Intrinsics.e(cTAType, CTAType.CTA_TYPE_MENU.INSTANCE)) {
            return ButtonCtaType.CTA_TYPE_MENU;
        }
        p.j();
        return null;
    }
}

package in.swiggy.android.tejas.feature.listing.accessibility.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {
    public static AccessibilityData a(ImageInfoLayoutCard.Accessibility accessibility) {
        accessibility.getClass();
        if (StringsKt.T(accessibility.getAlt_text()) || StringsKt.T(accessibility.getAlt_text_cta())) {
            return null;
        }
        return new AccessibilityData(accessibility.getAlt_text(), accessibility.getAlt_text_cta());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((ImageInfoLayoutCard.Accessibility) obj);
    }
}

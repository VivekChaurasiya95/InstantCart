package in.swiggy.android.tejas.feature.openboxdelivery.transformers;

import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    public static StylizedText a(com.swiggy.gandalf.widgets.v2.StylizedText stylizedText) {
        stylizedText.getClass();
        if (stylizedText.equals(new com.swiggy.gandalf.widgets.v2.StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        return new StylizedText(stylizedText.getBody(), stylizedText.getHighlight_pre_string(), stylizedText.getHighlight_post_string(), stylizedText.getHighlighted_text_colour(), stylizedText.getNormal_text_colour(), stylizedText.getStart_image_id(), stylizedText.getEnd_image_id(), stylizedText.getBackground_color());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((com.swiggy.gandalf.widgets.v2.StylizedText) obj);
    }
}

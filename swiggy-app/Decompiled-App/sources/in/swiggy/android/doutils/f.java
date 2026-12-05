package in.swiggy.android.doutils;

import in.swiggy.android.commonsui.view.fonts.DlsFont;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class f {
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    public static final DoTextInfoV2 a(TextInfoV2 textInfoV2) {
        TextStyle textStyleL;
        String title;
        LabelFont font;
        DlsFontV2 dlsFontV2B0;
        LabelFont font2;
        DlsFont dlsFontZ;
        String title2;
        TextStyleV2 textStyleV2I0 = null;
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(textInfoV2 != null ? textInfoV2.getColor() : null, "text_color_high_emphasis");
        boolean z = false;
        if (textInfoV2 != null && (title2 = textInfoV2.getTitle()) != null && title2.length() > 0) {
            z = true;
        }
        if (textInfoV2 == null || (font2 = textInfoV2.getFont()) == null || (dlsFontZ = in.swiggy.android.instamart_widgets.di.b.Z(font2, null)) == null) {
            textStyleL = null;
        } else {
            if (dlsFontZ == DlsFont.NOT_FOUND) {
                dlsFontZ = null;
            }
            if (dlsFontZ != null) {
                textStyleL = in.swiggy.android.widget.clustercard.di.a.L(dlsFontZ);
            } else {
                textStyleL = null;
            }
        }
        if (textStyleL != null) {
            textStyleV2I0 = com.facebook.appevents.c.I0(textStyleL);
        } else if (textInfoV2 != null && (font = textInfoV2.getFont()) != null && (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(font, null)) != null) {
            textStyleV2I0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0);
        }
        if (textInfoV2 == null || (title = textInfoV2.getTitle()) == null) {
            title = "";
        }
        return new DoTextInfoV2(title, textColorC, textStyleV2I0, z);
    }
}

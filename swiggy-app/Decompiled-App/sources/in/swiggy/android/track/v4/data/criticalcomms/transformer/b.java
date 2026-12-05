package in.swiggy.android.track.v4.data.criticalcomms.transformer;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    public static final LabelFont a(TextBoxV2.TextStyle.FontName fontName) {
        if (fontName != null) {
            if (fontName.equals(TextBoxV2.TextStyle.FontName.FONT_NAME_INVALID.INSTANCE)) {
                fontName = null;
            }
            if (fontName != null) {
                LabelFont.Companion companion = LabelFont.INSTANCE;
                String string = fontName.toString();
                companion.getClass();
                return LabelFont.Companion.a(string);
            }
        }
        return null;
    }
}

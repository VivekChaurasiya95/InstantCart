package in.swiggy.android.dodineoutwidgets.viewmodels;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.listing.label.model.SearchLabel;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.landingkit.viewmodels.a {
    public static DoTextInfoV2 F0(g gVar, SearchLabel searchLabel, TextStyleV2 textStyleV2) {
        String text = searchLabel != null ? searchLabel.getText() : null;
        if (text == null) {
            text = "";
        }
        String strO = l.o(text, "");
        return new DoTextInfoV2(strO, in.swiggy.android.dlsutils.e.c(searchLabel != null ? searchLabel.getTextColorString() : null, "text_color_high_emphasis"), textStyleV2, !StringsKt.T(strO));
    }
}

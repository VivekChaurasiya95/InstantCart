package in.swiggy.android.instamart_widgets.pdp.content;

import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static c a(d dVar, in.swiggy.android.instamart_widgets_kit.pdp.content.c cVar, Function0 function0, boolean z, in.swiggy.dls.componentkit.menuitem.rating.c cVar2, boolean z2, TextStyleV2 textStyleV2, int i2) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            cVar2 = null;
        }
        if ((i2 & 16) != 0) {
            z2 = false;
        }
        TextStyleV2 textStyleV3 = (i2 & 32) != 0 ? null : textStyleV2;
        return new c(cVar, function0, z, cVar2, z2, textStyleV3);
    }
}

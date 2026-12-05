package in.swiggy.android.feature.search.presearchquery;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Locale;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends f {
    @Override // in.swiggy.android.feature.search.presearchquery.f
    public final void b4(in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar, in.swiggy.android.dls.span.e eVar) {
        hVar.getClass();
        boolean z = a0.j("presearch", "DO-presearch", "DO-Event-presearch", "store-menu-pre-search-instamart").contains(this.f50479j) || Y3();
        String strA = hVar.a();
        if (z) {
            strA = strA.toUpperCase(Locale.ROOT);
            strA.getClass();
        }
        if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
            TextStyleV2 textStyleV2 = TextStyleV2.SUBHEADING1_NEUTRAL_MEDIUM;
            TextStyleV2 textStyleV3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            eVar.i(strA);
            if (z) {
                eVar.h(textStyleV3);
            } else {
                eVar.h(textStyleV2);
            }
            eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            return;
        }
        if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
            TextStyleV2 textStyleV4 = TextStyleV2.SUBHEADING1_NEUTRAL_BOLD;
            TextStyleV2 textStyleV5 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            eVar.i(strA);
            if (z) {
                eVar.h(textStyleV5);
            } else {
                eVar.h(textStyleV4);
            }
            eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        }
    }
}

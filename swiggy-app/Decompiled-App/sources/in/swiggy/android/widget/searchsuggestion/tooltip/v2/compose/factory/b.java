package in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.factory;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.removefilter.model.e;
import in.swiggy.android.tejas.utils.g;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {
    public static h0 e(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b bVar, h hVar, d dVar) {
        CtaMetaInfo meta;
        String ctaTextColor = null;
        if (dVar.f78320a != BusinessLine.Food || dVar.b != SearchEntryPoint.FOOD) {
            return null;
        }
        int i2 = hVar.f69877a;
        StringBuilder sb = new StringBuilder("search_suggestion_tooltip_v2:");
        sb.append(bVar.getWidgetId());
        sb.append(':');
        RequestContextMetadata contextMetadata = bVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        sb.append(requestId);
        sb.append(':');
        sb.append(i2);
        String string = sb.toString();
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = g.c(g.INSTANCE, bVar.a().b(), "{{", "}}");
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 : arrayListC) {
            in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.b bVar2 = hVar2 instanceof e ? new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.b(((e) hVar2).a(), false) : hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a ? new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.b(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a(), true) : null;
            if (bVar2 != null) {
                arrayList.add(bVar2);
            }
        }
        kotlinx.collections.immutable.b bVarJ0 = org.slf4j.helpers.g.j0(arrayList);
        CTA ctaA = bVar.a().a();
        String strValueOf = String.valueOf(ctaA != null ? ctaA.getText() : null);
        String strF = p.f(bVar.a().c());
        if (strF == null) {
            strF = "text_color_high_emphasis";
        }
        int iF = in.swiggy.android.dlsutils.e.f(strF, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(iF, textColor);
        CTA ctaA2 = bVar.a().a();
        if (ctaA2 != null && (meta = ctaA2.getMeta()) != null) {
            ctaTextColor = meta.getCtaTextColor();
        }
        String strF2 = p.f(ctaTextColor);
        if (strF2 == null) {
            strF2 = "text_color_button_secondary";
        }
        a aVar = new a(new in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.c(string, bVarJ0, strValueOf, textColorG, in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), textColor), bVar.a().b()), bVar.a(), dVar);
        return new h0(aVar.f78319c, new SuggestionTooltipV2ComposeWidgetFactory$createItemSlot$1(1, aVar, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new SuggestionTooltipV2ComposeWidgetFactory$createItemSlot$2(0, aVar, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b ? (in.swiggy.android.tejas.feature.search.suggestionstooltip.model.b) listingCardEntity : null;
        if (bVar == null) {
            return null;
        }
        return e(bVar, hVar, new d(BusinessLine.Food, SearchEntryPoint.FOOD, null, null));
    }
}

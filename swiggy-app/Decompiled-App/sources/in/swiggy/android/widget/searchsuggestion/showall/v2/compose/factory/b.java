package in.swiggy.android.widget.searchsuggestion.showall.v2.compose.factory;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.feature.listing.removefilter.model.e;
import in.swiggy.android.tejas.utils.g;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements f {
    public static h0 e(in.swiggy.android.tejas.feature.listing.cta.model.a aVar, h hVar, d dVar) {
        if (!Intrinsics.e(hVar.f69880e.get(q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class)), "VARIANT_SEARCH") || dVar.f78304a != BusinessLine.Food || dVar.b != SearchEntryPoint.FOOD) {
            return null;
        }
        int i2 = hVar.f69877a;
        StringBuilder sb = new StringBuilder("search_suggestion_show_all_v2:");
        sb.append(aVar.getWidgetId());
        sb.append(':');
        RequestContextMetadata contextMetadata = aVar.getContextMetadata();
        String requestId = contextMetadata != null ? contextMetadata.getRequestId() : null;
        if (requestId == null) {
            requestId = "";
        }
        sb.append(requestId);
        sb.append(':');
        sb.append(i2);
        String string = sb.toString();
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayListC = g.c(g.INSTANCE, aVar.a().d(), "{{", "}}");
        ArrayList arrayList = new ArrayList();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 : arrayListC) {
            in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b bVar = hVar2 instanceof e ? new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b(((e) hVar2).a(), false) : hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a ? new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.b(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar2).a(), true) : null;
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        a aVar2 = new a(new in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c(string, org.slf4j.helpers.g.j0(arrayList)), aVar.a(), dVar);
        return new h0(aVar2.f78303c, new ShowAllSuggestionV2ComposeWidgetFactory$createItemSlot$1(1, aVar2, a.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new ShowAllSuggestionV2ComposeWidgetFactory$createItemSlot$2(0, aVar2, a.class, "onImpression", "onImpression()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528);
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(q.a(in.swiggy.android.tejas.feature.listing.cta.model.a.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, h hVar) {
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.listing.cta.model.a aVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.cta.model.a ? (in.swiggy.android.tejas.feature.listing.cta.model.a) listingCardEntity : null;
        if (aVar == null) {
            return null;
        }
        return e(aVar, hVar, new d(BusinessLine.Food, SearchEntryPoint.FOOD, null, null));
    }
}

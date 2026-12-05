package in.swiggy.android.feature.search;

import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class g {
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    public static in.swiggy.android.repositories.explore.a a(Bundle bundle) {
        boolean z;
        boolean z2;
        Map map;
        MarketPlace marketPlace;
        boolean z3;
        Map map2;
        bundle.getClass();
        String string = bundle.getString("query");
        if (string == null) {
            string = "";
        }
        String str = string;
        String string2 = bundle.getString("metadata");
        bundle.getString("actions.fulfillment.extra.ACTION_TOKEN");
        String string3 = bundle.getString("deeplink_uri");
        String string4 = bundle.getString("category");
        String string5 = bundle.getString("randomTrackingId");
        String string6 = bundle.getString("submitAction");
        boolean z4 = true;
        boolean z5 = bundle.containsKey("launchedFromPN") && bundle.getBoolean("launchedFromPN");
        String string7 = bundle.getString("trySpellCorrection");
        boolean z6 = bundle.getBoolean("spellCorrection", true);
        String string8 = bundle.getString("contextual_search_metadata");
        if (bundle.containsKey("launchActivity")) {
            Object obj = bundle.get("launchActivity");
            if (Intrinsics.e(obj != null ? Boolean.valueOf(obj.equals("DeepLinkActivity")) : null, Boolean.TRUE)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (!z5 && !z) {
            z4 = false;
        }
        boolean z7 = bundle.getBoolean(Labels.System.KEYBOARD, false);
        boolean z8 = bundle.getBoolean("show_submit_feedback", false);
        boolean z9 = bundle.getBoolean("show_submit_feedback_toast", false);
        String string9 = bundle.getString("tabId");
        String string10 = bundle.getString("searchOperation");
        String string11 = bundle.getString("requestedTabId");
        String string12 = bundle.getString("sortKey");
        String string13 = bundle.getString("appliedFilters");
        if (string13 == null) {
            string13 = "{}";
        }
        try {
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
            z2 = z7;
            try {
                map = (Map) aVar.b(string13, com.facebook.appevents.j.d(z1.f88597a, com.facebook.appevents.j.c(Facet.INSTANCE.serializer())));
            } catch (Exception e2) {
                e = e2;
                in.swiggy.android.commons.utils.w.l("SearchActivityViewModel", e);
                map = null;
            }
        } catch (Exception e3) {
            e = e3;
            z2 = z7;
        }
        String string14 = bundle.getString("marketplace");
        if (string14 == null) {
            string14 = "{}";
        }
        try {
            kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
            aVar2.getClass();
            marketPlace = (MarketPlace) aVar2.b(string14, MarketPlace.INSTANCE.serializer());
        } catch (Exception e4) {
            in.swiggy.android.commons.utils.w.l("SearchActivityViewModel", e4);
            marketPlace = null;
        }
        boolean z10 = bundle.getBoolean("is_launched_from_new_intent");
        String string15 = bundle.getString("metaMap");
        if (string15 == null) {
            string15 = "{}";
        }
        try {
            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
            com.facebook.appevents.j.V(kotlin.jvm.internal.t.f87459a);
            z3 = z8;
            try {
                z1 z1Var = z1.f88597a;
                map2 = (Map) aVar3.b(string15, com.facebook.appevents.j.d(z1Var, z1Var));
            } catch (Exception e5) {
                e = e5;
                in.swiggy.android.commons.utils.w.l("SearchActivityViewModel", e);
                map2 = null;
            }
        } catch (Exception e6) {
            e = e6;
            z3 = z8;
        }
        String string16 = bundle.getString("entityType");
        boolean z11 = bundle.getBoolean("showIntentLocation", false);
        boolean z12 = bundle.getBoolean("ai_search", false);
        if (StringsKt.T(str) && (map2 == null || map2.isEmpty())) {
            return (z3 || z9 != 0) ? new in.swiggy.android.repositories.explore.a("", string3, false, null, false, null, false, string8, null, null, null, null, z3, z9, null, null, null, null, null, z10, null, null, null, false, false, 132070904) : new in.swiggy.android.repositories.explore.a("", string3, false, string2, z2, null, false, string8, null, null, null, null, false, false, null, null, null, null, null, z10, null, null, null, false, false, 132119944);
        }
        return new in.swiggy.android.repositories.explore.a(str, string3, z4, string2, false, string7, z6, string8, string4, string5, string6, string9, false, false, string11, string10, string12, map, marketPlace, z10, map2, string16, (ArrayList) bundle.getSerializable("parentData"), z11, z12, 49224);
    }
}

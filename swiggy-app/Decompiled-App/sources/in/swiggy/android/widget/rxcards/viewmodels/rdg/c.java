package in.swiggy.android.widget.rxcards.viewmodels.rdg;

import android.content.SharedPreferences;
import androidx.compose.foundation.pager.h0;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78013a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f78013a = i2;
        this.b = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int iN;
        int i2;
        String clickObjectName;
        int i3 = this.f78013a;
        e eVar = this.b;
        switch (i3) {
            case 0:
                iN = eVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_width_default_v2);
                break;
            case 1:
                SharedPreferences sharedPreferences = eVar.B;
                IFeatureFlags iFeatureFlags = eVar.A;
                RequestContextMetadata requestContextMetadata = eVar.c1;
                String requestId = requestContextMetadata != null ? requestContextMetadata.getRequestId() : null;
                sharedPreferences.getClass();
                iFeatureFlags.getClass();
                String string = requestId != null ? StringsKt.u0(requestId).toString() : null;
                if (string == null) {
                    string = "";
                }
                boolean z = false;
                if (string.length() <= 0) {
                    i2 = f0.a(iFeatureFlags).f30323c;
                    if (i2 > 0 || sharedPreferences.getInt("toing_pcc_tooltip_lifetime_v1", 0) < i2) {
                        z = true;
                    }
                } else {
                    Set<String> stringSet = sharedPreferences.getStringSet("toing_pcc_tooltip_shown_listing_session_ids_v1", null);
                    if (stringSet == null) {
                        stringSet = EmptySet.f87282a;
                    }
                    if (!stringSet.contains(string)) {
                        i2 = f0.a(iFeatureFlags).f30323c;
                        if (i2 > 0) {
                            z = true;
                        } else {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 2:
                iN = eVar.u.n(in.swiggy.android.widget.rxcards.c.horizontal_toing_dish_item_image_card_height_default);
                break;
            case 3:
                in.swiggy.android.mvvm.services.k kVar = eVar.u;
                return new in.swiggy.dls.common_component_kit.model.l(kVar.n(in.swiggy.android.dls.h.dimen_6dp), kVar.n(in.swiggy.android.dls.h.dimen_6dp), 10);
            default:
                ListingMenuItem listingMenuItem = eVar.f78019a;
                AnalyticsData analyticsData = eVar.f78020c;
                if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
                    clickObjectName = "click_mux_widget_item";
                }
                eVar.o(clickObjectName, eVar.p0, String.valueOf(eVar.c0), String.valueOf(eVar.A0));
                int iC0 = eVar.d().c0(listingMenuItem.getMenuItem());
                in.swiggy.android.dishkit.interfaces.a aVar = eVar.Z;
                if (aVar != null) {
                    aVar.F(listingMenuItem, null, eVar.f78020c, (224 & 64) != 0 ? null : null, eVar.b, null, (224 & 32) != 0 ? new in.swiggy.android.discovery.utils.cache.c(19) : new h0(eVar, iC0, 22), (224 & 128) != 0 ? false : false);
                }
                return Unit.f87273a;
        }
        return Integer.valueOf(iN);
    }
}

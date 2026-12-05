package in.swiggy.android.track.v4.viewmodels;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67468a;
    public final /* synthetic */ in.swiggy.android.track.v4.data.trackactions.model.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f67469c;

    public /* synthetic */ c(in.swiggy.android.track.v4.data.trackactions.model.e eVar, i iVar, int i2) {
        this.f67468a = i2;
        this.b = eVar;
        this.f67469c = iVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f67468a;
        boolean z = false;
        z = false;
        in.swiggy.android.track.v4.data.trackactions.model.e eVar = this.b;
        i iVar = this.f67469c;
        switch (i2) {
            case 0:
                in.swiggy.android.analytics.interfaces.a aVar = iVar.f67508i;
                String str = iVar.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                if (eVar.f66774c != null && eVar.f66775d != null) {
                    z = true;
                }
                LinkedHashMap linkedHashMapI = p0.i(new Pair("restaurant_call_visible", String.valueOf(z)));
                aVar2.getClass();
                aVar.a(aVar.f(9999, "order_info_and_instructions", "impression-order-summary", str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI)));
                break;
            case 1:
                ArrayList arrayList = eVar.f66777f;
                int size = arrayList.size() - 2;
                int i3 = size >= 0 ? size : 0;
                in.swiggy.android.analytics.interfaces.a aVar3 = iVar.f67508i;
                String str2 = iVar.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar4 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI2 = p0.i(new Pair("total_items", String.valueOf(arrayList.size())), new Pair("hidden_items_count", String.valueOf(i3)));
                aVar4.getClass();
                aVar3.a(aVar3.f(9999, "order_info_and_instructions", "impression-item-details", str2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI2)));
                break;
            case 2:
                int size2 = eVar.f66777f.size() - 2;
                int i4 = size2 >= 0 ? size2 : 0;
                in.swiggy.android.analytics.interfaces.a aVar5 = iVar.f67508i;
                String str3 = iVar.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar6 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI3 = p0.i(new Pair("hidden_items_count", String.valueOf(i4)));
                aVar6.getClass();
                aVar5.d(aVar5.f(9999, "order_info_and_instructions", "click-expand-item-details", str3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI3)));
                break;
            default:
                in.swiggy.android.analytics.interfaces.a aVar7 = iVar.f67508i;
                String str4 = iVar.v;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar8 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                LinkedHashMap linkedHashMapI4 = p0.i(new Pair("bill_amount", eVar.f66778g));
                aVar8.getClass();
                aVar7.a(aVar7.f(9999, "order_info_and_instructions", "impression-bill-section", str4, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.a(linkedHashMapI4)));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(i iVar, in.swiggy.android.track.v4.data.trackactions.model.e eVar, int i2) {
        this.f67468a = i2;
        this.f67469c = iVar;
        this.b = eVar;
    }
}

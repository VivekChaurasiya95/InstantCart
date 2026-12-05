package in.swiggy.android.mxn.coloredChips;

import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GradientSearchesWidgetViewModel$buildChipModels$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        e eVar = (e) this.receiver;
        LinkedHashMap linkedHashMapI = p0.i(new Pair("storeId", String.valueOf(eVar.f58393j.f(StoreType.PRIMARY))), new Pair("bl", "IM"));
        in.swiggy.android.analytics.interfaces.a aVar = eVar.f58394k;
        String str2 = eVar.f58390g;
        int i2 = eVar.f58392i;
        AnalyticsData analyticsDataB = eVar.f58387d.a().b();
        eVar.f58394k.a(aVar.s(str2, "impression-pre-search-suggest-pill", str, i2, analyticsDataB != null ? analyticsDataB.getContext() : null, linkedHashMapI));
        return Unit.f87273a;
    }
}

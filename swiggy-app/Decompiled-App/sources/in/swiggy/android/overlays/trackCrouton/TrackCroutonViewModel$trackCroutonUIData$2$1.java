package in.swiggy.android.overlays.trackCrouton;

import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class TrackCroutonViewModel$trackCroutonUIData$2$1 extends FunctionReferenceImpl implements Function2<Integer, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        int iIntValue = ((Number) obj).intValue();
        e eVar = (e) this.receiver;
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) eVar.o.get((String) obj2);
        eVar.n = aVar;
        eVar.f61480l.f61501i = aVar;
        in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2 = eVar.n;
        if (aVar2 != null) {
            in.swiggy.android.overlays.trackCrouton.analytics.a aVar3 = eVar.f61471c;
            boolean z = eVar.o.size() > 1;
            in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.b;
            String str3 = aVar2.f61460d;
            BusinessLine businessLine = aVar2.f61463g;
            String str4 = aVar2.f61459c;
            List listSplit$default = str3 != null ? StringsKt__StringsKt.split$default(str3, new String[]{" "}, false, 0, 6, null) : null;
            com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
            in.swiggy.android.feature.logout.a.S(fVar, "status-message", aVar2.b);
            in.swiggy.android.feature.logout.a.S(fVar, "subtitle", str4);
            String str5 = "";
            if (listSplit$default == null || (str = (String) CollectionsKt.U(listSplit$default)) == null) {
                str = "";
            }
            in.swiggy.android.feature.logout.a.S(fVar, "eta_title", str);
            if (listSplit$default != null && (str2 = (String) CollectionsKt.c0(listSplit$default)) != null) {
                str5 = str2;
            }
            in.swiggy.android.feature.logout.a.S(fVar, "eta_subtitle", str5);
            in.swiggy.android.feature.logout.a.S(fVar, "biz-line", businessLine.getId());
            in.swiggy.android.feature.logout.a.S(fVar, "is_multi_order", String.valueOf(z));
            aVar4.a(aVar3.b.f(iIntValue + 1, aVar3.f61454a, "impression-tracking-crouton", aVar2.f61458a, fVar.b().toString()));
            if (Intrinsics.e(businessLine.getId(), OrderInfo.JOB_TYPE_INSTAMART)) {
                aVar4.a(aVar3.b.v(9999, aVar3.f61454a, "impression-tracking-hud", "-", p0.i(new Pair("bl", "IM"), new Pair("subtext", str4), new Pair("shipmentID", aVar2.f61458a))));
            }
        }
        return Unit.f87273a;
    }
}

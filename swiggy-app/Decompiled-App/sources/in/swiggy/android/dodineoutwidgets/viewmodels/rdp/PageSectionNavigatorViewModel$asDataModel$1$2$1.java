package in.swiggy.android.dodineoutwidgets.viewmodels.rdp;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PageSectionNavigatorViewModel$asDataModel$1$2$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        String screenName;
        String clickObjectName;
        Integer position;
        String value;
        String str = (String) obj;
        String str2 = (String) obj2;
        int iIntValue = ((Number) obj3).intValue();
        str.getClass();
        a aVar = (a) this.receiver;
        aVar.getClass();
        aVar.A = true;
        aVar.f46858g = str;
        aVar.y.f(iIntValue);
        Iterator it = aVar.w.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((Pair) next).b, str));
        Pair pair = (Pair) next;
        Integer num = pair != null ? (Integer) pair.f87263a : null;
        if (num != null) {
            Function1 function1 = aVar.B;
            if (function1 != null) {
                function1.invoke(num);
            }
        } else {
            k kVar = aVar.f46861j;
            if (kVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            k.v(kVar, "deeplink", str2, null, 4);
        }
        in.swiggy.android.analytics.interfaces.a aVarM0 = aVar.M0();
        AnalyticsData analyticsData = aVar.f46855d;
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = aVar.f46856e;
        }
        String str3 = screenName;
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "nav_bar_item";
        }
        aVar.M0().d(aVarM0.i(str3, clickObjectName, (analyticsData == null || (value = analyticsData.getValue()) == null) ? str : value, String.valueOf((analyticsData == null || (position = analyticsData.getPosition()) == null) ? iIntValue : position.intValue()), aVar.I0(Integer.valueOf(iIntValue), str), analyticsData != null ? analyticsData.getExtraData() : null));
        return Unit.f87273a;
    }
}

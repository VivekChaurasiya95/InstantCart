package in.swiggy.android.mxn.feature.dynamicwidget;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.listingkit.interfaces.k;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        String str = (String) obj;
        str.getClass();
        e eVar = (e) this.receiver;
        eVar.getClass();
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = eVar.C;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        Map map = eVar.A;
        String str2 = eVar.o;
        businessLine.getClass();
        if (map != null) {
            HashMap mapR = a1.r(map);
            if (str2 != null) {
                mapR.put("screenName", str2);
            }
            arrayList = new ArrayList();
            if (arrayList2 != null) {
                arrayList.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList.add(mapR);
        } else {
            arrayList = null;
        }
        k kVar = eVar.Y;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        HashMap map2 = new HashMap();
        eVar.M0(map2);
        kVar.h("deeplink", str, arrayList, map2.isEmpty() ? null : map2);
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.dynamic.widget.compose.factory;

import androidx.appcompat.widget.a1;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.h1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicWidgetComposeViewModel$dynamicWidgetViewModel$2$vm$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList;
        String str = (String) obj;
        str.getClass();
        f fVar = (f) this.receiver;
        BusinessLine businessLine = fVar.p;
        Function0 function0 = fVar.u;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        Map map = fVar.s;
        String str2 = fVar.f71201h;
        businessLine.getClass();
        if (businessLine != BusinessLine.Instamart || map == null) {
            arrayList = null;
        } else {
            HashMap mapR = a1.r(map);
            if (str2 != null) {
                mapR.put("screenName", str2);
            }
            ArrayList arrayList3 = new ArrayList();
            if (arrayList2 != null) {
                arrayList3.addAll(arrayList2);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList3.add(mapR);
            arrayList = arrayList3;
        }
        b2 b2Var = fVar.w;
        HashMap map2 = new HashMap();
        fVar.g(map2);
        if (map2.isEmpty()) {
            map2 = null;
        }
        b2Var.f69854a.a(new h1("deeplink", str, map2, arrayList, null, null, null, null, 240));
        return Unit.f87273a;
    }
}

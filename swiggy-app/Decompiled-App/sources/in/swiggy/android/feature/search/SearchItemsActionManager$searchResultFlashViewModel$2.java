package in.swiggy.android.feature.search;

import android.content.SharedPreferences;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$searchResultFlashViewModel$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        String str = (String) obj;
        str.getClass();
        e0 e0Var = (e0) this.receiver;
        in.swiggy.android.searchresults.o oVar = e0Var.Y2;
        oVar.f64086d = false;
        oVar.b();
        com.bumptech.glide.manager.a aVar = e0Var.X2;
        aVar.b = false;
        if (aVar.f15496a) {
            Function2 function2 = (Function2) aVar.f15497c;
            Boolean bool = Boolean.TRUE;
            ((SearchItemsActionManager$cartAnimationManager$1) function2).invoke(bool, bool);
        }
        dagger.a aVar2 = e0Var.V1;
        if (aVar2 == null) {
            Intrinsics.l("flashAnimationManager");
            throw null;
        }
        in.swiggy.android.searchresults.flashanimation.a aVar3 = (in.swiggy.android.searchresults.flashanimation.a) aVar2.get();
        HashMap map = aVar3.b;
        SharedPreferences sharedPreferences = aVar3.f64013a;
        int iHashCode = str.hashCode();
        if (iHashCode == -1287375043 ? str.equals(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID) : iHashCode == 2098586 ? str.equals(in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID) : iHashCode == 2163806 && str.equals("FOOD")) {
            Boolean bool2 = Boolean.TRUE;
            map.put(in.swiggy.android.tejas.feature.search.api.e.DISH_TAB_ID, bool2);
            map.put(in.swiggy.android.tejas.feature.search.api.e.RESTAURANT_TAB_ID, bool2);
        } else {
            map.put(OrderInfo.JOB_TYPE_INSTAMART, Boolean.TRUE);
        }
        if (!in.swiggy.android.searchutils.c.f64237a) {
            in.swiggy.android.searchutils.c.f64237a = true;
            sharedPreferences.edit().putInt("instamart_search_on_boarding_animation_count_v2", sharedPreferences.getInt("instamart_search_on_boarding_animation_count_v2", 0) + 1).apply();
        }
        return Unit.f87273a;
    }
}

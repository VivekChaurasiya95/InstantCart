package in.swiggy.android.menupage.widgetviewmodel;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.filter.model.MenuFilterType;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuFilterBadgeViewModelV5$createVegToggleViewModel$1 extends FunctionReferenceImpl implements Function2<Integer, in.swiggy.android.tejas.feature.menu.filter.model.a, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        ((in.swiggy.android.tejas.feature.menu.filter.model.a) obj2).getClass();
        k kVar = (k) this.receiver;
        ArrayList arrayList = kVar.M;
        int iW3 = kVar.W3(MenuFilterType.FILTER_TYPE_VEG_TOGGLE);
        Integer numValueOf = Integer.valueOf(iW3);
        if (iW3 < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            kVar.l4(iIntValue, in.swiggy.android.tejas.feature.menu.filter.model.a.a((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue), !((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList.get(iIntValue)).j(), null, 507));
            in.swiggy.android.menupage.analytics.b bVarA4 = kVar.a4();
            Restaurant restaurant = kVar.f57032f;
            String str = restaurant != null ? restaurant.mId : null;
            if (str == null) {
                str = "";
            }
            bVarA4.c(iIntValue + 1, str, arrayList, (Map) kVar.v.getF87262a());
            kVar.m4(true);
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.rxcards.explicitsignals.helper;

import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.widget.restaurant.commons.services.d;
import in.swiggy.android.widget.restaurant.commons.services.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ExplicitSignalRestoHelper$showOverflow$3 extends FunctionReferenceImpl implements Function2<List<? extends in.swiggy.dls.componentkit.overflow.datamodels.a>, Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        List<in.swiggy.dls.componentkit.overflow.datamodels.a> list = (List) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        c cVar = (c) this.receiver;
        RestaurantEntity restaurantEntity = cVar.f77937e;
        cVar.v.f(zBooleanValue);
        List list2 = list;
        if (list2 != null && !list2.isEmpty() && zBooleanValue) {
            in.swiggy.android.analytics.interfaces.a aVar = cVar.f77936d;
            aVar.a(aVar.t(cVar.f77938f, "impression-explicit-half-card", restaurantEntity.getData().mId, cVar.f77939g));
            list.getClass();
            for (in.swiggy.dls.componentkit.overflow.datamodels.a aVar2 : list) {
                in.swiggy.android.analytics.interfaces.a aVar3 = cVar.f77936d;
                String str2 = cVar.f77938f;
                String str3 = restaurantEntity.getData().mId;
                int i2 = cVar.f77939g;
                if (aVar2 instanceof in.swiggy.android.widget.restaurant.commons.services.a) {
                    str = "Favourite";
                } else if (aVar2 instanceof d) {
                    str = "Unfavourite";
                } else if (aVar2 instanceof in.swiggy.android.widget.restaurant.commons.services.b) {
                    str = "Hide";
                } else if (aVar2 instanceof e) {
                    str = "Unhide";
                } else {
                    str = aVar2 instanceof in.swiggy.android.widget.restaurant.commons.services.c ? "SMLT" : "";
                }
                aVar3.a(aVar3.f(i2, str2, "impression-explicit-half-card-item", str3, str));
            }
        }
        return Unit.f87273a;
    }
}

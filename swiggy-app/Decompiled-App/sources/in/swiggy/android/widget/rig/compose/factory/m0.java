package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77547a;
    public final /* synthetic */ Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.moengage.richnotification.internal.builder.d f77548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f77549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RIGEntity f77550e;

    public /* synthetic */ m0(Restaurant restaurant, com.moengage.richnotification.internal.builder.d dVar, String str, RIGEntity rIGEntity, int i2) {
        this.f77547a = i2;
        this.b = restaurant;
        this.f77548c = dVar;
        this.f77549d = str;
        this.f77550e = rIGEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77547a;
        RIGEntity rIGEntity = this.f77550e;
        com.moengage.richnotification.internal.builder.d dVar = this.f77548c;
        Restaurant restaurant = this.b;
        switch (i2) {
            case 0:
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty() && restaurant.q()) {
                    in.swiggy.android.apputils.usecase.d dVar2 = (in.swiggy.android.apputils.usecase.d) dVar.f24788i;
                    String str = restaurant.mId;
                    str.getClass();
                    String str2 = restaurant.mName;
                    str2.getClass();
                    dVar2.b(new in.swiggy.android.apputils.usecase.c(str, str2, restaurant.isPromoted, list, this.f77549d, rIGEntity.getWidgetId(), "RIGViewModel"));
                }
                break;
            default:
                List list2 = (List) obj;
                list2.getClass();
                if (!list2.isEmpty() && restaurant.q()) {
                    in.swiggy.android.apputils.usecase.d dVar3 = (in.swiggy.android.apputils.usecase.d) dVar.f24788i;
                    String str3 = restaurant.mId;
                    str3.getClass();
                    String str4 = restaurant.mName;
                    str4.getClass();
                    dVar3.b(new in.swiggy.android.apputils.usecase.c(str3, str4, restaurant.isPromoted, list2, this.f77549d, rIGEntity.getWidgetId(), "RIGViewModel"));
                }
                break;
        }
        return Unit.f87273a;
    }
}

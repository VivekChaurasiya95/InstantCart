package in.swiggy.android.apputils;

import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.menu.header.j0;
import in.swiggy.android.menu.header.r0;
import in.swiggy.android.menu.header.t0;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30351a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f30352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f30353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f30354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f30355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f30356g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f30357h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f30358i;

    public /* synthetic */ m(Function0 function0, in.swiggy.android.accounts.components.ui.header.m mVar, in.swiggy.android.commonapp.search.compose.result.q qVar, String str, String str2, Ref$ObjectRef ref$ObjectRef, String str3, in.swiggy.android.logging.error.a aVar) {
        this.f30351a = 1;
        this.f30353d = function0;
        this.f30354e = mVar;
        this.f30355f = qVar;
        this.b = str;
        this.f30352c = str2;
        this.f30356g = ref$ObjectRef;
        this.f30357h = str3;
        this.f30358i = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30351a;
        Object obj = this.f30352c;
        Object obj2 = this.b;
        Object obj3 = this.f30358i;
        Object obj4 = this.f30357h;
        Object obj5 = this.f30356g;
        Object obj6 = this.f30355f;
        Object obj7 = this.f30354e;
        Object obj8 = this.f30353d;
        switch (i2) {
            case 0:
                Address address = (Address) obj8;
                Address address2 = (Address) obj7;
                in.swiggy.android.repositories.saveablecontexts.g gVar = (in.swiggy.android.repositories.saveablecontexts.g) obj6;
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj5;
                in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = (in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a) obj4;
                in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                if (address != null) {
                    ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64822d = new in.swiggy.koordinates.compass.analytics.c(address2.getId(), Double.valueOf(address2.getLatitude()), Double.valueOf(address2.getLongitude()), Double.valueOf(in.swiggy.android.repositories.saveablecontexts.g.a(address2, eVar, ((in.swiggy.android.repositories.saveablecontexts.f) gVar.f62852a).o())), Integer.valueOf(in.swiggy.android.discovery.viewmodels.l.s(gVar.b(eVar, null, null), address2)), 32);
                    String id = address.getId();
                    if (com.facebook.appevents.j.C(id != null ? Boolean.valueOf(id.equals(address2.getId())) : null)) {
                        kotlinx.serialization.json.r rVar = n.f30370a;
                        aVar2.d(aVar2.q(str, "address-changed", rVar.d(okio.b0.b(rVar.b, kotlin.jvm.internal.q.a(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a.class)), aVar), "-", str2));
                    }
                }
                return Unit.f87273a;
            case 1:
                Function0 function0 = (Function0) obj8;
                in.swiggy.android.accounts.components.ui.header.m mVar = (in.swiggy.android.accounts.components.ui.header.m) obj7;
                in.swiggy.android.commonapp.search.compose.result.q qVar = (in.swiggy.android.commonapp.search.compose.result.q) obj6;
                String str3 = (String) obj2;
                String str4 = (String) obj;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj5;
                String str5 = (String) obj4;
                in.swiggy.android.logging.error.a aVar3 = (in.swiggy.android.logging.error.a) obj3;
                if (function0 != null && ((Boolean) mVar.invoke()).booleanValue()) {
                    function0.invoke();
                    try {
                        in.swiggy.android.logging.error.b.b(qVar.f31681c, str3, str4, (String) ref$ObjectRef.f87429a, str5, aVar3, null);
                        break;
                    } catch (CancellationException e2) {
                        throw e2;
                    } catch (Exception unused) {
                    }
                }
                return Unit.f87273a;
            default:
                RestaurantEntity restaurantEntity = (RestaurantEntity) obj8;
                WidgetVariant widgetVariant = (WidgetVariant) obj7;
                t0 t0Var = (t0) obj6;
                io.reactivex.internal.disposables.a aVar4 = (io.reactivex.internal.disposables.a) obj5;
                in.swiggy.grouporder.m mVar2 = (in.swiggy.grouporder.m) obj4;
                in.swiggy.grouporder.a aVar5 = (in.swiggy.grouporder.a) obj3;
                in.swiggy.grouporder.analytics.a aVar6 = (in.swiggy.grouporder.analytics.a) obj2;
                in.swiggy.android.tejas.feature.menu.header.model.f fVar = (in.swiggy.android.tejas.feature.menu.header.model.f) obj;
                j0 j0Var = t0Var.f2;
                in.swiggy.android.mvvm.services.k kVarA4 = t0Var.a4();
                in.swiggy.android.commons.utils.contextservice.c cVarT3 = t0Var.T3();
                in.swiggy.android.menu.impl.a aVarV3 = t0Var.V3();
                in.swiggy.android.analytics.interfaces.a aVarK = t0Var.k();
                in.swiggy.android.repositories.interfaces.a aVar7 = t0Var.w;
                if (aVar7 == null) {
                    Intrinsics.l(LogSubCategory.Action.USER);
                    throw null;
                }
                in.swiggy.android.widget.restaurant.commons.services.i iVar = t0Var.A;
                if (iVar == null) {
                    Intrinsics.l("saveRestaurantService");
                    throw null;
                }
                in.swiggy.android.listingkit.handlers.a aVar8 = t0Var.u;
                dagger.a aVar9 = t0Var.H;
                if (aVar9 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                r0 r0Var = new r0(restaurantEntity, widgetVariant, j0Var, kVarA4, cVarT3, aVarV3, aVarK, aVar7, aVar4, iVar, aVar8, mVar2, aVar5, aVar6, fVar, aVar9);
                dagger.b bVar = t0Var.B;
                if (bVar == null) {
                    Intrinsics.l("menuHeaderToolbarViewModelV4Injector");
                    throw null;
                }
                bVar.injectMembers(r0Var);
                r0Var.init();
                return r0Var;
        }
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, int i2) {
        this.f30351a = i2;
        this.f30353d = obj;
        this.f30354e = obj2;
        this.f30355f = obj3;
        this.f30356g = obj4;
        this.f30357h = obj5;
        this.f30358i = obj6;
        this.b = obj7;
        this.f30352c = obj8;
    }
}

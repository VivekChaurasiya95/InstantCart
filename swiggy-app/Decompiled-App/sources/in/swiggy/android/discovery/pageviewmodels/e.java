package in.swiggy.android.discovery.pageviewmodels;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.android.mndutils.navigation.q0;
import in.swiggy.android.mndutils.navigation.y3;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42204a;
    public final /* synthetic */ k b;

    public /* synthetic */ e(k kVar, int i2) {
        this.f42204a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42204a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                if (Intrinsics.e((Boolean) obj, Boolean.FALSE) || !((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) kVar.K4().get())).T()) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(kVar), null, null, new DiscoveryViewModel$listenForBookingHudLoginChanges$1$1(kVar, null), 3);
                }
                return Unit.f87273a;
            case 1:
                if (!((Boolean) obj).booleanValue()) {
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(kVar), null, null, new DiscoveryViewModel$handleConfigData$4$1(kVar, null), 3);
                }
                return Unit.f87273a;
            case 2:
                MediatorLiveData mediatorLiveData = kVar.y3;
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new y3(menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getData().getMenuItem(), kVar.f42242d.s(), new in.swiggy.android.lottieloader.b(22))));
                } else if (listingCardEntity instanceof MenuComboEntity) {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new q0(((MenuComboEntity) listingCardEntity).getData(), "DiscoveryViewModel")));
                }
                return Unit.f87273a;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue) {
                    kVar.A5();
                }
                kVar.x4().m(zBooleanValue);
                return Unit.f87273a;
            case 4:
                VegModeToggleState vegModeToggleState = (VegModeToggleState) obj;
                vegModeToggleState.getClass();
                VegModeToggleState vegModeToggleState2 = VegModeToggleState.NONE;
                ObservableField observableField = kVar.g3;
                if (vegModeToggleState == vegModeToggleState2) {
                    observableField.f(kVar.c2);
                    o0.u5(kVar.t4());
                    kVar.t4().j3.f(true);
                    kVar.t4().j3.b();
                } else {
                    observableField.f(kVar.b2);
                    o0.u5(kVar.t4());
                    kVar.t4().j3.f(true);
                    kVar.t4().j3.b();
                }
                return Unit.f87273a;
            case 5:
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                in.swiggy.android.feature.landing.croutonbanner.b bVarI4 = kVar.i4();
                CartCroutonPage cartCroutonPage = CartCroutonPage.PATHWAYS;
                in.swiggy.android.feature.landing.croutonbanner.c cVar = (in.swiggy.android.feature.landing.croutonbanner.c) kVar.H.get(num);
                if (cVar == null) {
                    cVar = new in.swiggy.android.feature.landing.croutonbanner.c();
                }
                bVarI4.d(cartCroutonPage, cVar, String.valueOf(iIntValue), kVar);
                return Unit.f87273a;
            case 6:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                return Boolean.valueOf(in.swiggy.matchhours.utils.g.a(kVar.w4()));
            case 7:
                kVar.W2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.g0(((Boolean) obj).booleanValue())));
                return Unit.f87273a;
            case 8:
                Object obj2 = kVar.j4().get();
                obj2.getClass();
                in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj2, "deeplink", (String) obj, null, 4);
                return Unit.f87273a;
            case 9:
                kVar.J3.setValue(new in.swiggy.android.commons.utils.l((in.swiggy.android.mxn.grid.nativemxn.u) obj));
                return Unit.f87273a;
            case 10:
                if (((Boolean) obj).booleanValue()) {
                    kVar.K5(false);
                } else {
                    kVar.t4().z5();
                }
                return Unit.f87273a;
            case 11:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                in.swiggy.android.discovery.usecases.y yVar = kVar.L3;
                boolean zE = Intrinsics.e(yVar != null ? Boolean.valueOf(yVar.d4()) : null, Boolean.TRUE);
                boolean z = kVar.s4().a2;
                if (zBooleanValue2 && !zE && !z) {
                    kVar.f4.a(Unit.f87273a);
                }
                return Unit.f87273a;
            case 12:
                kVar.T2.f(((Integer) obj).intValue());
                kVar.M5();
                return Unit.f87273a;
            case 13:
                kVar.y3.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj, kVar.f42242d.c())));
                return Unit.f87273a;
            default:
                kVar.y3.setValue(new in.swiggy.android.commons.utils.l(new b1((in.swiggy.koordinates.addressDefaulting.models.i) obj, kVar.f42242d.c())));
                return Unit.f87273a;
        }
    }
}

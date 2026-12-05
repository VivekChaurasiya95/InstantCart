package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import in.swiggy.android.mndutils.navigation.q0;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49432a;
    public final /* synthetic */ u b;

    public /* synthetic */ s(u uVar, int i2) {
        this.f49432a = i2;
        this.b = uVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f49432a;
        boolean z = true;
        u uVar = this.b;
        switch (i2) {
            case 0:
                ListingCardEntity listingCardEntity = (ListingCardEntity) obj;
                listingCardEntity.getClass();
                if (listingCardEntity instanceof MenuItemV2Entity) {
                    MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
                    uVar.h4(new in.swiggy.android.feature.landing.navigation.m(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getAnalyticsData(), new in.swiggy.android.feature.collection.compose.a(14)));
                } else if (listingCardEntity instanceof MenuComboEntity) {
                    uVar.c4.setValue(new in.swiggy.android.commons.utils.l(new q0(((MenuComboEntity) listingCardEntity).getData(), "LandingCollectionFragmentViewModel")));
                }
                return Unit.f87273a;
            case 1:
                uVar.R3.postValue(Boolean.TRUE);
                return Unit.f87273a;
            case 2:
                uVar.K1(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 3:
                uVar.W4().c();
                return Unit.f87273a;
            case 4:
                ObservableInt observableInt = uVar.W2;
                ObservableInt observableInt2 = (ObservableInt) obj;
                observableInt2.getClass();
                if (observableInt2.b != 8 || uVar.Z2.b != 8) {
                    observableInt.f(8);
                } else if (!uVar.D3) {
                    observableInt.f(0);
                }
                uVar.y5();
                return Unit.f87273a;
            case 5:
                in.swiggy.android.listingkit.interfaces.k.v(uVar.I(), "deeplink", (String) obj, null, 4);
                return Unit.f87273a;
            case 6:
                ((in.swiggy.matchhours.utils.g) obj).getClass();
                return Boolean.valueOf(uVar.A5());
            case 7:
                in.swiggy.koordinates.core.e eVar = (in.swiggy.koordinates.core.e) obj;
                uVar.U = eVar;
                in.swiggy.android.repositories.saveablecontexts.d dVarZ3 = uVar.Z3();
                in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) uVar.X3()).f85010f.getValue()).b;
                dVarZ3.f62835d.onNext(eVar);
                if (uVar.g1) {
                    uVar.p1 = true;
                } else {
                    uVar.N2.f(false);
                    f.A4(uVar, null, 3);
                }
                return Unit.f87273a;
            default:
                int iIntValue = ((Integer) obj).intValue();
                ObservableArrayList observableArrayList = uVar.Z;
                if (observableArrayList.isEmpty() || iIntValue >= observableArrayList.size()) {
                    z = false;
                } else {
                    if ((observableArrayList.get(iIntValue) instanceof in.swiggy.android.feature.landing.facets.a) || (observableArrayList.get(iIntValue) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        uVar.U2.f(0);
                    }
                    if (observableArrayList.get(iIntValue) instanceof in.swiggy.android.feature.menuv2.viewmodel.k) {
                        uVar.Z2.f(0);
                    }
                    if (!(observableArrayList.get(iIntValue) instanceof in.swiggy.android.feature.landing.facets.a) && !(observableArrayList.get(iIntValue) instanceof in.swiggy.android.discovery.viewmodels.e)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
        }
    }
}

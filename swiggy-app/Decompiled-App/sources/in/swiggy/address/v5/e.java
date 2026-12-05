package in.swiggy.address.v5;

import android.content.SharedPreferences;
import androidx.compose.foundation.lazy.staggeredgrid.t;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.google.android.play.core.splitinstall.l;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.ui.addAddress.f;
import in.swiggy.address.v5.data.AddressComponentType;
import in.swiggy.address.v5.ui.SnapMode;
import in.swiggy.address.v5.ui.errorDialog.data.g;
import in.swiggy.address.v5.ui.errorDialog.data.h;
import in.swiggy.address.v5.ui.j;
import in.swiggy.android.addresskit.models.AddressPageMetaData;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.compass.reverseGeocode.q;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends ViewModel {
    public final a A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f28982a;
    public final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f28983c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f28984d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.c f28985e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final IFeatureFlags f28986f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f28987g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Address f28988h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f28989i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f28990j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Boolean f28991k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final t f28992l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f28993m;
    public final e0 n;
    public final e0 o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final j0 r;
    public final d0 s;
    public in.swiggy.address.v5.ui.map.b t;
    public AddressPageMetaData u;
    public final in.swiggy.address.v5.ui.errorDialog.c v;
    public final e0 w;
    public final q0 x;
    public final e0 y;
    public dagger.a z;

    public e(in.swiggy.koordinates.compass.core.b bVar, q qVar, in.swiggy.android.analytics.interfaces.a aVar, dagger.a aVar2, in.swiggy.android.tejas.feature.address.v2.usecase.c cVar, IFeatureFlags iFeatureFlags) {
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        this.f28982a = bVar;
        this.b = qVar;
        this.f28983c = aVar;
        this.f28984d = aVar2;
        this.f28985e = cVar;
        this.f28986f = iFeatureFlags;
        this.f28987g = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 23));
        Address address = new Address();
        address.T0(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        address.U0(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.f28988h = address;
        q0 q0VarA = i.a(j.f29057a);
        this.f28989i = q0VarA;
        this.f28990j = i.d(q0VarA);
        t tVar = new t(aVar);
        this.f28992l = tVar;
        this.f28993m = (e0) tVar.f4235d;
        this.n = (e0) tVar.f4237f;
        this.o = (e0) tVar.f4239h;
        MutableLiveData mutableLiveData = new MutableLiveData(f.f28866a);
        this.p = mutableLiveData;
        this.q = mutableLiveData;
        j0 j0VarB = k.b(0, 0, null, 7);
        this.r = j0VarB;
        this.s = i.c(j0VarB);
        in.swiggy.address.v5.ui.errorDialog.c cVar2 = new in.swiggy.address.v5.ui.errorDialog.c(aVar);
        this.v = cVar2;
        this.w = cVar2.f29033c;
        q0 q0VarA2 = i.a(null);
        this.x = q0VarA2;
        this.y = i.d(q0VarA2);
        this.A = new a(this, 3);
    }

    public static void U3(e eVar, double d2, double d3, boolean z) {
        in.swiggy.address.v5.ui.map.b.n(eVar.N3(), new in.swiggy.koordinates.core.e(d2, d3), z, eVar.A, true, null, new b(eVar, d2, d3, z), 112);
    }

    public final void J3() {
        q0 q0Var = this.x;
        in.swiggy.android.dls.compose.tooltip.i iVar = (in.swiggy.android.dls.compose.tooltip.i) q0Var.getValue();
        if (iVar == null || !Intrinsics.e(iVar.f44925e.f44935a, "Drag this pin to the exact location")) {
            return;
        }
        q0Var.k(null);
    }

    public final void K3(in.swiggy.address.v5.ui.externalNavigation.a aVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressViewModelV5$emitNavigationEvent$1(this, aVar, null), 3);
    }

    public final void L3(h hVar) {
        String str;
        hVar.getClass();
        String strD = N3().d(p0.c());
        Map mapP3 = P3();
        in.swiggy.address.v5.ui.errorDialog.c cVar = this.v;
        cVar.getClass();
        Object value = cVar.b.getValue();
        in.swiggy.address.v5.ui.errorDialog.data.i iVar = value instanceof in.swiggy.address.v5.ui.errorDialog.data.i ? (in.swiggy.address.v5.ui.errorDialog.data.i) value : null;
        g gVar = g.f29040a;
        in.swiggy.address.v5.ui.errorDialog.data.d dVar = in.swiggy.address.v5.ui.errorDialog.data.d.f29037a;
        in.swiggy.address.v5.ui.errorDialog.data.c cVar2 = in.swiggy.address.v5.ui.errorDialog.data.c.f29036a;
        in.swiggy.address.v5.ui.errorDialog.data.b bVar = in.swiggy.address.v5.ui.errorDialog.data.b.f29035a;
        in.swiggy.address.v5.ui.errorDialog.data.a aVar = in.swiggy.address.v5.ui.errorDialog.data.a.f29034a;
        if (iVar != null) {
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put(EntityTileTextContainer.TITLE, iVar.f29041a);
            if (hVar.equals(aVar)) {
                str = "dismiss";
            } else if (hVar.equals(bVar)) {
                str = "go_back";
            } else if (hVar.equals(cVar2) || hVar.equals(dVar) || (hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.e) || (hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.f)) {
                str = "retry";
            } else {
                if (!hVar.equals(gVar)) {
                    p.j();
                    return;
                }
                str = "search_manually";
            }
            mapBuilder.put("sub_type", str);
            MapBuilder mapBuilderB = mapBuilder.b();
            in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f29032a;
            r rVar = in.swiggy.android.commons.utils.t.f32023a;
            rVar.getClass();
            z1 z1Var = z1.f88597a;
            aVar2.d(aVar2.s("pin-selection-screen", "click-error-dialog", strD, 9999, rVar.d(new r0(z1Var, z1Var), mapBuilderB), mapP3));
        }
        if (hVar.equals(aVar)) {
            cVar.a();
            return;
        }
        if (hVar.equals(bVar)) {
            cVar.a();
            K3(in.swiggy.address.v5.ui.externalNavigation.c.f29048a);
            return;
        }
        if (hVar.equals(cVar2)) {
            cVar.a();
            M3();
            return;
        }
        if (hVar.equals(dVar)) {
            cVar.a();
            Y3();
            return;
        }
        if (hVar.equals(gVar)) {
            X3(AddressComponentType.ERROR_DIALOG);
            return;
        }
        if (hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.f) {
            cVar.a();
            in.swiggy.address.v5.ui.errorDialog.data.f fVar = (in.swiggy.address.v5.ui.errorDialog.data.f) hVar;
            in.swiggy.koordinates.core.e eVar = fVar.f29039a;
            U3(this, eVar.f85061a, eVar.b, fVar.b);
            return;
        }
        if (!(hVar instanceof in.swiggy.address.v5.ui.errorDialog.data.e)) {
            p.j();
            return;
        }
        cVar.a();
        in.swiggy.address.v5.ui.errorDialog.data.e eVar2 = (in.swiggy.address.v5.ui.errorDialog.data.e) hVar;
        V3(eVar2.f29038a, eVar2.b);
    }

    public final void M3() {
        in.swiggy.address.v5.ui.map.b bVarN3 = N3();
        String addressId = O3().getAddressId();
        addressId.getClass();
        bVarN3.b(addressId, new AddressViewModelV5$fetchAddress$1(0, this.v, in.swiggy.address.v5.ui.errorDialog.c.class, "handleFailureForFetchAddress", "handleFailureForFetchAddress()V", 0), this.A);
    }

    public final in.swiggy.address.v5.ui.map.b N3() {
        in.swiggy.address.v5.ui.map.b bVar = this.t;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("addressMapManager");
        throw null;
    }

    public final AddressPageMetaData O3() {
        AddressPageMetaData addressPageMetaData = this.u;
        if (addressPageMetaData != null) {
            return addressPageMetaData;
        }
        Intrinsics.l("addressPageMetaData");
        throw null;
    }

    public final Map P3() {
        return p0.g(new Pair("uuid", (String) this.f28987g.getF87262a()), new Pair("screen-source", O3().getSource()), new Pair("is_edit", String.valueOf(O3().isEditMode())), new Pair("is_international", String.valueOf(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) this.f28984d.get())).S())));
    }

    public final MutableLiveData Q3() {
        return this.q;
    }

    public final void R3(boolean z) {
        t tVar = this.f28992l;
        if (!z) {
            tVar.l(N3().d(p0.c()), "dismiss", P3());
        }
        com.airbnb.lottie.compose.a.B(z, (q0) tVar.f4238g, null);
    }

    public final void S3(boolean z) {
        String googlePlaceId;
        e eVar = this;
        if (!(eVar.f28990j.f87960a.getValue() instanceof j) || eVar.u == null) {
            return;
        }
        String addressId = eVar.O3().getAddressId();
        a aVar = eVar.A;
        if (addressId != null && addressId.length() != 0) {
            eVar.N3().u(aVar);
            eVar.M3();
        } else if (eVar.O3().isEditMode()) {
            eVar.N3().u(aVar);
            double latitude = eVar.f28988h.getLatitude();
            double longitude = eVar.f28988h.getLongitude();
            eVar = this;
            eVar.N3().l(new in.swiggy.koordinates.core.e(latitude, longitude), aVar, new c(this, latitude, longitude));
        } else {
            String googlePlaceId2 = eVar.O3().getGooglePlaceId();
            if (googlePlaceId2 != null && googlePlaceId2.length() != 0) {
                eVar.N3().u(aVar);
                String googlePlaceId3 = eVar.O3().getGooglePlaceId();
                googlePlaceId3.getClass();
                eVar.V3(googlePlaceId3, eVar.O3().getSearchedLocationData());
            } else if (eVar.O3().isModifyMode()) {
                if (z) {
                    eVar.N3().u(aVar);
                }
                U3(eVar, eVar.f28988h.getLatitude(), eVar.f28988h.getLongitude(), true);
            } else {
                IFeatureFlags iFeatureFlags = eVar.f28986f;
                iFeatureFlags.getClass();
                String value = iFeatureFlags.getValue("retain_pin_with_selected_latlng");
                if (value == null) {
                    value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                boolean zO = com.facebook.appevents.j.O(value, false);
                in.swiggy.koordinates.compass.core.b bVar = eVar.f28982a;
                if (zO) {
                    if (eVar.O3().isSelectMode() && z) {
                        eVar.Y3();
                    } else {
                        eVar.N3().u(aVar);
                        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar;
                        U3(eVar, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar.f85010f.getValue()).f84864a.b, z);
                        eVar = this;
                    }
                } else if (z) {
                    Y3();
                    eVar = this;
                } else {
                    N3().u(aVar);
                    in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar;
                    eVar = this;
                    U3(eVar, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).f84864a.f85061a, ((in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue()).f84864a.b, false);
                }
            }
        }
        String addressId2 = eVar.O3().getAddressId();
        if ((addressId2 == null || addressId2.length() == 0) && !eVar.O3().isEditMode() && (((googlePlaceId = eVar.O3().getGooglePlaceId()) == null || googlePlaceId.length() == 0) && !z)) {
            return;
        }
        dagger.a aVar2 = eVar.z;
        if (aVar2 == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        int i2 = 1;
        if (((SharedPreferences) aVar2.get()).getBoolean("address_pin_ftue_tooltip", true)) {
            String strD = eVar.N3().d(p0.c());
            Map mapP3 = eVar.P3();
            in.swiggy.android.analytics.interfaces.a aVar3 = eVar.f28983c;
            aVar3.d(aVar3.v(9999, "pin-selection-screen", "impression-ftue-tooltip", strD, mapP3));
            ArrowPosition arrowPosition = ArrowPosition.CENTER;
            ArrowDirection arrowDirection = ArrowDirection.SOUTH;
            in.swiggy.android.dls.compose.tooltip.k kVar = new in.swiggy.android.dls.compose.tooltip.k("Move the pin to change location");
            in.swiggy.android.dls.icon.compose.b bVar2 = l.f22822c;
            if (bVar2 == null) {
                bVar2 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp);
                l.f22822c = bVar2;
            }
            in.swiggy.android.dls.compose.tooltip.i iVar = new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, kVar, 0L, new in.swiggy.android.dls.compose.tooltip.j(bVar2, IconColor.TEXT_COLOR_HIGHEST_EMPHASIS, true, null, new a(eVar, i2)), new a(eVar, 2), 32);
            q0 q0Var = eVar.x;
            q0Var.getClass();
            q0Var.l(null, iVar);
            dagger.a aVar4 = eVar.z;
            if (aVar4 == null) {
                Intrinsics.l("mSharedPreferences");
                throw null;
            }
            Object obj = aVar4.get();
            obj.getClass();
            com.facebook.appevents.internal.e.P((SharedPreferences) obj, "address_pin_ftue_tooltip", Boolean.FALSE);
        }
    }

    public final void T3(AddressPageMetaData addressPageMetaData) {
        String googlePlaceId;
        if (addressPageMetaData == null) {
            K3(in.swiggy.address.v5.ui.externalNavigation.c.f29048a);
            return;
        }
        this.u = addressPageMetaData;
        String address = O3().getAddress();
        if (address != null) {
            Object objA = m.t().a(address, Address.class);
            objA.getClass();
            this.f28988h = (Address) objA;
        }
        AddressPageMetaData addressPageMetaDataO3 = O3();
        t tVar = this.f28992l;
        tVar.getClass();
        tVar.f4233a = addressPageMetaDataO3.isAddMode() && ((googlePlaceId = addressPageMetaDataO3.getGooglePlaceId()) == null || googlePlaceId.length() == 0);
        in.swiggy.address.formV2.data.i iVar = PoiLabellingXpVariant.Companion;
        String value = this.f28986f.getValue("tower_and_floor");
        if (value == null) {
            value = "disabled";
        }
        iVar.getClass();
        PoiLabellingXpVariant poiLabellingXpVariantA = in.swiggy.address.formV2.data.i.a(value);
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        Address address2 = this.f28988h;
        this.t = new in.swiggy.address.v5.ui.map.b(viewModelScope, this.b, this.f28982a, this.f28983c, this.f28985e, address2, (address2.getLatitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || this.f28988h.getLongitude() == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f28982a).f85010f.getValue()).f84864a : new in.swiggy.koordinates.core.e(this.f28988h.getLatitude(), this.f28988h.getLongitude()), O3(), this.f28993m, this.f28986f, poiLabellingXpVariantA, P3());
        n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new AddressViewModelV5$initStateListenersForEvent$1(this, null), 2);
        n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new AddressViewModelV5$initStateListenersForEvent$2(this, null), 2);
        n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new AddressViewModelV5$initStateListenersForEvent$3(this, null), 2);
    }

    public final void V3(String str, SearchedLocationUiDataConfiguration searchedLocationUiDataConfiguration) {
        N3().m(str, searchedLocationUiDataConfiguration, this.A, new androidx.compose.foundation.gestures.h(16, this, str, searchedLocationUiDataConfiguration));
    }

    public final void W3() {
        in.swiggy.address.v5.ui.map.b bVarN3 = N3();
        bVarN3.u = false;
        bVarN3.v++;
    }

    public final void X3(AddressComponentType addressComponentType) {
        addressComponentType.getClass();
        int i2 = d.b[addressComponentType.ordinal()];
        if (i2 == 1) {
            this.f28992l.k(N3().d(p0.c()), "search_bar", P3());
        } else if (i2 == 2) {
            N3().g("click-search-bar", false);
        }
        K3(in.swiggy.address.v5.ui.externalNavigation.f.f29051a);
    }

    public final void Y3() {
        N3().i(this.A, new AddressViewModelV5$onGpsLocationGranted$1(0, this.v, in.swiggy.address.v5.ui.errorDialog.c.class, "handleFailureForLocateMe", "handleFailureForLocateMe()V", 0));
    }

    public final void Z3(AddressComponentType addressComponentType) {
        addressComponentType.getClass();
        int i2 = d.b[addressComponentType.ordinal()];
        if (i2 == 1) {
            this.f28992l.k(N3().d(p0.c()), "grant-permission-cta", P3());
        } else if (i2 == 2) {
            N3().g("click-floaty-location-cta", false);
        }
        c4();
    }

    public final void a4() {
        Map mapP3 = P3();
        in.swiggy.android.analytics.interfaces.a aVar = this.f28983c;
        aVar.d(aVar.v(9999, "pin-selection-screen", "click-back-button", "-", mapP3));
        Map mapP4 = P3();
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f28983c;
        aVar2.d(aVar2.v(9999, "pin-selection-screen", "click-back-button", "-", mapP4));
        K3(in.swiggy.address.v5.ui.externalNavigation.c.f29048a);
    }

    public final void b4(String str, boolean z) {
        Object next;
        str.getClass();
        J3();
        Object value = this.f28990j.f87960a.getValue();
        in.swiggy.address.v5.ui.m mVar = value instanceof in.swiggy.address.v5.ui.m ? (in.swiggy.address.v5.ui.m) value : null;
        if (mVar == null) {
            return;
        }
        Iterator it = mVar.f29074g.f29063g.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.address.ui.map.data.c) next).f28924a, str));
        in.swiggy.address.ui.map.data.c cVar = (in.swiggy.address.ui.map.data.c) next;
        if (cVar == null) {
            return;
        }
        in.swiggy.koordinates.core.e eVar = cVar.f28925c;
        String str2 = cVar.f28924a;
        in.swiggy.address.v5.ui.map.b bVarN3 = N3();
        in.swiggy.address.searchLocation.ui.addressComponent.e eVar2 = new in.swiggy.address.searchLocation.ui.addressComponent.e(2);
        a aVar = this.A;
        aVar.getClass();
        bVarN3.q("click-poi-label", bVarN3.d(p0.g(new Pair("selected_label_id", kotlinx.serialization.json.m.c(str2)), new Pair("map_label_select", kotlinx.serialization.json.m.b(Integer.valueOf(z ? 1 : 0))))), true);
        in.swiggy.address.v5.ui.k kVar = bVarN3.w.f29074g;
        if (Intrinsics.e(bVarN3.D, str2)) {
            return;
        }
        if (!kVar.f29068l) {
            in.swiggy.address.ui.map.data.c cVar2 = kVar.f29064h;
            if (Intrinsics.e(cVar2 != null ? cVar2.f28924a : null, str2)) {
                return;
            }
        }
        bVarN3.D = str2;
        bVarN3.s(eVar);
        in.swiggy.address.v5.ui.m mVarA = in.swiggy.address.v5.ui.m.a(bVarN3.w, eVar, null, SnapMode.TOWER_CLICK, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.address.v5.ui.k.a(kVar, null, null, false, true, null, null, null, cVar, false, false, z, 371), true, null, 3894);
        bVarN3.w = mVarA;
        aVar.invoke(mVarA);
        in.swiggy.address.v5.ui.map.b.n(bVarN3, eVar, true, aVar, false, cVar.f28924a, new com.moengage.pushbase.internal.action.b(bVarN3, aVar, eVar2), 64);
    }

    public final void c4() {
        this.p.setValue(in.swiggy.address.ui.addAddress.d.f28864a);
    }

    public final void d4(in.swiggy.address.ui.addAddress.b bVar) {
        t tVar = this.f28992l;
        q0 q0Var = (q0) tVar.f4236e;
        q0 q0Var2 = (q0) tVar.f4234c;
        q0Var2.getClass();
        q0Var2.l(null, bVar);
        if (!tVar.f4233a || (bVar instanceof f) || (bVar instanceof in.swiggy.address.ui.addAddress.a)) {
            q0Var.getClass();
            q0Var.l(null, in.swiggy.address.v5.ui.permissionCard.a.f29202a);
        } else {
            in.swiggy.address.v5.ui.permissionCard.e eVar = new in.swiggy.address.v5.ui.permissionCard.e(bVar);
            q0Var.getClass();
            q0Var.l(null, eVar);
        }
    }
}

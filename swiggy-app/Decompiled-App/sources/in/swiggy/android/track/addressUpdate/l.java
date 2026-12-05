package in.swiggy.android.track.addressUpdate;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.referral.y;
import in.swiggy.android.swiggylynx.plugin.decx_chat.OrderType;
import in.swiggy.android.tejas.commons.oldapi.models.FeeDetail;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;
    public OrderType B;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.deliveryInstructions.usecase.a f66211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.addressUpdate.usecase.f f66212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f66213f = "track_v4";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f66214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Address f66215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f66216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f66217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f66218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f66219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f66220m;
    public in.swiggy.android.commons.utils.a n;
    public IFeatureFlags o;
    public in.swiggy.android.swiggylocation.base.a p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final q0 s;
    public final e0 t;
    public final MutableLiveData u;
    public final q0 v;
    public final e0 w;
    public final Lazy x;
    public final String y;
    public final int z;

    public l(in.swiggy.android.tejas.deliveryInstructions.usecase.a aVar, in.swiggy.android.track.addressUpdate.usecase.f fVar) {
        this.f66211d = aVar;
        this.f66212e = fVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.q = mutableLiveData;
        this.r = mutableLiveData;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
        this.s = q0VarA;
        this.t = kotlinx.coroutines.flow.i.d(q0VarA);
        this.u = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        new MutableLiveData(bool);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(bool);
        this.v = q0VarA2;
        this.w = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.x = LazyKt.lazy(new in.swiggy.android.tejas.im.feature.model.localinstamartitem.a(23));
        this.y = "https://media-assets.swiggy.com/shivangi/New%20TS%20with%20DND/location%20icon.png";
        this.z = com.bumptech.glide.d.Q();
        this.A = LazyKt.lazy(new in.swiggy.android.searchresults.shimmer.a(this, 17));
    }

    public static final void R3(l lVar) {
        ArrayList arrayList;
        Object failure;
        String strS3;
        e0 e0Var = lVar.t;
        p0 p0Var = e0Var.f87960a;
        p0 p0Var2 = e0Var.f87960a;
        String str = (((List) p0Var.getValue()).isEmpty() || (((List) p0Var2.getValue()).size() == 1 && ((in.swiggy.android.composer.feature.addressHalfCard.data.a) CollectionsKt.U((List) p0Var2.getValue())).f37793c)) ? "impression-half-card-no-deliverable-address" : "impression-half-card-choose-a-delivery-address";
        if (str.equals("impression-half-card-no-deliverable-address")) {
            Address address = lVar.f66215h;
            strS3 = S3(address != null ? address.getId() : null, null, null);
        } else {
            List list = (List) p0Var2.getValue();
            List listA = list != null ? arrow.core.extensions.list.functorFilter.a.a(list, new in.swiggy.android.tejas.feature.tracking.a(10)) : null;
            if (listA != null) {
                arrayList = new ArrayList(b0.q(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(((in.swiggy.android.composer.feature.addressHalfCard.data.a) it.next()).f37792a);
                }
            } else {
                arrayList = null;
            }
            Address address2 = lVar.f66215h;
            String id = address2 != null ? address2.getId() : null;
            float f2 = lVar.f66217j;
            try {
                kotlin.k kVar = Result.b;
                JSONObject jSONObject = new JSONObject();
                if (id == null) {
                    id = "-";
                }
                jSONObject.put("current_address_id", id);
                if (arrayList != null && !arrayList.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        jSONArray.put((String) it2.next());
                    }
                    jSONObject.put("servicable_address_id", jSONArray);
                }
                jSONObject.put(FeeDetail.FEE_TYPE_LONG_DISTANCE, Float.valueOf(f2));
                failure = JSONObjectInstrumentation.toString(jSONObject);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            kotlin.k kVar3 = Result.b;
            if (failure instanceof Result.Failure) {
                failure = "{}";
            }
            strS3 = (String) failure;
        }
        lVar.T3().a(lVar.T3().f(9999, lVar.f66213f, str, lVar.f66214g, strS3));
    }

    public static String S3(String str, String str2, Float f2) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject();
            if (str == null) {
                str = "-";
            }
            jSONObject.put("current_address_id", str);
            if (str2 != null) {
                jSONObject.put("old_address_id", str2);
            }
            if (f2 != null) {
                jSONObject.put(FeeDetail.FEE_TYPE_LONG_DISTANCE, Float.valueOf(f2.floatValue()));
            }
            failure = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = "{}";
        }
        return (String) failure;
    }

    public static int U3(String str) {
        String upperCase;
        if (str != null) {
            upperCase = str.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        } else {
            upperCase = null;
        }
        if (Intrinsics.e(upperCase, "HOME")) {
            return in.swiggy.android.dls.i.dls_home_outlined_20dp;
        }
        return Intrinsics.e(upperCase, "WORK") ? in.swiggy.android.dls.i.dls_work_outlined_20dp : in.swiggy.android.dls.i.dls_location_outlined_20dp;
    }

    public final in.swiggy.android.analytics.interfaces.a T3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f66220m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void V3() {
        in.swiggy.koordinates.core.e eVar;
        this.u.postValue(in.swiggy.android.composer.feature.poac.ui.event.b.f38124a);
        Address address = this.f66215h;
        if (address != null) {
            eVar = new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude());
        } else {
            in.swiggy.koordinates.compass.core.b bVar = this.f66218k;
            if (bVar == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a;
        }
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackAddressHalfCardViewModel$populateBottomSheet$$inlined$ioScope$1(null, this, eVar), 2);
    }

    public final void W3(String str, LocationHalfCardAction locationHalfCardAction) {
        str.getClass();
        locationHalfCardAction.getClass();
        String str2 = this.f66214g;
        if (str2 != null) {
            androidx.compose.foundation.contextmenu.j jVar = new androidx.compose.foundation.contextmenu.j(locationHalfCardAction == LocationHalfCardAction.SELECTED_SAVED_ADDRESS, this, 10);
            y yVar = new y(9, this, str2, str);
            in.swiggy.android.dls.compose.filterchip.dropdown.a aVar = new in.swiggy.android.dls.compose.filterchip.dropdown.a(this, str2, locationHalfCardAction, 24);
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.n(new q(new q(new TrackAddressHalfCardViewModel$updateDelAddressApiCall$1(jVar, null), this.f66211d.b(new in.swiggy.android.tejas.deliveryInstructions.e(str2, new in.swiggy.android.tejas.deliveryInstructions.c(null, null, str, null, null, null, null, 120), "address_change"))), new TrackAddressHalfCardViewModel$updateDelAddressApiCall$2(yVar, aVar, null), 3), new TrackAddressHalfCardViewModel$updateDelAddressApiCall$3(aVar, null), 1), ViewModelKt.getViewModelScope(this));
        }
    }
}

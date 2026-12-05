package in.swiggy.android.track.deliveryInstructions;

import android.content.SharedPreferences;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.pos.service.grpc.v1.DeliveryInstructions;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.referral.y;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import in.swiggy.android.track.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes7.dex */
public final class c extends ViewModel {
    public final MutableLiveData A;
    public final MutableLiveData B;
    public final MutableLiveData C;
    public final in.swiggy.android.swiggylynx.webchromeclient.a D;
    public final LinkedHashMap E;
    public DeliveryInstructions F;
    public final MutableLiveData G;
    public final MutableLiveData H;
    public final in.swiggy.android.mvvm.viewmodels.address.e I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.address.v2.usecase.c f66283a;
    public final in.swiggy.android.tejas.deliveryInstructions.usecase.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f66284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f66285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SharedPreferences f66286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f66287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f66288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Address f66289h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final MutableLiveData f66290i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f66291j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f66292k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f66293l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.customisationsheets.analytics.interfaces.a f66294m;
    public final MutableLiveData n;
    public final MutableLiveData o;
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final a r;
    public final a s;
    public final Lazy t;
    public in.swiggy.android.composer.feature.deliveryInstructions.data.f u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final MutableLiveData z;

    public c(in.swiggy.android.tejas.feature.address.v2.usecase.c cVar, in.swiggy.android.tejas.deliveryInstructions.usecase.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar2, k kVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar2) {
        cVar2.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        this.f66283a = cVar;
        this.b = aVar;
        this.f66284c = cVar2;
        this.f66285d = kVar;
        this.f66286e = sharedPreferences;
        MutableLiveData mutableLiveData = new MutableLiveData(new in.swiggy.android.composer.feature.deliveryInstructions.data.b(false, ""));
        this.f66290i = mutableLiveData;
        this.f66291j = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.f66292k = mutableLiveData2;
        this.f66293l = mutableLiveData2;
        this.f66294m = new in.swiggy.android.customisationsheets.analytics.interfaces.a(aVar2, 2);
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData3 = new MutableLiveData(bool);
        this.n = mutableLiveData3;
        this.o = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData(bool);
        this.p = mutableLiveData4;
        this.q = mutableLiveData4;
        this.r = new a(this, 0);
        this.s = new a(this, 1);
        this.t = LazyKt.lazy(new a(this, 2));
        this.u = new in.swiggy.android.composer.feature.deliveryInstructions.data.f(false, "");
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.v = mutableLiveData5;
        this.w = mutableLiveData5;
        MutableLiveData mutableLiveData6 = new MutableLiveData(new in.swiggy.android.composer.feature.deliveryInstructions.data.d("", "", "", false));
        this.x = mutableLiveData6;
        this.y = mutableLiveData6;
        MutableLiveData mutableLiveData7 = new MutableLiveData(bool);
        this.z = mutableLiveData7;
        this.A = mutableLiveData7;
        MutableLiveData mutableLiveData8 = new MutableLiveData(bool);
        this.B = mutableLiveData8;
        this.C = mutableLiveData8;
        this.D = new in.swiggy.android.swiggylynx.webchromeclient.a(this, 12);
        this.E = new LinkedHashMap();
        MutableLiveData mutableLiveData9 = new MutableLiveData();
        this.G = mutableLiveData9;
        this.H = mutableLiveData9;
        this.I = new in.swiggy.android.mvvm.viewmodels.address.e(this, 20);
    }

    public static final void J3(c cVar) {
        String string = cVar.f66285d.getString(n.fetch_address_error);
        cVar.p.setValue(Boolean.FALSE);
        cVar.f66292k.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.a(string, new b(cVar, string, 0)));
        cVar.f66290i.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.b(false, ""));
    }

    public final void K3() {
        this.f66292k.setValue(null);
    }

    public final String L3(String str, String str2) {
        HashMap mapE = p0.e(new Pair("id", str2));
        int iN = this.f66285d.n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
        return in.swiggy.android.commons.utils.contextservice.c.f(this.f66284c, iN, iN, str, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String M3() {
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = new VoiceDirectionsBaseAnalyticsData(0);
        voiceDirectionsBaseAnalyticsData.orderId = this.f66287f;
        DeliveryInstructions deliveryInstructions = this.F;
        voiceDirectionsBaseAnalyticsData.textNote = deliveryInstructions != null ? deliveryInstructions.getDirections_to_reach() : null;
        Address address = this.f66289h;
        voiceDirectionsBaseAnalyticsData.voiceNoteUri = address != null ? address.getVoiceDirectionsUri() : null;
        voiceDirectionsBaseAnalyticsData.addressId = this.f66288g;
        Address address2 = this.f66289h;
        String voiceDirectionsUri = address2 != null ? address2.getVoiceDirectionsUri() : null;
        voiceDirectionsBaseAnalyticsData.is_autoplay = String.valueOf(1 ^ ((voiceDirectionsUri == null || voiceDirectionsUri.length() == 0) ? 1 : 0));
        r rVar = t.f32023a;
        rVar.getClass();
        return rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData);
    }

    public final void N3(ArrayList arrayList, Function0 function0, Function1 function1, boolean z) {
        String str = this.f66287f;
        if (str != null) {
            i.o(new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(new q(new q(new DeliveryInstructionViewModel$makeOrderEditApiCall$1$1(this, null), this.b.b(new in.swiggy.android.tejas.deliveryInstructions.e(str, new in.swiggy.android.tejas.deliveryInstructions.c(arrayList, Boolean.valueOf(z), null, null, null, null, null, 124), "delivery_instructions"))), new DeliveryInstructionViewModel$makeOrderEditApiCall$1$2(function1, this, function0, null), 3), new DeliveryInstructionViewModel$makeOrderEditApiCall$1$3(this, null), 0), new DeliveryInstructionViewModel$makeOrderEditApiCall$1$4(function0, null), 1), ViewModelKt.getViewModelScope(this));
        }
    }

    public final void O3(String str) {
        str.getClass();
        i.o(new kotlinx.coroutines.flow.n(new q(new q(new DeliveryInstructionViewModel$refreshAddress$1(this, null), this.f66283a.b(str)), new DeliveryInstructionViewModel$refreshAddress$2(this, null), 3), new DeliveryInstructionViewModel$refreshAddress$3(this, null), 1), ViewModelKt.getViewModelScope(this));
    }

    public final void P3(ArrayList arrayList, DeliveryInstructions deliveryInstructions) {
        String str = this.f66287f;
        in.swiggy.android.customisationsheets.analytics.interfaces.a aVar = this.f66294m;
        aVar.getClass();
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f39206a;
        if (str == null) {
            str = "-";
        }
        aVar2.d(aVar2.f(9999, "delivery-instruction-screen", "instruction-created", str, arrayList.toString()));
        N3(arrayList, new y(10, this, arrayList, deliveryInstructions), new in.swiggy.android.orderdetails.viewmodel.account.c(22, this, deliveryInstructions), false);
    }
}

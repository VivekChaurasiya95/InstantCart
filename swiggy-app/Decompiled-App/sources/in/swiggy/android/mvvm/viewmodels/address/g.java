package in.swiggy.android.mvvm.viewmodels.address;

import android.content.SharedPreferences;
import android.os.Looper;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.swiggy.locationplatform.centraladdressservice.v1.UpdateType;
import defpackage.w;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.l;
import in.swiggy.android.tejas.feature.voiceDirections.eventsData.VoiceDirectionsBaseAnalyticsData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.mvvm.aarch.a {
    public final f A;
    public final Lazy B;
    public dagger.b C;
    public in.swiggy.android.tejas.feature.address.v2.usecase.g D;
    public in.swiggy.android.repositories.interfaces.a E;
    public IFoodCartMetadataService F;
    public in.swiggy.android.commons.utils.a G;
    public u1 H;
    public u1 K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.imagecapture.k f58040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.swiggylocation.base.a f58041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f58042f;
    public String n;
    public boolean o;
    public boolean p;
    public Address t;
    public Function2 u;
    public final e v;
    public final VoiceDirectionsBaseAnalyticsData w;
    public in.swiggy.android.controllerservices.impl.b x;
    public final f z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f58043g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f58044h = new MutableLiveData();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f58045i = new ObservableField("");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final MutableLiveData f58046j = new MutableLiveData(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final MutableLiveData f58047k = new MutableLiveData(1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f58048l = new MutableLiveData();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f58049m = new MutableLiveData();
    public final ObservableBoolean q = new ObservableBoolean(false);
    public final ObservableField r = new ObservableField(0);
    public String s = "";
    public final ObservableBoolean y = new ObservableBoolean(false);
    public final Lazy I = LazyKt.lazy(new p(7));
    public String J = "";

    /* JADX WARN: Type inference failed for: r0v11, types: [in.swiggy.android.mvvm.viewmodels.address.f] */
    /* JADX WARN: Type inference failed for: r0v12, types: [in.swiggy.android.mvvm.viewmodels.address.f] */
    public g(androidx.camera.core.imagecapture.k kVar) {
        this.f58040d = kVar;
        final int i2 = 0;
        final int i3 = 1;
        this.v = new e(this, i2);
        this.w = new VoiceDirectionsBaseAnalyticsData(i2);
        this.z = new Function1(this) { // from class: in.swiggy.android.mvvm.viewmodels.address.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                g gVar = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i4) {
                    case 0:
                        gVar.y.f(zBooleanValue);
                        break;
                    default:
                        gVar.q.f(zBooleanValue);
                        gVar.y.f(zBooleanValue);
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.A = new Function1(this) { // from class: in.swiggy.android.mvvm.viewmodels.address.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                g gVar = this.b;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                switch (i4) {
                    case 0:
                        gVar.y.f(zBooleanValue);
                        break;
                    default:
                        gVar.q.f(zBooleanValue);
                        gVar.y.f(zBooleanValue);
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.B = LazyKt.lazy(new d(this, i3));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        W3().O3();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        W3().P3();
    }

    public final void R3(boolean z) {
        String str;
        u1 u1Var = this.H;
        if (Intrinsics.e(u1Var != null ? Boolean.valueOf(u1Var.a()) : null, Boolean.TRUE)) {
            return;
        }
        in.swiggy.android.tejas.feature.address.v2.usecase.g gVar = this.D;
        if (gVar == null) {
            Intrinsics.l("updateAddressUseCase");
            throw null;
        }
        in.swiggy.android.tejas.feature.address.model.k kVarG = new Address().g();
        Address address = this.t;
        kVarG.T(address != null ? address.getId() : null);
        in.swiggy.android.repositories.interfaces.a aVar = this.E;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        kVarG.U(((in.swiggy.android.repositories.saveablecontexts.f) aVar).t());
        kVarG.I(this.s + "_screen");
        if (this.p) {
            kVarG.C((String) this.f58045i.b);
        } else {
            Address address2 = this.t;
            kVarG.C(address2 != null ? address2.getDirectionsToReach() : null);
        }
        if (!this.o || (str = this.n) == null) {
            Address address3 = this.t;
            kVarG.Q(address3 != null ? address3.getVoiceDirectionsUri() : null);
        } else {
            kVarG.Q(str);
        }
        this.H = kotlinx.coroutines.flow.i.o(new n(new q(new DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$2(this, null), gVar.b(new l(kVarG, UpdateType.UPDATE_TYPE_INSTRUCTION.INSTANCE))), new DirectionsToReachBottomDialogViewModel$fireUpdateInstructionsRequest$3(this, z, null), 0), ViewModelKt.getViewModelScope(this));
    }

    public final in.swiggy.android.commons.utils.a S3() {
        in.swiggy.android.commons.utils.a aVar = this.G;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final ObservableField T3() {
        return this.r;
    }

    public final MutableLiveData U3() {
        return this.f58044h;
    }

    public final MutableLiveData V3() {
        return this.f58049m;
    }

    public final k W3() {
        return (k) this.B.getF87262a();
    }

    public final void X3(Function2 function2) {
        function2.getClass();
        this.u = function2;
    }

    public final void Y3(CharSequence charSequence) {
        charSequence.getClass();
        String string = charSequence.toString();
        u1 u1Var = this.K;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.K = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DirectionsToReachBottomDialogViewModel$findIfContentChanged$1(this, string, null), 3);
        k kVarW3 = W3();
        kVarW3.getClass();
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = this.w;
        voiceDirectionsBaseAnalyticsData.getClass();
        String str = kVarW3.n;
        in.swiggy.android.analytics.interfaces.a aVarT3 = kVarW3.T3();
        str.getClass();
        r rVar = t.f32023a;
        rVar.getClass();
        in.swiggy.android.utils.c.e("directions-to-reach-popup", "begin-editing-text-instruction", rVar.d(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer(), voiceDirectionsBaseAnalyticsData), str, aVarT3);
    }

    public final void Z3(boolean z) {
        this.f58042f = z;
    }

    public final void a4(String str) {
        this.f58043g = str;
    }

    public final void b4(String str) {
        this.s = str;
    }

    public final void c4(Address address) {
        this.t = address;
    }

    public final void d4(in.swiggy.android.controllerservices.impl.b bVar) {
        bVar.getClass();
        this.x = bVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String strX;
        String directionsToReach;
        SharedPreferences sharedPreferences = (SharedPreferences) this.f58040d.f1366d;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        String string = sharedPreferences.getString("enable_voice_directions_feature_wp", "true");
        String str = "";
        if (string == null) {
            string = "";
        }
        if (!com.facebook.appevents.j.O(string, false)) {
            Boolean bool = Boolean.FALSE;
            boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
            MutableLiveData mutableLiveData = this.f58044h;
            if (zE) {
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(bool);
                    return;
                }
                return;
            } else {
                if (mutableLiveData != null) {
                    mutableLiveData.postValue(bool);
                    return;
                }
                return;
            }
        }
        in.swiggy.android.mvvm.viewmodels.j jVar = new in.swiggy.android.mvvm.viewmodels.j(this, 2);
        ObservableField observableField = this.f58045i;
        observableField.z(jVar);
        Address address = this.t;
        String id = address != null ? address.getId() : null;
        VoiceDirectionsBaseAnalyticsData voiceDirectionsBaseAnalyticsData = this.w;
        voiceDirectionsBaseAnalyticsData.addressId = id;
        voiceDirectionsBaseAnalyticsData.enableVoiceDirections = "True";
        Address address2 = this.t;
        voiceDirectionsBaseAnalyticsData.voiceNoteUri = address2 != null ? address2.getVoiceDirectionsUri() : null;
        Address address3 = this.t;
        voiceDirectionsBaseAnalyticsData.textNote = address3 != null ? address3.getDirectionsToReach() : null;
        IFoodCartMetadataService iFoodCartMetadataService = this.F;
        if (iFoodCartMetadataService == null) {
            Intrinsics.l("foodCartMetadataService");
            throw null;
        }
        voiceDirectionsBaseAnalyticsData.cartId = IFoodCartMetadataService.getReviewedFoodCartId$default(iFoodCartMetadataService, null, 1, null);
        if (this.s.equals("cart")) {
            voiceDirectionsBaseAnalyticsData.widgetSource = "cart_screen_popup";
            voiceDirectionsBaseAnalyticsData.landing_source = "cart-screen";
        } else {
            voiceDirectionsBaseAnalyticsData.widgetSource = "track_screen_popup";
            voiceDirectionsBaseAnalyticsData.landing_source = "track-screen-interstitial";
            voiceDirectionsBaseAnalyticsData.is_autoplay = String.valueOf(this.f58042f);
        }
        voiceDirectionsBaseAnalyticsData.orderId = this.f58043g;
        dagger.b bVar = this.C;
        if (bVar == null) {
            Intrinsics.l("voiceDirectionsViewModelMemberInjector");
            throw null;
        }
        bVar.injectMembers(W3());
        k kVarW3 = W3();
        in.swiggy.android.controllerservices.impl.b bVar2 = this.x;
        if (bVar2 == null) {
            Intrinsics.l("voiceDirectionsControllerService");
            throw null;
        }
        kVarW3.getClass();
        kVarW3.Y = bVar2;
        W3().init();
        k kVarW4 = W3();
        String str2 = this.s;
        if (StringsKt.T(str2)) {
            str2 = "directions-to-reach-popup";
        }
        String str3 = str2;
        kVarW4.getClass();
        r rVar = t.f32023a;
        rVar.getClass();
        String strD = rVar.d(com.facebook.appevents.j.x(VoiceDirectionsBaseAnalyticsData.INSTANCE.serializer()), voiceDirectionsBaseAnalyticsData);
        String str4 = kVarW4.n;
        in.swiggy.android.analytics.interfaces.a aVarT3 = kVarW4.T3();
        str4.getClass();
        aVarT3.p(str4.equals("dash") ? aVarT3.i(str3, "-", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "dash")) : aVarT3.i(str3, "-", "", "-", strD, androidx.compose.ui.unit.a.q("screen_source", "food")));
        Address address4 = this.t;
        if (address4 == null) {
            strX = "";
        } else {
            if (this.f58041e == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            strX = address4.x();
        }
        Address address5 = this.t;
        this.f58048l.setValue(w.m(strX, " - ", address5 != null ? address5.J() : null));
        Address address6 = this.t;
        if (address6 != null && (directionsToReach = address6.getDirectionsToReach()) != null) {
            str = directionsToReach;
        }
        observableField.f(str);
        this.J = (String) observableField.b;
    }
}

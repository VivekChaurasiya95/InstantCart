package in.swiggy.android.mvvm.viewmodels;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.HttpHeaders;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.permission.PermissionRequest;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] M;
    public boolean A;
    public u1 B;
    public final MutableLiveData C;
    public final MutableLiveData D;
    public final Lazy E;
    public kotlin.jvm.functions.c F;
    public final MutableLiveData G;
    public final MutableLiveData H;
    public in.swiggy.android.tejas.feature.address.v2.usecase.g I;
    public in.swiggy.android.tejas.feature.address.v2.usecase.a J;
    public final Lazy K;
    public final Lazy L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.imagecapture.k f58107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.utils.w f58108e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f58109f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f58110g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f58115l = new MutableLiveData("");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f58116m = new MutableLiveData("");
    public final Lazy n = LazyKt.lazy(new d0(this, 2));
    public final Lazy o = LazyKt.lazy(new d0(this, 3));
    public final MutableLiveData p;
    public final MutableLiveData q;
    public final MutableLiveData r;
    public final MutableLiveData s;
    public final in.swiggy.android.commons.validation.d t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final MutableLiveData x;
    public final MutableLiveData y;
    public final in.swiggy.android.commons.validation.d z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(f0.class, "address", "getAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        M = new kotlin.reflect.k[]{mutablePropertyReference1Impl, new PropertyReference1Impl(f0.class, HttpHeaders.OPERATION_TYPE, "getOperationType()Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", 0), new PropertyReference1Impl(f0.class, "source", "getSource()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(f0.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    }

    public f0(androidx.camera.core.imagecapture.k kVar) {
        this.f58107d = kVar;
        int i2 = 28;
        this.f58111h = new in.swiggy.android.commonapp.navigator.d(i2);
        this.f58112i = new in.swiggy.android.commonapp.navigator.d(i2);
        this.f58113j = new in.swiggy.android.commonapp.navigator.d(i2);
        this.f58114k = new in.swiggy.android.commonapp.navigator.d(i2);
        Boolean bool = Boolean.FALSE;
        this.p = new MutableLiveData(bool);
        this.q = new MutableLiveData("");
        this.r = new MutableLiveData("");
        this.s = new MutableLiveData(bool);
        this.t = new in.swiggy.android.commons.validation.d();
        this.u = new MutableLiveData();
        this.v = new MutableLiveData("");
        this.w = new MutableLiveData("");
        this.x = new MutableLiveData(bool);
        this.y = new MutableLiveData(bool);
        this.z = new in.swiggy.android.commons.validation.d();
        this.C = new MutableLiveData(8);
        this.D = new MutableLiveData();
        this.E = LazyKt.lazy(new in.swiggy.android.mvvm.p(6));
        this.G = new MutableLiveData();
        this.H = new MutableLiveData(PermissionRequest.NOOP);
        this.K = LazyKt.lazy(new d0(this, 4));
        this.L = LazyKt.lazy(new d0(this, 5));
    }

    public static void Z3(final MutableLiveData mutableLiveData) {
        mutableLiveData.getClass();
        Boolean bool = Boolean.FALSE;
        if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            mutableLiveData.setValue(bool);
        } else {
            mutableLiveData.postValue(bool);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: in.swiggy.android.mvvm.viewmodels.c0
            @Override // java.lang.Runnable
            public final void run() {
                Boolean bool2 = Boolean.TRUE;
                boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
                MutableLiveData mutableLiveData2 = mutableLiveData;
                if (zE) {
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(bool2);
                    }
                } else if (mutableLiveData2 != null) {
                    mutableLiveData2.postValue(bool2);
                }
            }
        }, 400L);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        in.swiggy.android.analytics.interfaces.a aVarU = this.f58107d.u();
        aVarU.p(aVarU.f(9999, "receiver-ph-number-half-card", "-", "-", String.format("@@flow_id=%s", Arrays.copyOf(new Object[]{"ofo"}, 1))));
    }

    public final Address R3() {
        return (Address) this.f58111h.getValue(this, M[0]);
    }

    public final MutableLiveData S3() {
        return this.H;
    }

    public final MutableLiveData T3() {
        return this.G;
    }

    public final MutableLiveData U3() {
        return this.D;
    }

    public final dagger.a V3() {
        dagger.a aVar = this.f58110g;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("userDetailsUseCase");
        throw null;
    }

    public final void W3(kotlin.jvm.functions.c cVar) {
        cVar.getClass();
        this.F = cVar;
    }

    public final void X3(String str) {
        in.swiggy.android.analytics.interfaces.a aVarU = this.f58107d.u();
        String id = R3().getId();
        if (id == null) {
            id = "";
        }
        aVarU.d(aVarU.f(9999, "receiver-ph-number-half-card", str, id, String.format("@@flow_id=%s", Arrays.copyOf(new Object[]{"ofo"}, 1))));
    }

    public final void Y3(String str, String str2) {
        this.q.setValue(str);
        this.v.setValue(str2);
        this.s.setValue(Boolean.TRUE);
        Z3(this.u);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        Address addressN;
        androidx.camera.core.imagecapture.k kVar = this.f58107d;
        String string2 = kVar.t().getString(in.swiggy.android.commonapp.m.add_receivers_phone_number);
        ButtonType buttonType = ButtonType.Primary;
        in.swiggy.android.dls.button.c cVar = new in.swiggy.android.dls.button.c(buttonType, kVar.t().getString(in.swiggy.android.commonapp.m.save_phone_number), null, null, true, null, 224);
        kotlin.reflect.k[] kVarArr = M;
        if (((String) this.f58113j.getValue(this, kVarArr[2])).equals("cart")) {
            int i2 = e0.f58105a[((OperationType) this.f58112i.getValue(this, kVarArr[1])).ordinal()];
            if (i2 == 1) {
                string2 = kVar.t().getString(in.swiggy.android.commonapp.m.update_receivers_phone_number);
            } else if (i2 != 2) {
                string2 = kVar.t().getString(in.swiggy.android.commonapp.m.are_you_ordering_for_someone_else);
                string = kVar.t().getString(in.swiggy.android.commonapp.m.add_receivers_phone_number_for_this_address);
                cVar = new in.swiggy.android.dls.button.c(buttonType, kVar.t().getString(in.swiggy.android.commonapp.m.yes_add_receivers_details), null, null, true, null, 224);
                ((MutableLiveData) this.o.getF87262a()).setValue(new in.swiggy.android.dls.button.c(ButtonType.Secondary, kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_2_neg_cta_label), null, null, true, null, 224));
                this.p.setValue(Boolean.TRUE);
            } else {
                string2 = kVar.t().getString(in.swiggy.android.commonapp.m.add_receivers_phone_number_for_this_address);
            }
            string = "";
        } else {
            string = "";
        }
        this.f58115l.setValue(string2);
        this.f58116m.setValue(string);
        ((MutableLiveData) this.n.getF87262a()).setValue(cVar);
        this.t.c(new in.swiggy.android.commons.validation.b(String.format(kVar.t().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{kVar.t().getString(in.swiggy.android.commonapp.m.receivers_name_hint)}, 1)), 1));
        this.z.c(new in.swiggy.android.commons.validation.b(String.format(kVar.t().getString(in.swiggy.android.nux_kit.c.enter), Arrays.copyOf(new Object[]{kVar.t().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint)}, 1)), 1), new in.swiggy.android.commons.validation.c(String.format(kVar.t().getString(in.swiggy.android.nux_kit.c.valid), Arrays.copyOf(new Object[]{kVar.t().getString(in.swiggy.android.nux_kit.c.sign_in_phone_number_hint)}, 1))));
        String name = R3().getName();
        String strF = name != null ? in.swiggy.android.commons.utils.p.f(name) : null;
        String contactNumber = R3().getContactNumber();
        String strF2 = contactNumber != null ? in.swiggy.android.commons.utils.p.f(contactNumber) : null;
        MutableLiveData mutableLiveData = this.q;
        mutableLiveData.setValue(strF);
        MutableLiveData mutableLiveData2 = this.v;
        mutableLiveData2.setValue(strF2);
        if (Intrinsics.e(R3().getName(), ((in.swiggy.android.dataencryption.userdetails.g) V3().get()).e())) {
            mutableLiveData.setValue("");
        }
        if (Intrinsics.e(R3().getContactNumber(), ((in.swiggy.android.dataencryption.userdetails.g) V3().get()).f())) {
            mutableLiveData2.setValue("");
        }
        in.swiggy.android.analytics.interfaces.a aVarU = kVar.u();
        aVarU.a(aVarU.f(9999, "receiver-ph-number-half-card", "impression-receiver-number-nudge", "-", String.format("@@flow_id=%s", Arrays.copyOf(new Object[]{"ofo"}, 1))));
        String id = R3().getId();
        if (id == null || (addressN = ((in.swiggy.android.repositories.saveablecontexts.f) kVar.v()).n(id)) == null) {
            return;
        }
        R3().R0(addressN.getImageS3Uris());
    }
}

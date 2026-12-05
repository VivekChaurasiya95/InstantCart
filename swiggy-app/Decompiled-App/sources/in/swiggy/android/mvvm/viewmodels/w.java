package in.swiggy.android.mvvm.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.HttpHeaders;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ kotlin.reflect.k[] o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.imagecapture.k f58230d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public kotlin.jvm.functions.c f58238l;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58231e = new in.swiggy.android.commonapp.navigator.d(28);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonapp.navigator.d f58232f = new in.swiggy.android.commonapp.navigator.d(28);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f58233g = new MutableLiveData("");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f58234h = LazyKt.lazy(new v(this, 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f58235i = LazyKt.lazy(new v(this, 1));

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f58236j = new ObservableBoolean(true);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f58237k = LazyKt.lazy(new in.swiggy.android.mvvm.p(5));

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f58239m = new MutableLiveData();
    public String n = "1";

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(w.class, "address", "getAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0);
        kotlin.jvm.internal.q.f87457a.getClass();
        o = new kotlin.reflect.k[]{mutablePropertyReference1Impl, new PropertyReference1Impl(w.class, HttpHeaders.OPERATION_TYPE, "getOperationType()Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", 0), new MutablePropertyReference1Impl(w.class, "source", "getSource()Ljava/lang/String;", 0)};
    }

    public w(androidx.camera.core.imagecapture.k kVar) {
        this.f58230d = kVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        this.f58230d.u().h("ofo_half_card");
    }

    public final MutableLiveData R3() {
        return this.f58239m;
    }

    public final OperationType S3() {
        return (OperationType) this.f58232f.getValue(this, o[1]);
    }

    public final void T3(kotlin.jvm.functions.c cVar) {
        cVar.getClass();
        this.f58238l = cVar;
    }

    public final void U3(String str) {
        String id;
        in.swiggy.android.analytics.interfaces.a aVarU = this.f58230d.u();
        if (Intrinsics.e(this.n, "0")) {
            id = "-";
        } else {
            id = ((Address) this.f58231e.getValue(this, o[0])).getId();
            if (id == null) {
                id = "";
            }
        }
        aVarU.d(aVarU.f(9999, "ofo_half_card", str, id, String.format("ofo_case=%s", Arrays.copyOf(new Object[]{this.n}, 1))));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        androidx.camera.core.imagecapture.k kVar = this.f58230d;
        String string = kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_label_1_1);
        ButtonType buttonType = ButtonType.Primary;
        in.swiggy.android.dls.button.c cVar = new in.swiggy.android.dls.button.c(buttonType, kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_1_pos_cta_label), null, null, true, null, 224);
        ButtonType buttonType2 = ButtonType.Secondary;
        in.swiggy.android.dls.button.c cVar2 = new in.swiggy.android.dls.button.c(buttonType2, kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_2_neg_cta_label), null, null, true, null, 224);
        if (S3() == OperationType.GPS_ON_ADD_ADDRESS || S3() == OperationType.GPS_OFF_ADD_ADDRESS) {
            string = kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_label_2_1);
            cVar = new in.swiggy.android.dls.button.c(buttonType, kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_2_pos_cta_label), null, null, true, null, 224);
            cVar2 = new in.swiggy.android.dls.button.c(buttonType2, kVar.t().getString(in.swiggy.android.commonapp.m.ofo_entry_point_2_neg_cta_label), null, null, true, null, 224);
            this.n = "0";
        }
        this.f58233g.setValue(string);
        ((MutableLiveData) this.f58234h.getF87262a()).setValue(cVar);
        ((MutableLiveData) this.f58235i.getF87262a()).setValue(cVar2);
        boolean z = in.swiggy.android.utils.w.f68107g;
        IFeatureFlags iFeatureFlags = (IFeatureFlags) kVar.f1368f;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlag");
            throw null;
        }
        String value = iFeatureFlags.getValue("ofo_bottom_sheet_info_text_3_visibility");
        if (value == null) {
            value = "true";
        }
        this.f58236j.f(com.facebook.appevents.j.O(value, true));
        in.swiggy.android.analytics.interfaces.a aVarU = kVar.u();
        aVarU.a(aVarU.f(9999, "ofo_half_card", "impression-ofo-nudge", "-", String.format("ofo_case=%s", Arrays.copyOf(new Object[]{this.n}, 1))));
    }
}

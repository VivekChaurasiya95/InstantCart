package in.swiggy.android.locationhalfcard.viewmodels;

import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.n;
import in.swiggy.android.foodcommons.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.koordinates.addressDefaulting.models.GpsOffReason;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f55556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f55557e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f55558f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f55559g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f55560h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f55561i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.compass.defaulting.d f55562j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f55563k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f55564l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f55565m;
    public boolean n;
    public boolean o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    public f(MutableLiveData mutableLiveData, in.swiggy.android.locationhalfcard.pageviewmodels.b bVar, BusinessLine businessLine, Integer num) {
        mutableLiveData.getClass();
        bVar.getClass();
        this.f55556d = bVar;
        this.f55557e = businessLine;
        this.f55558f = num;
        this.f55559g = new ObservableField();
        this.f55560h = new ObservableField();
        this.f55561i = new ObservableField();
        this.f55565m = -1;
        this.p = LazyKt.lazy(new d(this, 0));
        this.q = LazyKt.lazy(new d(this, 1));
        this.r = LazyKt.lazy(new d(this, 2));
        this.s = LazyKt.lazy(new d(this, 3));
        this.t = LazyKt.lazy(new d(this, 4));
        this.u = LazyKt.lazy(new d(this, 5));
        this.v = LazyKt.lazy(new d(this, 6));
        mutableLiveData.setValue(new l(new in.swiggy.android.locationhalfcard.f(new e(this, 0))));
        mutableLiveData.setValue(new l(new in.swiggy.android.locationhalfcard.e(new e(this, 1))));
    }

    public final k R3() {
        k kVar = this.f55563k;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("mResourcesService");
        throw null;
    }

    public final String S3(int i2) {
        return R3().getString(i2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        w.e("LocationGPSOffViewModel", "vm init");
        in.swiggy.android.compass.defaulting.d dVar = this.f55562j;
        if (dVar == null) {
            Intrinsics.l("appDefaultingContext");
            throw null;
        }
        GpsOffReason gpsOffReason = dVar.f33066j;
        GpsOffReason gpsOffReason2 = GpsOffReason.GPS_FETCH_TIMEOUT;
        ObservableField observableField = this.f55559g;
        ObservableField observableField2 = this.f55561i;
        ObservableField observableField3 = this.f55560h;
        if (gpsOffReason == gpsOffReason2) {
            observableField.f(S3(m.gps_time_out_title));
            observableField3.f(S3(m.gps_time_out_description));
            observableField2.f(S3(m.action_button_retry));
            this.f55565m = 3;
            return;
        }
        if (this.n) {
            observableField.f(S3(m.device_location_is_off));
            observableField3.f(S3(m.location_off_description));
            observableField2.f(S3(n.turn_on));
            this.f55565m = 1;
            return;
        }
        if (this.o) {
            observableField.f(S3(i.precise_location_is_off));
            observableField3.f(S3(m.precise_location_off_description));
            observableField2.f(S3(m.grant));
            this.f55565m = 2;
            return;
        }
        observableField.f(S3(m.location_permission_is_off));
        observableField3.f(S3(m.permission_off_description));
        observableField2.f(S3(m.grant));
        this.f55565m = 2;
    }
}

package in.swiggy.android.repositories.saveablecontexts;

import android.app.Application;
import android.preference.PreferenceManager;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class d extends in.swiggy.android.swiggylocation.persistable.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("mSelectedRestaurant")
    private Restaurant f62834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient io.reactivex.processors.a f62835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient io.reactivex.processors.a f62836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("filterAppliedType")
    private int f62837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("filterAppliedCount")
    private int f62838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f62839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f62840i;

    public d(Application application) {
        super(application);
        new ArrayList();
        this.f62835d = new io.reactivex.processors.a();
        this.f62836e = new io.reactivex.processors.a();
        new io.reactivex.processors.a();
        this.f62837f = -1;
        this.f62838g = 0;
        this.f62839h = 0;
        this.f62840i = 0;
        d dVar = (d) e(d.class);
        if (dVar != null) {
            this.f62834c = dVar.f62834c;
            this.f62838g = dVar.f62838g;
            this.f62837f = dVar.f62837f;
            this.f62839h = dVar.f62839h;
            this.f62840i = dVar.f62840i;
        } else {
            w.o(PayUAnalyticsConstant.PA_CT_DATA_PARAM, "No restaurant context to load");
        }
        PreferenceManager.getDefaultSharedPreferences(application);
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String a() {
        return PayUAnalyticsConstant.PA_CT_DATA_PARAM;
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final Object b() {
        return this;
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final String c() {
        return "restaurantsContext";
    }

    @Override // in.swiggy.android.swiggylocation.persistable.a
    public final void g() {
        this.f62834c = null;
        super.g();
    }

    public final int h() {
        if (this.f62838g < 2) {
            return -1;
        }
        return this.f62837f;
    }

    public final int i(int i2) {
        if (i2 == this.f62837f) {
            this.f62838g++;
        } else {
            j(i2);
        }
        f();
        return this.f62838g;
    }

    public final void j(int i2) {
        this.f62837f = i2;
        this.f62838g = 1;
    }

    public final void k(in.swiggy.android.repositories.explore.a aVar) {
        this.f62836e.onNext(aVar);
    }
}

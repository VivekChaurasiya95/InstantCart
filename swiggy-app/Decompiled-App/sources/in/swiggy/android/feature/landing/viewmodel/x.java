package in.swiggy.android.feature.landing.viewmodel;

import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f49449a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.n f49450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f49451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f49452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f49453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f49454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f49455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Integer f49456i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f49457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f49458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f49459l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Integer f49460m;
    public Integer n;

    public x(in.swiggy.android.tejas.feature.restaurant.model.m mVar, int i2, AnalyticsData analyticsData) {
        mVar.getClass();
        this.f49450c = mVar.a();
        this.f49451d = "";
        this.f49452e = new ObservableField(8);
        this.f49453f = new ObservableField("");
        this.f49454g = "";
        this.f49455h = 0;
        this.f49456i = 0;
        this.f49457j = -1;
        this.f49458k = new ObservableInt(in.swiggy.android.foodcommons.d.bg_non_one_entry_point);
        this.f49459l = new ObservableInt(in.swiggy.android.commonsui.ui.f.white);
        this.f49460m = 0;
        this.n = 0;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}

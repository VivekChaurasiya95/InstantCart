package in.swiggy.android.feature.landing.viewmodel;

import android.text.SpannableStringBuilder;
import androidx.databinding.ObservableField;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49434a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f49435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f49436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f49437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f49438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.restaurant.model.v f49439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f49440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f49441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Integer f49442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Integer f49443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Integer f49444l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f49445m;
    public SpannableStringBuilder n;

    public v(in.swiggy.android.tejas.feature.restaurant.model.u uVar, int i2, AnalyticsData analyticsData) {
        uVar.getClass();
        this.f49434a = i2;
        this.b = analyticsData;
        this.f49439g = uVar.a();
        this.f49440h = new ObservableField(8);
        this.f49441i = new ObservableField("");
        this.f49442j = 0;
        this.f49443k = 0;
        this.f49444l = 0;
        this.f49445m = "";
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.f49437e;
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

package in.swiggy.android.mxn.instamart.grid.viewModel.section;

import dagger.b;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.d;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.marker.model.a f59866a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f59867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f59868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public IFeatureFlags f59870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f59871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f59872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f59873i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f59874j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f59875k;

    public a(in.swiggy.android.tejas.feature.listing.marker.model.a aVar, AnalyticsData analyticsData, Map map, GridLayout gridLayout, d dVar, Function0 function0, int i2, e eVar, HashMap map2) {
        aVar.getClass();
        gridLayout.getClass();
        eVar.getClass();
        this.f59866a = aVar;
        this.b = analyticsData;
        this.f59867c = dVar;
        this.f59868d = function0;
        this.f59869e = i2;
        this.f59873i = LazyKt.lazy(new in.swiggy.android.dodineoutwidgets.viewmodels.events.a(2, map2));
        this.f59875k = new ArrayList();
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return this.f59871g;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return this.f59872h;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        return this.f59875k;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}

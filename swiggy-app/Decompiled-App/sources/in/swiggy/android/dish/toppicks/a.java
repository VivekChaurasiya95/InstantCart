package in.swiggy.android.dish.toppicks;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.listingkit.interfaces.m;
import in.swiggy.android.listingkit.interfaces.n;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a, m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f43837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f43838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f43839f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f43840g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f43841h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f f43843j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43845l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.c f43842i = new in.swiggy.android.listingkit.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f43844k = new ObservableInt(-1);

    public a(AnalyticsData analyticsData, ArrayList arrayList, String str, boolean z, String str2) {
        this.f43837d = analyticsData;
        this.f43838e = arrayList;
        this.f43839f = str;
        this.f43840g = z;
        this.f43841h = str2;
        this.f43843j = new f((List) arrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
    }

    @Override // in.swiggy.android.listingkit.interfaces.m
    public final void O2(Function1 function1) {
        for (in.swiggy.android.mvvm.base.a aVar : this.f43838e) {
            n nVar = aVar instanceof n ? (n) aVar : null;
            if (nVar != null) {
                function1.invoke(nVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f43845l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f43837d;
    }
}

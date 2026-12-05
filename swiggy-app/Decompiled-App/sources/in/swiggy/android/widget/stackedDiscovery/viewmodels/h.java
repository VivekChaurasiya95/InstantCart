package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.apputils.interfaces.f, w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f78641d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f78642e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart_widgets_kit.utils.a f78643f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f78644g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public IFeatureFlags f78645h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f78646i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f78647j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableFloat f78648k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f78649l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f78650m;
    public final ObservableBoolean n;
    public final ObservableArrayList o;
    public final ObservableBoolean p;
    public final Lazy q;
    public final Lazy r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final float u;
    public final boolean v;
    public final Lazy w;
    public final in.swiggy.android.widget.clustercard.h x;

    public h(ArrayList arrayList, d dVar, in.swiggy.android.instamart_widgets_kit.utils.a aVar, in.swiggy.android.commonsui.lifecycle.a aVar2, boolean z) {
        dVar.getClass();
        this.f78641d = arrayList;
        this.f78642e = dVar;
        this.f78643f = aVar;
        final int i2 = 0;
        this.f78646i = new ObservableInt(0);
        this.f78647j = new ObservableField();
        this.f78648k = new ObservableFloat();
        this.f78649l = new ObservableInt(0);
        this.f78650m = 0;
        this.n = new ObservableBoolean(false);
        this.o = new ObservableArrayList();
        this.p = new ObservableBoolean();
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags = hVar.f78645h;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        in.swiggy.android.mvvm.services.k kVar = hVar.f78644g;
                        if (kVar != null) {
                            return Integer.valueOf(-kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                }
            }
        });
        this.r = LazyKt.lazy(new in.swiggy.android.widget.menu.filter.badge.compose.b(18, this, aVar2));
        this.s = new ObservableBoolean(dVar.c());
        this.t = new ObservableBoolean();
        this.u = z ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 0.5f;
        boolean zC = dVar.c();
        final int i3 = 1;
        this.v = !zC;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags = hVar.f78645h;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    default:
                        in.swiggy.android.mvvm.services.k kVar = hVar.f78644g;
                        if (kVar != null) {
                            return Integer.valueOf(-kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                }
            }
        });
        this.x = new in.swiggy.android.widget.clustercard.h(this, 3);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void A2(Pair pair, int i2) {
        if (this.f78642e.c()) {
            this.f78647j.f(new Pair(pair.f87263a, Float.valueOf(((Number) pair.b).floatValue() + ((Number) this.w.getF87262a()).intValue())));
        }
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final int H2() {
        return this.f78650m;
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void Q1() {
        int i2 = this.f78646i.b;
        for (in.swiggy.android.mvvm.base.a aVar : this.o) {
            f fVar = aVar instanceof f ? (f) aVar : null;
            if (fVar != null) {
                fVar.b();
            }
        }
        this.f78650m = i2;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.o.addAll(this.f78641d);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void v1() {
        if (this.f78642e.c()) {
            this.n.f(true);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new StackedDiscoveryTabsGridViewModel$onCompletePositionAnimation$1(this, null), 3);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        ObservableInt observableInt = this.f78649l;
        observableInt.f(observableInt.b + 1);
    }
}

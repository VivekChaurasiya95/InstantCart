package in.swiggy.android.widget.inlineFilters.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.clustercard.h;
import in.swiggy.android.widget.dish.compose.kit.q;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends in.swiggy.android.mvvm.lifecycle.a implements in.swiggy.android.apputils.interfaces.f, w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f73586a;
    public final in.swiggy.android.commonsui.lifecycle.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f73587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.widget.inlineFilters.utils.a f73588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IFeatureFlags f73589e;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final h s;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f73590f = new ObservableInt(-1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f73591g = new ObservableBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f73592h = new ObservableField();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f73593i = new ObservableInt(0);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableFloat f73594j = new ObservableFloat();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f73595k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableBoolean f73596l = new ObservableBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f73597m = new ObservableInt();
    public final ObservableArrayList n = new ObservableArrayList();
    public final Lazy r = LazyKt.lazy(new q(21));

    public c(ArrayList arrayList, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z) {
        this.f73586a = arrayList;
        this.b = aVar;
        this.f73587c = z;
        final int i2 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.inlineFilters.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c cVar = this.b;
                switch (i3) {
                    case 0:
                        return Integer.valueOf(cVar.f73587c ? com.example.widget_inline_filters.b.grey_background : com.example.widget_inline_filters.b.grey_linear_gradient);
                    case 1:
                        IFeatureFlags iFeatureFlags = cVar.f73589e;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false));
                    default:
                        return new in.swiggy.android.listingkit.f(cVar.f73586a, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, cVar.b, ((Boolean) cVar.p.getF87262a()).booleanValue(), 62);
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.inlineFilters.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        return Integer.valueOf(cVar.f73587c ? com.example.widget_inline_filters.b.grey_background : com.example.widget_inline_filters.b.grey_linear_gradient);
                    case 1:
                        IFeatureFlags iFeatureFlags = cVar.f73589e;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false));
                    default:
                        return new in.swiggy.android.listingkit.f(cVar.f73586a, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, cVar.b, ((Boolean) cVar.p.getF87262a()).booleanValue(), 62);
                }
            }
        });
        final int i4 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.inlineFilters.viewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        return Integer.valueOf(cVar.f73587c ? com.example.widget_inline_filters.b.grey_background : com.example.widget_inline_filters.b.grey_linear_gradient);
                    case 1:
                        IFeatureFlags iFeatureFlags = cVar.f73589e;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false));
                    default:
                        return new in.swiggy.android.listingkit.f(cVar.f73586a, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, BusinessLine.Instamart, cVar.b, ((Boolean) cVar.p.getF87262a()).booleanValue(), 62);
                }
            }
        });
        this.s = new h(this, i3);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void A2(Pair pair, int i2) {
        this.f73592h.f(new Pair(pair.f87263a, pair.b));
        this.f73597m.f(i2);
        this.f73591g.f(true);
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final int H2() {
        return this.f73595k;
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void Q1() {
        ObservableInt observableInt = this.f73590f;
        int i2 = observableInt.b;
        for (in.swiggy.android.mvvm.base.a aVar : this.n) {
            aVar.getClass();
            ((a) aVar).I0(observableInt.b);
        }
        this.f73595k = i2;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.n.addAll(this.f73586a);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.n.clear();
        super.onRelease();
    }

    @Override // in.swiggy.android.apputils.interfaces.f
    public final void v1() {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        this.f73596l.f(true);
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        n.w(lifecycleScope, null, null, new FacetTabsGridViewModel$onCompletePositionAnimation$1(this, null), 3);
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        ObservableInt observableInt = this.f73593i;
        observableInt.f(observableInt.b + 1);
    }
}

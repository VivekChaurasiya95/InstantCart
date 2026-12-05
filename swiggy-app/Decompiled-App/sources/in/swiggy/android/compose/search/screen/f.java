package in.swiggy.android.compose.search.screen;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h1 f37318a;
    public final h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b f37319c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.compose.animation.core.b f37320d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f37321e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h1 f37322f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f37323g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f37324h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f37325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h1 f37326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f37327k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h1 f37328l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final h1 f37329m;

    public f(boolean z) {
        Boolean bool = Boolean.TRUE;
        this.f37318a = androidx.compose.runtime.t.p(bool);
        this.b = androidx.compose.runtime.t.p(Boolean.valueOf(z));
        this.f37319c = androidx.compose.animation.core.c.a(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f37320d = androidx.compose.animation.core.c.a(z ? 0.0f : 1.0f);
        boolean z2 = !z;
        this.f37321e = androidx.compose.runtime.t.p(Boolean.valueOf(z2));
        this.f37322f = androidx.compose.runtime.t.p(Boolean.valueOf(z2));
        this.f37326j = androidx.compose.runtime.t.p(bool);
        this.f37328l = androidx.compose.runtime.t.p(0);
        this.f37329m = androidx.compose.runtime.t.p(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }

    public final float a() {
        return ((Number) ((w2) this.f37329m).getValue()).floatValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0081, code lost:
    
        if (r7.f37320d.f(r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ContinuationImpl continuationImpl) {
        SearchHeaderScrollState$resetToTop$1 searchHeaderScrollState$resetToTop$1;
        if (continuationImpl instanceof SearchHeaderScrollState$resetToTop$1) {
            searchHeaderScrollState$resetToTop$1 = (SearchHeaderScrollState$resetToTop$1) continuationImpl;
            int i2 = searchHeaderScrollState$resetToTop$1.f37235c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchHeaderScrollState$resetToTop$1.f37235c = i2 - Integer.MIN_VALUE;
            } else {
                searchHeaderScrollState$resetToTop$1 = new SearchHeaderScrollState$resetToTop$1(this, continuationImpl);
            }
        } else {
            searchHeaderScrollState$resetToTop$1 = new SearchHeaderScrollState$resetToTop$1(this, continuationImpl);
        }
        Object obj = searchHeaderScrollState$resetToTop$1.f37234a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchHeaderScrollState$resetToTop$1.f37235c;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        this.f37323g = null;
        this.f37324h = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f37325i = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        c(true);
        this.f37327k = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        Boolean bool = Boolean.TRUE;
        ((w2) this.f37318a).setValue(bool);
        ((w2) this.b).setValue(bool);
        d(false);
        ((w2) this.f37322f).setValue(Boolean.FALSE);
        e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        Float f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        searchHeaderScrollState$resetToTop$1.f37235c = 1;
        if (this.f37319c.f(f2, searchHeaderScrollState$resetToTop$1) != coroutineSingletons) {
        }
        return coroutineSingletons;
        Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        searchHeaderScrollState$resetToTop$1.f37235c = 2;
    }

    public final void c(boolean z) {
        ((w2) this.f37326j).setValue(Boolean.valueOf(z));
    }

    public final void d(boolean z) {
        ((w2) this.f37321e).setValue(Boolean.valueOf(z));
    }

    public final void e(float f2) {
        ((w2) this.f37329m).setValue(Float.valueOf(f2));
    }

    public final void f(int i2) {
        Integer numValueOf = Integer.valueOf(i2);
        h1 h1Var = this.f37328l;
        ((w2) h1Var).setValue(numValueOf);
        if (((Number) ((w2) h1Var).getValue()).intValue() == 0) {
            e(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        } else {
            e(kotlin.ranges.r.c(a(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Number) ((w2) h1Var).getValue()).intValue()));
        }
    }
}

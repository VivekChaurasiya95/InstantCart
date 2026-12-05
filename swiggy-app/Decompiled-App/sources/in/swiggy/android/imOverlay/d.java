package in.swiggy.android.imOverlay;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.instamart_overlay_kit.minimxn.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.util.a f52528a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f52529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableBoolean f52530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f52531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f52532f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f52533g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableArrayList f52534h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f52535i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f52536j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f52537k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f52538l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f52539m;
    public IFeatureFlags n;
    public u1 o;
    public final Lazy p;
    public final Lazy q;

    public d(in.swiggy.android.imOverlay.multivariant.util.a aVar, d0 d0Var, Function0 function0) {
        aVar.getClass();
        this.f52528a = aVar;
        this.b = d0Var;
        this.f52529c = function0;
        final int i2 = 0;
        this.f52530d = new ObservableBoolean(false);
        this.f52531e = new ObservableBoolean(false);
        this.f52532f = new ObservableField("");
        this.f52533g = new ObservableField("");
        this.f52534h = new ObservableArrayList();
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = dVar.f52538l;
                        if (aVar2 != null) {
                            return Integer.valueOf(((k) aVar2.get()).n(g.dimen_8dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                    default:
                        IFeatureFlags iFeatureFlags = dVar.n;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.imOverlay.multivariant.viewmodel.g(iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.c
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = dVar.f52538l;
                        if (aVar2 != null) {
                            return Integer.valueOf(((k) aVar2.get()).n(g.dimen_8dp));
                        }
                        Intrinsics.l("resourcesService");
                        throw null;
                    default:
                        IFeatureFlags iFeatureFlags = dVar.n;
                        if (iFeatureFlags != null) {
                            return new in.swiggy.android.imOverlay.multivariant.viewmodel.g(iFeatureFlags);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                }
            }
        });
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableField a() {
        return this.f52533g;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void b() {
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f52531e.f(false);
        this.f52530d.f(true);
        d0 d0Var = this.b;
        this.o = d0Var != null ? n.w(d0Var, null, null, new MiniMxNUseCase$refreshPage$1(this, null), 3) : null;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableField c() {
        return this.f52532f;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final in.swiggy.android.mvvm.base.a d() {
        return (in.swiggy.android.mvvm.base.a) this.q.getF87262a();
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void e() {
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.o = null;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableBoolean f() {
        return this.f52531e;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final int g() {
        return f.mini_mxn_fragment_shimmer;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final int h() {
        return ((Number) this.p.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableBoolean i() {
        return this.f52530d;
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final void j() {
        b();
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.b
    public final ObservableArrayList k() {
        return this.f52534h;
    }
}

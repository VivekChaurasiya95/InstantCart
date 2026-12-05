package in.swiggy.android.feature.search.collections;

import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.mvvm.base.a, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.widget.rxcards.kit.contracts.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AnalyticsData f50209a;
    public in.swiggy.android.analytics.interfaces.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f50210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f50211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public e f50212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f50213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f50214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f50215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f50216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f50217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f50218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f50219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f50220m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public f(in.swiggy.android.tejas.feature.listing.collection.model.f fVar, AnalyticsData analyticsData) {
        fVar.getClass();
        this.f50209a = analyticsData;
        final int i2 = 0;
        this.f50213f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                int iN = 0;
                f fVar2 = this.b;
                switch (i3) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        this.f50214g = fVar.a().e();
        this.f50215h = fVar.a().c();
        HashMap map = new HashMap();
        String strA = fVar.a().a();
        if (strA != null) {
        }
        String strF = fVar.a().f();
        if (strF != null) {
            map.put("widgetId", strF);
        }
        this.f50216i = map;
        this.f50217j = LazyKt.lazy(new d(fVar, this));
        final int i3 = 2;
        this.f50218k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                int iN = 0;
                f fVar2 = this.b;
                switch (i4) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i4 = 3;
        this.f50219l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                int iN = 0;
                f fVar2 = this.b;
                switch (i5) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i5 = 4;
        this.f50220m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                int iN = 0;
                f fVar2 = this.b;
                switch (i6) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i6 = 5;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                int iN = 0;
                f fVar2 = this.b;
                switch (i7) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i7 = 6;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                int iN = 0;
                f fVar2 = this.b;
                switch (i8) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i8 = 7;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                int iN = 0;
                f fVar2 = this.b;
                switch (i9) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i9 = 8;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                int iN = 0;
                f fVar2 = this.b;
                switch (i10) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        this.r = LazyKt.lazy(new d(this, fVar));
        final int i10 = 1;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.search.collections.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                int iN = 0;
                f fVar2 = this.b;
                switch (i11) {
                    case 0:
                        k kVar = fVar2.f50211d;
                        if (kVar != null) {
                            return Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 1:
                        return fVar2.a().f50206e;
                    case 2:
                        return Boolean.valueOf(((String) fVar2.f50217j.getF87262a()) != null);
                    case 3:
                        k kVar2 = fVar2.f50211d;
                        if (kVar2 != null) {
                            return kVar2.f(com.bumptech.glide.d.Q());
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    case 4:
                        return Integer.valueOf(fVar2.a().f50203a);
                    case 5:
                        return Integer.valueOf(fVar2.a().b);
                    case 6:
                        return Integer.valueOf(fVar2.a().f50204c);
                    case 7:
                        k kVar3 = fVar2.f50211d;
                        if (kVar3 != null) {
                            return Integer.valueOf(kVar3.n(fVar2.a().f50205d));
                        }
                        Intrinsics.l("resourceService");
                        throw null;
                    default:
                        if (((Boolean) fVar2.f50218k.getF87262a()).booleanValue()) {
                            k kVar4 = fVar2.f50211d;
                            if (kVar4 == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            iN = kVar4.n(fVar2.a().f50207f);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
    }

    public final e a() {
        e eVar = this.f50212e;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("styling");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f50209a;
    }
}

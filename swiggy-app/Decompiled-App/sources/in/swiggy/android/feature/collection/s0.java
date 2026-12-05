package in.swiggy.android.feature.collection;

import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarEntity;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s0 extends in.swiggy.android.mvvm.aarch.a {
    public final ObservableBoolean A;
    public final ObservableInt B;
    public final ObservableBoolean C;
    public final Lazy D;
    public final Lazy E;
    public final q0 F;
    public final Lazy G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f48153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.common.base.k f48154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.discovery.reorder.n f48155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f48156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f48157h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f48158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.b f48159j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.b f48160k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f48161l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f48162m;
    public final Lazy n;
    public String o;
    public final Lazy p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final MediatorLiveData s;
    public final MediatorLiveData t;
    public final MediatorLiveData u;
    public final MediatorLiveData v;
    public final ObservableField w;
    public boolean x;
    public final ObservableInt y;
    public final ObservableBoolean z;

    /* JADX WARN: Type inference failed for: r1v19, types: [in.swiggy.android.feature.collection.q0] */
    public s0(in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.mvvm.services.k kVar, com.google.common.base.k kVar2, in.swiggy.android.discovery.reorder.n nVar) {
        bVar.getClass();
        kVar.getClass();
        nVar.getClass();
        this.f48153d = kVar;
        this.f48154e = kVar2;
        this.f48155f = nVar;
        final int i2 = 1;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.r0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                s0 s0Var = this.b;
                switch (i3) {
                    case 0:
                        s0 s0Var2 = this.b;
                        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(true, s0Var2.j(), false, new CollectionViewPagerViewModel$landingViewCartViewModel$2$1(2, s0Var2, s0.class, "onLaunchRestaurantMenu", "onLaunchRestaurantMenu(Ljava/lang/String;Z)V", 0), new CollectionViewPagerViewModel$landingViewCartViewModel$2$2(0, s0Var2, s0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 288);
                        dagger.b bVar2 = s0Var2.f48159j;
                        if (bVar2 == null) {
                            Intrinsics.l("landingViewCartViewModelMembersinjector");
                            throw null;
                        }
                        bVar2.injectMembers(k0Var);
                        k0Var.b0(true, false);
                        k0Var.L();
                        return k0Var;
                    case 1:
                        h1 h1Var = (h1) s0Var.V3().get();
                        if (h1Var != null) {
                            h1Var.A = true;
                        }
                        h1 h1Var2 = (h1) s0Var.V3().get();
                        if (h1Var2 != null) {
                            return h1Var2.a();
                        }
                        return null;
                    case 2:
                        return Integer.valueOf(s0Var.f48153d.n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar = s0Var.f48156g;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar3 = s0Var.f48157h;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = s0Var.f48158i;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Bundle bundle = s0Var.f57508a;
                        in.swiggy.android.discovery.viewmodels.o oVar = new in.swiggy.android.discovery.viewmodels.o(aVar, kVar3, cVar, !(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME", false) : false));
                        oVar.s = s0Var.j();
                        return oVar;
                    default:
                        n0 n0Var = new n0(s0Var.f48154e);
                        dagger.b bVar3 = s0Var.f48160k;
                        if (bVar3 == null) {
                            Intrinsics.l("collectionTabViewModelMembersInjector");
                            throw null;
                        }
                        bVar3.injectMembers(n0Var);
                        n0Var.f57508a = s0Var.f57508a;
                        return n0Var;
                }
            }
        });
        final int i3 = 2;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.r0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                s0 s0Var = this.b;
                switch (i4) {
                    case 0:
                        s0 s0Var2 = this.b;
                        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(true, s0Var2.j(), false, new CollectionViewPagerViewModel$landingViewCartViewModel$2$1(2, s0Var2, s0.class, "onLaunchRestaurantMenu", "onLaunchRestaurantMenu(Ljava/lang/String;Z)V", 0), new CollectionViewPagerViewModel$landingViewCartViewModel$2$2(0, s0Var2, s0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 288);
                        dagger.b bVar2 = s0Var2.f48159j;
                        if (bVar2 == null) {
                            Intrinsics.l("landingViewCartViewModelMembersinjector");
                            throw null;
                        }
                        bVar2.injectMembers(k0Var);
                        k0Var.b0(true, false);
                        k0Var.L();
                        return k0Var;
                    case 1:
                        h1 h1Var = (h1) s0Var.V3().get();
                        if (h1Var != null) {
                            h1Var.A = true;
                        }
                        h1 h1Var2 = (h1) s0Var.V3().get();
                        if (h1Var2 != null) {
                            return h1Var2.a();
                        }
                        return null;
                    case 2:
                        return Integer.valueOf(s0Var.f48153d.n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar = s0Var.f48156g;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar3 = s0Var.f48157h;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = s0Var.f48158i;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Bundle bundle = s0Var.f57508a;
                        in.swiggy.android.discovery.viewmodels.o oVar = new in.swiggy.android.discovery.viewmodels.o(aVar, kVar3, cVar, !(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME", false) : false));
                        oVar.s = s0Var.j();
                        return oVar;
                    default:
                        n0 n0Var = new n0(s0Var.f48154e);
                        dagger.b bVar3 = s0Var.f48160k;
                        if (bVar3 == null) {
                            Intrinsics.l("collectionTabViewModelMembersInjector");
                            throw null;
                        }
                        bVar3.injectMembers(n0Var);
                        n0Var.f57508a = s0Var.f57508a;
                        return n0Var;
                }
            }
        });
        this.q = new ObservableBoolean(true);
        final int i4 = 0;
        this.r = new ObservableBoolean(false);
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.s = mediatorLiveData;
        this.t = mediatorLiveData;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.u = mediatorLiveData2;
        this.v = mediatorLiveData2;
        this.w = new ObservableField();
        this.y = new ObservableInt();
        this.z = new ObservableBoolean(false);
        this.A = new ObservableBoolean(true);
        this.B = new ObservableInt(0);
        this.C = new ObservableBoolean(false);
        final int i5 = 3;
        this.D = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.r0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                s0 s0Var = this.b;
                switch (i6) {
                    case 0:
                        s0 s0Var2 = this.b;
                        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(true, s0Var2.j(), false, new CollectionViewPagerViewModel$landingViewCartViewModel$2$1(2, s0Var2, s0.class, "onLaunchRestaurantMenu", "onLaunchRestaurantMenu(Ljava/lang/String;Z)V", 0), new CollectionViewPagerViewModel$landingViewCartViewModel$2$2(0, s0Var2, s0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 288);
                        dagger.b bVar2 = s0Var2.f48159j;
                        if (bVar2 == null) {
                            Intrinsics.l("landingViewCartViewModelMembersinjector");
                            throw null;
                        }
                        bVar2.injectMembers(k0Var);
                        k0Var.b0(true, false);
                        k0Var.L();
                        return k0Var;
                    case 1:
                        h1 h1Var = (h1) s0Var.V3().get();
                        if (h1Var != null) {
                            h1Var.A = true;
                        }
                        h1 h1Var2 = (h1) s0Var.V3().get();
                        if (h1Var2 != null) {
                            return h1Var2.a();
                        }
                        return null;
                    case 2:
                        return Integer.valueOf(s0Var.f48153d.n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar = s0Var.f48156g;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar3 = s0Var.f48157h;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = s0Var.f48158i;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Bundle bundle = s0Var.f57508a;
                        in.swiggy.android.discovery.viewmodels.o oVar = new in.swiggy.android.discovery.viewmodels.o(aVar, kVar3, cVar, !(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME", false) : false));
                        oVar.s = s0Var.j();
                        return oVar;
                    default:
                        n0 n0Var = new n0(s0Var.f48154e);
                        dagger.b bVar3 = s0Var.f48160k;
                        if (bVar3 == null) {
                            Intrinsics.l("collectionTabViewModelMembersInjector");
                            throw null;
                        }
                        bVar3.injectMembers(n0Var);
                        n0Var.f57508a = s0Var.f57508a;
                        return n0Var;
                }
            }
        });
        final int i6 = 4;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.r0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                s0 s0Var = this.b;
                switch (i7) {
                    case 0:
                        s0 s0Var2 = this.b;
                        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(true, s0Var2.j(), false, new CollectionViewPagerViewModel$landingViewCartViewModel$2$1(2, s0Var2, s0.class, "onLaunchRestaurantMenu", "onLaunchRestaurantMenu(Ljava/lang/String;Z)V", 0), new CollectionViewPagerViewModel$landingViewCartViewModel$2$2(0, s0Var2, s0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 288);
                        dagger.b bVar2 = s0Var2.f48159j;
                        if (bVar2 == null) {
                            Intrinsics.l("landingViewCartViewModelMembersinjector");
                            throw null;
                        }
                        bVar2.injectMembers(k0Var);
                        k0Var.b0(true, false);
                        k0Var.L();
                        return k0Var;
                    case 1:
                        h1 h1Var = (h1) s0Var.V3().get();
                        if (h1Var != null) {
                            h1Var.A = true;
                        }
                        h1 h1Var2 = (h1) s0Var.V3().get();
                        if (h1Var2 != null) {
                            return h1Var2.a();
                        }
                        return null;
                    case 2:
                        return Integer.valueOf(s0Var.f48153d.n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar = s0Var.f48156g;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar3 = s0Var.f48157h;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = s0Var.f48158i;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Bundle bundle = s0Var.f57508a;
                        in.swiggy.android.discovery.viewmodels.o oVar = new in.swiggy.android.discovery.viewmodels.o(aVar, kVar3, cVar, !(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME", false) : false));
                        oVar.s = s0Var.j();
                        return oVar;
                    default:
                        n0 n0Var = new n0(s0Var.f48154e);
                        dagger.b bVar3 = s0Var.f48160k;
                        if (bVar3 == null) {
                            Intrinsics.l("collectionTabViewModelMembersInjector");
                            throw null;
                        }
                        bVar3.injectMembers(n0Var);
                        n0Var.f57508a = s0Var.f57508a;
                        return n0Var;
                }
            }
        });
        this.F = new com.google.android.material.appbar.f() { // from class: in.swiggy.android.feature.collection.q0
            @Override // com.google.android.material.appbar.f
            public final void a(AppBarLayout appBarLayout, int i7) {
                appBarLayout.getTotalScrollRange();
                s0 s0Var = this.f48149a;
                if (s0Var.S3().V3()) {
                    boolean z = i7 == 0;
                    boolean z2 = !z;
                    s0Var.z.f(z2);
                    s0Var.a4().n.f(z2);
                    s0Var.a4().R3(z);
                    s0Var.C.f(z2);
                }
            }
        };
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.feature.collection.r0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i4;
                s0 s0Var = this.b;
                switch (i7) {
                    case 0:
                        s0 s0Var2 = this.b;
                        in.swiggy.android.feature.landing.viewmodel.k0 k0Var = new in.swiggy.android.feature.landing.viewmodel.k0(true, s0Var2.j(), false, new CollectionViewPagerViewModel$landingViewCartViewModel$2$1(2, s0Var2, s0.class, "onLaunchRestaurantMenu", "onLaunchRestaurantMenu(Ljava/lang/String;Z)V", 0), new CollectionViewPagerViewModel$landingViewCartViewModel$2$2(0, s0Var2, s0.class, "startTnsWorker", "startTnsWorker()V", 0), null, 288);
                        dagger.b bVar2 = s0Var2.f48159j;
                        if (bVar2 == null) {
                            Intrinsics.l("landingViewCartViewModelMembersinjector");
                            throw null;
                        }
                        bVar2.injectMembers(k0Var);
                        k0Var.b0(true, false);
                        k0Var.L();
                        return k0Var;
                    case 1:
                        h1 h1Var = (h1) s0Var.V3().get();
                        if (h1Var != null) {
                            h1Var.A = true;
                        }
                        h1 h1Var2 = (h1) s0Var.V3().get();
                        if (h1Var2 != null) {
                            return h1Var2.a();
                        }
                        return null;
                    case 2:
                        return Integer.valueOf(s0Var.f48153d.n(in.swiggy.android.commonsui.ui.g.dimen_100dp));
                    case 3:
                        in.swiggy.android.analytics.interfaces.a aVar = s0Var.f48156g;
                        if (aVar == null) {
                            Intrinsics.l("mSwiggyEventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar3 = s0Var.f48157h;
                        if (kVar3 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVar = s0Var.f48158i;
                        if (cVar == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        Bundle bundle = s0Var.f57508a;
                        in.swiggy.android.discovery.viewmodels.o oVar = new in.swiggy.android.discovery.viewmodels.o(aVar, kVar3, cVar, !(bundle != null ? bundle.getBoolean("IS_LAUNCHED_FROM_HOME", false) : false));
                        oVar.s = s0Var.j();
                        return oVar;
                    default:
                        n0 n0Var = new n0(s0Var.f48154e);
                        dagger.b bVar3 = s0Var.f48160k;
                        if (bVar3 == null) {
                            Intrinsics.l("collectionTabViewModelMembersInjector");
                            throw null;
                        }
                        bVar3.injectMembers(n0Var);
                        n0Var.f57508a = s0Var.f57508a;
                        return n0Var;
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f48158i;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z();
        numZ.getClass();
        this.y.f(numZ.intValue());
        int iF = in.swiggy.android.utils.k.f(26);
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f48158i;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        Integer numZ2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u().z();
        numZ2.getClass();
        this.B.f(numZ2.intValue() + iF);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        ((h1) V3().get()).h();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        ((h1) V3().get()).i(ViewModelKt.getViewModelScope(this));
    }

    public final int R3() {
        return ((Number) this.p.getF87262a()).intValue();
    }

    public final n0 S3() {
        return (n0) this.E.getF87262a();
    }

    public final com.google.common.base.k T3() {
        return this.f48154e;
    }

    public final dagger.a U3() {
        dagger.a aVar = this.f48162m;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("imCart");
        throw null;
    }

    public final dagger.a V3() {
        dagger.a aVar = this.f48161l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartWrapperUseCase");
        throw null;
    }

    public final boolean W3() {
        return S3().V3();
    }

    public final in.swiggy.android.feature.landing.viewmodel.k0 X3() {
        return (in.swiggy.android.feature.landing.viewmodel.k0) this.G.getF87262a();
    }

    public final MediatorLiveData Y3() {
        return this.v;
    }

    public final MediatorLiveData Z3() {
        return this.t;
    }

    public final in.swiggy.android.discovery.viewmodels.o a4() {
        return (in.swiggy.android.discovery.viewmodels.o) this.D.getF87262a();
    }

    public final void b4() {
        this.r.f(true);
        ((h1) V3().get()).f(ViewModelKt.getViewModelScope(this));
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CollectionViewPagerViewModel$listenForCartUpdates$1(this, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        n0 n0VarS3 = S3();
        n0VarS3.getClass();
        CreativeType creativeType = CreativeType.IMAGE;
        Bundle bundle = n0VarS3.f57508a;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            string = "";
        }
        CTA cta = new CTA(string, null, "", null, null, null, null, null, null, null, null, null, 4064, null);
        LottieRepeatMode lottieRepeatMode = LottieRepeatMode.LOTTE_REPEAT_MODE_INVALID;
        ArrayList arrayListL = kotlin.collections.a0.l(new BottomBarEntity(new BottomBarInfo(null, "", "", "", "", "", "", cta, null, "", "", "", null, false, false, creativeType, "", "", new LottieStyle(0, lottieRepeatMode), new LottieStyle(0, lottieRepeatMode), null, null, null, null, null, null, null, null, null, null, null, null, null, null, -807403520, 3, null), null, null, null, null, 30, null));
        n0VarS3.n = arrayListL;
        n0VarS3.W3(arrayListL);
        n0VarS3.f48079d.b = null;
        in.swiggy.android.utils.toolargetool.d.h(a4().p, this.u);
        in.swiggy.android.utils.toolargetool.d.h(S3().f48087l, this.s);
    }

    public final String j() {
        return S3().V3() ? "offer_zone_page" : in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer.g.REORDER_XP_KEY;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        X3().e0();
    }
}

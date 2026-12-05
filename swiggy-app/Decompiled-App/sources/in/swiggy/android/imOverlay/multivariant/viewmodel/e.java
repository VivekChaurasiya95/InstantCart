package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.imCart.y;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.viewmodels.b f52594d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f52595e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.util.a f52596f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f52597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f52598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f52599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f52600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f52601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f52602l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f52603m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;

    public e(in.swiggy.android.imOverlay.viewmodels.b bVar, HashMap map, in.swiggy.android.imOverlay.multivariant.util.a aVar, boolean z, Function0 function0) {
        aVar.getClass();
        this.f52594d = bVar;
        this.f52595e = map;
        this.f52596f = aVar;
        this.f52597g = z;
        this.f52598h = function0;
        final int i2 = 0;
        this.r = new ObservableBoolean(false);
        this.s = new ObservableField("");
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                e eVar = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = eVar.f52600j;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        dagger.a aVar3 = eVar.f52601k;
                        if (aVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj2;
                        dagger.a aVar4 = eVar.f52603m;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        dagger.a aVar5 = eVar.o;
                        if (aVar5 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        return new u(yVar, kVar, sharedPreferences, (in.swiggy.android.mvvm.services.k) obj4, eVar.f52596f, eVar.f52598h);
                    case 1:
                        dagger.a aVar6 = eVar.f52600j;
                        if (aVar6 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj5 = aVar6.get();
                        obj5.getClass();
                        y yVar2 = (y) obj5;
                        dagger.a aVar7 = eVar.f52601k;
                        if (aVar7 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj6 = aVar7.get();
                        obj6.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj6;
                        dagger.a aVar8 = eVar.f52602l;
                        if (aVar8 == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        Object obj7 = aVar8.get();
                        obj7.getClass();
                        in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) obj7;
                        dagger.a aVar9 = eVar.f52603m;
                        if (aVar9 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj8 = aVar9.get();
                        obj8.getClass();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) obj8;
                        dagger.a aVar10 = eVar.n;
                        if (aVar10 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj9 = aVar10.get();
                        obj9.getClass();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj9;
                        dagger.a aVar11 = eVar.o;
                        if (aVar11 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj10 = aVar11.get();
                        obj10.getClass();
                        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) obj10;
                        dagger.a aVar12 = eVar.p;
                        if (aVar12 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        Object obj11 = aVar12.get();
                        obj11.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar13 = (in.swiggy.android.analytics.interfaces.a) obj11;
                        dagger.a aVar14 = eVar.q;
                        if (aVar14 == null) {
                            Intrinsics.l("analyticsDataProvider");
                            throw null;
                        }
                        Object obj12 = aVar14.get();
                        obj12.getClass();
                        s sVar = new s(yVar2, kVar2, kVar3, sharedPreferences2, iFeatureFlags, kVar4, aVar13, (in.swiggy.android.widget.instamart.item.kit.analytics.a) obj12, eVar.f52596f, eVar.f52594d, eVar.f52595e);
                        dagger.a aVar15 = eVar.f52599i;
                        if (aVar15 == null) {
                            Intrinsics.l("singleItemCroutonHandlerMembersInjector");
                            throw null;
                        }
                        ((dagger.b) aVar15.get()).injectMembers(sVar);
                        sVar.init();
                        return sVar;
                    default:
                        return eVar.f52597g ? (u) eVar.t.getF87262a() : (s) eVar.u.getF87262a();
                }
            }
        });
        final int i3 = 1;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                e eVar = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = eVar.f52600j;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        dagger.a aVar3 = eVar.f52601k;
                        if (aVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj2;
                        dagger.a aVar4 = eVar.f52603m;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        dagger.a aVar5 = eVar.o;
                        if (aVar5 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        return new u(yVar, kVar, sharedPreferences, (in.swiggy.android.mvvm.services.k) obj4, eVar.f52596f, eVar.f52598h);
                    case 1:
                        dagger.a aVar6 = eVar.f52600j;
                        if (aVar6 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj5 = aVar6.get();
                        obj5.getClass();
                        y yVar2 = (y) obj5;
                        dagger.a aVar7 = eVar.f52601k;
                        if (aVar7 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj6 = aVar7.get();
                        obj6.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj6;
                        dagger.a aVar8 = eVar.f52602l;
                        if (aVar8 == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        Object obj7 = aVar8.get();
                        obj7.getClass();
                        in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) obj7;
                        dagger.a aVar9 = eVar.f52603m;
                        if (aVar9 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj8 = aVar9.get();
                        obj8.getClass();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) obj8;
                        dagger.a aVar10 = eVar.n;
                        if (aVar10 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj9 = aVar10.get();
                        obj9.getClass();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj9;
                        dagger.a aVar11 = eVar.o;
                        if (aVar11 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj10 = aVar11.get();
                        obj10.getClass();
                        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) obj10;
                        dagger.a aVar12 = eVar.p;
                        if (aVar12 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        Object obj11 = aVar12.get();
                        obj11.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar13 = (in.swiggy.android.analytics.interfaces.a) obj11;
                        dagger.a aVar14 = eVar.q;
                        if (aVar14 == null) {
                            Intrinsics.l("analyticsDataProvider");
                            throw null;
                        }
                        Object obj12 = aVar14.get();
                        obj12.getClass();
                        s sVar = new s(yVar2, kVar2, kVar3, sharedPreferences2, iFeatureFlags, kVar4, aVar13, (in.swiggy.android.widget.instamart.item.kit.analytics.a) obj12, eVar.f52596f, eVar.f52594d, eVar.f52595e);
                        dagger.a aVar15 = eVar.f52599i;
                        if (aVar15 == null) {
                            Intrinsics.l("singleItemCroutonHandlerMembersInjector");
                            throw null;
                        }
                        ((dagger.b) aVar15.get()).injectMembers(sVar);
                        sVar.init();
                        return sVar;
                    default:
                        return eVar.f52597g ? (u) eVar.t.getF87262a() : (s) eVar.u.getF87262a();
                }
            }
        });
        final int i4 = 2;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imOverlay.multivariant.viewmodel.d
            public final /* synthetic */ e b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                e eVar = this.b;
                switch (i5) {
                    case 0:
                        dagger.a aVar2 = eVar.f52600j;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        dagger.a aVar3 = eVar.f52601k;
                        if (aVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj2 = aVar3.get();
                        obj2.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj2;
                        dagger.a aVar4 = eVar.f52603m;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj3 = aVar4.get();
                        obj3.getClass();
                        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
                        dagger.a aVar5 = eVar.o;
                        if (aVar5 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj4 = aVar5.get();
                        obj4.getClass();
                        return new u(yVar, kVar, sharedPreferences, (in.swiggy.android.mvvm.services.k) obj4, eVar.f52596f, eVar.f52598h);
                    case 1:
                        dagger.a aVar6 = eVar.f52600j;
                        if (aVar6 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj5 = aVar6.get();
                        obj5.getClass();
                        y yVar2 = (y) obj5;
                        dagger.a aVar7 = eVar.f52601k;
                        if (aVar7 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj6 = aVar7.get();
                        obj6.getClass();
                        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj6;
                        dagger.a aVar8 = eVar.f52602l;
                        if (aVar8 == null) {
                            Intrinsics.l("storeIdRepository");
                            throw null;
                        }
                        Object obj7 = aVar8.get();
                        obj7.getClass();
                        in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) obj7;
                        dagger.a aVar9 = eVar.f52603m;
                        if (aVar9 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj8 = aVar9.get();
                        obj8.getClass();
                        SharedPreferences sharedPreferences2 = (SharedPreferences) obj8;
                        dagger.a aVar10 = eVar.n;
                        if (aVar10 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        Object obj9 = aVar10.get();
                        obj9.getClass();
                        IFeatureFlags iFeatureFlags = (IFeatureFlags) obj9;
                        dagger.a aVar11 = eVar.o;
                        if (aVar11 == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        Object obj10 = aVar11.get();
                        obj10.getClass();
                        in.swiggy.android.mvvm.services.k kVar4 = (in.swiggy.android.mvvm.services.k) obj10;
                        dagger.a aVar12 = eVar.p;
                        if (aVar12 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        Object obj11 = aVar12.get();
                        obj11.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar13 = (in.swiggy.android.analytics.interfaces.a) obj11;
                        dagger.a aVar14 = eVar.q;
                        if (aVar14 == null) {
                            Intrinsics.l("analyticsDataProvider");
                            throw null;
                        }
                        Object obj12 = aVar14.get();
                        obj12.getClass();
                        s sVar = new s(yVar2, kVar2, kVar3, sharedPreferences2, iFeatureFlags, kVar4, aVar13, (in.swiggy.android.widget.instamart.item.kit.analytics.a) obj12, eVar.f52596f, eVar.f52594d, eVar.f52595e);
                        dagger.a aVar15 = eVar.f52599i;
                        if (aVar15 == null) {
                            Intrinsics.l("singleItemCroutonHandlerMembersInjector");
                            throw null;
                        }
                        ((dagger.b) aVar15.get()).injectMembers(sVar);
                        sVar.init();
                        return sVar;
                    default:
                        return eVar.f52597g ? (u) eVar.t.getF87262a() : (s) eVar.u.getF87262a();
                }
            }
        });
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniMxNCroutonViewModel$init$1(this, null), 3).E(new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 9));
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        in.swiggy.android.instamart_overlay_kit.minimxn.a aVar = (in.swiggy.android.instamart_overlay_kit.minimxn.a) this.v.getF87262a();
        in.swiggy.android.imCart.listeners.b bVar = aVar instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) aVar : null;
        if (bVar != null) {
            bVar.n1(iVar);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        kotlinx.coroutines.n.h(ViewModelKt.getViewModelScope(this), null);
        if (this.f52597g) {
            ((u) this.t.getF87262a()).getClass();
        } else {
            ((s) this.u.getF87262a()).onRelease();
        }
        super.onCleared();
    }
}

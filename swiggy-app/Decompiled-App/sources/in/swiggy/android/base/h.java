package in.swiggy.android.base;

import android.content.SharedPreferences;
import com.moengage.core.internal.data.reports.l;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends in.swiggy.android.commonsui.ui.base.a implements s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f30499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.compass.defaulting.d f30500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.repositories.saveablecontexts.d f30501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f30502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SharedPreferences f30503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f30504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f30505m;
    public in.swiggy.android.analytics.interfaces.a n;
    public in.swiggy.android.commons.utils.contextservice.c o;
    public in.swiggy.android.commons.utils.contextservice.c p;
    public in.swiggy.android.repositories.interfaces.b q;
    public in.swiggy.android.analytics.impl.a r;
    public in.swiggy.android.analytics.newrelic.b s;
    public in.swiggy.android.commonsui.view.fonts.d t;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ s f30498f = in.swiggy.android.commons.utils.f.b();
    public final Lazy u = LazyKt.lazy(new l(this, 17));

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.f30498f.L1();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void N3() {
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.f30498f.R0();
    }

    public final in.swiggy.android.commons.utils.contextservice.c V3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.p;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.commonsui.view.fonts.d W3() {
        in.swiggy.android.commonsui.view.fonts.d dVar = this.t;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("fontService");
        throw null;
    }

    public final in.swiggy.koordinates.compass.core.b X3() {
        in.swiggy.koordinates.compass.core.b bVar = this.f30499g;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("mLocationContext");
        throw null;
    }

    public final k Y3() {
        k kVar = this.f30504l;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("mResourcesService");
        throw null;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.f30498f.Z2();
    }

    public final in.swiggy.android.repositories.saveablecontexts.d Z3() {
        in.swiggy.android.repositories.saveablecontexts.d dVar = this.f30501i;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("mRestaurantsContext");
        throw null;
    }

    public final SharedPreferences a4() {
        SharedPreferences sharedPreferences = this.f30503k;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a b4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.n;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.analytics.impl.a c4() {
        in.swiggy.android.analytics.impl.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventLogger");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a d4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f30502j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final in.swiggy.android.analytics.newrelic.b e4() {
        in.swiggy.android.analytics.newrelic.b bVar = this.s;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final k f4() {
        k kVar = this.f30505m;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.b g4() {
        in.swiggy.android.repositories.interfaces.b bVar = this.q;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.f30498f.getDefault();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void onDestroy() {
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.f30498f.w2();
    }
}

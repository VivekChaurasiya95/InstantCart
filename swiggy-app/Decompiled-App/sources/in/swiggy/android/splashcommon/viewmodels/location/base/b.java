package in.swiggy.android.splashcommon.viewmodels.location.base;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.saveablecontexts.f;
import in.swiggy.koordinates.compass.core.dataModels.n;
import in.swiggy.koordinates.compass.core.dataModels.q;
import in.swiggy.koordinates.core.e;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b extends in.swiggy.android.mvvm.aarch.a {
    public final MutableLiveData A;
    public final Lazy B;
    public final Lazy C;
    public final in.swiggy.android.nux.login.b D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f64593d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f64594e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f64595f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f64596g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f64597h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f64598i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f64599j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f64600k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f64601l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f64602m;
    public final float n;
    public final Lazy o;
    public in.swiggy.android.splashcommon.models.a p;
    public e q;
    public in.swiggy.koordinates.compass.core.b r;
    public k s;
    public SharedPreferences t;
    public in.swiggy.android.analytics.newrelic.b u;
    public in.swiggy.android.analytics.interfaces.a v;
    public in.swiggy.android.commons.utils.a w;
    public in.swiggy.android.repositories.interfaces.a x;
    public in.swiggy.android.swiggylocation.base.a y;
    public final MutableLiveData z;

    public b(dagger.a aVar, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        iFeatureFlags.getClass();
        this.f64593d = aVar;
        this.f64594e = iFeatureFlags;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f64595f = d.f88225a;
        this.f64596g = new ObservableBoolean(false);
        this.f64597h = new ObservableField();
        this.f64598i = new ObservableField();
        this.f64599j = new ObservableBoolean(false);
        this.f64600k = new ObservableInt(in.swiggy.android.splash_common.b.location_pin);
        this.f64601l = new ObservableInt(8);
        this.f64602m = true;
        this.n = j.R(1.0f, iFeatureFlags.getValue("splash_animation_duration_multiplier"));
        this.o = LazyKt.lazy(new a(this, 0));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.z = mutableLiveData;
        this.A = mutableLiveData;
        this.B = LazyKt.lazy(new a(this, 1));
        this.C = LazyKt.lazy(new a(this, 2));
        this.D = new in.swiggy.android.nux.login.b(this, 24);
    }

    public final MutableLiveData R3() {
        return this.A;
    }

    public final in.swiggy.android.analytics.interfaces.a S3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.v;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final k T3() {
        k kVar = this.s;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public boolean U3() {
        return this.f64602m;
    }

    public final void V3(in.swiggy.koordinates.core.c cVar) {
        String str;
        String str2;
        ObservableField observableField = this.f64598i;
        ObservableField observableField2 = this.f64597h;
        if (cVar == null) {
            in.swiggy.koordinates.compass.core.b bVar = this.r;
            if (bVar == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.a aVar = this.x;
            if (aVar == null) {
                Intrinsics.l("mUser");
                throw null;
            }
            List listP = ((f) aVar).p();
            listP.getClass();
            in.swiggy.android.swiggylocation.base.a aVar2 = this.y;
            if (aVar2 == null) {
                Intrinsics.l("addressPresentation");
                throw null;
            }
            in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, aVar2);
            String str3 = "";
            if (aVarM == null || (str = aVarM.f64732a) == null) {
                str = "";
            }
            observableField2.f(str);
            if (aVarM != null && (str2 = aVarM.f64733c) != null) {
                str3 = str2;
            }
            observableField.f(str3);
        } else {
            observableField2.f(cVar.f85048c);
            observableField.f(cVar.f85049d);
        }
        this.f64599j.f(true);
        this.f64601l.f(0);
        X3();
    }

    public abstract void W3();

    public abstract void X3();

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        b bVar;
        in.swiggy.koordinates.compass.core.b bVar2 = this.r;
        if (bVar2 == null) {
            Intrinsics.l("mLocationContext");
            throw null;
        }
        this.q = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a;
        this.f64597h.f(T3().getString(in.swiggy.android.splash_common.d.locating_hint));
        this.f64596g.f(true);
        e eVar = this.q;
        if (eVar != null) {
            in.swiggy.koordinates.compass.core.b bVar3 = this.r;
            if (bVar3 == null) {
                Intrinsics.l("mLocationContext");
                throw null;
            }
            q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar3).f85010f.getValue()).b;
            if (qVar instanceof n) {
                double d2 = ((n) qVar).f84870a;
                bVar = this;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), bVar.f64595f, null, new BaseLocationSplashViewModel$getGpsLocationDetails$1(eVar, bVar, d2, this.D, null), 2);
            } else {
                bVar = this;
                bVar.V3(null);
            }
        } else {
            bVar = this;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(bVar), in.swiggy.android.commons.utils.f.b().R0(), null, new BaseLocationSplashViewModel$deleteOldIMReverseGeocoding$1(bVar, null), 2);
    }
}

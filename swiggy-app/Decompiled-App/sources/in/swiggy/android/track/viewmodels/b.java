package in.swiggy.android.track.viewmodels;

import android.os.Looper;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.perfmetrics.h;
import in.swiggy.android.track.v4.repository.e;
import in.swiggy.android.trackkit.models.TrackFTUEToolTipData;
import in.swiggy.android.trackkit.models.TrackOrderStatusPnData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f67844e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f67845f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f67846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u1 f67847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f67848i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f67849j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f67850k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final MutableLiveData f67851l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MutableLiveData f67852m;
    public final MutableLiveData n;

    public b(in.swiggy.android.analytics.interfaces.a aVar, dagger.a aVar2) {
        aVar.getClass();
        aVar2.getClass();
        this.f67843d = aVar;
        this.f67844e = aVar2;
        this.f67845f = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new in.swiggy.android.searchresults.shimmer.a(this, 26));
        new MutableLiveData();
        new MutableLiveData();
        this.f67846g = new MutableLiveData(null);
        this.f67851l = new MutableLiveData();
        this.f67852m = new MutableLiveData();
        this.n = new MutableLiveData(Boolean.FALSE);
    }

    public final in.swiggy.android.track.v4.performance.b R3() {
        return (in.swiggy.android.track.v4.performance.b) this.f67845f.getF87262a();
    }

    public final MutableLiveData S3() {
        return this.f67851l;
    }

    public final MutableLiveData T3() {
        return this.n;
    }

    public final void U3(String str) {
        u1 u1Var = this.f67847h;
        if (u1Var != null) {
            p.c(u1Var);
        }
        this.f67847h = n.w(ViewModelKt.getViewModelScope(this), f.b().R0(), null, new TrackOrderActivityViewModel$initiateOrderCancellation$1(this, str, null), 2);
    }

    public final void V3(in.swiggy.android.track.v4.performance.e eVar, boolean z) {
        in.swiggy.android.track.v4.performance.b bVar = (in.swiggy.android.track.v4.performance.b) this.f67845f.getF87262a();
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        bVar.getClass();
        viewModelScope.getClass();
        bVar.b = viewModelScope;
        com.wibmo.threeds2.sdk.impl.b bVar2 = bVar.f66925c;
        if (z || bVar2 == null || !bVar2.a(eVar.f66934e)) {
            Long lValueOf = null;
            if (bVar2 != null) {
                bVar.b(bVar2);
                ((j0) bVar2.f27225d).e(null);
            }
            Long lA = h.a("track");
            if (lA != null) {
                lValueOf = Long.valueOf(SystemClock.uptimeMillis() - lA.longValue());
            }
            bVar.f66925c = bVar.d(viewModelScope, eVar, lValueOf);
        }
    }

    public final void W3() {
        this.n.setValue(Boolean.TRUE);
    }

    public final void X3(String str, String str2, boolean z) {
        if (z) {
            String str3 = str == null ? "-" : str;
            String str4 = str2 == null ? "-" : str2;
            in.swiggy.android.analytics.interfaces.a aVar = this.f67843d;
            aVar.d(aVar.f(9999, "track_v3", "click-notification", str3, str4));
        }
    }

    public final void Y3(String str, TrackOrderStatusPnData trackOrderStatusPnData) {
        if (trackOrderStatusPnData == null || !trackOrderStatusPnData.f67912a) {
            return;
        }
        String str2 = str == null ? "-" : str;
        String str3 = trackOrderStatusPnData.b;
        String str4 = str3 == null ? "-" : str3;
        in.swiggy.android.analytics.interfaces.a aVar = this.f67843d;
        aVar.d(aVar.f(9999, "track_v3", "click-order-status-pn", str2, str4));
    }

    public final void Z3(TrackFTUEToolTipData trackFTUEToolTipData) {
        boolean zE = Intrinsics.e(Looper.myLooper(), Looper.getMainLooper());
        MutableLiveData mutableLiveData = this.f67846g;
        if (zE) {
            if (mutableLiveData != null) {
                mutableLiveData.setValue(trackFTUEToolTipData);
            }
        } else if (mutableLiveData != null) {
            mutableLiveData.postValue(trackFTUEToolTipData);
        }
    }
}

package in.swiggy.android.imOverlay.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.viewmodelfactoryutils.error.j;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class MiniMxnFragmentViewModel extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.c {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f52681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public dagger.a f52682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f52683f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f52684g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f52685h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f52686i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f52687j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f52688k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f52689l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f52690m;
    public dagger.a n;
    public dagger.a o;
    public dagger.a p;
    public dagger.a q;
    public dagger.a r;
    public io.reactivex.disposables.a s;
    public final ObservableBoolean t = new ObservableBoolean(false);
    public final ObservableField u = new ObservableField();
    public final MutableLiveData v;
    public final MutableLiveData w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public MiniMxnFragmentViewModel() {
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.v = mutableLiveData;
        this.w = mutableLiveData;
        this.x = LazyKt.lazy(new b(this, 2));
        this.y = LazyKt.lazy(new b(this, 16));
        this.z = LazyKt.lazy(new b(this, 17));
        this.A = LazyKt.lazy(new b(this, 18));
        this.B = LazyKt.lazy(new b(this, 3));
        this.C = LazyKt.lazy(new b(this, 4));
        this.D = LazyKt.lazy(new b(this, 5));
        this.E = LazyKt.lazy(new b(this, 6));
        this.F = LazyKt.lazy(new b(this, 7));
        this.G = LazyKt.lazy(new b(this, 8));
        this.H = LazyKt.lazy(new b(this, 12));
        this.I = LazyKt.lazy(new b(this, 0));
        this.J = LazyKt.lazy(new b(this, 1));
        this.K = LazyKt.lazy(new b(this, 13));
        this.L = LazyKt.lazy(new b(this, 14));
        this.M = LazyKt.lazy(new b(this, 15));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniMxnFragmentViewModel$onResume$1(this, null), 3);
    }

    public final dagger.a R3() {
        dagger.a aVar = this.f52681d;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("imCart");
        throw null;
    }

    public final in.swiggy.android.instamart_overlay_kit.minimxn.b S3() {
        return (in.swiggy.android.instamart_overlay_kit.minimxn.b) this.J.getF87262a();
    }

    public final in.swiggy.android.imOverlay.multivariant.viewmodel.e T3() {
        return (in.swiggy.android.imOverlay.multivariant.viewmodel.e) this.I.getF87262a();
    }

    public final in.swiggy.android.imOverlay.multivariant.util.a U3() {
        return (in.swiggy.android.imOverlay.multivariant.util.a) this.F.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        S3().j();
        n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniMxnFragmentViewModel$listenCartUpdates$1(this, null), 3);
        n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniMxnFragmentViewModel$listenCartUpdates$2(this, null), 3);
        if (T3().f52597g) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new MiniMxnFragmentViewModel$listenCartUpdates$3(this, null), 3);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<T> it = S3().k().iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        S3().k().clear();
        S3().d().onRelease();
        S3().e();
        T3().onCleared();
        io.reactivex.disposables.a aVar = this.s;
        if (aVar != null) {
            aVar.dispose();
        }
        ((j) this.M.getF87262a()).a();
    }
}

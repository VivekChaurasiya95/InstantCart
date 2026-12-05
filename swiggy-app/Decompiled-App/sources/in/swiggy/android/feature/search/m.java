package in.swiggy.android.feature.search;

import android.view.View;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.i1;
import in.swiggy.android.searchutils.SearchEntryPoint;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50440a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f50441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f50442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.contextualtriggerkit.interfaces.a f50443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.feature.search.screenname.a f50444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r1 f50445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SearchEntryPoint f50446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.searchresults.n f50447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f50448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f50449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f50450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f50451m;
    public int n;
    public int o;
    public final ObservableInt p;
    public final Lazy q;
    public final in.swiggy.android.commonsui.utils.a r;

    public m(in.swiggy.android.mvvm.services.k kVar, int i2, e0 e0Var, j jVar, ObservableInt observableInt, in.swiggy.android.contextualtriggerkit.interfaces.a aVar, in.swiggy.android.feature.search.screenname.a aVar2, r1 r1Var, SearchEntryPoint searchEntryPoint, in.swiggy.android.searchresults.n nVar, boolean z) {
        kVar.getClass();
        observableInt.getClass();
        aVar.getClass();
        nVar.getClass();
        this.f50440a = i2;
        this.b = e0Var;
        this.f50441c = jVar;
        this.f50442d = observableInt;
        this.f50443e = aVar;
        this.f50444f = aVar2;
        this.f50445g = r1Var;
        this.f50446h = searchEntryPoint;
        this.f50447i = nVar;
        this.f50448j = z;
        this.f50449k = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.f50450l = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
        this.f50451m = new ObservableBoolean(false);
        this.p = new ObservableInt(0);
        this.q = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new c(this, 1));
        this.r = new in.swiggy.android.commonsui.utils.a(new k(this, 0));
    }

    public static void d(int i2, LinearLayoutManager linearLayoutManager, int i3, Function1 function1, Function0 function0) {
        View viewC = linearLayoutManager.C(i3);
        int top = viewC != null ? viewC.getTop() : -1;
        if (i3 <= i2) {
            function1.invoke(Boolean.TRUE);
        } else if (top > 0 || top == -1) {
            function0.invoke();
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    public final in.swiggy.android.commonsui.utils.a a() {
        return this.r;
    }

    public final i1 b() {
        return (i1) this.q.getF87262a();
    }

    public final ObservableInt c() {
        return this.p;
    }
}

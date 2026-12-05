package in.swiggy.android.menu.tabsection;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.work.impl.utils.g;
import com.facebook.internal.x;
import in.swiggy.android.menu.d;
import in.swiggy.android.menupage.viewmodel.w;
import io.reactivex.android.schedulers.b;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f56025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f56026e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f56027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f56028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f56029h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f56030i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56031j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f56032k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final w f56033l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f56034m;
    public final ObservableBoolean n;
    public final ObservableBoolean o;
    public final ObservableInt p;
    public final ObservableBoolean q;
    public final ObservableBoolean r;
    public final ObservableBoolean s;
    public final ObservableBoolean t;
    public final boolean u;

    public a(String str, String str2, String str3, int i2, ObservableInt observableInt, ObservableInt observableInt2, in.swiggy.android.analytics.interfaces.a aVar, int i3, w wVar, boolean z) {
        observableInt.getClass();
        observableInt2.getClass();
        aVar.getClass();
        this.f56025d = str;
        this.f56026e = str2;
        this.f56027f = str3;
        this.f56028g = i2;
        this.f56029h = observableInt;
        this.f56030i = observableInt2;
        this.f56031j = aVar;
        this.f56032k = i3;
        this.f56033l = wVar;
        this.f56034m = z;
        this.n = new ObservableBoolean(false);
        this.o = new ObservableBoolean(false);
        this.p = new ObservableInt();
        this.q = new ObservableBoolean(false);
        this.r = new ObservableBoolean(false);
        this.s = new ObservableBoolean(false);
        this.t = new ObservableBoolean(false);
        this.u = i3 == 1;
    }

    public final void R3(boolean z, boolean z2, boolean z3) {
        ObservableBoolean observableBoolean = this.s;
        ObservableBoolean observableBoolean2 = this.r;
        ObservableBoolean observableBoolean3 = this.q;
        ObservableBoolean observableBoolean4 = this.n;
        if (z) {
            observableBoolean4.f(true);
            observableBoolean3.f(false);
            observableBoolean2.f(z3);
            observableBoolean.f(true);
            x.L(new g(this, 10), 300L, TimeUnit.MILLISECONDS, b.a());
            return;
        }
        ObservableInt observableInt = this.p;
        ObservableBoolean observableBoolean5 = this.o;
        if (z2) {
            observableBoolean5.f(false);
            observableBoolean3.f(true);
            observableBoolean2.f(z3);
            observableBoolean.f(true);
            observableBoolean4.f(false);
            observableInt.f(d.white_background);
            return;
        }
        observableBoolean4.f(false);
        observableBoolean3.f(false);
        observableBoolean2.f(z3);
        observableBoolean.f(false);
        observableBoolean5.f(false);
        observableInt.f(d.white_background);
    }

    public final void S3() {
        this.s.f(false);
        ObservableInt observableInt = this.f56030i;
        int i2 = observableInt.b;
        int i3 = this.f56028g;
        ObservableInt observableInt2 = this.p;
        if (i2 == i3) {
            observableInt2.f(d.menu_category_tab_item_gredient);
        } else {
            observableInt2.f(d.white_background);
        }
        this.o.f(observableInt.b == this.f56028g);
        this.n.f(observableInt.b == this.f56028g);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        S3();
    }
}

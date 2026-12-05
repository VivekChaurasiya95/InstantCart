package in.swiggy.android.menu.header;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Restaurant f55834a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WidgetVariant f55835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f55836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.menu.impl.a f55837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.saveablecontexts.d f55838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d0 f55839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o0 f55840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Map f55841i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f55842j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f55843k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f55844l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f55845m;
    public final ObservableField n;
    public final ObservableBoolean o;
    public final ObservableField p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final ObservableBoolean s;
    public boolean t;
    public final a u;
    public final b v;
    public final h w;

    public c(Restaurant restaurant, in.swiggy.android.mvvm.services.k kVar, WidgetVariant widgetVariant, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.menu.impl.a aVar2, in.swiggy.android.repositories.saveablecontexts.d dVar, d0 d0Var, o0 o0Var, Map map) {
        restaurant.getClass();
        widgetVariant.getClass();
        d0Var.getClass();
        o0Var.getClass();
        map.getClass();
        this.f55834a = restaurant;
        this.b = kVar;
        this.f55835c = widgetVariant;
        this.f55836d = aVar;
        this.f55837e = aVar2;
        this.f55838f = dVar;
        this.f55839g = d0Var;
        this.f55840h = o0Var;
        this.f55841i = map;
        this.f55842j = new ObservableBoolean(false);
        this.f55843k = new ObservableField();
        this.f55844l = new ObservableInt(-1);
        this.f55845m = new ObservableBoolean(false);
        this.n = new ObservableField();
        this.o = new ObservableBoolean(false);
        this.p = new ObservableField("");
        this.q = new ObservableInt();
        this.r = new ObservableInt();
        this.s = new ObservableBoolean(false);
        this.u = new a(this, 0);
        this.v = new b(this, 0);
        this.w = new h(this, 2);
    }

    public final void a() {
        String str;
        Restaurant restaurant = this.f55834a;
        boolean zQ = restaurant.q();
        ObservableField observableField = this.f55843k;
        if (!zQ || (str = restaurant.brandHeaderText) == null || str.length() == 0) {
            observableField.f("");
            return;
        }
        this.n.f(Float.valueOf(this.b.n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
        observableField.f(restaurant.brandHeaderText);
        this.f55842j.f(true);
        if (Intrinsics.e(this.p.b, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie")) {
            b();
        }
    }

    public final void b() {
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_32dp;
        in.swiggy.android.mvvm.services.k kVar = this.b;
        this.r.f(kVar.n(i2));
        this.p.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/pull_down_arrow.lottie");
        this.q.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        this.s.f(true);
    }
}

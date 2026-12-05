package in.swiggy.android.discovery.contextualtrigger.triggers;

import android.view.animation.DecelerateInterpolator;
import androidx.databinding.ObservableField;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.matchhours.ui.margin.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.matchhours.ui.margin.b f41717a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f41718c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f41719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f41720e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f41723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f41724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f41725j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dinersone.ui.scenes.a f41726k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f41727l;

    public d(in.swiggy.android.mvvm.services.k kVar) {
        kVar.getClass();
        this.f41717a = new in.swiggy.matchhours.ui.margin.b(kVar);
        this.b = kVar;
        float fS = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_6dp);
        this.f41719d = fS;
        this.f41720e = kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp);
        this.f41721f = new ObservableField(Float.valueOf(fS));
        this.f41722g = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.f41725j = LazyKt.lazy(new in.swiggy.android.dash.timeline.list.viewModel.f(28));
        this.f41726k = new in.swiggy.android.dinersone.ui.scenes.a(this, 4);
    }

    @Override // in.swiggy.matchhours.ui.margin.a
    public final ObservableField a() {
        return this.f41717a.b;
    }

    @Override // in.swiggy.matchhours.ui.margin.a
    public final ObservableField b() {
        return this.f41717a.f85303c;
    }

    public final in.swiggy.android.dinersone.ui.scenes.a c() {
        return this.f41726k;
    }

    public final void d() {
        this.f41717a.f85303c.f(Float.valueOf(this.f41724i + this.f41727l));
    }

    public final void e(float f2) {
        this.f41722g.f(Float.valueOf(f2));
        this.f41724i = f2;
        int i2 = this.f41718c;
        float interpolation = ((DecelerateInterpolator) this.f41725j.getF87262a()).getInterpolation(i2 == 0 ? 0.0f : f2 / i2);
        float f3 = this.f41720e;
        float f4 = this.f41719d;
        float f5 = com.airbnb.lottie.utils.h.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3 - f4, interpolation);
        this.f41723h = f5;
        int i3 = this.f41718c;
        if (i3 != 0) {
            f3 = f4;
        }
        float f6 = f3 + i3 + f5;
        this.f41721f.f(Float.valueOf(f6));
        in.swiggy.matchhours.ui.margin.b bVar = this.f41717a;
        bVar.b.f(Float.valueOf(f6 - bVar.f85302a));
        d();
    }

    public final void f(int i2) {
        int i3 = this.f41718c;
        float f2 = i2 + (i3 == 0 ? this.f41720e : this.f41719d) + i3 + this.f41723h;
        this.f41721f.f(Float.valueOf(f2));
        in.swiggy.matchhours.ui.margin.b bVar = this.f41717a;
        bVar.b.f(Float.valueOf(f2 - bVar.f85302a));
    }
}

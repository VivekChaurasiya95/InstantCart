package in.swiggy.android.discovery.backToTop;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.t0;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.discovery.contextualtrigger.triggers.l;
import in.swiggy.android.dls.i;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.grouporder.m;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f41644a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t0 f41645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f41646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final m f41647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f41648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f41649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f41650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f41651i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f41652j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f41653k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f41654l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f41655m;
    public final ObservableBoolean n;
    public Integer o;
    public in.swiggy.android.tejas.feature.home.model.b p;
    public boolean q;
    public int r;

    public c(b bVar, a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, t0 t0Var, l lVar, m mVar) {
        bVar.getClass();
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        lVar.getClass();
        mVar.getClass();
        this.f41644a = cVar;
        this.b = kVar;
        this.f41645c = t0Var;
        this.f41646d = lVar;
        this.f41647e = mVar;
        this.f41648f = new ObservableField("back_to_top/ChevronUpStroke.png");
        this.f41649g = new ObservableField("Back to top");
        this.f41650h = bVar.f41639c;
        this.f41651i = aVar.f41634c;
        this.f41652j = bVar.f41640d;
        this.f41653k = kVar.f(i.dls_generic_chevron_up_12dp);
        this.f41654l = bVar.f41641e;
        this.f41655m = aVar.f41635d;
        this.n = new ObservableBoolean(false);
    }

    public final void a(int i2) {
        this.r = i2;
        in.swiggy.android.tejas.feature.home.model.b bVar = this.p;
        Integer num = this.o;
        if (((Unit) ((bVar == null || num == null) ? null : new androidx.compose.foundation.lazy.m(this, i2, 10).invoke(bVar, num))) == null) {
            this.n.f(false);
        }
    }

    public final void b(in.swiggy.android.tejas.feature.home.model.b bVar) {
        this.p = bVar;
        int i2 = g.dimen_12dp;
        k kVar = this.b;
        this.f41648f.f(in.swiggy.android.commons.utils.contextservice.c.l(this.f41644a, kVar.n(i2), kVar.n(g.dimen_12dp), bVar.b(), null, 56));
        this.f41649g.f(bVar.d());
    }
}

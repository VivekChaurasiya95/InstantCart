package in.swiggy.android.mxn.grid.viewmodels.oos;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.listingkit.interfaces.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.feature.menu.itemcategory.models.e;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.widget.commons.d implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59666a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f59667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f59670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f59671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f59672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f59674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f59675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f59676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f59677m;
    public final ObservableBoolean n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;

    public d(ArrayList arrayList, int i2, String str, e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, String str2) {
        eVar.getClass();
        cVar.getClass();
        str2.getClass();
        this.f59666a = i2;
        this.b = str;
        this.f59667c = eVar;
        this.f59668d = cVar;
        this.f59669e = str2;
        this.f59671g = new ObservableField();
        this.f59674j = LazyKt.lazy(new c(this, 0));
        this.f59675k = LazyKt.lazy(new c(this, 1));
        this.f59676l = LazyKt.lazy(new c(this, 2));
        this.f59677m = LazyKt.lazy(new c(this, 3));
        new ArrayList();
        this.n = new ObservableBoolean(false);
        this.o = LazyKt.lazy(new c(this, 4));
        this.p = LazyKt.lazy(new c(this, 5));
        this.q = LazyKt.lazy(new c(this, 6));
    }

    public final k F0() {
        k kVar = this.f59672h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        this.f59671g.f(in.swiggy.android.commons.utils.contextservice.c.l(this.f59668d, ((Number) this.f59676l.getF87262a()).intValue(), ((Number) this.f59675k.getF87262a()).intValue(), this.f59667c.a(), null, 56));
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.mxn.grid.viewmodels.oos.analytics.a aVar = (in.swiggy.android.mxn.grid.viewmodels.oos.analytics.a) this.f59674j.getF87262a();
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f59662a;
        if (aVar.f59663c) {
            return;
        }
        aVar.f59663c = true;
        String str = aVar.b;
        String str2 = this.b;
        if (str2 == null) {
            str2 = "";
        }
        aVar2.a(aVar2.t(str, "impression-ioos-view-more", str2, 9999));
    }
}

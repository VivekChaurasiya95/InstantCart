package in.swiggy.android.mxn.feature.menuv2.viewmodels;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.view.fonts.d;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.listingkit.interfaces.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.e;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.grid.nativemxn.o;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.mastheadsearch.model.c;
import in.swiggy.android.viewmodelfactoryutils.b;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a, j, g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a f59104a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f59105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f59106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeCategories f59107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f59108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f59109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f59110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f59111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.differentialapps.b f59112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public d f59113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f59114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f59115m;
    public k n;
    public p o;
    public dagger.b p;
    public dagger.b q;
    public IFeatureFlags r;
    public final c s;
    public final Lazy t;
    public in.swiggy.android.mvvm.services.k u;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public final ObservableBoolean w;

    public a(in.swiggy.android.tejas.feature.listing.mastheadsearch.model.a aVar, String str, BusinessLine businessLine, boolean z, ThemeCategories themeCategories, Function0 function0) {
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        themeCategories.getClass();
        this.f59104a = aVar;
        this.b = str;
        this.f59105c = businessLine;
        this.f59106d = z;
        this.f59107e = themeCategories;
        this.f59108f = function0;
        Object data = aVar.a().getData();
        data.getClass();
        this.s = (c) data;
        this.t = LazyKt.lazy(new x(this, 14));
        this.w = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        ((o) this.t.getF87262a()).a();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        ((o) this.t.getF87262a()).c();
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        ((o) this.t.getF87262a()).e(i2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.f59106d) {
            this.w.f(true);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.j
    public final ThemeType r1() {
        return this.f59107e == ThemeCategories.THEME_GOURMET ? ThemeType.THEME_TYPE_DARK : ThemeType.THEME_TYPE_LIGHT;
    }
}

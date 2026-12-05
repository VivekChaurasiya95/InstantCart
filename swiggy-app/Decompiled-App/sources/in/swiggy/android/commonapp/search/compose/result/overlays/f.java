package in.swiggy.android.commonapp.search.compose.result.overlays;

import android.app.Application;
import android.content.SharedPreferences;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.compose.screen.host.SearchRoute;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.result.k0;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f31617a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.view.fonts.d f31618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f31619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.feature.search.modular.provider.a f31620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f31621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.accounts.fragmentservices.impl.e f31622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f31623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f31624i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final SearchEntryPoint f31625j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f31626k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f31627l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.a f31628m;
    public final in.swiggy.android.searchresults.categories.b n;
    public final List o;
    public final androidx.databinding.b p;

    public f(Application application, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.view.fonts.d dVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.feature.search.modular.provider.a aVar2, in.swiggy.android.commonapp.search.compose.result.veg.b bVar, SearchRoute searchRoute) {
        application.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        kVar.getClass();
        dVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        searchRoute.getClass();
        this.f31617a = aVar;
        this.b = kVar;
        this.f31618c = dVar;
        this.f31619d = cVar;
        this.f31620e = aVar2;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.android.compose.search.result.overlays.n(new in.swiggy.android.compose.search.result.overlays.o("", null, "", false, false), null, false));
        this.f31623h = q0VarA;
        this.f31624i = kotlinx.coroutines.flow.i.d(q0VarA);
        in.swiggy.android.searchutils.a aVar3 = SearchEntryPoint.Companion;
        String str = searchRoute.b;
        aVar3.getClass();
        SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str);
        this.f31625j = searchEntryPointA;
        e eVar = new e(this);
        this.f31626k = eVar;
        this.f31627l = new d();
        this.f31628m = new in.swiggy.android.dls.imageloading.a(new in.swiggy.android.commonapp.search.compose.result.filters.i(3), in.swiggy.android.commonsui.utils.dls.i.b(new in.swiggy.android.commonsui.utils.dls.i(sharedPreferences, application, cVar), BucketKey$BucketKeyValue.PASSIVE, null, 2));
        in.swiggy.android.searchresults.categories.b bVar2 = new in.swiggy.android.searchresults.categories.b(new SearchCategoriesBridge$viewModel$1(1, this, f.class, "showPopup", "showPopup(Ljava/util/List;)V", 0), ThemeType.LIGHT, searchEntryPointA, false, new SearchCategoriesBridge$viewModel$2(1, bVar, in.swiggy.android.commonapp.search.compose.result.veg.b.class, "onCategoryUpdate", "onCategoryUpdate(Lin/swiggy/android/tejas/feature/listing/navigation/model/Category;)V", 0));
        bVar2.f63974f = aVar;
        bVar2.f63975g = kVar;
        bVar2.f63976h = dVar;
        bVar2.f63977i = eVar;
        bVar2.f63978j = aVar2;
        this.n = bVar2;
        List listJ = a0.j(bVar2.f63980l, bVar2.o);
        this.o = listJ;
        this.p = new androidx.databinding.b(this, 4);
        Iterator it = listJ.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).z(this.p);
        }
        this.n.getClass();
        in.swiggy.android.searchresults.categories.b.i(this.n, null, false, 6);
    }

    public final void a(boolean z) {
        q0 q0Var = this.f31623h;
        if (((in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue()).b == null) {
            return;
        }
        in.swiggy.android.compose.search.result.overlays.n nVarA = in.swiggy.android.compose.search.result.overlays.n.a((in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue(), null, z ? null : ((in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue()).b, false, 1);
        q0Var.getClass();
        q0Var.l(null, nVarA);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f31621f) {
            return;
        }
        a(true);
        this.f31621f = true;
        this.f31622g = null;
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((androidx.databinding.n) it.next()).y3(this.p);
        }
    }

    public final boolean d(in.swiggy.android.compose.search.result.overlays.m mVar) {
        in.swiggy.android.accounts.fragmentservices.impl.e eVar;
        if (this.f31621f) {
            return false;
        }
        q0 q0Var = this.f31623h;
        return ((in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue()).f37092c && ((in.swiggy.android.compose.search.result.overlays.n) q0Var.getValue()).b == mVar && (eVar = this.f31622g) != null && ((Boolean) ((in.swiggy.android.commonapp.search.compose.result.r) eVar.b).invoke()).booleanValue() && Intrinsics.e(((k0) eVar.f29598c).invoke(), c1.f36085a);
    }

    public final void e(q qVar, boolean z) {
        e eVar = this.f31626k;
        qVar.getClass();
        if (this.f31621f) {
            return;
        }
        a(true);
        in.swiggy.android.searchresults.categories.b bVar = this.n;
        bVar.getClass();
        d dVar = this.f31627l;
        dVar.getClass();
        bVar.f63977i = dVar;
        try {
            bVar.h(qVar.f31665a, z, qVar.b);
        } finally {
            eVar.getClass();
            bVar.f63977i = eVar;
        }
    }
}

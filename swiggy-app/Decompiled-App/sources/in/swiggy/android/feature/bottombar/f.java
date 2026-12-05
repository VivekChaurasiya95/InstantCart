package in.swiggy.android.feature.bottombar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.appevents.j;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.bottombar.i;
import in.swiggy.android.bottombar.l;
import in.swiggy.android.categoryTab.CategoryTabTheme;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.mndutils.interfaces.t;
import in.swiggy.android.mvvm.home.m;
import in.swiggy.android.mvvm.home.services.o;
import in.swiggy.android.mvvm.home.viewmodel.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f47770a;
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f47771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f47772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f47773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public dagger.a f47774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f47775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public k f47776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f47777i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f47778j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f47779k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f47780l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public IFeatureFlags f47781m;
    public in.swiggy.android.differentialapps.b n;
    public u1 o;
    public in.swiggy.android.discovery.pageskeleton.datamanager.e p;
    public final Lazy q;

    public f(LifecycleCoroutineScope lifecycleCoroutineScope, w wVar, WeakReference weakReference, dagger.a aVar, dagger.a aVar2) {
        lifecycleCoroutineScope.getClass();
        wVar.getClass();
        aVar2.getClass();
        this.f47770a = lifecycleCoroutineScope;
        this.b = wVar;
        this.f47771c = weakReference;
        this.f47772d = aVar;
        this.f47773e = aVar2;
        this.q = LazyKt.lazy(new c(this, 0));
    }

    public static final void a(f fVar, String str, Integer num) {
        String title;
        dagger.a aVar = fVar.f47780l;
        if (aVar == null) {
            Intrinsics.l("mapper");
            throw null;
        }
        int iA = ((in.swiggy.android.discovery.dynamicbottombar.d) aVar.get()).a(str);
        if (num == null || iA != num.intValue()) {
            String strF = ((in.swiggy.android.discovery.datamanager.c) fVar.h()).j().f();
            BottomBarInfo bottomBarInfo = (BottomBarInfo) CollectionsKt.W(iA, ((in.swiggy.android.apputils.bottombar.d) fVar.b().get()).b());
            if (bottomBarInfo == null || (title = bottomBarInfo.getTitle()) == null) {
                title = "";
            }
            if (title.length() == 0) {
                in.swiggy.android.commons.utils.w.l("BottomBarHandler", new Throwable("Failed to attribute for:".concat(str)));
            } else {
                Lazy lazy = l.f30816a;
                ((in.swiggy.android.analytics.interfaces.a) fVar.g().get()).k(l.a(title, strF, ((in.swiggy.android.discovery.datamanager.c) fVar.h()).u()));
            }
        }
        fVar.l(num, str);
    }

    public final dagger.a b() {
        dagger.a aVar = this.f47778j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("bottomBarHelper");
        throw null;
    }

    public final dagger.a c() {
        dagger.a aVar = this.f47779k;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("bottomBarNavigator");
        throw null;
    }

    public final int d() {
        o oVar = (o) ((t) this.f47772d.get());
        oVar.getClass();
        return Integer.max(0, in.swiggy.android.foodcartcommons.services.c.t(oVar) - 2);
    }

    public final Integer e() {
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) c().get())).b;
        if (str == null) {
            return null;
        }
        dagger.a aVar = this.f47780l;
        if (aVar != null) {
            return Integer.valueOf(((in.swiggy.android.discovery.dynamicbottombar.d) aVar.get()).a(str));
        }
        Intrinsics.l("mapper");
        throw null;
    }

    public final in.swiggy.android.bottombar.e f(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            BottomBarInfo bottomBarInfo = (BottomBarInfo) it.next();
            Lazy lazy = l.f30816a;
            BusinessLine businessLine = BusinessLine.Food;
            BottomBarHandlerV2$getDataModel$1$1 bottomBarHandlerV2$getDataModel$1$1 = new BottomBarHandlerV2$getDataModel$1$1(this);
            dagger.a aVar = this.f47777i;
            if (aVar == null) {
                Intrinsics.l("bottomBarImageUtils");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            arrayList.add(l.b(bottomBarInfo, businessLine, bottomBarHandlerV2$getDataModel$1$1, i(), (i) obj, false, false, false, new b(this, 1)));
        }
        com.google.android.material.internal.l lVar = new com.google.android.material.internal.l(this, 26);
        in.swiggy.android.dls.titleBar.delegate.f fVar = new in.swiggy.android.dls.titleBar.delegate.f(this, 2);
        IFeatureFlags iFeatureFlags = this.f47781m;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        String value = iFeatureFlags.getValue("enable_bottom_bar_scaling");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        return new in.swiggy.android.bottombar.e(arrayList, j.O(value, false), lVar, fVar);
    }

    public final dagger.a g() {
        dagger.a aVar = this.f47774f;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b h() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f47775g;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final k i() {
        k kVar = this.f47776h;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void j() {
        this.o = kotlinx.coroutines.flow.i.o(new n(new q(((in.swiggy.android.discovery.datamanager.c) h()).C, new BottomBarHandlerV2$init$1(this, null), 3), new BottomBarHandlerV2$init$2(3, null), 1), this.f47770a);
    }

    public final void k() throws JSONException {
        w wVar = this.b;
        if (!((Boolean) wVar.D3.getF87262a()).booleanValue()) {
            wVar.T4().V3().n(EmptyList.f87280a, ((in.swiggy.android.discovery.datamanager.c) h()).u());
        }
        wVar.T4().S3().v.clear();
        if (((in.swiggy.android.discovery.datamanager.c) h()).D()) {
            wVar.T4().S3().y.f(false);
        }
        wVar.T4().X3().Y3(EmptyList.f87280a, CategoryTabTheme.LIGHT);
        dagger.a aVar = wVar.T4().T1;
        if (aVar != null) {
            ((c0) aVar.get()).f30305i = null;
        } else {
            Intrinsics.l("swiggyDataSourceHandler");
            throw null;
        }
    }

    public final void l(Integer num, String str) {
        dagger.a aVar = this.f47780l;
        if (aVar == null) {
            Intrinsics.l("mapper");
            throw null;
        }
        int iA = ((in.swiggy.android.discovery.dynamicbottombar.d) aVar.get()).a(str);
        Integer numE = e();
        dagger.a aVar2 = this.f47772d;
        if (numE != null && iA != numE.intValue()) {
            ((o) ((t) aVar2.get())).a();
        }
        in.swiggy.android.deeplink.interfaces.a aVar3 = (in.swiggy.android.deeplink.interfaces.a) c().get();
        Object obj = this.f47771c.get();
        if (!((in.swiggy.android.discovery.dynamicbottombar.b) aVar3).a(obj instanceof AppCompatActivity ? (AppCompatActivity) obj : null, str)) {
            t tVar = (t) aVar2.get();
            String strC = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) c().get())).b;
            if (strC == null) {
                strC = ((in.swiggy.android.apputils.bottombar.d) b().get()).c();
            }
            ((o) tVar).q0(null, strC);
            this.b.R4().a(new m(str));
            return;
        }
        LifecycleOwner lifecycleOwnerV = ((o) ((t) aVar2.get())).v();
        if (num == null || iA != num.intValue() || !(lifecycleOwnerV instanceof LynxFragment)) {
            ((o) ((t) aVar2.get())).q0(null, str);
        } else if ((lifecycleOwnerV instanceof in.swiggy.android.mndutils.interfaces.v) && iA == num.intValue()) {
            ((in.swiggy.android.mndutils.interfaces.v) lifecycleOwnerV).n0(null);
        }
    }
}

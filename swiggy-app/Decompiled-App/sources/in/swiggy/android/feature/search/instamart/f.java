package in.swiggy.android.feature.search.instamart;

import android.content.SharedPreferences;
import android.net.Uri;
import android.view.ViewGroup;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.feature.search.y;
import in.swiggy.android.fragmentservices.impl.l;
import in.swiggy.android.searchcommons.t;
import in.swiggy.android.searchcommons.tabs.n;
import in.swiggy.android.searchkit.k;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import io.reactivex.j;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.searchpagecommons.interfaces.a f50392a;
    public final g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f50393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f50394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SharedPreferences f50395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public io.reactivex.processors.c f50396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.feature.search.screenname.a f50397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f50398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f50399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f50400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f50401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f50402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f50403m;
    public boolean n;
    public final Lazy o;

    public f(io.reactivex.disposables.a aVar, in.swiggy.android.searchpagecommons.interfaces.a aVar2, g gVar, y yVar) {
        aVar.getClass();
        aVar2.getClass();
        gVar.getClass();
        this.f50392a = aVar2;
        this.b = gVar;
        this.f50393c = yVar;
        this.f50398h = new ObservableBoolean();
        int i2 = 0;
        this.f50399i = LazyKt.lazy(new e(this, i2));
        int i3 = 1;
        this.f50400j = LazyKt.lazy(new e(this, i3));
        this.f50401k = true;
        this.o = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(14));
        io.reactivex.subjects.c cVar = in.swiggy.android.commons.rxjava.d.f31917a;
        j jVarOfType = cVar.ofType(in.swiggy.android.swiggylynx.model.c.class);
        jVarOfType.getClass();
        aVar.b(jVarOfType.subscribe(new in.swiggy.android.feature.collection.compose.d(new d(this, i2), 16)));
        j jVarOfType2 = cVar.ofType(in.swiggy.android.swiggylynx.model.d.class);
        jVarOfType2.getClass();
        aVar.b(jVarOfType2.subscribe(new in.swiggy.android.feature.collection.compose.d(new d(this, i3), 17)));
        int i4 = 2;
        this.f50402l = new d(this, i4);
        e eVar = new e(this, i4);
        gVar.f50406d.p = eVar;
        gVar.f50408f.r0 = eVar;
    }

    public static boolean g(f fVar, y yVar, int i2) {
        Boolean boolValueOf = null;
        if ((i2 & 2) != 0) {
            yVar = null;
        }
        g gVar = fVar.b;
        Lazy lazy = fVar.f50400j;
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(gVar.b);
        String str = o0VarY != null ? o0VarY.F2 : null;
        if (str == null) {
            str = "";
        }
        int iO = 0;
        if (!fVar.d()) {
            in.swiggy.android.feature.search.screenname.a aVar = fVar.f50397g;
            if (aVar == null) {
                Intrinsics.l("searchstateProvider");
                throw null;
            }
            if (Intrinsics.e(aVar.f50488a, in.swiggy.android.searchkit.j.b)) {
                io.reactivex.processors.c cVar = fVar.f50396f;
                if (cVar == null) {
                    Intrinsics.l("searchStateProcessor");
                    throw null;
                }
                cVar.t(k.b);
            }
            in.swiggy.android.searchpagecommons.modular.a aVar2 = (in.swiggy.android.searchpagecommons.modular.a) lazy.getF87262a();
            if (aVar2 != null) {
                aVar2.u();
            }
            fVar.f50398h.f(false);
            fVar.f50401k = true;
            return false;
        }
        if (yVar != null) {
            yVar.invoke();
        }
        if (fVar.f50401k && !fVar.f50403m) {
            in.swiggy.android.searchpagecommons.modular.a aVar3 = (in.swiggy.android.searchpagecommons.modular.a) lazy.getF87262a();
            if (aVar3 != null) {
                Uri.Builder builderAppendQueryParameter = Uri.parse((String) fVar.f50399i.getF87262a()).buildUpon().appendQueryParameter("query", str);
                l lVar = (l) fVar.f50392a;
                z2 z2Var = lVar.f51575f;
                if (z2Var != null) {
                    float bottom = ((ViewGroup) z2Var.b).getBottom();
                    in.swiggy.android.commons.utils.contextservice.c cVar2 = lVar.f51577h;
                    if (cVar2 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    iO = ((int) in.swiggy.android.utils.k.o(bottom, cVar2)) + 20;
                }
                String string = builderAppendQueryParameter.appendQueryParameter("topOffset", String.valueOf(iO)).build().toString();
                string.getClass();
                boolValueOf = Boolean.valueOf(aVar3.z0(str, string, fVar.f50402l));
            }
            fVar.f50403m = Intrinsics.e(boolValueOf, Boolean.TRUE);
        } else if (!fVar.f50403m) {
            fVar.f();
        }
        fVar.f50401k = true;
        return true;
    }

    public final ObservableBoolean a() {
        return this.f50398h;
    }

    public final void b() {
        boolean zK;
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(this.b.b);
        if (o0VarY != null) {
            zK = ((in.swiggy.android.searchcommons.g) o0VarY.K.b).k(x.U(new String[]{OrderInfo.JOB_TYPE_INSTAMART, OrderInfo.JOB_TYPE_INSTAMART}));
        } else {
            zK = false;
        }
        this.f50401k = zK;
    }

    public final boolean c() {
        g gVar = this.b;
        in.swiggy.android.tejas.feature.listing.navigation.model.a aVar = gVar.f50406d.f63981m;
        String strG = aVar != null ? aVar.g() : null;
        if (strG == null) {
            strG = "";
        }
        if (strG.equalsIgnoreCase(OrderInfo.JOB_TYPE_INSTAMART)) {
            return true;
        }
        o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(gVar.b);
        return (o0VarY != null ? o0VarY.t : null) == SearchEntryPoint.INSTAMART;
    }

    public final boolean d() {
        IFeatureFlags iFeatureFlags = (IFeatureFlags) this.f50393c.invoke();
        in.swiggy.android.repositories.interfaces.b bVar = this.f50394d;
        if (bVar != null) {
            return c() && ((com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_im_modular_search"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false)) && ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("search_modular_config", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) || this.n) && (this.b.b.p() instanceof o0);
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }

    public final boolean e(ObservableArrayList observableArrayList) {
        Object obj;
        Object next;
        Object next2;
        observableArrayList.getClass();
        if (Boolean.valueOf(d()).equals(Boolean.TRUE)) {
            Iterator<T> it = observableArrayList.iterator();
            do {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.lottieloader.l));
            boolean z = next != null;
            Iterator<T> it2 = observableArrayList.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next2) instanceof in.swiggy.android.searchresults.shimmer.d));
            boolean z2 = next2 != null;
            for (Object obj2 : observableArrayList) {
                if (((in.swiggy.android.mvvm.base.a) obj2) instanceof t) {
                    obj = obj2;
                    break;
                }
            }
            boolean z3 = obj != null;
            if ((z || z2 || z3) && c()) {
                return true;
            }
        }
        return false;
    }

    public final void f() {
        if (d()) {
            io.reactivex.processors.c cVar = this.f50396f;
            if (cVar == null) {
                Intrinsics.l("searchStateProcessor");
                throw null;
            }
            cVar.t(in.swiggy.android.searchkit.j.b);
            in.swiggy.android.searchpagecommons.modular.a aVar = (in.swiggy.android.searchpagecommons.modular.a) this.f50400j.getF87262a();
            if (aVar != null) {
                aVar.S();
            }
            this.f50403m = false;
            g gVar = this.b;
            n nVar = gVar.f50405c;
            nVar.j(false);
            nVar.M.f(false);
            gVar.f50404a.q1();
            com.bumptech.glide.manager.a aVar2 = gVar.f50407e;
            aVar2.b = false;
            if (aVar2.f15496a) {
                Function2 function2 = (Function2) aVar2.f15497c;
                Boolean bool = Boolean.TRUE;
                function2.invoke(bool, bool);
            }
            this.f50398h.f(true);
        }
    }
}

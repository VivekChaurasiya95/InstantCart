package in.swiggy.android.dodineoutwidgets.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.IScrollAnchor;
import in.swiggy.dls.componentkit.l;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public class e extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IFeatureFlags f46718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.discovery.pageskeleton.datamanager.b f46719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f46720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.b f46721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.doutils.viewmodels.a f46722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public k f46723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.newrelic.b f46724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public io.reactivex.processors.b f46725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f46726l;
    public in.swiggy.android.logging.listing.a r;
    public boolean s;
    public kotlin.jvm.functions.d w;
    public Function0 x;
    public Function1 y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f46727m = new ObservableBoolean(false);
    public final in.swiggy.android.doutils.viewmodels.b n = new in.swiggy.android.doutils.viewmodels.b();
    public final ObservableBoolean o = new ObservableBoolean(false);
    public final ObservableField p = new ObservableField(Float.valueOf(1.0f));
    public final ObservableField q = new ObservableField(Boolean.FALSE);
    public final LinkedHashMap t = new LinkedHashMap();
    public final Lazy u = LazyKt.lazy(new d(this, 0));
    public final Lazy v = LazyKt.lazy(new d(this, 1));

    @Override // in.swiggy.android.mvvm.aarch.a
    public void O3() {
        io.reactivex.processors.b bVar = this.f46725k;
        if (bVar != null) {
            bVar.onNext(Boolean.FALSE);
        } else {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void P3() {
        io.reactivex.processors.b bVar = this.f46725k;
        if (bVar != null) {
            bVar.onNext(Boolean.TRUE);
        } else {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
    }

    public final void R3(Object obj, String str) {
        str.getClass();
        if (this.s) {
            return;
        }
        HashMap mapE = p0.e(new Pair("status", obj));
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(str, (Map) mapE, false));
        this.s = true;
    }

    public final in.swiggy.android.doutils.viewmodels.a S3() {
        in.swiggy.android.doutils.viewmodels.a aVar = this.f46722h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dineoutErrorViewModel");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c T3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f46720f;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("mContextService");
        throw null;
    }

    public String U3() {
        throw new NotImplementedError("getMetricName() not implemented in child class");
    }

    public final k V3() {
        k kVar = this.f46723i;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void W3(in.swiggy.android.tejas.g gVar, LinkedHashMap linkedHashMap) {
        gVar.getClass();
        n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new EntityDetailViewModel$handleFailureResponse$$inlined$uiScope$1(null, this, linkedHashMap, gVar), 2);
    }

    public final void X3(in.swiggy.android.tejas.g gVar, LinkedHashMap linkedHashMap) {
        s sVarA;
        Unit unit;
        boolean z = this instanceof in.swiggy.android.dorestaurantdetail.viewmodels.c;
        in.swiggy.android.doutils.viewmodels.b bVar = this.n;
        if (!z || ((in.swiggy.android.commons.utils.contextservice.b) T3()).J()) {
            bVar.R3();
        } else {
            d0 d0Var = ((in.swiggy.android.dorestaurantdetail.viewmodels.c) this).M;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            bVar.T3(d0Var.i(), new d(this, 2));
        }
        if (((in.swiggy.android.commons.utils.contextservice.b) T3()).J()) {
            if (Z3()) {
                S3().o.f(in.swiggy.android.dodineoutwidgets.c.scene_table_error_edp);
                S3().f47373h.f(in.swiggy.android.foodcartcommons.services.c.N("#201D25", 0));
            }
            S3().f47375j.f(V3().getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong));
            S3().f47377l.f(V3().getString(in.swiggy.android.dodineoutwidgets.f.something_went_wrong_desc));
        } else {
            S3().f47375j.f(V3().getString(l.dls_ck_connection_error_title));
            S3().f47377l.f(V3().getString(l.dls_ck_network_not_available_message));
        }
        if (!Z3()) {
            S3().f47376k.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
            S3().f47378m.f(TextColor.TEXT_COLOR_MED_EMPHASIS_INVERSE);
            S3().r.f(ButtonType.Primary);
        }
        this.f46727m.f(true);
        this.o.f(false);
        if (gVar != null && (sVarA = gVar.a()) != null) {
            in.swiggy.android.logging.listing.a aVar = this.r;
            if (aVar != null) {
                aVar.b(false, sVarA, linkedHashMap);
                unit = Unit.f87273a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        in.swiggy.android.analytics.newrelic.b bVar2 = this.f46724j;
        if (bVar2 != null) {
            bVar2.a(U3(), linkedHashMap);
        } else {
            Intrinsics.l("newrelicUtils");
            throw null;
        }
    }

    public final void Y3(in.swiggy.android.tejas.h hVar, Map map, Function0 function0) {
        hVar.getClass();
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        if (lVar.i().isEmpty()) {
            map.put("httpStatusCode", String.valueOf(hVar.b()));
            map.put("dataCount", String.valueOf(lVar.i().size()));
            X3(null, (LinkedHashMap) map);
        } else {
            this.f46727m.f(false);
            function0.invoke();
            this.o.f(true);
        }
    }

    public final boolean Z3() {
        IFeatureFlags iFeatureFlags = this.f46718d;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.f46719e;
        if (bVar == null) {
            Intrinsics.l("pageSkeletonDataManager");
            throw null;
        }
        boolean zR = ((in.swiggy.android.discovery.datamanager.c) bVar).r();
        in.swiggy.android.commons.utils.a aVar = this.f46726l;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            return true;
        }
        return j.O(iFeatureFlags.getValue("and_dineout_scenes_revamp_enabled_v2"), false) && zR;
    }

    public final void a4(String str) {
        str.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b4(int i2, ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        boolean z = listingCardEntity instanceof GridEntity;
        LinkedHashMap linkedHashMap = this.t;
        if (z) {
            String id = ((GridEntity) listingCardEntity).getData().getId();
            if (!linkedHashMap.containsKey(id)) {
                linkedHashMap.put(id, Integer.valueOf(i2));
            }
        }
        if (listingCardEntity instanceof IScrollAnchor) {
            String scrollAnchorId = ((IScrollAnchor) listingCardEntity).getScrollAnchorId();
            if (scrollAnchorId == null) {
                scrollAnchorId = "";
            }
            if (linkedHashMap.containsKey(scrollAnchorId)) {
                return;
            }
            linkedHashMap.put(scrollAnchorId, Integer.valueOf(i2));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        String strU3 = U3();
        strU3.getClass();
        in.swiggy.android.logging.listing.a aVar = new in.swiggy.android.logging.listing.a();
        aVar.f55574a = strU3;
        this.r = aVar;
        dagger.b bVar = this.f46721g;
        if (bVar != null) {
            bVar.injectMembers(aVar);
        } else {
            Intrinsics.l("errorLoggerMembersInjector");
            throw null;
        }
    }
}

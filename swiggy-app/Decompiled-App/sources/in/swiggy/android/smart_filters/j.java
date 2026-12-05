package in.swiggy.android.smart_filters;

import android.app.Application;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.facets.model.m;
import in.swiggy.android.tejas.r;
import java.util.List;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes7.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.smart_filters.repository.a f64465a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f64466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f64467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f64468e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f64469f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f64470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map f64471h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.viewmodels.j f64472i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f64473j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f64474k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f64475l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f64476m;
    public boolean n;
    public boolean o;
    public Function1 p;
    public final in.swiggy.android.searchresults.shimmer.a q;
    public Object r;
    public String s;

    public j(in.swiggy.android.smart_filters.repository.a aVar, dagger.a aVar2, f fVar, g gVar, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commons.utils.contextservice.c cVar, Application application, IFeatureFlags iFeatureFlags) {
        aVar2.getClass();
        fVar.getClass();
        gVar.getClass();
        aVar3.getClass();
        jVar.getClass();
        cVar.getClass();
        application.getClass();
        iFeatureFlags.getClass();
        this.f64465a = aVar;
        this.b = aVar2;
        this.f64466c = fVar;
        this.f64467d = gVar;
        this.f64468e = iFeatureFlags;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        q qVarA = n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        this.f64470g = qVarA;
        this.f64471h = p0.c();
        this.f64473j = new ObservableBoolean(false);
        this.f64474k = new ObservableField();
        this.f64475l = new ObservableField();
        Object obj = aVar2.get();
        obj.getClass();
        this.f64476m = new i(jVar, cVar, application, qVarA, (in.swiggy.android.cappingsdk.b) obj, gVar, iFeatureFlags);
        this.q = new in.swiggy.android.searchresults.shimmer.a(this, 5);
        this.s = "SMART_FILTERS";
    }

    public static final Object a(j jVar) {
        Object obj = jVar.r;
        if (!(obj instanceof in.swiggy.android.tejas.feature.search.request.srp.g)) {
            return obj;
        }
        in.swiggy.android.tejas.feature.search.request.srp.g gVar = (in.swiggy.android.tejas.feature.search.request.srp.g) obj;
        String query = gVar.getQuery();
        String str = jVar.f64466c.f64442c;
        double latitude = gVar.getLatitude();
        double longitude = gVar.getLongitude();
        String trackingId = gVar.getTrackingId();
        String submitAction = gVar.getSubmitAction();
        String metadata = gVar.getMetadata();
        String suggestType = gVar.getSuggestType();
        boolean sldEnabled = gVar.getSldEnabled();
        in.swiggy.android.tejas.feature.listing.pagination.model.a pageOffset = gVar.getPageOffset();
        Map facets = gVar.getFacets();
        String queryUniqueId = gVar.getQueryUniqueId();
        String trySpellCorrection = gVar.getTrySpellCorrection();
        String sortKey = gVar.getSortKey();
        String category = gVar.getCategory();
        Boolean redirection = gVar.getRedirection();
        List supportedTabs = gVar.getSupportedTabs();
        String requestedTabId = gVar.getRequestedTabId();
        String searchOperation = gVar.getSearchOperation();
        List marketPlace = gVar.getMarketPlace();
        List supportedMarketplaces = gVar.getSupportedMarketplaces();
        String categoryPage = gVar.getCategoryPage();
        boolean isSimilarRxFlow = gVar.getIsSimilarRxFlow();
        Map map = jVar.f64471h;
        if (map.isEmpty()) {
            map = null;
        }
        return new in.swiggy.android.tejas.feature.search.request.srp.g(query, str, latitude, longitude, trackingId, submitAction, metadata, suggestType, sldEnabled, pageOffset, facets, queryUniqueId, trySpellCorrection, sortKey, category, redirection, supportedTabs, requestedTabId, searchOperation, marketPlace, supportedMarketplaces, categoryPage, isSimilarRxFlow, map, gVar.getEntityType(), gVar.getDeselectedFacets(), gVar.getUserSignalKey(), gVar.getUserSignalValue(), gVar.getRememberUserSignal(), gVar.getSecondaryFacets(), null, false, false, -1073741824, 1);
    }

    public final void b() {
        i iVar = this.f64476m;
        iVar.u = null;
        iVar.f64460i.f("");
        iVar.f64461j.f(0);
    }

    public final void c(in.swiggy.android.feature.search.facets.a aVar) {
        u1 u1Var = this.f64469f;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f64469f = null;
        this.f64469f = n.w(this.f64470g, null, null, new SmartFiltersUseCase$fetchSmartFilters$1(this, aVar, null), 3);
    }

    public final in.swiggy.android.searchresults.shimmer.a d() {
        return this.q;
    }

    public final ObservableBoolean e() {
        return this.f64473j;
    }

    public final ObservableField f() {
        return this.f64474k;
    }

    public final ObservableField g() {
        return this.f64475l;
    }

    public final void h(RemoteLottieEntity remoteLottieEntity, Function1 function1) {
        function1.getClass();
        if (remoteLottieEntity != null) {
            f fVar = this.f64466c;
            if (fVar.f64444e) {
                RemoteLottieItem data = remoteLottieEntity.getData();
                this.f64474k.f(data.getLottieUrl());
                this.p = function1;
                this.f64473j.f(true);
                fVar.f64444e = false;
                FrequencyCapping frequencyCapping = data.getFrequencyCapping();
                if (frequencyCapping != null && frequencyCapping.getCappingEnabled()) {
                    String id = data.getId();
                    String entityType = data.getEntityType();
                    if (entityType == null) {
                        entityType = "";
                    }
                    ((in.swiggy.android.cappingsdk.b) this.b.get()).c(CappingMode.VIEW, new in.swiggy.android.cappingsdk.a(id, entityType, new FrequencyCapping(true, frequencyCapping.getCappingMode()), false));
                }
                g gVar = this.f64467d;
                gVar.getClass();
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar = gVar.f64449e;
                List listB = bVar != null ? g.b(bVar) : EmptyList.f87280a;
                in.swiggy.android.tejas.feature.listing.facets.model.b bVar2 = gVar.f64450f;
                gVar.c().a(gVar.c().f(2, gVar.f64448d, "impression-load-smart-facet", data.getLottieUrl(), gVar.a(listB, bVar2 != null ? g.b(bVar2) : EmptyList.f87280a)));
                return;
            }
        }
        function1.invoke(Boolean.FALSE);
    }

    public final void i() {
        this.f64473j.f(false);
        this.f64474k.f(null);
        this.n = false;
        k(false);
        this.f64476m.m();
    }

    public final void j(m mVar) {
        String imageId;
        i iVar = this.f64476m;
        iVar.getClass();
        iVar.u = mVar;
        GridImageItem gridImageItemA = mVar.a();
        if (gridImageItemA != null && (imageId = gridImageItemA.getImageId()) != null) {
            if (imageId.length() <= 0) {
                imageId = null;
            }
            if (imageId != null) {
                String strB = in.swiggy.android.commonsui.utils.dls.j.b(iVar.f64453a, false, null, null, true, false, r.ERROR_CODE_INTERNAL).b(0, 0, imageId);
                iVar.f64460i.f(strB);
                u1 u1Var = iVar.v;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                q qVar = iVar.f64455d;
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                iVar.v = n.w(qVar, kotlinx.coroutines.scheduling.d.f88225a, null, new SmartFilterPMMUseCase$prefetchImage$1(iVar, strB, null), 2);
            }
        }
        ItemStyle itemStyleB = mVar.b();
        if (itemStyleB != null) {
            in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(new GridLayout(1, 1, false, false, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, new ContainerStyle(new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 15, null), null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null), itemStyleB.getWidth(), itemStyleB.getHeight(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24);
            dVar.f(iVar.b);
            int iD = dVar.d();
            if (iD > 0) {
                iVar.f64461j.f(iD);
            }
        }
    }

    public final void k(boolean z) {
        this.o = z;
        if (z) {
            return;
        }
        this.f64476m.m();
    }
}

package in.swiggy.android.mxn.menu;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dash.timeline.list.viewModel.l;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.grid.nativemxn.j;
import in.swiggy.android.mxn.i;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.home.model.AutoscrollType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.feature.menu.header.model.f;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.commons.grid.GridLayoutOrientation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public final l A;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f60000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f60001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final WidgetVariant f60002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableBoolean f60003g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.mxn.grid.helpers.a f60004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public io.reactivex.internal.disposables.a f60005i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f60006j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f60007k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f60008l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.b f60009m;
    public dagger.b n;
    public in.swiggy.android.differentialapps.b o;
    public j p;
    public dagger.a q;
    public final GridLayoutOrientation r;
    public final ObservableArrayList s;
    public final ObservableBoolean t;
    public final ObservableBoolean u;
    public final boolean v;
    public final Lazy w;
    public final in.swiggy.android.mxn.grid.helpers.f x;
    public final b y;
    public final in.swiggy.android.feature.scenes.viewmodel.a z;

    public c(in.swiggy.android.analytics.interfaces.a aVar, f fVar, WidgetVariant widgetVariant) {
        List info;
        fVar.getClass();
        widgetVariant.getClass();
        this.f60000d = aVar;
        this.f60001e = fVar;
        this.f60002f = widgetVariant;
        this.f60003g = new ObservableBoolean();
        this.r = GridLayoutOrientation.DEFAULT;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.s = observableArrayList;
        this.t = new ObservableBoolean(false);
        this.u = new ObservableBoolean(false);
        in.swiggy.android.tejas.feature.menu.offer.model.a aVarD = fVar.a().d();
        this.v = ((aVarD == null || (info = aVarD.getInfo()) == null) ? 0 : info.size()) > 0;
        this.w = LazyKt.lazy(new b(this, 0));
        this.x = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, "menu", null, null, 28);
        this.y = new b(this, 1);
        this.z = new in.swiggy.android.feature.scenes.viewmodel.a(3);
        this.A = new l(this, 7);
        new b(this, 2);
        new b(this, 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String requestId;
        AutoscrollConfig autoscrollConfig = new AutoscrollConfig(true, 4, 4, AutoscrollType.CONTINUOUS);
        b bVar = new b(this, 4);
        io.reactivex.internal.disposables.a aVar = this.f60005i;
        if (aVar == null) {
            Intrinsics.l("disposable");
            throw null;
        }
        in.swiggy.android.mxn.grid.helpers.a aVar2 = new in.swiggy.android.mxn.grid.helpers.a(autoscrollConfig, bVar, aVar);
        dagger.b bVar2 = this.n;
        if (bVar2 == null) {
            Intrinsics.l("autoScrollMembersInjector");
            throw null;
        }
        bVar2.injectMembers(aVar2);
        this.f60004h = aVar2;
        f fVar = this.f60001e;
        in.swiggy.android.tejas.feature.menu.offer.model.a aVarD = fVar.a().d();
        List info = aVarD != null ? aVarD.getInfo() : null;
        if (info != null) {
            int i2 = 0;
            for (Object obj : info) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.android.tejas.feature.menu.offer.model.c cVar = (in.swiggy.android.tejas.feature.menu.offer.model.c) obj;
                p pVar = this.f60008l;
                if (pVar == null) {
                    Intrinsics.l("componentService");
                    throw null;
                }
                k kVar = this.f60007k;
                if (kVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                int iN = kVar.n(i.dimen_16dp);
                io.reactivex.internal.disposables.a aVar3 = this.f60005i;
                if (aVar3 == null) {
                    Intrinsics.l("disposable");
                    throw null;
                }
                String widgetId = fVar.getWidgetId();
                RequestContextMetadata contextMetadata = fVar.getContextMetadata();
                if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
                    requestId = "";
                }
                in.swiggy.android.mxn.feature.home.offer.a aVar4 = new in.swiggy.android.mxn.feature.home.offer.a(this.f60000d, pVar, i2, cVar, iN, aVar3, this.f60002f, widgetId, requestId, BusinessLine.Food, new in.swiggy.android.widget.instamart.item.kit.b(1, info.size(), i2, -1), GridItemOrdering.ROW_WISE);
                dagger.b bVar3 = this.f60009m;
                if (bVar3 == null) {
                    Intrinsics.l("gridLoudOfferViewModelMemberInjector");
                    throw null;
                }
                bVar3.injectMembers(aVar4);
                this.s.add(aVar4);
                aVar4.T0();
                i2 = i3;
            }
        }
        this.u.f(true);
        this.t.f(true);
        ((a) this.w.getF87262a()).a();
        in.swiggy.android.mxn.grid.helpers.a aVar5 = this.f60004h;
        if (aVar5 != null) {
            aVar5.d(100.0f);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        in.swiggy.android.mxn.grid.helpers.a aVar = this.f60004h;
        if (aVar != null) {
            aVar.a();
        }
        this.f60004h = null;
    }
}

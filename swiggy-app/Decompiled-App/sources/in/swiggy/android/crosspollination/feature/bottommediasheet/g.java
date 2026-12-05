package in.swiggy.android.crosspollination.feature.bottommediasheet;

import android.view.View;
import android.view.ViewGroup;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.m;
import kotlinx.serialization.json.z;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.internal.b f39143a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.overlay.handler.b f39144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.b f39145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d0 f39146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39147f;

    public g(androidx.compose.runtime.internal.b bVar, c cVar, in.swiggy.android.overlay.handler.b bVar2, in.swiggy.android.cappingsdk.b bVar3, d0 d0Var) {
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        this.f39143a = bVar;
        this.b = cVar;
        this.f39144c = bVar2;
        this.f39145d = bVar3;
        this.f39146e = d0Var;
    }

    public static final void a(g gVar) {
        View view = (View) gVar.f39143a.f6553c;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            c cVar = gVar.b;
            marginLayoutParams.bottomMargin = cVar != null ? cVar.m0() : 0;
        }
    }

    public final void b() {
        OverlayType overlayType = OverlayType.BOTTOM_MEDIA_SHEET;
        in.swiggy.android.overlay.handler.b bVar = this.f39144c;
        bVar.getClass();
        overlayType.getClass();
        bVar.a(new in.swiggy.android.overlay.data.g(overlayType), false);
        c cVar = this.b;
        if (cVar != null) {
            cVar.n3(null);
        }
    }

    public final void c() {
        in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVarK0;
        c cVar = this.b;
        if (cVar != null && (aVarK0 = cVar.K0()) != null) {
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = aVarK0.f39134h;
            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar2 = ((e) aVar.f73384d).f39141h;
            in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar3 = (in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) aVar.f73383c;
            String id = aVar3.getId();
            String str = (String) aVar.b;
            String strH = aVar3.h();
            String widgetId = aVar3.getWidgetId();
            String requestId = aVar3.getRequestId();
            requestId.getClass();
            in.swiggy.android.analytics.interfaces.a aVar4 = aVar2.f39125a;
            String string = new z(p0.g(new Pair("engagementId", m.c(str)), new Pair("Event_type", m.c("Click_outside")))).toString();
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            aVar2.f39125a.d(aVar4.s(strH, "click-animation", id, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId)));
        }
        b();
    }

    public final void d(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        FrequencyCappingInfo frequencyCappingInfoG = aVar.g();
        in.swiggy.android.cappingsdk.a aVar2 = new in.swiggy.android.cappingsdk.a(frequencyCappingInfoG.getEntityId(), frequencyCappingInfoG.getEntityType(), frequencyCappingInfoG.getFrequencyCapping(), true);
        d0 d0Var = this.f39146e;
        if (d0Var != null) {
            n.w(d0Var, null, null, new BottomMediaSheetUiService$showBottomSheetMedia$1(this, aVar2, aVar, null), 3);
        }
    }
}

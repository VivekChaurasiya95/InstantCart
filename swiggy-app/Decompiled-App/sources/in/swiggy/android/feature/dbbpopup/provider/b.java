package in.swiggy.android.feature.dbbpopup.provider;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.mvvm.home.o;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48348a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a f48349c;

    public /* synthetic */ b(f fVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, int i2) {
        this.f48348a = i2;
        this.b = fVar;
        this.f48349c = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2;
        String str;
        String str2;
        int i3 = this.f48348a;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar = this.f48349c;
        f fVar = this.b;
        switch (i3) {
            case 0:
                aVar.getClass();
                in.swiggy.android.feature.dbbpopup.analytics.a aVar2 = fVar.f48368m;
                String id = aVar.getId();
                String requestId = aVar.getRequestId();
                String strG = aVar.g();
                id.getClass();
                requestId.getClass();
                in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.f48282a;
                if (aVar3 != null) {
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    aVar3.a(aVar3.v(9999, strG, "impression-bottom-bar-animation", id, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, id)));
                }
                break;
            case 1:
                fVar.getClass();
                aVar.getClass();
                fVar.b.a(o.f57599a);
                fVar.f48365j.b(new in.swiggy.android.overlay.data.g(OverlayType.BOTTOM_BAR_OVERLAY));
                in.swiggy.android.feature.dbbpopup.analytics.a aVar4 = fVar.f48368m;
                String id2 = aVar.getId();
                long jCurrentTimeMillis = (System.currentTimeMillis() - fVar.f48367l) / 1000;
                String requestId2 = aVar.getRequestId();
                String strG2 = aVar.g();
                id2.getClass();
                requestId2.getClass();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("Time_spent", jCurrentTimeMillis);
                jSONObject.put("Event_type", "default_time_over");
                in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.f48282a;
                if (aVar5 != null) {
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                    aVar5.p(aVar5.s(strG2, "end-video-story", id2, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, id2)));
                }
                break;
            case 2:
                in.swiggy.android.dls.titleBar.delegate.f fVar2 = fVar.n;
                String strG3 = aVar.g();
                BannerType bannerTypeF = aVar.f();
                String str3 = (bannerTypeF == null ? -1 : e.f48356a[bannerTypeF.ordinal()]) == 1 ? "habit_formation_popup" : "offer_bundle_popup";
                String strA = !aVar.p().isEmpty() ? ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar.p().get(0)).f().a() : null;
                BannerType bannerTypeF2 = aVar.f();
                i2 = bannerTypeF2 != null ? e.f48356a[bannerTypeF2.ordinal()] : -1;
                if (i2 != 1) {
                    str = i2 != 2 ? null : "churnManagement";
                } else {
                    str = "habitForming";
                }
                in.swiggy.android.analytics.interfaces.a aVar6 = (in.swiggy.android.analytics.interfaces.a) fVar2.b;
                if (aVar6 != null) {
                    aVar6.a(aVar6.q(strG3, str3, str, null, strA == null ? "" : strA));
                }
                break;
            default:
                in.swiggy.android.dls.titleBar.delegate.f fVar3 = fVar.n;
                String strG4 = aVar.g();
                BannerType bannerTypeF3 = aVar.f();
                String str4 = (bannerTypeF3 == null ? -1 : e.f48356a[bannerTypeF3.ordinal()]) == 1 ? "habit_formation_popup_dismiss_click" : "offer_bundle_dismiss-click";
                String strA2 = !aVar.p().isEmpty() ? ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar.p().get(0)).f().a() : null;
                BannerType bannerTypeF4 = aVar.f();
                i2 = bannerTypeF4 != null ? e.f48356a[bannerTypeF4.ordinal()] : -1;
                if (i2 != 1) {
                    str2 = i2 != 2 ? null : "churnManagement";
                } else {
                    str2 = "habitForming";
                }
                in.swiggy.android.analytics.interfaces.a aVar7 = (in.swiggy.android.analytics.interfaces.a) fVar3.b;
                if (aVar7 != null) {
                    aVar7.d(aVar7.q(strG4, str4, str2, null, strA2 == null ? "" : strA2));
                }
                break;
        }
        return Unit.f87273a;
    }
}

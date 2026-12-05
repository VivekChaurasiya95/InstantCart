package in.swiggy.android.feature.dbbpopup.provider;

import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.mvvm.home.o;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.BannerType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48346a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a f48347c;

    public /* synthetic */ a(f fVar, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar, int i2) {
        this.f48346a = i2;
        this.b = fVar;
        this.f48347c = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f48346a;
        o oVar = o.f57599a;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar = this.f48347c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f48368m.f48282a;
                aVar.getClass();
                String id = aVar.getId();
                if (iIntValue == 0) {
                    long jCurrentTimeMillis = (System.currentTimeMillis() - fVar.f48367l) / 1000;
                    String requestId = aVar.getRequestId();
                    String strG = aVar.g();
                    id.getClass();
                    requestId.getClass();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("Time_spent", jCurrentTimeMillis);
                    jSONObject.put("Event_type", "Click_cross");
                    if (aVar2 != null) {
                        String string = JSONObjectInstrumentation.toString(jSONObject);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar2.p(aVar2.s(strG, "end-video-story", id, 9999, string, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, id)));
                    }
                } else if (iIntValue == 1) {
                    long jCurrentTimeMillis2 = (System.currentTimeMillis() - fVar.f48367l) / 1000;
                    String requestId2 = aVar.getRequestId();
                    String strG2 = aVar.g();
                    id.getClass();
                    requestId2.getClass();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("Time_spent", jCurrentTimeMillis2);
                    jSONObject2.put("Event_type", "Click_outside_widget");
                    if (aVar2 != null) {
                        String string2 = JSONObjectInstrumentation.toString(jSONObject2);
                        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                        aVar2.p(aVar2.s(strG2, "end-video-story", id, 9999, string2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId2, id)));
                    }
                }
                fVar.b.a(oVar);
                fVar.f48365j.b(new in.swiggy.android.overlay.data.g(OverlayType.BOTTOM_BAR_OVERLAY));
                break;
            case 1:
                ((Integer) obj).getClass();
                in.swiggy.android.dls.titleBar.delegate.f fVar2 = fVar.n;
                String strG3 = aVar.g();
                BannerType bannerTypeF = aVar.f();
                String str = (bannerTypeF == null ? -1 : e.f48356a[bannerTypeF.ordinal()]) == 1 ? "habit_formation_popup_show_me_click" : "offer_bundle_explore-rest-click";
                String str2 = null;
                String strA = !aVar.p().isEmpty() ? ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.b) aVar.p().get(0)).f().a() : null;
                BannerType bannerTypeF2 = aVar.f();
                int i3 = bannerTypeF2 != null ? e.f48356a[bannerTypeF2.ordinal()] : -1;
                if (i3 == 1) {
                    str2 = "habitForming";
                } else if (i3 == 2) {
                    str2 = "churnManagement";
                }
                String str3 = str2;
                in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) fVar2.b;
                if (aVar3 != null) {
                    if (strA == null) {
                        strA = "";
                    }
                    aVar3.d(aVar3.q(strG3, str, str3, null, strA));
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fVar.b.a(oVar);
                in.swiggy.android.overlay.handler.b bVar = fVar.f48365j;
                in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.BOTTOM_BAR_OVERLAY);
                String str4 = in.swiggy.android.overlay.handler.b.f61314k;
                bVar.a(gVar, false);
                if (zBooleanValue) {
                    in.swiggy.android.feature.dbbpopup.analytics.a aVar4 = fVar.f48368m;
                    String id2 = aVar.getId();
                    String strG4 = aVar.g();
                    id2.getClass();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("Event_type", "Close");
                    in.swiggy.android.analytics.interfaces.a aVar5 = aVar4.f48282a;
                    if (aVar5 != null) {
                        aVar5.d(aVar5.f(9999, strG4, "click-bottom-bar-animation", id2, JSONObjectInstrumentation.toString(jSONObject3)));
                    }
                }
                fVar.f48366k.invoke();
                break;
        }
        return Unit.f87273a;
    }
}

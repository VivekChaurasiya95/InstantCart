package in.swiggy.android.discovery.usecases;

import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42874a;
    public final /* synthetic */ o b;

    public /* synthetic */ l(o oVar, int i2) {
        this.f42874a = i2;
        this.b = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zO;
        String str;
        int i2 = this.f42874a;
        ArrayList arrayList = null;
        o oVar = this.b;
        switch (i2) {
            case 0:
                if (!oVar.E) {
                    oVar.E = true;
                    HashMap map = new HashMap();
                    if (oVar.f42898d.c() != BusinessLine.Instamart || ((Boolean) oVar.F.getF87262a()).booleanValue()) {
                        String str2 = oVar.v;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map.put("shareImageUrl", str2);
                    }
                    String str3 = oVar.t;
                    if (str3 == null) {
                        str3 = "";
                    }
                    map.put("shareTitle", str3);
                    String str4 = oVar.s;
                    if (str4 == null) {
                        str4 = "";
                    }
                    map.put("shareMessage", str4);
                    String str5 = oVar.u;
                    if (str5 == null) {
                        str5 = "";
                    }
                    map.put("shareCacheImagePath", str5);
                    String str6 = oVar.z;
                    map.put("sharePageType", str6 != null ? str6 : "");
                    oVar.f42903i.d(oVar.T3("click-share-button"));
                    in.swiggy.android.listingkit.interfaces.k.v(oVar.f42902h, "share_cta", null, map, 2);
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(oVar), null, null, new DiscoveryCollectionUseCase$shareCtaClicked$1$1(oVar, null), 3);
                }
                return Unit.f87273a;
            case 1:
                return new in.swiggy.android.feature.home.viewmodel.a(oVar.f42899e, oVar.f42900f);
            case 2:
                return new in.swiggy.android.feature.home.viewmodel.a(oVar.f42899e, oVar.f42900f);
            case 3:
                String value = oVar.f42901g.e().getValue("im_pdp_share_image_url");
                if (value == null) {
                    value = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                }
                zO = com.facebook.appevents.j.O(value, false);
                break;
            case 4:
                zO = !in.swiggy.android.feature.home.bookinghud.f.q(oVar.f42901g.e()).f69592a;
                break;
            case 5:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                q qVar = oVar.f42898d;
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                    String str7 = oVar.C0;
                    if (str7 == null) {
                        str7 = "-";
                    }
                    linkedHashMap.put("requestId", str7);
                    String strF = oVar.f42904j.f(StoreType.PRIMARY);
                    linkedHashMap.put("storeId", strF != null ? strF : "-");
                    linkedHashMap.put("bl", "IM");
                    str = "click-search";
                } else {
                    linkedHashMap.putAll(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.g(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, oVar.C0, qVar.e(), qVar.e(), 8));
                    str = "click-search-icon";
                }
                boolean zA = qVar.A();
                String strConcat = oVar.r;
                if (zA && strConcat != null && !kotlin.text.x.x(strConcat, "swiggy://stores", false)) {
                    strConcat = "swiggy://stores".concat(strConcat);
                }
                String strI = in.swiggy.android.searchutils.c.i(strConcat != null ? strConcat : "", oVar.A);
                HashMap map2 = new HashMap();
                map2.put("PREVIOUS_SCREEN", qVar.s());
                if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
                    HashMap map3 = new HashMap();
                    map3.put("screenName", qVar.s());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(map3);
                    arrayList = arrayList2;
                }
                ArrayList arrayListQ = qVar.q();
                if (arrayListQ != null) {
                    if (arrayList != null) {
                        arrayListQ.addAll(arrayList);
                    }
                    arrayList = arrayListQ;
                }
                oVar.f42902h.h("deeplink", strI, arrayList, map2);
                if (oVar.B) {
                    oVar.f42903i.d(oVar.f42903i.s(qVar.s(), str, "-", 9999, "-", linkedHashMap));
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.services.h hVar = oVar.V;
                if (hVar != null) {
                    Toolbar toolbar = hVar.f64394a;
                    if (toolbar instanceof SwiggyToolbar) {
                        ((SwiggyToolbar) toolbar).W.E.performClick();
                    }
                }
                return Unit.f87273a;
        }
        return Boolean.valueOf(zO);
    }
}

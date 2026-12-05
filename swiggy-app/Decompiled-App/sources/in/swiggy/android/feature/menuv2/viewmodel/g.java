package in.swiggy.android.feature.menuv2.viewmodel;

import androidx.lifecycle.ViewModel;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.feature.offerPopup.OfferPopup;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f49590a;
    public final in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f49592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f49593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f49594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public OfferPopup f49595g;

    public g(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.a aVar2) {
        jVar.getClass();
        kVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        this.f49590a = jVar;
        this.b = kVar;
        this.f49591c = aVar;
        this.f49592d = aVar2;
        this.f49593e = in.swiggy.android.commonsui.ui.h.ic_error_icon;
        this.f49594f = LazyKt.lazy(new j(this, 2));
    }

    public final in.swiggy.android.analytics.gtm.c J3(String str) {
        String str2;
        PopupInfo popupInfo;
        OfferPopup offerPopup = this.f49595g;
        String title = (offerPopup == null || (popupInfo = offerPopup.f49628a) == null) ? null : popupInfo.getTitle();
        if (title == null) {
            title = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put(APIConstants.BIN_INFO_ERROR_MESSAGE, title);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            str2 = "{}";
        }
        OfferPopup offerPopup2 = this.f49595g;
        String str3 = offerPopup2 != null ? offerPopup2.b : null;
        String str4 = str3 == null ? "" : str3;
        String str5 = offerPopup2 != null ? offerPopup2.f49629c : null;
        in.swiggy.android.analytics.gtm.c cVarQ = this.f49591c.q(str4, str, str5 == null ? "" : str5, "-", str2);
        cVarQ.getClass();
        return cVarQ;
    }

    public final CTA K3() {
        PopupInfo popupInfo;
        OfferPopup offerPopup = this.f49595g;
        if (offerPopup == null || (popupInfo = offerPopup.f49628a) == null) {
            return null;
        }
        return popupInfo.getCta();
    }

    public final void L3(OfferPopup offerPopup) {
        this.f49595g = offerPopup;
    }
}

package in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery;

import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.OBDCalloutInfo;
import in.swiggy.android.instamart_base.product.StylizedText;
import in.swiggy.android.listingkit.interfaces.k;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59861a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f59862c;

    public b(in.swiggy.android.analytics.interfaces.a aVar, k kVar, c cVar) {
        aVar.getClass();
        kVar.getClass();
        cVar.getClass();
        this.f59861a = aVar;
        this.b = kVar;
        this.f59862c = cVar;
    }

    public final a a(OBDCalloutInfo oBDCalloutInfo, String str) {
        String backgroundColor;
        str.getClass();
        if (oBDCalloutInfo != null && oBDCalloutInfo.getText() != null) {
            StylizedText text = oBDCalloutInfo.getText();
            String body = text != null ? text.getBody() : null;
            if (body != null && body.length() != 0 && (backgroundColor = oBDCalloutInfo.getBackgroundColor()) != null && backgroundColor.length() != 0) {
                HashMap mapE = p0.e(new Pair("id", "obdId"));
                StylizedText text2 = oBDCalloutInfo.getText();
                if (text2 == null) {
                    text2 = new StylizedText((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (Cta) null, (Analytics) null, 511, (DefaultConstructorMarker) null);
                }
                String endImageId = oBDCalloutInfo.getEndImageId();
                String strA = (endImageId == null || endImageId.length() == 0) ? "" : c.a(this.f59862c, endImageId, mapE);
                String backgroundColor2 = oBDCalloutInfo.getBackgroundColor();
                String str2 = backgroundColor2 != null ? backgroundColor2 : "";
                Analytics analytics = oBDCalloutInfo.getAnalytics();
                if (analytics == null) {
                    analytics = new Analytics("", (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (Map) null, 254, (DefaultConstructorMarker) null);
                }
                return new a(new in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.model.a(strA, str2, text2, analytics), this.f59861a, this.b, str, false);
            }
        }
        return null;
    }
}

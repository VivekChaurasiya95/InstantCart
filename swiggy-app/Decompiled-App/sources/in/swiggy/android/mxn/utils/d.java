package in.swiggy.android.mxn.utils;

import in.swiggy.android.commons.utils.p;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.freedel.DiscountCalloutInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.AggregatedDiscountInfoV3;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public d(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        kVar.getClass();
        cVar.getClass();
    }

    public static String a(AggregatedDiscountInfoV3 aggregatedDiscountInfoV3) {
        String strF;
        String secondaryDiscountCallout;
        String strF2;
        String subHeader;
        if (aggregatedDiscountInfoV3 == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String header = aggregatedDiscountInfoV3.getHeader();
        if (header == null) {
            header = "";
        }
        sb.append(header);
        if (com.google.android.play.core.appupdate.b.v0(header) && (subHeader = aggregatedDiscountInfoV3.getSubHeader()) != null && subHeader.length() != 0) {
            sb.append(" ");
        }
        String subHeader2 = aggregatedDiscountInfoV3.getSubHeader();
        if (subHeader2 != null && (strF2 = p.f(subHeader2)) != null) {
            sb.append(strF2);
        }
        if (com.google.android.play.core.appupdate.b.v0(sb.toString()) && (secondaryDiscountCallout = aggregatedDiscountInfoV3.getSecondaryDiscountCallout()) != null && secondaryDiscountCallout.length() != 0) {
            sb.append(" ");
        }
        String secondaryDiscountCallout2 = aggregatedDiscountInfoV3.getSecondaryDiscountCallout();
        if (secondaryDiscountCallout2 != null && (strF = p.f(secondaryDiscountCallout2)) != null) {
            sb.append(strF);
        }
        String strO = o6.o(sb.toString());
        DiscountCalloutInfo discountCalloutInfo = aggregatedDiscountInfoV3.getDiscountCalloutInfo();
        if (discountCalloutInfo != null) {
            String str = com.google.android.play.core.appupdate.b.v0(strO) ? " + " : "";
            sb.append(str + discountCalloutInfo.getMessage());
        }
        return in.swiggy.android.dodineoutwidgets.di.a.j(sb.toString());
    }
}

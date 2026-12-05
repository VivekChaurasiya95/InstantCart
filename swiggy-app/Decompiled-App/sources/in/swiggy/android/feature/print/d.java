package in.swiggy.android.feature.print;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.feature.print.model.h;
import in.swiggy.android.feature.print.model.i;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.instamart_base.product.CartConstraintsInfo;
import in.swiggy.android.instamart_base.product.Dimension;
import in.swiggy.android.instamart_base.product.EmiInfo;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OBDCalloutInfo;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.PrintAttributes;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.StealDealInfo;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.VariationStyleAttributes;
import in.swiggy.android.instamart_base.product.Weight;
import in.swiggy.android.instamart_base.utils.VegClassifier;
import in.swiggy.android.tejas.print.data.DocumentMetaInfo;
import in.swiggy.android.tejas.print.data.o;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class d {
    public static in.swiggy.android.tejas.feature.print.a a(DocumentMetaInfo documentMetaInfo) {
        documentMetaInfo.getClass();
        String docId = documentMetaInfo.getDocId();
        if (docId == null) {
            docId = "";
        }
        return new in.swiggy.android.tejas.feature.print.a(docId, documentMetaInfo.getName(), documentMetaInfo.getPageCount(), new in.swiggy.android.tejas.feature.print.c(documentMetaInfo.getCopies(), 2, d(documentMetaInfo.getOrientation()), d(documentMetaInfo.getPrintColor()), documentMetaInfo.getPrintBothSides()));
    }

    public static l b(o oVar, in.swiggy.android.tejas.feature.print.a aVar) {
        oVar.getClass();
        String strB = aVar.b();
        String strD = oVar.d();
        String strE = oVar.e();
        String strC = aVar.c();
        String str = aVar.d() + " pages";
        EmptyList emptyList = EmptyList.f87280a;
        Price price = new Price(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, "", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, new Offer(false, "", (List) null, 4, (DefaultConstructorMarker) null), (MaxSaverPrice) null, (FlashSalePrice) null, (SalePrice) null, false, 448, (DefaultConstructorMarker) null);
        Dimension dimension = new Dimension(0, 0, 0, 0);
        SlotInfo slotInfo = new SlotInfo(true, "");
        CartConstraintsInfo cartConstraintsInfo = new CartConstraintsInfo(999, "");
        Weight weight = new Weight(0, 0);
        String strB2 = aVar.b();
        int iD = aVar.d();
        in.swiggy.android.tejas.feature.print.c cVarA = aVar.a();
        Variation variation = new Variation(strB, strD, strE, strC, str, "", "", "", (List) emptyList, (List) emptyList, false, false, price, "PRINT", dimension, slotInfo, cartConstraintsInfo, weight, true, (List) null, false, (String) null, "", (String) null, false, false, false, (RxTag) null, (HealthTag) null, (List) null, (VegClassifier) null, (List) emptyList, true, new PrintAttributes(strB2, oVar.c(), "PRINT", iD, cVarA != null ? cVarA.b() : 0, (String) null, (String) null, (String) null, (String) null, (String) null, 928, (DefaultConstructorMarker) null), (VariantSla) null, (InstamartProductRating) null, false, (List) null, (EmiInfo) null, (List) null, (List) null, (StealDealInfo) null, (String) null, (OBDCalloutInfo) null, (PrebookInfo) null, (String) null, false, (SwitchStyleAttributes) null, (VariationStyleAttributes) null, 1956642816, 131068, (DefaultConstructorMarker) null);
        String strB3 = oVar.b();
        in.swiggy.android.tejas.feature.print.c cVarA2 = aVar.a();
        return new l(strB3, cVarA2 != null ? cVarA2.b() : 0, variation, false, oVar.e(), "PRINT", null, null, null, null, null, 65440);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static i c(String str, String str2) {
        str.getClass();
        switch (str.hashCode()) {
            case -1439500848:
                if (str.equals("orientation")) {
                    if (str2 == null) {
                        str2 = null;
                    }
                    return new in.swiggy.android.feature.print.model.d(str2 != null ? str2 : "");
                }
                break;
            case -1354729773:
                if (str.equals("copies")) {
                    return new in.swiggy.android.feature.print.model.c(0);
                }
                break;
            case -845231410:
                if (str.equals("printBothSides")) {
                    return new in.swiggy.android.feature.print.model.f(false);
                }
                break;
            case 112865462:
                if (str.equals("printColor")) {
                    if (str2 == null) {
                        str2 = null;
                    }
                    return new in.swiggy.android.feature.print.model.e(str2 != null ? str2 : "");
                }
                break;
        }
        return h.f49740a;
    }

    public static String d(String str) {
        if (str == null) {
            return "";
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -77725029) {
            return !str.equals("LANDSCAPE") ? "" : "ORIENTATION_LANDSCAPE";
        }
        if (iHashCode == 2133) {
            return !str.equals("BW") ? "" : "PRINT_COLOR_BLACK_AND_WHITE";
        }
        if (iHashCode != 64304963) {
            return (iHashCode == 1511893915 && str.equals("PORTRAIT")) ? "ORIENTATION_PORTRAIT" : "";
        }
        return !str.equals("COLOR") ? "" : "PRINT_COLOR_COLOR";
    }
}

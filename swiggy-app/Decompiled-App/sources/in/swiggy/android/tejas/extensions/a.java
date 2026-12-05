package in.swiggy.android.tejas.extensions;

import com.swiggy.locationplatform.shared.v1.BusinessLine;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final String a(BusinessLine.BUSINESS_LINE_FOOD business_line_food) {
        business_line_food.getClass();
        return "BUSINESS_LINE_FOOD";
    }

    public static final String b(com.swiggy.platform.shared.marketplace.v1.BusinessLine businessLine) {
        businessLine.getClass();
        return businessLine instanceof com.swiggy.platform.shared.marketplace.v1.BusinessLine.Unrecognized ? "UNRECOGNIZED" : businessLine.toString();
    }
}

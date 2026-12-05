package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class i {
    public static final String HALAL = "HALAL";
    public static final String HYGIENE = "HYGIENE";
    public static final String QUALITY_PACKAGING = "GOOD_QUALITY_PACKAGING";

    @SerializedName(AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE)
    public ArrayList<h> descriptions;

    @SerializedName("iconImg")
    public String iconImg;

    @SerializedName("type")
    public String type;
}

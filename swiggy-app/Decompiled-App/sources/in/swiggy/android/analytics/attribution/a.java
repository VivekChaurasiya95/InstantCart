package in.swiggy.android.analytics.attribution;

import com.appsflyer.AdRevenueScheme;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010$\n\u0002\b\u0004\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0003\u0010\fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u0017\u0010\fR\u001a\u0010 \u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\"\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\u001d\u0010\fR\u001c\u0010#\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\t\u0010\fR\u001c\u0010%\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\n\u001a\u0004\b!\u0010\fR(\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010'\u001a\u0004\b$\u0010(¨\u0006*"}, d2 = {"Lin/swiggy/android/analytics/attribution/a;", "", "", "a", "Ljava/lang/Boolean;", "f", "()Ljava/lang/Boolean;", "filter", "", "b", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "sort", "", "c", "Ljava/lang/Integer;", "l", "()Ljava/lang/Integer;", "vPos", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "g", "hPos", "e", "adType", "extras", "extraContext", "h", "parentSrw", "i", "extras2", "n", "widgetId", "k", "requestId", "adsCid", "m", "subSection", "", "Ljava/util/Map;", "()Ljava/util/Map;", "widgetAttributes", "analytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("filter")
    private final Boolean filter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sort")
    private final String sort;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION)
    private final Integer vPos;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)
    private final Integer hPos;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName(AdRevenueScheme.AD_TYPE)
    private final String adType;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("extra_1")
    private final String extras;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("extra_context")
    private final String extraContext;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("parent_srw")
    private final String parentSrw;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("extra_2")
    private final String extras2;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID)
    @NotNull
    private final String widgetId;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID)
    @NotNull
    private final String requestId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("ads_cid")
    private final String adsCid;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.SUB_SECTION)
    private final String subSection;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ATTRIBUTES)
    private final Map<String, String> widgetAttributes;

    public /* synthetic */ a(Boolean bool, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map map, int i2) {
        this((i2 & 1) != 0 ? null : bool, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : num, (i2 & 8) != 0 ? null : num2, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? "null" : str7, (i2 & 1024) == 0 ? str8 : "null", (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str9, (i2 & 4096) != 0 ? null : str10, (i2 & 8192) != 0 ? null : map);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAdType() {
        return this.adType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdsCid() {
        return this.adsCid;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getExtraContext() {
        return this.extraContext;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getExtras2() {
        return this.extras2;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Boolean getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getHPos() {
        return this.hPos;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getParentSrw() {
        return this.parentSrw;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getSubSection() {
        return this.subSection;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Integer getVPos() {
        return this.vPos;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final Map getWidgetAttributes() {
        return this.widgetAttributes;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    public a(Boolean bool, String str, Integer num, Integer num2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Map map) {
        str7.getClass();
        str8.getClass();
        this.filter = bool;
        this.sort = str;
        this.vPos = num;
        this.hPos = num2;
        this.adType = str2;
        this.extras = str3;
        this.extraContext = str4;
        this.parentSrw = str5;
        this.extras2 = str6;
        this.widgetId = str7;
        this.requestId = str8;
        this.adsCid = str9;
        this.subSection = str10;
        this.widgetAttributes = map;
    }

    public a() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383);
    }
}

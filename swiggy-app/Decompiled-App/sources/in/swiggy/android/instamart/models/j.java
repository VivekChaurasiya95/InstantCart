package in.swiggy.android.instamart.models;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0004\u001a\u0004\b\u0012\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0004\u001a\u0004\b\u001e\u0010\u0006R\u001c\u0010#\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010*\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0004\u001a\u0004\b)\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u001c\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006¨\u00061"}, d2 = {"Lin/swiggy/android/instamart/models/j;", "", "", "a", "Ljava/lang/String;", "getCustomBack", "()Ljava/lang/String;", "customBack", "b", "getPageName", "pageName", "c", "getLat", "lat", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getLatitude", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE, "e", "getSecondaryStoreId", "secondaryStoreId", "f", "getHasMasthead", "hasMasthead", "g", "getLayoutId", "layoutId", "h", "getLng", "lng", "i", "getViewContext", "viewContext", "", "j", "Ljava/lang/Boolean;", "isMonetised", "()Ljava/lang/Boolean;", "k", "getStoreId", "storeId", "l", "getId", "id", "m", "getLongitude", in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE, "n", "getTheme", CollectionLinkProcessor.THEME, "instamart"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("custom_back")
    private final String customBack;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("page_name")
    private final String pageName;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lat")
    private final String lat;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LATITUDE)
    private final String latitude;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("sec_pod_id")
    private final String secondaryStoreId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("hasMasthead")
    private final String hasMasthead;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("layoutId")
    private final String layoutId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("lng")
    private final String lng;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("view_context")
    private final String viewContext;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("is_monetised")
    @JsonAdapter(in.swiggy.android.tejas.feature.listing.splitcard.request.a.class)
    private final Boolean isMonetised;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @SerializedName("pod_id")
    private final String storeId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @SerializedName("id")
    private final String id;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @SerializedName(in.swiggy.android.tejas.feature.swiggygoogle.swiggyplacesearch.b.LONGITUDE)
    private final String longitude;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @SerializedName(CollectionLinkProcessor.THEME)
    private final String theme;

    public j(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool, String str10, String str11, String str12, String str13) {
        this.customBack = str;
        this.pageName = str2;
        this.lat = str3;
        this.latitude = str4;
        this.secondaryStoreId = str5;
        this.hasMasthead = str6;
        this.layoutId = str7;
        this.lng = str8;
        this.viewContext = str9;
        this.isMonetised = bool;
        this.storeId = str10;
        this.id = str11;
        this.longitude = str12;
        this.theme = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.customBack, jVar.customBack) && Intrinsics.e(this.pageName, jVar.pageName) && Intrinsics.e(this.lat, jVar.lat) && Intrinsics.e(this.latitude, jVar.latitude) && Intrinsics.e(this.secondaryStoreId, jVar.secondaryStoreId) && Intrinsics.e(this.hasMasthead, jVar.hasMasthead) && Intrinsics.e(this.layoutId, jVar.layoutId) && Intrinsics.e(this.lng, jVar.lng) && Intrinsics.e(this.viewContext, jVar.viewContext) && Intrinsics.e(this.isMonetised, jVar.isMonetised) && Intrinsics.e(this.storeId, jVar.storeId) && Intrinsics.e(this.id, jVar.id) && Intrinsics.e(this.longitude, jVar.longitude) && Intrinsics.e(this.theme, jVar.theme);
    }

    public final int hashCode() {
        String str = this.customBack;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.lat;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.latitude;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryStoreId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hasMasthead;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.layoutId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.lng;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.viewContext;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool = this.isMonetised;
        int iHashCode10 = (iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str10 = this.storeId;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.id;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.longitude;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.theme;
        return iHashCode13 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String toString() {
        String str = this.customBack;
        String str2 = this.pageName;
        String str3 = this.lat;
        String str4 = this.latitude;
        String str5 = this.secondaryStoreId;
        String str6 = this.hasMasthead;
        String str7 = this.layoutId;
        String str8 = this.lng;
        String str9 = this.viewContext;
        Boolean bool = this.isMonetised;
        String str10 = this.storeId;
        String str11 = this.id;
        String str12 = this.longitude;
        String str13 = this.theme;
        StringBuilder sbW = w.w("RupeeXTabRequestData(customBack=", str, ", pageName=", str2, ", lat=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", latitude=", str4, ", secondaryStoreId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", hasMasthead=", str6, ", layoutId=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", lng=", str8, ", viewContext=");
        k.B(sbW, str9, ", isMonetised=", bool, ", storeId=");
        androidx.compose.ui.unit.a.z(sbW, str10, ", id=", str11, ", longitude=");
        return l.w(sbW, str12, ", theme=", str13, ")");
    }

    public j() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}

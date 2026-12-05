package in.swiggy.android.tejas.feature.restaurant.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R(\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R6\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0017R6\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u0004\u001a\u0004\b,\u0010\u0006R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u001c\u0010/\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u0010\u0004\u001a\u0004\b0\u0010\u0006R\u001c\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b1\u0010\u0004\u001a\u0004\b2\u0010\u0006¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/feature/restaurant/model/e;", "", "", "junctionId", "Ljava/lang/String;", "getJunctionId", "()Ljava/lang/String;", "pnr", "getPnr", "nextOffset", "getNextOffset", "sortAttribute", "getSortAttribute", "", "widgetOffset", "Ljava/util/Map;", "getWidgetOffset", "()Ljava/util/Map;", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/FacetSelectionRequest;", "deselectedFacets", "getDeselectedFacets", "setDeselectedFacets", "(Ljava/util/Map;)V", "facets", "getFacets", "setFacets", "", "isFiltered", "Z", "()Z", "setFiltered", "(Z)V", "queryId", "getQueryId", "setQueryId", "(Ljava/lang/String;)V", "trainStartDate", "getTrainStartDate", "sourceStationCode", "getSourceStationCode", "trainNumber", "getTrainNumber", "trainName", "getTrainName", "userSignalKey", "getUserSignalKey", "userSignalValue", "getUserSignalValue", "rememberUserSignal", "getRememberUserSignal", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName("deselectedFacets")
    private Map<String, ? extends List<FacetSelectionRequest>> deselectedFacets;

    @SerializedName("facets")
    private Map<String, ? extends List<FacetSelectionRequest>> facets;

    @SerializedName("isFiltered")
    private boolean isFiltered;

    @SerializedName("junctionId")
    private final String junctionId;

    @SerializedName("nextOffset")
    private final String nextOffset;

    @SerializedName("pnr")
    private final String pnr;

    @SerializedName("queryId")
    private String queryId;

    @SerializedName("rememberUserSignal")
    private final String rememberUserSignal;

    @SerializedName("sortAttribute")
    private final String sortAttribute;

    @SerializedName("sourceStationCode")
    private final String sourceStationCode;

    @SerializedName("trainName")
    private final String trainName;

    @SerializedName("trainNumber")
    private final String trainNumber;

    @SerializedName("trainStartDate")
    private final String trainStartDate;

    @SerializedName("userSignalKey")
    private final String userSignalKey;

    @SerializedName("userSignalValue")
    private final String userSignalValue;

    @SerializedName("widgetOffset")
    private final Map<String, String> widgetOffset;

    public e(String str, String str2, String str3, String str4, Map map, HashMap map2, HashMap map3, boolean z, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.junctionId = str;
        this.pnr = str2;
        this.nextOffset = str3;
        this.sortAttribute = str4;
        this.widgetOffset = map;
        this.deselectedFacets = map2;
        this.facets = map3;
        this.isFiltered = z;
        this.queryId = str5;
        this.trainStartDate = str6;
        this.sourceStationCode = str7;
        this.trainNumber = str8;
        this.trainName = str9;
        this.userSignalKey = str10;
        this.userSignalValue = str11;
        this.rememberUserSignal = str12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.junctionId, eVar.junctionId) && Intrinsics.e(this.pnr, eVar.pnr) && Intrinsics.e(this.nextOffset, eVar.nextOffset) && Intrinsics.e(this.sortAttribute, eVar.sortAttribute) && Intrinsics.e(this.widgetOffset, eVar.widgetOffset) && Intrinsics.e(this.deselectedFacets, eVar.deselectedFacets) && Intrinsics.e(this.facets, eVar.facets) && this.isFiltered == eVar.isFiltered && Intrinsics.e(this.queryId, eVar.queryId) && Intrinsics.e(this.trainStartDate, eVar.trainStartDate) && Intrinsics.e(this.sourceStationCode, eVar.sourceStationCode) && Intrinsics.e(this.trainNumber, eVar.trainNumber) && Intrinsics.e(this.trainName, eVar.trainName) && Intrinsics.e(this.userSignalKey, eVar.userSignalKey) && Intrinsics.e(this.userSignalValue, eVar.userSignalValue) && Intrinsics.e(this.rememberUserSignal, eVar.rememberUserSignal);
    }

    public final int hashCode() {
        String str = this.junctionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pnr;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nextOffset;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sortAttribute;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, String> map = this.widgetOffset;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map2 = this.deselectedFacets;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, ? extends List<FacetSelectionRequest>> map3 = this.facets;
        int iC = w.c((iHashCode6 + (map3 == null ? 0 : map3.hashCode())) * 31, 31, this.isFiltered);
        String str5 = this.queryId;
        int iHashCode7 = (iC + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.trainStartDate;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.sourceStationCode;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.trainNumber;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.trainName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.userSignalKey;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.userSignalValue;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.rememberUserSignal;
        return iHashCode13 + (str12 != null ? str12.hashCode() : 0);
    }

    public final String toString() {
        String str = this.junctionId;
        String str2 = this.pnr;
        String str3 = this.nextOffset;
        String str4 = this.sortAttribute;
        Map<String, String> map = this.widgetOffset;
        Map<String, ? extends List<FacetSelectionRequest>> map2 = this.deselectedFacets;
        Map<String, ? extends List<FacetSelectionRequest>> map3 = this.facets;
        boolean z = this.isFiltered;
        String str5 = this.queryId;
        String str6 = this.trainStartDate;
        String str7 = this.sourceStationCode;
        String str8 = this.trainNumber;
        String str9 = this.trainName;
        String str10 = this.userSignalKey;
        String str11 = this.userSignalValue;
        String str12 = this.rememberUserSignal;
        StringBuilder sbW = w.w("IrctcCollectionRequest(junctionId=", str, ", pnr=", str2, ", nextOffset=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", sortAttribute=", str4, ", widgetOffset=");
        sbW.append(map);
        sbW.append(", deselectedFacets=");
        sbW.append(map2);
        sbW.append(", facets=");
        sbW.append(map3);
        sbW.append(", isFiltered=");
        sbW.append(z);
        sbW.append(", queryId=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", trainStartDate=", str6, ", sourceStationCode=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", trainNumber=", str8, ", trainName=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", userSignalKey=", str10, ", userSignalValue=");
        return androidx.camera.camera2.internal.l.w(sbW, str11, ", rememberUserSignal=", str12, ")");
    }

    public e() {
        this(0);
    }

    public /* synthetic */ e(int i2) {
        this(null, null, null, null, null, new HashMap(), new HashMap(), false, null, null, null, null, null, null, null, null);
    }
}

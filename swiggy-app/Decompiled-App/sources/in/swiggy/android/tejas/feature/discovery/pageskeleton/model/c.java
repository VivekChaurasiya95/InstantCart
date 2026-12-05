package in.swiggy.android.tejas.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R.\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R.\u0010\u0018\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R.\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u001a\u0010\u001d\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u000e\u001a\u0004\b\u001d\u0010\u0010R.\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0015\u001a\u0004\b \u0010\u0017R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u0004\u001a\u0004\b-\u0010\u0006R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006R(\u00100\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u0015\u001a\u0004\b1\u0010\u0017R(\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u0010\u0015\u001a\u0004\b3\u0010\u0017R\u001c\u00104\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u0004\u001a\u0004\b5\u0010\u0006R\u001c\u00106\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u0010\u0004\u001a\u0004\b;\u0010\u0006R\u001c\u0010=\u001a\u0004\u0018\u00010<8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109¨\u0006C"}, d2 = {"Lin/swiggy/android/tejas/feature/discovery/pageskeleton/model/c;", "", "", "queryId", "Ljava/lang/String;", "getQueryId", "()Ljava/lang/String;", "", "date", "Ljava/lang/Long;", "getDate", "()Ljava/lang/Long;", "", "defaultPrimaryFacetSelected", "Z", "getDefaultPrimaryFacetSelected", "()Z", "", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/FacetSelectionRequest;", "deselectedFacets", "Ljava/util/Map;", "getDeselectedFacets", "()Ljava/util/Map;", "deselectedPrimaryFacets", "getDeselectedPrimaryFacets", "facets", "getFacets", "isFiltered", "isPreFiltered", "Lin/swiggy/android/tejas/feature/restaurant/model/g;", "primaryFacets", "getPrimaryFacets", "nextOffset", "getNextOffset", "sortAttribute", "getSortAttribute", "mode", "getMode", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "getFlowContext", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "collectionId", "getCollectionId", "businessLine", "getBusinessLine", "widgetOffset", "getWidgetOffset", "metaMap", "getMetaMap", "tags", "getTags", "vegFilter", "Ljava/lang/Boolean;", "getVegFilter", "()Ljava/lang/Boolean;", "subPage", "getSubPage", "Lin/swiggy/android/tejas/feature/restaurant/model/h;", "selectedBlPathwayDetails", "Lin/swiggy/android/tejas/feature/restaurant/model/h;", "getSelectedBlPathwayDetails", "()Lin/swiggy/android/tejas/feature/restaurant/model/h;", "organicVisit", "getOrganicVisit", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("businessLine")
    private final String businessLine;

    @SerializedName("collection_id")
    private final String collectionId;

    @SerializedName("date")
    private final Long date;

    @SerializedName("defaultPrimaryFacetSelected")
    private final boolean defaultPrimaryFacetSelected;

    @SerializedName("deselectedFacets")
    private final Map<String, List<FacetSelectionRequest>> deselectedFacets;

    @SerializedName("deselectedPrimaryFacets")
    private final Map<String, List<FacetSelectionRequest>> deselectedPrimaryFacets;

    @SerializedName("facets")
    private final Map<String, List<FacetSelectionRequest>> facets;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("isFiltered")
    private final boolean isFiltered;

    @SerializedName("isPreFiltered")
    private final boolean isPreFiltered;

    @SerializedName("metaMap")
    private final Map<String, String> metaMap;

    @SerializedName("mode")
    private final String mode;

    @SerializedName("nextOffset")
    private final String nextOffset;

    @SerializedName("organic_visit")
    private final Boolean organicVisit;

    @SerializedName("primaryFacets")
    private final Map<String, List<in.swiggy.android.tejas.feature.restaurant.model.g>> primaryFacets;

    @SerializedName("queryId")
    private final String queryId;

    @SerializedName("selectedBlPathwayDetails")
    private final in.swiggy.android.tejas.feature.restaurant.model.h selectedBlPathwayDetails;

    @SerializedName("sortAttribute")
    private final String sortAttribute;

    @SerializedName("subpage")
    private final String subPage;

    @SerializedName("tags")
    private final String tags;

    @SerializedName("vegFilter")
    private final Boolean vegFilter;

    @SerializedName("widgetOffset")
    private final Map<String, String> widgetOffset;

    public c(String str, in.swiggy.android.tejas.feature.restaurant.model.h hVar, Boolean bool, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        hVar = (1048576 & i2) != 0 ? null : hVar;
        bool = (i2 & 2097152) != 0 ? null : bool;
        this.queryId = str;
        this.date = 0L;
        this.defaultPrimaryFacetSelected = false;
        this.deselectedFacets = map;
        this.deselectedPrimaryFacets = null;
        this.facets = map2;
        this.isFiltered = false;
        this.isPreFiltered = false;
        this.primaryFacets = map3;
        this.nextOffset = null;
        this.sortAttribute = null;
        this.mode = null;
        this.flowContext = null;
        this.collectionId = null;
        this.businessLine = null;
        this.widgetOffset = null;
        this.metaMap = null;
        this.tags = null;
        this.vegFilter = null;
        this.subPage = null;
        this.selectedBlPathwayDetails = hVar;
        this.organicVisit = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.queryId, cVar.queryId) && Intrinsics.e(this.date, cVar.date) && this.defaultPrimaryFacetSelected == cVar.defaultPrimaryFacetSelected && Intrinsics.e(this.deselectedFacets, cVar.deselectedFacets) && Intrinsics.e(this.deselectedPrimaryFacets, cVar.deselectedPrimaryFacets) && Intrinsics.e(this.facets, cVar.facets) && this.isFiltered == cVar.isFiltered && this.isPreFiltered == cVar.isPreFiltered && Intrinsics.e(this.primaryFacets, cVar.primaryFacets) && Intrinsics.e(this.nextOffset, cVar.nextOffset) && Intrinsics.e(this.sortAttribute, cVar.sortAttribute) && Intrinsics.e(this.mode, cVar.mode) && Intrinsics.e(this.flowContext, cVar.flowContext) && Intrinsics.e(this.collectionId, cVar.collectionId) && Intrinsics.e(this.businessLine, cVar.businessLine) && Intrinsics.e(this.widgetOffset, cVar.widgetOffset) && Intrinsics.e(this.metaMap, cVar.metaMap) && Intrinsics.e(this.tags, cVar.tags) && Intrinsics.e(this.vegFilter, cVar.vegFilter) && Intrinsics.e(this.subPage, cVar.subPage) && Intrinsics.e(this.selectedBlPathwayDetails, cVar.selectedBlPathwayDetails) && Intrinsics.e(this.organicVisit, cVar.organicVisit);
    }

    public final int hashCode() {
        String str = this.queryId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.date;
        int iC = w.c((iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31, 31, this.defaultPrimaryFacetSelected);
        Map<String, List<FacetSelectionRequest>> map = this.deselectedFacets;
        int iHashCode2 = (iC + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, List<FacetSelectionRequest>> map2 = this.deselectedPrimaryFacets;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, List<FacetSelectionRequest>> map3 = this.facets;
        int iC2 = w.c(w.c((iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31, 31, this.isFiltered), 31, this.isPreFiltered);
        Map<String, List<in.swiggy.android.tejas.feature.restaurant.model.g>> map4 = this.primaryFacets;
        int iHashCode4 = (iC2 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str2 = this.nextOffset;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sortAttribute;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.mode;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        FlowContext flowContext = this.flowContext;
        int iHashCode8 = (iHashCode7 + (flowContext == null ? 0 : flowContext.hashCode())) * 31;
        String str5 = this.collectionId;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.businessLine;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, String> map5 = this.widgetOffset;
        int iHashCode11 = (iHashCode10 + (map5 == null ? 0 : map5.hashCode())) * 31;
        Map<String, String> map6 = this.metaMap;
        int iHashCode12 = (iHashCode11 + (map6 == null ? 0 : map6.hashCode())) * 31;
        String str7 = this.tags;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.vegFilter;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.subPage;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        in.swiggy.android.tejas.feature.restaurant.model.h hVar = this.selectedBlPathwayDetails;
        int iHashCode16 = (iHashCode15 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Boolean bool2 = this.organicVisit;
        return iHashCode16 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.queryId;
        Long l2 = this.date;
        boolean z = this.defaultPrimaryFacetSelected;
        Map<String, List<FacetSelectionRequest>> map = this.deselectedFacets;
        Map<String, List<FacetSelectionRequest>> map2 = this.deselectedPrimaryFacets;
        Map<String, List<FacetSelectionRequest>> map3 = this.facets;
        boolean z2 = this.isFiltered;
        boolean z3 = this.isPreFiltered;
        Map<String, List<in.swiggy.android.tejas.feature.restaurant.model.g>> map4 = this.primaryFacets;
        String str2 = this.nextOffset;
        String str3 = this.sortAttribute;
        String str4 = this.mode;
        FlowContext flowContext = this.flowContext;
        String str5 = this.collectionId;
        String str6 = this.businessLine;
        Map<String, String> map5 = this.widgetOffset;
        Map<String, String> map6 = this.metaMap;
        String str7 = this.tags;
        Boolean bool = this.vegFilter;
        String str8 = this.subPage;
        in.swiggy.android.tejas.feature.restaurant.model.h hVar = this.selectedBlPathwayDetails;
        Boolean bool2 = this.organicVisit;
        StringBuilder sb = new StringBuilder("AggregatedSkeletonRequest(queryId=");
        sb.append(str);
        sb.append(", date=");
        sb.append(l2);
        sb.append(", defaultPrimaryFacetSelected=");
        sb.append(z);
        sb.append(", deselectedFacets=");
        sb.append(map);
        sb.append(", deselectedPrimaryFacets=");
        sb.append(map2);
        sb.append(", facets=");
        sb.append(map3);
        sb.append(", isFiltered=");
        com.airbnb.lottie.compose.a.A(sb, z2, ", isPreFiltered=", z3, ", primaryFacets=");
        sb.append(map4);
        sb.append(", nextOffset=");
        sb.append(str2);
        sb.append(", sortAttribute=");
        androidx.compose.ui.unit.a.z(sb, str3, ", mode=", str4, ", flowContext=");
        sb.append(flowContext);
        sb.append(", collectionId=");
        sb.append(str5);
        sb.append(", businessLine=");
        sb.append(str6);
        sb.append(", widgetOffset=");
        sb.append(map5);
        sb.append(", metaMap=");
        sb.append(map6);
        sb.append(", tags=");
        sb.append(str7);
        sb.append(", vegFilter=");
        com.appsflyer.internal.k.A(sb, bool, ", subPage=", str8, ", selectedBlPathwayDetails=");
        sb.append(hVar);
        sb.append(", organicVisit=");
        sb.append(bool2);
        sb.append(")");
        return sb.toString();
    }

    public c() {
        this(null, null, null, 4194303);
    }
}

package in.swiggy.android.tejas.feature.listing.splitcard.request;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.feature.search.request.srp.b;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\n\u001a\u0004\b\u0014\u0010\fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\n\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0018\u0010\fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\n\u001a\u0004\b \u0010\fR\u001c\u0010!\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\n\u001a\u0004\b\"\u0010\f¨\u0006#"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/splitcard/request/SplitCardRequestData;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/feature/search/request/srp/b;", "facets", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "", "sortKey", "Ljava/lang/String;", "getSortKey", "()Ljava/lang/String;", "itemOffset", "getItemOffset", "filterId", "getFilterId", "taxonomyType", "getTaxonomyType", "filterName", "getFilterName", "categoryName", "getCategoryName", "id", "getId", "", "isMonetised", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "viewContext", "getViewContext", CollectionLinkProcessor.THEME, "getTheme", "collectionId", "getCollectionId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SplitCardRequestData implements Serializable {

    @SerializedName("category_name")
    private final String categoryName;

    @SerializedName("collection_id")
    private final String collectionId;

    @SerializedName("facets")
    private final List<b> facets;

    @SerializedName("filter_id")
    private final String filterId;

    @SerializedName("filter_name")
    private final String filterName;

    @SerializedName("id")
    private final String id;

    @SerializedName("is_monetised")
    @JsonAdapter(a.class)
    private final Boolean isMonetised;

    @SerializedName("items_offset")
    private final String itemOffset;

    @SerializedName("sort_attribute")
    private final String sortKey;

    @SerializedName("taxonomy_type")
    private final String taxonomyType;

    @SerializedName(CollectionLinkProcessor.THEME)
    private final String theme;

    @SerializedName("view_context")
    private final String viewContext;

    public SplitCardRequestData(List list, String str, String str2, String str3, String str4, String str5, String str6, String str7, Boolean bool, String str8, String str9, String str10, int i2) {
        list = (i2 & 1) != 0 ? null : list;
        str = (i2 & 2) != 0 ? null : str;
        str2 = (i2 & 4) != 0 ? null : str2;
        str3 = (i2 & 8) != 0 ? null : str3;
        str4 = (i2 & 16) != 0 ? null : str4;
        str5 = (i2 & 32) != 0 ? null : str5;
        str6 = (i2 & 64) != 0 ? null : str6;
        str7 = (i2 & 128) != 0 ? null : str7;
        bool = (i2 & 256) != 0 ? null : bool;
        str8 = (i2 & 512) != 0 ? null : str8;
        str9 = (i2 & 1024) != 0 ? null : str9;
        str10 = (i2 & Barcode.FORMAT_PDF417) != 0 ? null : str10;
        this.facets = list;
        this.sortKey = str;
        this.itemOffset = str2;
        this.filterId = str3;
        this.taxonomyType = str4;
        this.filterName = str5;
        this.categoryName = str6;
        this.id = str7;
        this.isMonetised = bool;
        this.viewContext = str8;
        this.theme = str9;
        this.collectionId = str10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SplitCardRequestData)) {
            return false;
        }
        SplitCardRequestData splitCardRequestData = (SplitCardRequestData) obj;
        return Intrinsics.e(this.facets, splitCardRequestData.facets) && Intrinsics.e(this.sortKey, splitCardRequestData.sortKey) && Intrinsics.e(this.itemOffset, splitCardRequestData.itemOffset) && Intrinsics.e(this.filterId, splitCardRequestData.filterId) && Intrinsics.e(this.taxonomyType, splitCardRequestData.taxonomyType) && Intrinsics.e(this.filterName, splitCardRequestData.filterName) && Intrinsics.e(this.categoryName, splitCardRequestData.categoryName) && Intrinsics.e(this.id, splitCardRequestData.id) && Intrinsics.e(this.isMonetised, splitCardRequestData.isMonetised) && Intrinsics.e(this.viewContext, splitCardRequestData.viewContext) && Intrinsics.e(this.theme, splitCardRequestData.theme) && Intrinsics.e(this.collectionId, splitCardRequestData.collectionId);
    }

    public final int hashCode() {
        List<b> list = this.facets;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.sortKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.itemOffset;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterId;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.taxonomyType;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.filterName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.categoryName;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.id;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.isMonetised;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.viewContext;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.theme;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.collectionId;
        return iHashCode11 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        List<b> list = this.facets;
        String str = this.sortKey;
        String str2 = this.itemOffset;
        String str3 = this.filterId;
        String str4 = this.taxonomyType;
        String str5 = this.filterName;
        String str6 = this.categoryName;
        String str7 = this.id;
        Boolean bool = this.isMonetised;
        String str8 = this.viewContext;
        String str9 = this.theme;
        String str10 = this.collectionId;
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("SplitCardRequestData(facets=", ", sortKey=", str, list, ", itemOffset=");
        androidx.compose.ui.unit.a.z(sbK, str2, ", filterId=", str3, ", taxonomyType=");
        androidx.compose.ui.unit.a.z(sbK, str4, ", filterName=", str5, ", categoryName=");
        androidx.compose.ui.unit.a.z(sbK, str6, ", id=", str7, ", isMonetised=");
        k.A(sbK, bool, ", viewContext=", str8, ", theme=");
        return l.w(sbK, str9, ", collectionId=", str10, ")");
    }

    public SplitCardRequestData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095);
    }
}

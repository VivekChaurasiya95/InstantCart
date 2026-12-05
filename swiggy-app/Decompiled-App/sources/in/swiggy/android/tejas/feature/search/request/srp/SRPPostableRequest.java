package in.swiggy.android.tejas.feature.search.request.srp;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.facets.model.SecondaryFacetRequest;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\"\u0010\u0016\u001a\u00020\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR.\u0010\u001f\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u0004\u001a\u0004\b$\u0010\u0006R\u001c\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u0004\u001a\u0004\b&\u0010\u0006R\u001c\u0010'\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006R\u001c\u0010)\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u0004\u001a\u0004\b*\u0010\u0006R\u001c\u0010+\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u0010/\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b3\u0010\u0004\u001a\u0004\b4\u0010\u0006R\u001c\u00105\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\u0004\u001a\u0004\b6\u0010\u0006R\"\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R\"\u0010:\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R\u001c\u0010<\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010\u0004\u001a\u0004\b=\u0010\u0006R\u001c\u0010>\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b>\u0010,\u001a\u0004\b>\u0010.R(\u0010?\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b?\u0010 \u001a\u0004\b@\u0010\"R\u001c\u0010A\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010\u0004\u001a\u0004\bB\u0010\u0006R.\u0010D\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0\u001d\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bD\u0010 \u001a\u0004\bE\u0010\"R\u001c\u0010F\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bF\u0010\u0004\u001a\u0004\bG\u0010\u0006R\u001c\u0010H\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bH\u0010\u0004\u001a\u0004\bI\u0010\u0006R\u001c\u0010J\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\bJ\u0010\u0004\u001a\u0004\bK\u0010\u0006R\u001a\u0010L\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\bL\u0010\u0017\u001a\u0004\bM\u0010\u0019R.\u0010O\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020N0\u001d\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bO\u0010 \u001a\u0004\bP\u0010\"R.\u0010R\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020Q0\u001d\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010 \u001a\u0004\bS\u0010\"¨\u0006T"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/SRPPostableRequest;", "Landroid/os/Parcelable;", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "setQuery", "(Ljava/lang/String;)V", "metadata", "getMetadata", "setMetadata", "trackingId", "getTrackingId", "setTrackingId", "submitAction", "getSubmitAction", "setSubmitAction", "suggestType", "getSuggestType", "setSuggestType", "", "sldEnabled", "Z", "getSldEnabled", "()Z", "setSldEnabled", "(Z)V", "", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/Facet;", "facets", "Ljava/util/Map;", "getFacets", "()Ljava/util/Map;", "queryUniqueId", "getQueryUniqueId", "trySpellCorrection", "getTrySpellCorrection", "sortKey", "getSortKey", "category", "getCategory", "redirection", "Ljava/lang/Boolean;", "getRedirection", "()Ljava/lang/Boolean;", "supportedTabs", "Ljava/util/List;", "getSupportedTabs", "()Ljava/util/List;", "requestedTabId", "getRequestedTabId", "searchOperation", "getSearchOperation", "Lin/swiggy/android/tejas/feature/listing/marketplace/model/MarketPlace;", "marketPlace", "getMarketPlace", "supportedMarketplaces", "getSupportedMarketplaces", "categoryPage", "getCategoryPage", "isSimilarRxFlow", "metadataMap", "getMetadataMap", "entityType", "getEntityType", "Lin/swiggy/android/tejas/feature/listing/facets/model/FacetSelectionRequest;", "deselectedFacets", "getDeselectedFacets", "userSignalKey", "getUserSignalKey", "userSignalValue", "getUserSignalValue", "rememberUserSignal", "getRememberUserSignal", "showIntentLocation", "getShowIntentLocation", "Lin/swiggy/android/tejas/feature/listing/facets/model/SecondaryFacetRequest;", "secondaryFacets", "getSecondaryFacets", "Lin/swiggy/android/tejas/feature/search/request/srp/SrpGuidedFacetRequest;", "guidedFacets", "getGuidedFacets", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class SRPPostableRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<SRPPostableRequest> CREATOR = new a();

    @SerializedName("category")
    private final String category;

    @SerializedName("categoryPage")
    private final String categoryPage;

    @SerializedName("deselectedFacets")
    private final Map<String, List<FacetSelectionRequest>> deselectedFacets;

    @SerializedName("entityType")
    private final String entityType;

    @SerializedName("facets")
    private final Map<String, List<Facet>> facets;

    @SerializedName("guidedFacets")
    private final Map<String, List<SrpGuidedFacetRequest>> guidedFacets;

    @SerializedName("isSimilarRxFlow")
    private final Boolean isSimilarRxFlow;

    @SerializedName("marketplaces")
    private final List<MarketPlace> marketPlace;

    @SerializedName(APIConstants.PAYMENT_API_META_DATA)
    private String metadata;

    @SerializedName("metaMap")
    private final Map<String, String> metadataMap;

    @SerializedName("query")
    @NotNull
    private String query;

    @SerializedName("queryUniqueId")
    private final String queryUniqueId;

    @SerializedName("redirection")
    private final Boolean redirection;

    @SerializedName("rememberUserSignal")
    private final String rememberUserSignal;

    @SerializedName("requestedTabId")
    private final String requestedTabId;

    @SerializedName("searchOperation")
    private final String searchOperation;

    @SerializedName("secondaryFacets")
    private final Map<String, List<SecondaryFacetRequest>> secondaryFacets;

    @SerializedName("showIntentLocation")
    @JsonAdapter(in.swiggy.android.tejas.feature.listing.splitcard.request.a.class)
    private final boolean showIntentLocation;

    @SerializedName("sldEnabled")
    private boolean sldEnabled;

    @SerializedName("sortKey")
    private final String sortKey;

    @SerializedName("submitAction")
    private String submitAction;

    @SerializedName("suggestType")
    private String suggestType;

    @SerializedName("supportedMarketplaces")
    private final List<MarketPlace> supportedMarketplaces;

    @SerializedName("supportedTabs")
    private final List<String> supportedTabs;

    @SerializedName("trackingId")
    private String trackingId;

    @SerializedName("trySpellCorrection")
    private final String trySpellCorrection;

    @SerializedName("userSignalKey")
    private final String userSignalKey;

    @SerializedName("userSignalValue")
    private final String userSignalValue;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            ArrayList arrayList;
            String str;
            ArrayList arrayList2;
            LinkedHashMap linkedHashMap2;
            LinkedHashMap linkedHashMap3;
            LinkedHashMap linkedHashMap4;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            boolean z = parcel.readInt() != 0;
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    String string6 = parcel.readString();
                    int i4 = parcel.readInt();
                    ArrayList arrayList3 = new ArrayList(i4);
                    int iA = 0;
                    while (iA != i4) {
                        iA = com.swiggy.gandalf.widgets.v2.h.a(Facet.CREATOR, parcel, arrayList3, iA, 1);
                    }
                    linkedHashMap5.put(string6, arrayList3);
                }
                linkedHashMap = linkedHashMap5;
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            Boolean bool = boolValueOf;
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                arrayList = new ArrayList(i5);
                int iA2 = 0;
                while (true) {
                    str = string3;
                    if (iA2 == i5) {
                        break;
                    }
                    iA2 = com.swiggy.gandalf.widgets.v2.h.a(MarketPlace.CREATOR, parcel, arrayList, iA2, 1);
                    string3 = str;
                    string4 = string4;
                }
            } else {
                arrayList = null;
                str = string3;
            }
            String str2 = string4;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                int iA3 = 0;
                while (iA3 != i6) {
                    iA3 = com.swiggy.gandalf.widgets.v2.h.a(MarketPlace.CREATOR, parcel, arrayList2, iA3, 1);
                    arrayList = arrayList;
                }
            }
            ArrayList arrayList4 = arrayList;
            String string13 = parcel.readString();
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i7 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i7);
                int i8 = 0;
                while (i8 != i7) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                    i8++;
                    boolValueOf2 = boolValueOf2;
                }
            }
            Boolean bool2 = boolValueOf2;
            ArrayList arrayList5 = arrayList2;
            String str3 = str;
            String string14 = parcel.readString();
            if (parcel.readInt() == 0) {
                linkedHashMap3 = null;
            } else {
                int i9 = parcel.readInt();
                linkedHashMap3 = new LinkedHashMap(i9);
                int i10 = 0;
                while (i10 != i9) {
                    int i11 = i10;
                    String string15 = parcel.readString();
                    int i12 = i9;
                    int i13 = parcel.readInt();
                    String str4 = str3;
                    ArrayList arrayList6 = new ArrayList(i13);
                    String str5 = string5;
                    int iA4 = 0;
                    while (iA4 != i13) {
                        iA4 = com.swiggy.gandalf.widgets.v2.h.a(FacetSelectionRequest.CREATOR, parcel, arrayList6, iA4, 1);
                        i13 = i13;
                        z = z;
                    }
                    linkedHashMap3.put(string15, arrayList6);
                    i10 = i11 + 1;
                    i9 = i12;
                    str3 = str4;
                    string5 = str5;
                }
            }
            String str6 = str3;
            String str7 = string5;
            boolean z2 = z;
            LinkedHashMap linkedHashMap6 = null;
            String string16 = parcel.readString();
            String string17 = parcel.readString();
            String str8 = string13;
            String str9 = string2;
            LinkedHashMap linkedHashMap7 = linkedHashMap2;
            String string18 = parcel.readString();
            boolean z3 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                int i14 = parcel.readInt();
                linkedHashMap6 = new LinkedHashMap(i14);
                int i15 = 0;
                while (i15 != i14) {
                    int i16 = i15;
                    String string19 = parcel.readString();
                    String str10 = str9;
                    int i17 = parcel.readInt();
                    String str11 = str8;
                    ArrayList arrayList7 = new ArrayList(i17);
                    LinkedHashMap linkedHashMap8 = linkedHashMap3;
                    int iA5 = 0;
                    while (iA5 != i17) {
                        iA5 = com.swiggy.gandalf.widgets.v2.h.a(SecondaryFacetRequest.CREATOR, parcel, arrayList7, iA5, 1);
                        i17 = i17;
                        i14 = i14;
                    }
                    linkedHashMap6.put(string19, arrayList7);
                    i15 = i16 + 1;
                    str9 = str10;
                    str8 = str11;
                    linkedHashMap3 = linkedHashMap8;
                }
            }
            String str12 = str9;
            String str13 = str8;
            LinkedHashMap linkedHashMap9 = linkedHashMap3;
            if (parcel.readInt() == 0) {
                linkedHashMap4 = null;
            } else {
                int i18 = parcel.readInt();
                linkedHashMap4 = new LinkedHashMap(i18);
                int i19 = 0;
                while (i19 != i18) {
                    String string20 = parcel.readString();
                    int i20 = parcel.readInt();
                    int i21 = i18;
                    ArrayList arrayList8 = new ArrayList(i20);
                    int i22 = i19;
                    int iA6 = 0;
                    while (true) {
                        LinkedHashMap linkedHashMap10 = linkedHashMap6;
                        if (iA6 != i20) {
                            iA6 = com.swiggy.gandalf.widgets.v2.h.a(SrpGuidedFacetRequest.CREATOR, parcel, arrayList8, iA6, 1);
                            linkedHashMap6 = linkedHashMap10;
                            i20 = i20;
                        }
                    }
                    linkedHashMap4.put(string20, arrayList8);
                    i19 = i22 + 1;
                    i18 = i21;
                }
            }
            return new SRPPostableRequest(string, str12, str6, str2, str7, z2, linkedHashMap, string7, string8, string9, string10, bool, arrayListCreateStringArrayList, string11, string12, arrayList4, arrayList5, str13, bool2, linkedHashMap7, string14, linkedHashMap9, string16, string17, string18, z3, linkedHashMap6, linkedHashMap4);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new SRPPostableRequest[i2];
        }
    }

    public SRPPostableRequest(String str, String str2, String str3, String str4, String str5, boolean z, Map map, String str6, String str7, String str8, String str9, Boolean bool, List list, String str10, String str11, List list2, List list3, String str12, Boolean bool2, Map map2, String str13, Map map3, String str14, String str15, String str16, boolean z2, LinkedHashMap linkedHashMap, Map map4) {
        str.getClass();
        this.query = str;
        this.metadata = str2;
        this.trackingId = str3;
        this.submitAction = str4;
        this.suggestType = str5;
        this.sldEnabled = z;
        this.facets = map;
        this.queryUniqueId = str6;
        this.trySpellCorrection = str7;
        this.sortKey = str8;
        this.category = str9;
        this.redirection = bool;
        this.supportedTabs = list;
        this.requestedTabId = str10;
        this.searchOperation = str11;
        this.marketPlace = list2;
        this.supportedMarketplaces = list3;
        this.categoryPage = str12;
        this.isSimilarRxFlow = bool2;
        this.metadataMap = map2;
        this.entityType = str13;
        this.deselectedFacets = map3;
        this.userSignalKey = str14;
        this.userSignalValue = str15;
        this.rememberUserSignal = str16;
        this.showIntentLocation = z2;
        this.secondaryFacets = linkedHashMap;
        this.guidedFacets = map4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.query);
        parcel.writeString(this.metadata);
        parcel.writeString(this.trackingId);
        parcel.writeString(this.submitAction);
        parcel.writeString(this.suggestType);
        parcel.writeInt(this.sldEnabled ? 1 : 0);
        Map<String, List<Facet>> map = this.facets;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, List<Facet>> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                Iterator itR = x0.r(entry.getValue(), parcel);
                while (itR.hasNext()) {
                    ((Facet) itR.next()).writeToParcel(parcel, i2);
                }
            }
        }
        parcel.writeString(this.queryUniqueId);
        parcel.writeString(this.trySpellCorrection);
        parcel.writeString(this.sortKey);
        parcel.writeString(this.category);
        Boolean bool = this.redirection;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeStringList(this.supportedTabs);
        parcel.writeString(this.requestedTabId);
        parcel.writeString(this.searchOperation);
        List<MarketPlace> list = this.marketPlace;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN = j4.n(parcel, 1, list);
            while (itN.hasNext()) {
                ((MarketPlace) itN.next()).writeToParcel(parcel, i2);
            }
        }
        List<MarketPlace> list2 = this.supportedMarketplaces;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            Iterator itN2 = j4.n(parcel, 1, list2);
            while (itN2.hasNext()) {
                ((MarketPlace) itN2.next()).writeToParcel(parcel, i2);
            }
        }
        parcel.writeString(this.categoryPage);
        Boolean bool2 = this.isSimilarRxFlow;
        if (bool2 == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool2);
        }
        Map<String, String> map2 = this.metadataMap;
        if (map2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map2.size());
            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                parcel.writeString(entry2.getKey());
                parcel.writeString(entry2.getValue());
            }
        }
        parcel.writeString(this.entityType);
        Map<String, List<FacetSelectionRequest>> map3 = this.deselectedFacets;
        if (map3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map3.size());
            for (Map.Entry<String, List<FacetSelectionRequest>> entry3 : map3.entrySet()) {
                parcel.writeString(entry3.getKey());
                Iterator itR2 = x0.r(entry3.getValue(), parcel);
                while (itR2.hasNext()) {
                    ((FacetSelectionRequest) itR2.next()).writeToParcel(parcel, i2);
                }
            }
        }
        parcel.writeString(this.userSignalKey);
        parcel.writeString(this.userSignalValue);
        parcel.writeString(this.rememberUserSignal);
        parcel.writeInt(this.showIntentLocation ? 1 : 0);
        Map<String, List<SecondaryFacetRequest>> map4 = this.secondaryFacets;
        if (map4 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map4.size());
            for (Map.Entry<String, List<SecondaryFacetRequest>> entry4 : map4.entrySet()) {
                parcel.writeString(entry4.getKey());
                Iterator itR3 = x0.r(entry4.getValue(), parcel);
                while (itR3.hasNext()) {
                    ((SecondaryFacetRequest) itR3.next()).writeToParcel(parcel, i2);
                }
            }
        }
        Map<String, List<SrpGuidedFacetRequest>> map5 = this.guidedFacets;
        if (map5 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map5.size());
        for (Map.Entry<String, List<SrpGuidedFacetRequest>> entry5 : map5.entrySet()) {
            parcel.writeString(entry5.getKey());
            Iterator itR4 = x0.r(entry5.getValue(), parcel);
            while (itR4.hasNext()) {
                ((SrpGuidedFacetRequest) itR4.next()).writeToParcel(parcel, i2);
            }
        }
    }
}

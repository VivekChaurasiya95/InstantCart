package in.swiggy.android.tejas.feature.menu;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0004\u001a\u0004\b\u0017\u0010\u0006R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0004\u001a\u0004\b\u001b\u0010\u0006R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0004\u001a\u0004\b\u001d\u0010\u0006R$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010!R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006\"\u0004\b\u000b\u0010!R$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010!R$\u0010'\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0004\u001a\u0004\b(\u0010\u0006\"\u0004\b)\u0010!R$\u0010*\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0004\u001a\u0004\b+\u0010\u0006\"\u0004\b,\u0010!R$\u0010-\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006\"\u0004\b/\u0010!R*\u00101\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u00107\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010\u0004\u001a\u0004\b8\u0010\u0006\"\u0004\b9\u0010!R\u001c\u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R6\u0010A\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020@00\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR2\u0010G\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bG\u0010B\u001a\u0004\bH\u0010D\"\u0004\bI\u0010FR$\u0010J\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR*\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010P8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR6\u0010X\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020W00\u0018\u00010?8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010B\u001a\u0004\bY\u0010D\"\u0004\bZ\u0010F¨\u0006["}, d2 = {"Lin/swiggy/android/tejas/feature/menu/PostableMenuRequest;", "Landroid/os/Parcelable;", "", "slug", "Ljava/lang/String;", "w", "()Ljava/lang/String;", "passCode", "i", "", "takeaway", "Z", "F", "()Z", "sld", "t", "source", ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "sourceRequestId", "y", "sourceSessionId", "z", "query", "m", APIConstants.PAYMENT_API_META_DATA, "g", "submitAction", "B", "suggestType", "C", "appContext", "a", "G", "(Ljava/lang/String;)V", "subSource", "A", "suggestionTitle", "D", "setSuggestionTitle", "offerIds", "h", "L", "collectionId", "b", "J", "itemId", "f", "setItemId", "", "requestContexts", "Ljava/util/List;", "n", "()Ljava/util/List;", "O", "(Ljava/util/List;)V", "qrEnabled", "l", "setQrEnabled", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "flowContext", "Lin/swiggy/android/tejas/feature/menu/FlowContext;", "e", "()Lin/swiggy/android/tejas/feature/menu/FlowContext;", "", "Lin/swiggy/android/tejas/feature/listing/facets/model/Facet;", "secondaryFacets", "Ljava/util/Map;", "s", "()Ljava/util/Map;", APIConstants.CHALLENGE_SUCCESS_VALUE, "(Ljava/util/Map;)V", "searchMetaMap", "p", "T", "disableNearestOutletSelector", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "K", "(Ljava/lang/Boolean;)V", "", "preSelectedTabs", "[Ljava/lang/String;", "j", "()[Ljava/lang/String;", "N", "([Ljava/lang/String;)V", "Lin/swiggy/android/tejas/feature/menu/GuidedSearchFilter;", "searchGuidedFilters", "o", "R", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PostableMenuRequest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PostableMenuRequest> CREATOR = new a();

    @SerializedName("appContext")
    private String appContext;

    @SerializedName("collectionId")
    private String collectionId;

    @SerializedName("disableNearestOutletSelector")
    private Boolean disableNearestOutletSelector;

    @SerializedName("flowContext")
    private final FlowContext flowContext;

    @SerializedName("itemId")
    private String itemId;

    @SerializedName(APIConstants.PAYMENT_API_META_DATA)
    private final String metaData;

    @SerializedName("offerIds")
    private String offerIds;

    @SerializedName("corporatePasscode")
    private final String passCode;

    @SerializedName("preselected_tabs")
    private String[] preSelectedTabs;

    @SerializedName("qrEnabled")
    private String qrEnabled;

    @SerializedName("query")
    private final String query;

    @SerializedName("request_contexts")
    private List<String> requestContexts;

    @SerializedName("searchGuidedFilters")
    private Map<String, ? extends List<GuidedSearchFilter>> searchGuidedFilters;

    @SerializedName("searchMetaMap")
    private Map<String, String> searchMetaMap;

    @SerializedName("searchSecondaryFilters")
    private Map<String, ? extends List<Facet>> secondaryFacets;

    @SerializedName("isSld")
    private final boolean sld;

    @SerializedName("restaurantSlug")
    private final String slug;

    @SerializedName("source")
    private final String source;

    @SerializedName("sourceRequestId")
    private final String sourceRequestId;

    @SerializedName("sourceSessionId")
    private final String sourceSessionId;

    @SerializedName("subSource")
    private String subSource;

    @SerializedName("submitAction")
    private final String submitAction;

    @SerializedName("suggestType")
    private final String suggestType;

    @SerializedName("suggestionTitle")
    private String suggestionTitle;

    @SerializedName("takeaway")
    private final boolean takeaway;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            LinkedHashMap linkedHashMap2;
            LinkedHashMap linkedHashMap3;
            parcel.getClass();
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = false;
            boolean z2 = parcel.readInt() != 0;
            if (parcel.readInt() != 0) {
                z = true;
            }
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            String string15 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string16 = parcel.readString();
            FlowContext flowContextCreateFromParcel = parcel.readInt() == 0 ? null : FlowContext.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                linkedHashMap = null;
            } else {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                int i3 = 0;
                while (i3 != i2) {
                    int i4 = i2;
                    String string17 = parcel.readString();
                    int i5 = i3;
                    int i6 = parcel.readInt();
                    boolean z3 = z;
                    ArrayList arrayList = new ArrayList(i6);
                    FlowContext flowContext = flowContextCreateFromParcel;
                    int iA = 0;
                    while (iA != i6) {
                        iA = h.a(Facet.CREATOR, parcel, arrayList, iA, 1);
                        i6 = i6;
                        string4 = string4;
                    }
                    linkedHashMap.put(string17, arrayList);
                    i3 = i5 + 1;
                    i2 = i4;
                    z = z3;
                    flowContextCreateFromParcel = flowContext;
                }
            }
            boolean z4 = z;
            FlowContext flowContext2 = flowContextCreateFromParcel;
            String str = string4;
            if (parcel.readInt() == 0) {
                linkedHashMap2 = null;
            } else {
                int i7 = parcel.readInt();
                linkedHashMap2 = new LinkedHashMap(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    linkedHashMap2.put(parcel.readString(), parcel.readString());
                }
            }
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String str2 = string3;
            LinkedHashMap linkedHashMap4 = linkedHashMap;
            String str3 = string2;
            String[] strArrCreateStringArray = parcel.createStringArray();
            if (parcel.readInt() == 0) {
                linkedHashMap3 = null;
            } else {
                int i9 = parcel.readInt();
                linkedHashMap3 = new LinkedHashMap(i9);
                int i10 = 0;
                while (i10 != i9) {
                    int i11 = i10;
                    String string18 = parcel.readString();
                    String str4 = str3;
                    int i12 = parcel.readInt();
                    LinkedHashMap linkedHashMap5 = linkedHashMap2;
                    ArrayList arrayList2 = new ArrayList(i12);
                    int i13 = i9;
                    int iA2 = 0;
                    while (iA2 != i12) {
                        iA2 = h.a(GuidedSearchFilter.CREATOR, parcel, arrayList2, iA2, 1);
                        i12 = i12;
                        str2 = str2;
                    }
                    linkedHashMap3.put(string18, arrayList2);
                    i10 = i11 + 1;
                    str3 = str4;
                    linkedHashMap2 = linkedHashMap5;
                    i9 = i13;
                    str2 = str2;
                }
            }
            return new PostableMenuRequest(string, str3, z2, z4, str2, str, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, arrayListCreateStringArrayList, string16, flowContext2, linkedHashMap4, linkedHashMap2, boolValueOf, strArrCreateStringArray, linkedHashMap3);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new PostableMenuRequest[i2];
        }
    }

    public /* synthetic */ PostableMenuRequest(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, List list, String str14, FlowContext flowContext, Map map, String[] strArr, int i2) {
        this((i2 & 1) != 0 ? null : str, null, false, (i2 & 8) != 0 ? false : z, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? null : str3, (i2 & 64) != 0 ? null : str4, (i2 & 128) != 0 ? null : str5, (i2 & 256) != 0 ? null : str6, (i2 & 512) != 0 ? null : str7, (i2 & 1024) != 0 ? null : str8, null, (i2 & 4096) != 0 ? null : str9, (i2 & 8192) != 0 ? null : str10, (i2 & 16384) != 0 ? null : str11, (32768 & i2) != 0 ? null : str12, (65536 & i2) != 0 ? null : str13, (131072 & i2) != 0 ? null : list, (262144 & i2) != 0 ? null : str14, (524288 & i2) != 0 ? null : flowContext, null, (2097152 & i2) != 0 ? null : map, null, (i2 & 8388608) != 0 ? null : strArr, null);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final String getSubSource() {
        return this.subSource;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final String getSubmitAction() {
        return this.submitAction;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final String getSuggestType() {
        return this.suggestType;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final String getSuggestionTitle() {
        return this.suggestionTitle;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getTakeaway() {
        return this.takeaway;
    }

    public final void G(String str) {
        this.appContext = str;
    }

    public final void J(String str) {
        this.collectionId = str;
    }

    public final void K() {
        this.disableNearestOutletSelector = Boolean.TRUE;
    }

    public final void L(String str) {
        this.offerIds = str;
    }

    public final void N(String[] strArr) {
        this.preSelectedTabs = strArr;
    }

    public final void O(List list) {
        this.requestContexts = list;
    }

    public final void R(Map map) {
        this.searchGuidedFilters = map;
    }

    public final void T(Map map) {
        this.searchMetaMap = map;
    }

    public final void Y(Map map) {
        this.secondaryFacets = map;
    }

    public final void Z(String str) {
        this.subSource = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppContext() {
        return this.appContext;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getDisableNearestOutletSelector() {
        return this.disableNearestOutletSelector;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final FlowContext getFlowContext() {
        return this.flowContext;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getMetaData() {
        return this.metaData;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOfferIds() {
        return this.offerIds;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPassCode() {
        return this.passCode;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String[] getPreSelectedTabs() {
        return this.preSelectedTabs;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getQrEnabled() {
        return this.qrEnabled;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getQuery() {
        return this.query;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final List getRequestContexts() {
        return this.requestContexts;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final Map getSearchGuidedFilters() {
        return this.searchGuidedFilters;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final Map getSearchMetaMap() {
        return this.searchMetaMap;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final Map getSecondaryFacets() {
        return this.secondaryFacets;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getSld() {
        return this.sld;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getSlug() {
        return this.slug;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeString(this.slug);
        parcel.writeString(this.passCode);
        parcel.writeInt(this.takeaway ? 1 : 0);
        parcel.writeInt(this.sld ? 1 : 0);
        parcel.writeString(this.source);
        parcel.writeString(this.sourceRequestId);
        parcel.writeString(this.sourceSessionId);
        parcel.writeString(this.query);
        parcel.writeString(this.metaData);
        parcel.writeString(this.submitAction);
        parcel.writeString(this.suggestType);
        parcel.writeString(this.appContext);
        parcel.writeString(this.subSource);
        parcel.writeString(this.suggestionTitle);
        parcel.writeString(this.offerIds);
        parcel.writeString(this.collectionId);
        parcel.writeString(this.itemId);
        parcel.writeStringList(this.requestContexts);
        parcel.writeString(this.qrEnabled);
        FlowContext flowContext = this.flowContext;
        if (flowContext == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            flowContext.writeToParcel(parcel, i2);
        }
        Map<String, ? extends List<Facet>> map = this.secondaryFacets;
        if (map == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(map.size());
            for (Map.Entry<String, ? extends List<Facet>> entry : map.entrySet()) {
                parcel.writeString(entry.getKey());
                Iterator itR = x0.r(entry.getValue(), parcel);
                while (itR.hasNext()) {
                    ((Facet) itR.next()).writeToParcel(parcel, i2);
                }
            }
        }
        Map<String, String> map2 = this.searchMetaMap;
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
        Boolean bool = this.disableNearestOutletSelector;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            x0.s(parcel, 1, bool);
        }
        parcel.writeStringArray(this.preSelectedTabs);
        Map<String, ? extends List<GuidedSearchFilter>> map3 = this.searchGuidedFilters;
        if (map3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map3.size());
        for (Map.Entry<String, ? extends List<GuidedSearchFilter>> entry3 : map3.entrySet()) {
            parcel.writeString(entry3.getKey());
            Iterator itR2 = x0.r(entry3.getValue(), parcel);
            while (itR2.hasNext()) {
                ((GuidedSearchFilter) itR2.next()).writeToParcel(parcel, i2);
            }
        }
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getSourceRequestId() {
        return this.sourceRequestId;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final String getSourceSessionId() {
        return this.sourceSessionId;
    }

    public PostableMenuRequest(String str, String str2, boolean z, boolean z2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, List list, String str16, FlowContext flowContext, Map map, Map map2, Boolean bool, String[] strArr, Map map3) {
        this.slug = str;
        this.passCode = str2;
        this.takeaway = z;
        this.sld = z2;
        this.source = str3;
        this.sourceRequestId = str4;
        this.sourceSessionId = str5;
        this.query = str6;
        this.metaData = str7;
        this.submitAction = str8;
        this.suggestType = str9;
        this.appContext = str10;
        this.subSource = str11;
        this.suggestionTitle = str12;
        this.offerIds = str13;
        this.collectionId = str14;
        this.itemId = str15;
        this.requestContexts = list;
        this.qrEnabled = str16;
        this.flowContext = flowContext;
        this.secondaryFacets = map;
        this.searchMetaMap = map2;
        this.disableNearestOutletSelector = bool;
        this.preSelectedTabs = strArr;
        this.searchGuidedFilters = map3;
    }

    public PostableMenuRequest() {
        this(null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431);
    }
}

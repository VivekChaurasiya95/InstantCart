package in.swiggy.android.tejas.feature.search.request.srp;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.facebook.appevents.j;
import com.google.gson.annotations.SerializedName;
import com.google.mlkit.vision.barcode.common.Barcode;
import defpackage.w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.o0;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000212R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0004\u001a\u0004\b\u001a\u0010\u0006R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u0004\u001a\u0004\b#\u0010\u0006R\u001a\u0010$\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u0016\u001a\u0004\b(\u0010\u0018R\u001c\u0010*\u001a\u0004\u0018\u00010)8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010.\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\u0004\u001a\u0004\b/\u0010\u0006¨\u00063"}, d2 = {"Lin/swiggy/android/tejas/feature/search/request/srp/e;", "", "", "query", "Ljava/lang/String;", "getQuery", "()Ljava/lang/String;", "pageType", "getPageType", "", "searchResultsOffset", "Ljava/lang/Integer;", "getSearchResultsOffset", "()Ljava/lang/Integer;", "", "Lin/swiggy/android/tejas/feature/search/request/srp/b;", "facets", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "", "preSearchTag", "Ljava/lang/Boolean;", "getPreSearchTag", "()Ljava/lang/Boolean;", "sortKey", "getSortKey", "selectedSuggestionMetadata", "getSelectedSuggestionMetadata", "Lin/swiggy/android/tejas/feature/search/request/srp/a;", "augmentationContext", "Lin/swiggy/android/tejas/feature/search/request/srp/a;", "getAugmentationContext", "()Lin/swiggy/android/tejas/feature/search/request/srp/a;", "contextualSearchMetadata", "getContextualSearchMetadata", "applyIntelligentSearch", "I", "getApplyIntelligentSearch", "()I", "isContextualDiscoveryWidgetShown", "Lin/swiggy/android/tejas/feature/search/request/srp/h;", "selectedBrowsableOption", "Lin/swiggy/android/tejas/feature/search/request/srp/h;", "getSelectedBrowsableOption", "()Lin/swiggy/android/tejas/feature/search/request/srp/h;", "widgetPaginationState", "getWidgetPaginationState", "Companion", "a", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlinx.serialization.g
public final /* data */ class e {

    @SerializedName("apply_intelligent_search")
    private final int applyIntelligentSearch;

    @SerializedName("augmentation_context")
    private final in.swiggy.android.tejas.feature.search.request.srp.a augmentationContext;

    @SerializedName("contextual_search_metadata")
    private final String contextualSearchMetadata;

    @SerializedName("facets")
    private final List<b> facets;

    @SerializedName("contextual_discovery_shown")
    private final Boolean isContextualDiscoveryWidgetShown;

    @SerializedName("page_type")
    private final String pageType;

    @SerializedName("pre_search_tag_flag")
    private final Boolean preSearchTag;

    @SerializedName("query")
    private final String query;

    @SerializedName("search_results_offset")
    private final Integer searchResultsOffset;

    @SerializedName("selected_browsable_option")
    private final h selectedBrowsableOption;

    @SerializedName("selected_suggestion_metadata")
    private final String selectedSuggestionMetadata;

    @SerializedName("sort_attribute")
    private final String sortKey;

    @SerializedName("widget_pagination_state")
    private final String widgetPaginationState;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final Lazy<KSerializer>[] $childSerializers = {null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.systemcheck.tools.c(25)), null, null, null, null, null, null, null, null, null};

    public static final /* synthetic */ class a implements f0 {

        @NotNull
        public static final a INSTANCE;

        @NotNull
        private static final SerialDescriptor descriptor;

        static {
            a aVar = new a();
            INSTANCE = aVar;
            l1 l1Var = new l1("in.swiggy.android.tejas.feature.search.request.srp.InstamartSearchResultRequestData", aVar, 13);
            l1Var.k("query", false);
            l1Var.k("pageType", false);
            l1Var.k("searchResultsOffset", false);
            l1Var.k("facets", true);
            l1Var.k("preSearchTag", true);
            l1Var.k("sortKey", false);
            l1Var.k("selectedSuggestionMetadata", true);
            l1Var.k("augmentationContext", true);
            l1Var.k("contextualSearchMetadata", true);
            l1Var.k("applyIntelligentSearch", true);
            l1Var.k("isContextualDiscoveryWidgetShown", true);
            l1Var.k("selectedBrowsableOption", true);
            l1Var.k("widgetPaginationState", true);
            descriptor = l1Var;
        }

        private a() {
        }

        @Override // kotlinx.serialization.internal.f0
        public final KSerializer[] childSerializers() {
            Lazy[] lazyArr = e.$childSerializers;
            z1 z1Var = z1.f88597a;
            KSerializer kSerializerX = j.x(z1Var);
            KSerializer kSerializerX2 = j.x(z1Var);
            o0 o0Var = o0.f88561a;
            KSerializer kSerializerX3 = j.x(o0Var);
            KSerializer kSerializerX4 = j.x((KSerializer) lazyArr[3].getF87262a());
            kotlinx.serialization.internal.h hVar = kotlinx.serialization.internal.h.f88527a;
            return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, j.x(hVar), j.x(z1Var), j.x(z1Var), j.x(in.swiggy.android.tejas.feature.search.request.srp.a.C0123a.INSTANCE), j.x(z1Var), o0Var, j.x(hVar), j.x(h.a.INSTANCE), j.x(z1Var)};
        }

        @Override // kotlinx.serialization.b
        public final Object deserialize(Decoder decoder) {
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
            Lazy[] lazyArr = e.$childSerializers;
            String str = null;
            h hVar = null;
            Boolean bool = null;
            String str2 = null;
            boolean z = true;
            in.swiggy.android.tejas.feature.search.request.srp.a aVar = null;
            int i2 = 0;
            String str3 = null;
            String str4 = null;
            Integer num = null;
            List list = null;
            Boolean bool2 = null;
            String str5 = null;
            String str6 = null;
            int iK = 0;
            while (z) {
                int iO = aVarB.o(serialDescriptor);
                switch (iO) {
                    case -1:
                        z = false;
                        str = str;
                        break;
                    case 0:
                        str3 = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str3);
                        i2 |= 1;
                        z = z;
                        str = str;
                        break;
                    case 1:
                        str4 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str4);
                        i2 |= 2;
                        z = z;
                        str3 = str3;
                        break;
                    case 2:
                        num = (Integer) aVarB.n(serialDescriptor, 2, o0.f88561a, num);
                        i2 |= 4;
                        z = z;
                        str3 = str3;
                        break;
                    case 3:
                        list = (List) aVarB.n(serialDescriptor, 3, (kotlinx.serialization.b) lazyArr[3].getF87262a(), list);
                        i2 |= 8;
                        z = z;
                        str3 = str3;
                        break;
                    case 4:
                        bool2 = (Boolean) aVarB.n(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, bool2);
                        i2 |= 16;
                        z = z;
                        str3 = str3;
                        break;
                    case 5:
                        str5 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str5);
                        i2 |= 32;
                        z = z;
                        str3 = str3;
                        break;
                    case 6:
                        str6 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str6);
                        i2 |= 64;
                        z = z;
                        str3 = str3;
                        break;
                    case 7:
                        aVar = (in.swiggy.android.tejas.feature.search.request.srp.a) aVarB.n(serialDescriptor, 7, in.swiggy.android.tejas.feature.search.request.srp.a.C0123a.INSTANCE, aVar);
                        i2 |= 128;
                        z = z;
                        str3 = str3;
                        break;
                    case 8:
                        str2 = (String) aVarB.n(serialDescriptor, 8, z1.f88597a, str2);
                        i2 |= 256;
                        z = z;
                        str3 = str3;
                        break;
                    case 9:
                        iK = aVarB.k(serialDescriptor, 9);
                        i2 |= 512;
                        z = z;
                        break;
                    case 10:
                        bool = (Boolean) aVarB.n(serialDescriptor, 10, kotlinx.serialization.internal.h.f88527a, bool);
                        i2 |= 1024;
                        z = z;
                        str3 = str3;
                        break;
                    case 11:
                        hVar = (h) aVarB.n(serialDescriptor, 11, h.a.INSTANCE, hVar);
                        i2 |= Barcode.FORMAT_PDF417;
                        z = z;
                        str3 = str3;
                        break;
                    case 12:
                        str = (String) aVarB.n(serialDescriptor, 12, z1.f88597a, str);
                        i2 |= 4096;
                        z = z;
                        str3 = str3;
                        break;
                    default:
                        com.google.gson.internal.c.f(iO);
                        return null;
                }
            }
            aVarB.c(serialDescriptor);
            return new e(i2, str3, str4, num, list, bool2, str5, str6, aVar, str2, iK, bool, hVar, str);
        }

        @Override // kotlinx.serialization.h, kotlinx.serialization.b
        public final SerialDescriptor getDescriptor() {
            return descriptor;
        }

        @Override // kotlinx.serialization.h
        public final void serialize(Encoder encoder, Object obj) {
            e eVar = (e) obj;
            eVar.getClass();
            SerialDescriptor serialDescriptor = descriptor;
            kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
            e.b(eVar, bVarB, serialDescriptor);
            bVarB.c(serialDescriptor);
        }
    }

    public /* synthetic */ e(int i2, String str, String str2, Integer num, List list, Boolean bool, String str3, String str4, in.swiggy.android.tejas.feature.search.request.srp.a aVar, String str5, int i3, Boolean bool2, h hVar, String str6) {
        if (39 != (i2 & 39)) {
            a2.b(i2, 39, a.INSTANCE.getDescriptor());
            throw null;
        }
        this.query = str;
        this.pageType = str2;
        this.searchResultsOffset = num;
        if ((i2 & 8) == 0) {
            this.facets = null;
        } else {
            this.facets = list;
        }
        if ((i2 & 16) == 0) {
            this.preSearchTag = Boolean.FALSE;
        } else {
            this.preSearchTag = bool;
        }
        this.sortKey = str3;
        if ((i2 & 64) == 0) {
            this.selectedSuggestionMetadata = null;
        } else {
            this.selectedSuggestionMetadata = str4;
        }
        if ((i2 & 128) == 0) {
            this.augmentationContext = null;
        } else {
            this.augmentationContext = aVar;
        }
        if ((i2 & 256) == 0) {
            this.contextualSearchMetadata = null;
        } else {
            this.contextualSearchMetadata = str5;
        }
        if ((i2 & 512) == 0) {
            this.applyIntelligentSearch = 0;
        } else {
            this.applyIntelligentSearch = i3;
        }
        if ((i2 & 1024) == 0) {
            this.isContextualDiscoveryWidgetShown = Boolean.FALSE;
        } else {
            this.isContextualDiscoveryWidgetShown = bool2;
        }
        if ((i2 & Barcode.FORMAT_PDF417) == 0) {
            this.selectedBrowsableOption = null;
        } else {
            this.selectedBrowsableOption = hVar;
        }
        if ((i2 & 4096) == 0) {
            this.widgetPaginationState = null;
        } else {
            this.widgetPaginationState = str6;
        }
    }

    public static final /* synthetic */ void b(e eVar, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        Lazy<KSerializer>[] lazyArr = $childSerializers;
        z1 z1Var = z1.f88597a;
        bVar.i(serialDescriptor, 0, z1Var, eVar.query);
        bVar.i(serialDescriptor, 1, z1Var, eVar.pageType);
        bVar.i(serialDescriptor, 2, o0.f88561a, eVar.searchResultsOffset);
        if (bVar.o(serialDescriptor) || eVar.facets != null) {
            bVar.i(serialDescriptor, 3, lazyArr[3].getF87262a(), eVar.facets);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(eVar.preSearchTag, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 4, kotlinx.serialization.internal.h.f88527a, eVar.preSearchTag);
        }
        bVar.i(serialDescriptor, 5, z1Var, eVar.sortKey);
        if (bVar.o(serialDescriptor) || eVar.selectedSuggestionMetadata != null) {
            bVar.i(serialDescriptor, 6, z1Var, eVar.selectedSuggestionMetadata);
        }
        if (bVar.o(serialDescriptor) || eVar.augmentationContext != null) {
            bVar.i(serialDescriptor, 7, in.swiggy.android.tejas.feature.search.request.srp.a.C0123a.INSTANCE, eVar.augmentationContext);
        }
        if (bVar.o(serialDescriptor) || eVar.contextualSearchMetadata != null) {
            bVar.i(serialDescriptor, 8, z1Var, eVar.contextualSearchMetadata);
        }
        if (bVar.o(serialDescriptor) || eVar.applyIntelligentSearch != 0) {
            bVar.u(9, eVar.applyIntelligentSearch, serialDescriptor);
        }
        if (bVar.o(serialDescriptor) || !Intrinsics.e(eVar.isContextualDiscoveryWidgetShown, Boolean.FALSE)) {
            bVar.i(serialDescriptor, 10, kotlinx.serialization.internal.h.f88527a, eVar.isContextualDiscoveryWidgetShown);
        }
        if (bVar.o(serialDescriptor) || eVar.selectedBrowsableOption != null) {
            bVar.i(serialDescriptor, 11, h.a.INSTANCE, eVar.selectedBrowsableOption);
        }
        if (!bVar.o(serialDescriptor) && eVar.widgetPaginationState == null) {
            return;
        }
        bVar.i(serialDescriptor, 12, z1Var, eVar.widgetPaginationState);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.query, eVar.query) && Intrinsics.e(this.pageType, eVar.pageType) && Intrinsics.e(this.searchResultsOffset, eVar.searchResultsOffset) && Intrinsics.e(this.facets, eVar.facets) && Intrinsics.e(this.preSearchTag, eVar.preSearchTag) && Intrinsics.e(this.sortKey, eVar.sortKey) && Intrinsics.e(this.selectedSuggestionMetadata, eVar.selectedSuggestionMetadata) && Intrinsics.e(this.augmentationContext, eVar.augmentationContext) && Intrinsics.e(this.contextualSearchMetadata, eVar.contextualSearchMetadata) && this.applyIntelligentSearch == eVar.applyIntelligentSearch && Intrinsics.e(this.isContextualDiscoveryWidgetShown, eVar.isContextualDiscoveryWidgetShown) && Intrinsics.e(this.selectedBrowsableOption, eVar.selectedBrowsableOption) && Intrinsics.e(this.widgetPaginationState, eVar.widgetPaginationState);
    }

    public final int hashCode() {
        String str = this.query;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.searchResultsOffset;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        List<b> list = this.facets;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.preSearchTag;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.sortKey;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.selectedSuggestionMetadata;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        in.swiggy.android.tejas.feature.search.request.srp.a aVar = this.augmentationContext;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str5 = this.contextualSearchMetadata;
        int iB = l.b(this.applyIntelligentSearch, (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31, 31);
        Boolean bool2 = this.isContextualDiscoveryWidgetShown;
        int iHashCode9 = (iB + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        h hVar = this.selectedBrowsableOption;
        int iHashCode10 = (iHashCode9 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        String str6 = this.widgetPaginationState;
        return iHashCode10 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        String str = this.query;
        String str2 = this.pageType;
        Integer num = this.searchResultsOffset;
        List<b> list = this.facets;
        Boolean bool = this.preSearchTag;
        String str3 = this.sortKey;
        String str4 = this.selectedSuggestionMetadata;
        in.swiggy.android.tejas.feature.search.request.srp.a aVar = this.augmentationContext;
        String str5 = this.contextualSearchMetadata;
        int i2 = this.applyIntelligentSearch;
        Boolean bool2 = this.isContextualDiscoveryWidgetShown;
        h hVar = this.selectedBrowsableOption;
        String str6 = this.widgetPaginationState;
        StringBuilder sbW = w.w("InstamartSearchResultRequestData(query=", str, ", pageType=", str2, ", searchResultsOffset=");
        sbW.append(num);
        sbW.append(", facets=");
        sbW.append(list);
        sbW.append(", preSearchTag=");
        k.A(sbW, bool, ", sortKey=", str3, ", selectedSuggestionMetadata=");
        sbW.append(str4);
        sbW.append(", augmentationContext=");
        sbW.append(aVar);
        sbW.append(", contextualSearchMetadata=");
        androidx.compose.ui.unit.a.y(sbW, str5, ", applyIntelligentSearch=", i2, ", isContextualDiscoveryWidgetShown=");
        sbW.append(bool2);
        sbW.append(", selectedBrowsableOption=");
        sbW.append(hVar);
        sbW.append(", widgetPaginationState=");
        return l.v(sbW, str6, ")");
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.request.srp.e$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return a.INSTANCE;
        }

        private Companion() {
        }
    }

    public e(String str, String str2, Integer num, ArrayList arrayList, Boolean bool, String str3, String str4, in.swiggy.android.tejas.feature.search.request.srp.a aVar, String str5, int i2, Boolean bool2, h hVar, String str6) {
        this.query = str;
        this.pageType = str2;
        this.searchResultsOffset = num;
        this.facets = arrayList;
        this.preSearchTag = bool;
        this.sortKey = str3;
        this.selectedSuggestionMetadata = str4;
        this.augmentationContext = aVar;
        this.contextualSearchMetadata = str5;
        this.applyIntelligentSearch = i2;
        this.isContextualDiscoveryWidgetShown = bool2;
        this.selectedBrowsableOption = hVar;
        this.widgetPaginationState = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ e(String str, String str2, String str3, Integer num) {
        Boolean bool = Boolean.FALSE;
        this(str, str2, num, null, bool, "", str3, null, null, 0, bool, null, null);
    }
}

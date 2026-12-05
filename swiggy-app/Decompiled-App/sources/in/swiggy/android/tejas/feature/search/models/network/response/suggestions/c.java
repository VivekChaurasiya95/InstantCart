package in.swiggy.android.tejas.feature.search.models.network.response.suggestions;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0004ABCDR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0004\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR$\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0004\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR$\u0010!\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0004\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR$\u0010$\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0004\u001a\u0004\b%\u0010\u0006\"\u0004\b&\u0010\bR$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010/\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00106\u001a\u0002058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\u001c\u0010=\u001a\u0004\u0018\u00010<8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006E"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getText", "setText", "highlightedText", "getHighlightedText", "setHighlightedText", APIConstants.PAYMENT_API_META_DATA, "getMetaData", "setMetaData", "tagToDisplay", "getTagToDisplay", "setTagToDisplay", "tagToDisplayColor", "getTagToDisplayColor", "setTagToDisplayColor", "category", "getCategory", "setCategory", "categoryColor", "getCategoryColor", "setCategoryColor", "subCategory", "getSubCategory", "setSubCategory", "subCategoryColor", "getSubCategoryColor", "setSubCategoryColor", "cloudinaryId", "getCloudinaryId", "setCloudinaryId", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$b;", "communication", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$b;", "getCommunication", "()Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$b;", "setCommunication", "(Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$b;)V", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$c;", "orderability", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$c;", "getOrderability", "()Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$c;", "setOrderability", "(Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$c;)V", "", "disabled", "Z", "getDisabled", "()Z", "setDisabled", "(Z)V", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "b", "c", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName("type")
    private String type = null;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text = null;

    @SerializedName("highlightedText")
    private String highlightedText = null;

    @SerializedName("metadata")
    private String metaData = null;

    @SerializedName("tagToDisplay")
    private String tagToDisplay = null;

    @SerializedName("tagToDisplayColor")
    private String tagToDisplayColor = null;

    @SerializedName("category")
    private String category = null;

    @SerializedName("categoryColor")
    private String categoryColor = null;

    @SerializedName("subCategory")
    private String subCategory = null;

    @SerializedName("subCategoryColor")
    private String subCategoryColor = null;

    @SerializedName("cloudinaryId")
    private String cloudinaryId = null;

    @SerializedName("communication")
    private b communication = null;

    @SerializedName("orderability")
    private C0122c orderability = null;

    @SerializedName("disabled")
    private boolean disabled = false;

    @SerializedName("cta")
    private final CTA cta = null;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$a;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "type", "getType", "link", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class a {

        @SerializedName("link")
        private final String link;

        @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
        private final String text;

        @SerializedName("type")
        @NotNull
        private final String type;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.type, aVar.type) && Intrinsics.e(this.link, aVar.link);
        }

        public final int hashCode() {
            String str = this.text;
            int iB = w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.type);
            String str2 = this.link;
            return iB + (str2 != null ? str2.hashCode() : 0);
        }

        public final String toString() {
            String str = this.text;
            String str2 = this.type;
            return l.v(w.w("Cta(text=", str, ", type=", str2, ", link="), this.link, ")");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$b;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "textColor", "getTextColor", "iconId", "getIconId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class b {

        @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
        private final String text = null;

        @SerializedName("textColor")
        private final String textColor = null;

        @SerializedName("iconId")
        private final String iconId = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.e(this.text, bVar.text) && Intrinsics.e(this.textColor, bVar.textColor) && Intrinsics.e(this.iconId, bVar.iconId);
        }

        public final int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textColor;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.iconId;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            String str = this.text;
            String str2 = this.textColor;
            return l.v(w.w("SuggestionCommunication(text=", str, ", textColor=", str2, ", iconId="), this.iconId, ")");
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c$c, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$c;", "", "", "serviceability", "Z", "getServiceability", "()Z", "availability", "getAvailability", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$d;", "sla", "Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$d;", "getSla", "()Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$d;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class C0122c {

        @SerializedName("serviceability")
        private final boolean serviceability = false;

        @SerializedName("availability")
        private final boolean availability = false;

        @SerializedName("sla")
        private final d sla = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0122c)) {
                return false;
            }
            C0122c c0122c = (C0122c) obj;
            return this.serviceability == c0122c.serviceability && this.availability == c0122c.availability && Intrinsics.e(this.sla, c0122c.sla);
        }

        public final int hashCode() {
            int iC = w.c(Boolean.hashCode(this.serviceability) * 31, 31, this.availability);
            d dVar = this.sla;
            return iC + (dVar == null ? 0 : dVar.hashCode());
        }

        public final String toString() {
            boolean z = this.serviceability;
            boolean z2 = this.availability;
            d dVar = this.sla;
            StringBuilder sbQ = x0.q("SuggestionOrderability(serviceability=", ", availability=", ", sla=", z, z2);
            sbQ.append(dVar);
            sbQ.append(")");
            return sbQ.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/search/models/network/response/suggestions/c$d;", "", "", "deliveryTime", "Ljava/lang/Integer;", "getDeliveryTime", "()Ljava/lang/Integer;", "", "lastMileDistance", "Ljava/lang/Double;", "getLastMileDistance", "()Ljava/lang/Double;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class d {

        @SerializedName("deliveryTime")
        private final Integer deliveryTime = null;

        @SerializedName("lastMileDistance")
        private final Double lastMileDistance = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.e(this.deliveryTime, dVar.deliveryTime) && Intrinsics.e(this.lastMileDistance, dVar.lastMileDistance);
        }

        public final int hashCode() {
            Integer num = this.deliveryTime;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Double d2 = this.lastMileDistance;
            return iHashCode + (d2 != null ? d2.hashCode() : 0);
        }

        public final String toString() {
            return "SuggestionOrderabilitySLA(deliveryTime=" + this.deliveryTime + ", lastMileDistance=" + this.lastMileDistance + ")";
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.type, cVar.type) && Intrinsics.e(this.text, cVar.text) && Intrinsics.e(this.highlightedText, cVar.highlightedText) && Intrinsics.e(this.metaData, cVar.metaData) && Intrinsics.e(this.tagToDisplay, cVar.tagToDisplay) && Intrinsics.e(this.tagToDisplayColor, cVar.tagToDisplayColor) && Intrinsics.e(this.category, cVar.category) && Intrinsics.e(this.categoryColor, cVar.categoryColor) && Intrinsics.e(this.subCategory, cVar.subCategory) && Intrinsics.e(this.subCategoryColor, cVar.subCategoryColor) && Intrinsics.e(this.cloudinaryId, cVar.cloudinaryId) && Intrinsics.e(this.communication, cVar.communication) && Intrinsics.e(this.orderability, cVar.orderability) && this.disabled == cVar.disabled && Intrinsics.e(this.cta, cVar.cta);
    }

    public final int hashCode() {
        String str = this.type;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.highlightedText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.metaData;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.tagToDisplay;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tagToDisplayColor;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.category;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.categoryColor;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.subCategory;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.subCategoryColor;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cloudinaryId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        b bVar = this.communication;
        int iHashCode12 = (iHashCode11 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        C0122c c0122c = this.orderability;
        int iC = w.c((iHashCode12 + (c0122c == null ? 0 : c0122c.hashCode())) * 31, 31, this.disabled);
        CTA cta = this.cta;
        return iC + (cta != null ? cta.hashCode() : 0);
    }

    public final String toString() {
        String str = this.type;
        String str2 = this.text;
        String str3 = this.highlightedText;
        String str4 = this.metaData;
        String str5 = this.tagToDisplay;
        String str6 = this.tagToDisplayColor;
        String str7 = this.category;
        String str8 = this.categoryColor;
        String str9 = this.subCategory;
        String str10 = this.subCategoryColor;
        String str11 = this.cloudinaryId;
        b bVar = this.communication;
        C0122c c0122c = this.orderability;
        boolean z = this.disabled;
        CTA cta = this.cta;
        StringBuilder sbW = w.w("SearchSuggestionResponseItem(type=", str, ", text=", str2, ", highlightedText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", metaData=", str4, ", tagToDisplay=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", tagToDisplayColor=", str6, ", category=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", categoryColor=", str8, ", subCategory=");
        androidx.compose.ui.unit.a.z(sbW, str9, ", subCategoryColor=", str10, ", cloudinaryId=");
        sbW.append(str11);
        sbW.append(", communication=");
        sbW.append(bVar);
        sbW.append(", orderability=");
        sbW.append(c0122c);
        sbW.append(", disabled=");
        sbW.append(z);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(")");
        return sbW.toString();
    }
}

package in.swiggy.android.tejas.im.featuredproducts.data;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.im.featuredproducts.b;
import in.swiggy.android.tejas.im.featuredproducts.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0005\u001a\u0004\b\u001b\u0010\u0007R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u000f\u001a\u0004\b\"\u0010\u0011R\u001c\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006("}, d2 = {"Lin/swiggy/android/tejas/im/featuredproducts/data/a;", "", "", "Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;", FirebaseAnalytics.Param.ITEMS, "Ljava/util/List;", "e", "()Ljava/util/List;", "Lin/swiggy/android/tejas/im/featuredproducts/b;", "header", "Lin/swiggy/android/tejas/im/featuredproducts/b;", "c", "()Lin/swiggy/android/tejas/im/featuredproducts/b;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "i", "()Ljava/lang/String;", "subText", "h", "Lin/swiggy/android/tejas/im/featuredproducts/a;", "styling", "Lin/swiggy/android/tejas/im/featuredproducts/a;", "g", "()Lin/swiggy/android/tejas/im/featuredproducts/a;", "Lin/swiggy/android/tejas/im/featuredproducts/c;", "highlights", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "b", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "loaderText", "f", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsData", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "a", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("analytics")
    private final AnalyticsData analyticsData;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("header")
    @NotNull
    private final b header;

    @SerializedName("highlights")
    @NotNull
    private final List<c> highlights;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private final List<IMProductWithAnalytics> items;

    @SerializedName("loaderText")
    private final String loaderText;

    @SerializedName("styling")
    @NotNull
    private final in.swiggy.android.tejas.im.featuredproducts.a styling;

    @SerializedName("subText")
    @NotNull
    private final String subText;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    public a(ArrayList arrayList, b bVar, String str, String str2, in.swiggy.android.tejas.im.featuredproducts.a aVar, ArrayList arrayList2, CTA cta, String str3, AnalyticsData analyticsData) {
        str.getClass();
        str2.getClass();
        this.items = arrayList;
        this.header = bVar;
        this.text = str;
        this.subText = str2;
        this.styling = aVar;
        this.highlights = arrayList2;
        this.cta = cta;
        this.loaderText = str3;
        this.analyticsData = analyticsData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final AnalyticsData getAnalyticsData() {
        return this.analyticsData;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final b getHeader() {
        return this.header;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getHighlights() {
        return this.highlights;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getItems() {
        return this.items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.items, aVar.items) && Intrinsics.e(this.header, aVar.header) && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.subText, aVar.subText) && Intrinsics.e(this.styling, aVar.styling) && Intrinsics.e(this.highlights, aVar.highlights) && Intrinsics.e(this.cta, aVar.cta) && Intrinsics.e(this.loaderText, aVar.loaderText) && Intrinsics.e(this.analyticsData, aVar.analyticsData);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final in.swiggy.android.tejas.im.featuredproducts.a getStyling() {
        return this.styling;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSubText() {
        return this.subText;
    }

    public final int hashCode() {
        List<IMProductWithAnalytics> list = this.items;
        int iD = l.d((this.styling.hashCode() + w.b(w.b((this.header.hashCode() + ((list == null ? 0 : list.hashCode()) * 31)) * 31, 31, this.text), 31, this.subText)) * 31, 31, this.highlights);
        CTA cta = this.cta;
        int iHashCode = (iD + (cta == null ? 0 : cta.hashCode())) * 31;
        String str = this.loaderText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsData;
        return iHashCode2 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final String toString() {
        List<IMProductWithAnalytics> list = this.items;
        b bVar = this.header;
        String str = this.text;
        String str2 = this.subText;
        in.swiggy.android.tejas.im.featuredproducts.a aVar = this.styling;
        List<c> list2 = this.highlights;
        CTA cta = this.cta;
        String str3 = this.loaderText;
        AnalyticsData analyticsData = this.analyticsData;
        StringBuilder sb = new StringBuilder("FeaturedProducts(items=");
        sb.append(list);
        sb.append(", header=");
        sb.append(bVar);
        sb.append(", text=");
        androidx.compose.ui.unit.a.z(sb, str, ", subText=", str2, ", styling=");
        sb.append(aVar);
        sb.append(", highlights=");
        sb.append(list2);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", loaderText=");
        sb.append(str3);
        sb.append(", analyticsData=");
        return x0.m(sb, analyticsData, ")");
    }
}

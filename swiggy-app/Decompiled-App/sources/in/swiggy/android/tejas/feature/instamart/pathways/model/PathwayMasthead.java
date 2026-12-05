package in.swiggy.android.tejas.feature.instamart.pathways.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListType;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.CardListViewType;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00100\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u00104\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b4\u0010\u0018\u001a\u0004\b5\u0010\u001a¨\u00066"}, d2 = {"Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayMasthead;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListType;", "cardListType", "Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListType;", "getCardListType", "()Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListType;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "themeType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/listing/grid/model/ThemeType;", "", "aspectRatio", "F", "getAspectRatio", "()F", "", "showBottomRoundedCorners", "Z", "getShowBottomRoundedCorners", "()Z", "", "accountIcon", "Ljava/lang/String;", "getAccountIcon", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "widgetMargin", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "getWidgetMargin", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/WidgetMargin;", "", "widgetIds", "Ljava/util/List;", "getWidgetIds", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b;", "backgroundConfig", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b;", "c", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b;", "", "childWidgetsDirection", "I", "getChildWidgetsDirection", "()I", "Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListViewType;", "cardListViewType", "Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListViewType;", "getCardListViewType", "()Lin/swiggy/android/tejas/feature/listing/clusterwidget/datamodel/CardListViewType;", "backgroundColor", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PathwayMasthead implements Serializable {

    @NotNull
    private final String accountIcon;
    private final float aspectRatio;
    private final String backgroundColor;
    private final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b backgroundConfig;

    @NotNull
    private final CardListType cardListType;

    @NotNull
    private final CardListViewType cardListViewType;
    private final int childWidgetsDirection;
    private final boolean showBottomRoundedCorners;

    @NotNull
    private final ThemeType themeType;

    @NotNull
    private final List<String> widgetIds;

    @NotNull
    private final WidgetMargin widgetMargin;

    public PathwayMasthead(CardListType cardListType, ThemeType themeType, float f2, boolean z, String str, WidgetMargin widgetMargin, List list, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar, int i2, CardListViewType cardListViewType, String str2) {
        cardListType.getClass();
        themeType.getClass();
        str.getClass();
        list.getClass();
        cardListViewType.getClass();
        this.cardListType = cardListType;
        this.themeType = themeType;
        this.aspectRatio = f2;
        this.showBottomRoundedCorners = z;
        this.accountIcon = str;
        this.widgetMargin = widgetMargin;
        this.widgetIds = list;
        this.backgroundConfig = bVar;
        this.childWidgetsDirection = i2;
        this.cardListViewType = cardListViewType;
        this.backgroundColor = str2;
    }

    public static PathwayMasthead a(PathwayMasthead pathwayMasthead, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b) {
        CardListType cardListType = pathwayMasthead.cardListType;
        ThemeType themeType = pathwayMasthead.themeType;
        float f2 = pathwayMasthead.aspectRatio;
        boolean z = pathwayMasthead.showBottomRoundedCorners;
        String str = pathwayMasthead.accountIcon;
        WidgetMargin widgetMargin = pathwayMasthead.widgetMargin;
        List<String> list = pathwayMasthead.widgetIds;
        int i2 = pathwayMasthead.childWidgetsDirection;
        CardListViewType cardListViewType = pathwayMasthead.cardListViewType;
        String str2 = pathwayMasthead.backgroundColor;
        cardListType.getClass();
        themeType.getClass();
        str.getClass();
        widgetMargin.getClass();
        list.getClass();
        cardListViewType.getClass();
        return new PathwayMasthead(cardListType, themeType, f2, z, str, widgetMargin, list, c0105b, i2, cardListViewType, str2);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b getBackgroundConfig() {
        return this.backgroundConfig;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ThemeType getThemeType() {
        return this.themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathwayMasthead)) {
            return false;
        }
        PathwayMasthead pathwayMasthead = (PathwayMasthead) obj;
        return this.cardListType == pathwayMasthead.cardListType && this.themeType == pathwayMasthead.themeType && Float.compare(this.aspectRatio, pathwayMasthead.aspectRatio) == 0 && this.showBottomRoundedCorners == pathwayMasthead.showBottomRoundedCorners && Intrinsics.e(this.accountIcon, pathwayMasthead.accountIcon) && Intrinsics.e(this.widgetMargin, pathwayMasthead.widgetMargin) && Intrinsics.e(this.widgetIds, pathwayMasthead.widgetIds) && Intrinsics.e(this.backgroundConfig, pathwayMasthead.backgroundConfig) && this.childWidgetsDirection == pathwayMasthead.childWidgetsDirection && this.cardListViewType == pathwayMasthead.cardListViewType && Intrinsics.e(this.backgroundColor, pathwayMasthead.backgroundColor);
    }

    public final int hashCode() {
        int iD = l.d((this.widgetMargin.hashCode() + w.b(w.c(a1.c(this.aspectRatio, (this.themeType.hashCode() + (this.cardListType.hashCode() * 31)) * 31, 31), 31, this.showBottomRoundedCorners), 31, this.accountIcon)) * 31, 31, this.widgetIds);
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = this.backgroundConfig;
        int iHashCode = (this.cardListViewType.hashCode() + l.b(this.childWidgetsDirection, (iD + (bVar == null ? 0 : bVar.hashCode())) * 31, 31)) * 31;
        String str = this.backgroundColor;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        CardListType cardListType = this.cardListType;
        ThemeType themeType = this.themeType;
        float f2 = this.aspectRatio;
        boolean z = this.showBottomRoundedCorners;
        String str = this.accountIcon;
        WidgetMargin widgetMargin = this.widgetMargin;
        List<String> list = this.widgetIds;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b bVar = this.backgroundConfig;
        int i2 = this.childWidgetsDirection;
        CardListViewType cardListViewType = this.cardListViewType;
        String str2 = this.backgroundColor;
        StringBuilder sb = new StringBuilder("PathwayMasthead(cardListType=");
        sb.append(cardListType);
        sb.append(", themeType=");
        sb.append(themeType);
        sb.append(", aspectRatio=");
        k.z(sb, f2, ", showBottomRoundedCorners=", z, ", accountIcon=");
        sb.append(str);
        sb.append(", widgetMargin=");
        sb.append(widgetMargin);
        sb.append(", widgetIds=");
        sb.append(list);
        sb.append(", backgroundConfig=");
        sb.append(bVar);
        sb.append(", childWidgetsDirection=");
        sb.append(i2);
        sb.append(", cardListViewType=");
        sb.append(cardListViewType);
        sb.append(", backgroundColor=");
        return l.v(sb, str2, ")");
    }
}

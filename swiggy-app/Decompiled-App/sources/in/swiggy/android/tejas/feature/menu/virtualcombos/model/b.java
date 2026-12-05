package in.swiggy.android.tejas.feature.menu.virtualcombos.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.presentation.food.v2.CategoryType;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0004\u001a\u0004\b\u001c\u0010\u0006¨\u0006\u001d"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/virtualcombos/model/b;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "subTitle", "c", "", "outSidePanel", "Z", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "headerStyling", "Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "a", "()Lin/swiggy/android/tejas/commons/listing/grid/model/HeaderStyling;", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "categoryStyle", "Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "getCategoryStyle", "()Lin/swiggy/android/tejas/commons/feature/listing/dish/model/CategoryStyle;", "Lcom/swiggy/presentation/food/v2/CategoryType;", "categoryType", "Lcom/swiggy/presentation/food/v2/CategoryType;", "getCategoryType", "()Lcom/swiggy/presentation/food/v2/CategoryType;", "scrollIdentifier", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("category_style")
    private final CategoryStyle categoryStyle;

    @SerializedName("category_type")
    private final CategoryType categoryType;

    @SerializedName("header_styling")
    private final HeaderStyling headerStyling;

    @SerializedName("out_side_panel")
    private final boolean outSidePanel;

    @SerializedName("scroll_identifier")
    private final String scrollIdentifier;

    @SerializedName("sub_title")
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    public b(String str, String str2, boolean z, HeaderStyling headerStyling, CategoryStyle categoryStyle, String str3) {
        str.getClass();
        this.title = str;
        this.subTitle = str2;
        this.outSidePanel = z;
        this.headerStyling = headerStyling;
        this.categoryStyle = categoryStyle;
        this.categoryType = null;
        this.scrollIdentifier = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final HeaderStyling getHeaderStyling() {
        return this.headerStyling;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getScrollIdentifier() {
        return this.scrollIdentifier;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.title, bVar.title) && Intrinsics.e(this.subTitle, bVar.subTitle) && this.outSidePanel == bVar.outSidePanel && Intrinsics.e(this.headerStyling, bVar.headerStyling) && Intrinsics.e(this.categoryStyle, bVar.categoryStyle) && Intrinsics.e(this.categoryType, bVar.categoryType) && Intrinsics.e(this.scrollIdentifier, bVar.scrollIdentifier);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        int iC = w.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.outSidePanel);
        HeaderStyling headerStyling = this.headerStyling;
        int iHashCode2 = (iC + (headerStyling == null ? 0 : headerStyling.hashCode())) * 31;
        CategoryStyle categoryStyle = this.categoryStyle;
        int iHashCode3 = (iHashCode2 + (categoryStyle == null ? 0 : categoryStyle.hashCode())) * 31;
        CategoryType categoryType = this.categoryType;
        int iHashCode4 = (iHashCode3 + (categoryType == null ? 0 : categoryType.hashCode())) * 31;
        String str2 = this.scrollIdentifier;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        boolean z = this.outSidePanel;
        HeaderStyling headerStyling = this.headerStyling;
        CategoryStyle categoryStyle = this.categoryStyle;
        CategoryType categoryType = this.categoryType;
        String str3 = this.scrollIdentifier;
        StringBuilder sbW = w.w("MenuCombosHeaderItem(title=", str, ", subTitle=", str2, ", outSidePanel=");
        sbW.append(z);
        sbW.append(", headerStyling=");
        sbW.append(headerStyling);
        sbW.append(", categoryStyle=");
        sbW.append(categoryStyle);
        sbW.append(", categoryType=");
        sbW.append(categoryType);
        sbW.append(", scrollIdentifier=");
        return l.v(sbW, str3, ")");
    }
}

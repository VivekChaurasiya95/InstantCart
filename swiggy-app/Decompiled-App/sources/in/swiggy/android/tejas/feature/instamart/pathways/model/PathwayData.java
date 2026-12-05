package in.swiggy.android.tejas.feature.instamart.pathways.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010$\u001a\u00020#8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u0004\u001a\u0004\b.\u0010\u0006R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u001c\u00107\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayData;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "k", "()Ljava/lang/String;", "unSelectedAssetId", "l", "selectedAssetId", "h", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "assetMediaType", "Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "b", "()Lin/swiggy/android/tejas/commons/feature/home/transformers/discovery/configs/CreativeType;", "selectedPlaceholderImageId", "getSelectedPlaceholderImageId", "unSelectedPlaceholderImageId", "getUnSelectedPlaceholderImageId", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "selectedBackground", "Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "getSelectedBackground", "()Lin/swiggy/android/tejas/commons/feature/listing/clusterwidget/datamodel/b$b;", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayItemColor;", "colorAttributes", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayItemColor;", "e", "()Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayItemColor;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "f", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayBackgroundScrollMasthead;", "backgroundScrollMasthead", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayBackgroundScrollMasthead;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayBackgroundScrollMasthead;", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayMasthead;", "backgroundMasthead", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayMasthead;", "c", "()Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayMasthead;", "selectedPathwayColor", "i", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayAsset;", "selectedAsset", "Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayAsset;", "g", "()Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayAsset;", "unselectedAsset", "m", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/l;", "themeDrop", "Lin/swiggy/android/tejas/feature/home/model/pageconfig/l;", "j", "()Lin/swiggy/android/tejas/feature/home/model/pageconfig/l;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PathwayData implements Serializable {

    @SerializedName("assetMediaType")
    @NotNull
    private final CreativeType assetMediaType;

    @SerializedName("backgroundScrollMasthead")
    private final PathwayMasthead backgroundMasthead;

    @SerializedName("backgroundScrollMasthead")
    @NotNull
    private final PathwayBackgroundScrollMasthead backgroundScrollMasthead;

    @SerializedName("colorAttributes")
    @NotNull
    private final PathwayItemColor colorAttributes;

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("selectedAsset")
    private final PathwayAsset selectedAsset;

    @SerializedName("selectedAssetId")
    @NotNull
    private final String selectedAssetId;

    @SerializedName("selectedPlaceholderImageId")
    @NotNull
    private final in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b selectedBackground;

    @SerializedName("selectedPathwayColor")
    private final String selectedPathwayColor;

    @SerializedName("selectedPlaceholderImageId")
    @NotNull
    private final String selectedPlaceholderImageId;

    @SerializedName("themeDrop")
    private final l themeDrop;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("unSelectedAssetId")
    @NotNull
    private final String unSelectedAssetId;

    @SerializedName("unSelectedPlaceholderImageId")
    @NotNull
    private final String unSelectedPlaceholderImageId;

    @SerializedName("unselectedAsset")
    private final PathwayAsset unselectedAsset;

    public PathwayData(String str, String str2, String str3, CreativeType creativeType, String str4, String str5, in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b, PathwayItemColor pathwayItemColor, CTA cta, PathwayBackgroundScrollMasthead pathwayBackgroundScrollMasthead, PathwayMasthead pathwayMasthead, String str6, PathwayAsset pathwayAsset, PathwayAsset pathwayAsset2, l lVar) {
        creativeType.getClass();
        this.title = str;
        this.unSelectedAssetId = str2;
        this.selectedAssetId = str3;
        this.assetMediaType = creativeType;
        this.selectedPlaceholderImageId = str4;
        this.unSelectedPlaceholderImageId = str5;
        this.selectedBackground = c0105b;
        this.colorAttributes = pathwayItemColor;
        this.cta = cta;
        this.backgroundScrollMasthead = pathwayBackgroundScrollMasthead;
        this.backgroundMasthead = pathwayMasthead;
        this.selectedPathwayColor = str6;
        this.selectedAsset = pathwayAsset;
        this.unselectedAsset = pathwayAsset2;
        this.themeDrop = lVar;
    }

    public static PathwayData a(PathwayData pathwayData, PathwayMasthead pathwayMasthead) {
        String str = pathwayData.title;
        String str2 = pathwayData.unSelectedAssetId;
        String str3 = pathwayData.selectedAssetId;
        CreativeType creativeType = pathwayData.assetMediaType;
        String str4 = pathwayData.selectedPlaceholderImageId;
        String str5 = pathwayData.unSelectedPlaceholderImageId;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = pathwayData.selectedBackground;
        PathwayItemColor pathwayItemColor = pathwayData.colorAttributes;
        CTA cta = pathwayData.cta;
        PathwayBackgroundScrollMasthead pathwayBackgroundScrollMasthead = pathwayData.backgroundScrollMasthead;
        String str6 = pathwayData.selectedPathwayColor;
        PathwayAsset pathwayAsset = pathwayData.selectedAsset;
        PathwayAsset pathwayAsset2 = pathwayData.unselectedAsset;
        l lVar = pathwayData.themeDrop;
        str.getClass();
        str2.getClass();
        str3.getClass();
        creativeType.getClass();
        str4.getClass();
        str5.getClass();
        c0105b.getClass();
        pathwayItemColor.getClass();
        pathwayBackgroundScrollMasthead.getClass();
        return new PathwayData(str, str2, str3, creativeType, str4, str5, c0105b, pathwayItemColor, cta, pathwayBackgroundScrollMasthead, pathwayMasthead, str6, pathwayAsset, pathwayAsset2, lVar);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CreativeType getAssetMediaType() {
        return this.assetMediaType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PathwayMasthead getBackgroundMasthead() {
        return this.backgroundMasthead;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final PathwayBackgroundScrollMasthead getBackgroundScrollMasthead() {
        return this.backgroundScrollMasthead;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final PathwayItemColor getColorAttributes() {
        return this.colorAttributes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathwayData)) {
            return false;
        }
        PathwayData pathwayData = (PathwayData) obj;
        return Intrinsics.e(this.title, pathwayData.title) && Intrinsics.e(this.unSelectedAssetId, pathwayData.unSelectedAssetId) && Intrinsics.e(this.selectedAssetId, pathwayData.selectedAssetId) && this.assetMediaType == pathwayData.assetMediaType && Intrinsics.e(this.selectedPlaceholderImageId, pathwayData.selectedPlaceholderImageId) && Intrinsics.e(this.unSelectedPlaceholderImageId, pathwayData.unSelectedPlaceholderImageId) && Intrinsics.e(this.selectedBackground, pathwayData.selectedBackground) && Intrinsics.e(this.colorAttributes, pathwayData.colorAttributes) && Intrinsics.e(this.cta, pathwayData.cta) && Intrinsics.e(this.backgroundScrollMasthead, pathwayData.backgroundScrollMasthead) && Intrinsics.e(this.backgroundMasthead, pathwayData.backgroundMasthead) && Intrinsics.e(this.selectedPathwayColor, pathwayData.selectedPathwayColor) && Intrinsics.e(this.selectedAsset, pathwayData.selectedAsset) && Intrinsics.e(this.unselectedAsset, pathwayData.unselectedAsset) && Intrinsics.e(this.themeDrop, pathwayData.themeDrop);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final PathwayAsset getSelectedAsset() {
        return this.selectedAsset;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSelectedAssetId() {
        return this.selectedAssetId;
    }

    public final int hashCode() {
        int iHashCode = (this.colorAttributes.hashCode() + ((this.selectedBackground.hashCode() + w.b(w.b((this.assetMediaType.hashCode() + w.b(w.b(this.title.hashCode() * 31, 31, this.unSelectedAssetId), 31, this.selectedAssetId)) * 31, 31, this.selectedPlaceholderImageId), 31, this.unSelectedPlaceholderImageId)) * 31)) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (this.backgroundScrollMasthead.hashCode() + ((iHashCode + (cta == null ? 0 : cta.hashCode())) * 31)) * 31;
        PathwayMasthead pathwayMasthead = this.backgroundMasthead;
        int iHashCode3 = (iHashCode2 + (pathwayMasthead == null ? 0 : pathwayMasthead.hashCode())) * 31;
        String str = this.selectedPathwayColor;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        PathwayAsset pathwayAsset = this.selectedAsset;
        int iHashCode5 = (iHashCode4 + (pathwayAsset == null ? 0 : pathwayAsset.hashCode())) * 31;
        PathwayAsset pathwayAsset2 = this.unselectedAsset;
        int iHashCode6 = (iHashCode5 + (pathwayAsset2 == null ? 0 : pathwayAsset2.hashCode())) * 31;
        l lVar = this.themeDrop;
        return iHashCode6 + (lVar != null ? lVar.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSelectedPathwayColor() {
        return this.selectedPathwayColor;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final l getThemeDrop() {
        return this.themeDrop;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getUnSelectedAssetId() {
        return this.unSelectedAssetId;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final PathwayAsset getUnselectedAsset() {
        return this.unselectedAsset;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.unSelectedAssetId;
        String str3 = this.selectedAssetId;
        CreativeType creativeType = this.assetMediaType;
        String str4 = this.selectedPlaceholderImageId;
        String str5 = this.unSelectedPlaceholderImageId;
        in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b.C0105b c0105b = this.selectedBackground;
        PathwayItemColor pathwayItemColor = this.colorAttributes;
        CTA cta = this.cta;
        PathwayBackgroundScrollMasthead pathwayBackgroundScrollMasthead = this.backgroundScrollMasthead;
        PathwayMasthead pathwayMasthead = this.backgroundMasthead;
        String str6 = this.selectedPathwayColor;
        PathwayAsset pathwayAsset = this.selectedAsset;
        PathwayAsset pathwayAsset2 = this.unselectedAsset;
        l lVar = this.themeDrop;
        StringBuilder sbW = w.w("PathwayData(title=", str, ", unSelectedAssetId=", str2, ", selectedAssetId=");
        sbW.append(str3);
        sbW.append(", assetMediaType=");
        sbW.append(creativeType);
        sbW.append(", selectedPlaceholderImageId=");
        androidx.compose.ui.unit.a.z(sbW, str4, ", unSelectedPlaceholderImageId=", str5, ", selectedBackground=");
        sbW.append(c0105b);
        sbW.append(", colorAttributes=");
        sbW.append(pathwayItemColor);
        sbW.append(", cta=");
        sbW.append(cta);
        sbW.append(", backgroundScrollMasthead=");
        sbW.append(pathwayBackgroundScrollMasthead);
        sbW.append(", backgroundMasthead=");
        sbW.append(pathwayMasthead);
        sbW.append(", selectedPathwayColor=");
        sbW.append(str6);
        sbW.append(", selectedAsset=");
        sbW.append(pathwayAsset);
        sbW.append(", unselectedAsset=");
        sbW.append(pathwayAsset2);
        sbW.append(", themeDrop=");
        sbW.append(lVar);
        sbW.append(")");
        return sbW.toString();
    }
}

package in.swiggy.android.tejas.commons.feature.dineout.menu.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.restaurant.detail.model.MediaCardData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003Jm\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/menu/model/MenuImages;", "", EntityTileTextContainer.TITLE, "", "mediaCards", "", "Lin/swiggy/android/tejas/commons/feature/dineout/restaurant/detail/model/MediaCardData;", "bgImage", "analyticsInfo", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", CollectionLinkProcessor.THEME, "widgetTheme", "Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "menuImagesContainerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "searchCta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;Ljava/lang/String;Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getTitle", "()Ljava/lang/String;", "getMediaCards", "()Ljava/util/List;", "getBgImage", "getAnalyticsInfo", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "getTheme", "getWidgetTheme", "()Lin/swiggy/android/tejas/commons/listing/grid/model/WidgetTheme;", "getMenuImagesContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getSearchCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuImages {
    private final AnalyticsData analyticsInfo;
    private final String bgImage;

    @NotNull
    private final List<MediaCardData> mediaCards;
    private final ContainerStyleV2 menuImagesContainerStyle;
    private final CTA searchCta;
    private final String theme;
    private final String title;
    private final WidgetTheme widgetTheme;

    public MenuImages(String str, @NotNull List<MediaCardData> list, String str2, AnalyticsData analyticsData, String str3, WidgetTheme widgetTheme, ContainerStyleV2 containerStyleV2, CTA cta) {
        list.getClass();
        this.title = str;
        this.mediaCards = list;
        this.bgImage = str2;
        this.analyticsInfo = analyticsData;
        this.theme = str3;
        this.widgetTheme = widgetTheme;
        this.menuImagesContainerStyle = containerStyleV2;
        this.searchCta = cta;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MenuImages copy$default(MenuImages menuImages, String str, List list, String str2, AnalyticsData analyticsData, String str3, WidgetTheme widgetTheme, ContainerStyleV2 containerStyleV2, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = menuImages.title;
        }
        if ((i2 & 2) != 0) {
            list = menuImages.mediaCards;
        }
        if ((i2 & 4) != 0) {
            str2 = menuImages.bgImage;
        }
        if ((i2 & 8) != 0) {
            analyticsData = menuImages.analyticsInfo;
        }
        if ((i2 & 16) != 0) {
            str3 = menuImages.theme;
        }
        if ((i2 & 32) != 0) {
            widgetTheme = menuImages.widgetTheme;
        }
        if ((i2 & 64) != 0) {
            containerStyleV2 = menuImages.menuImagesContainerStyle;
        }
        if ((i2 & 128) != 0) {
            cta = menuImages.searchCta;
        }
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        CTA cta2 = cta;
        String str4 = str3;
        WidgetTheme widgetTheme2 = widgetTheme;
        return menuImages.copy(str, list, str2, analyticsData, str4, widgetTheme2, containerStyleV3, cta2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<MediaCardData> component2() {
        return this.mediaCards;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBgImage() {
        return this.bgImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTheme() {
        return this.theme;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final ContainerStyleV2 getMenuImagesContainerStyle() {
        return this.menuImagesContainerStyle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final CTA getSearchCta() {
        return this.searchCta;
    }

    @NotNull
    public final MenuImages copy(String title, @NotNull List<MediaCardData> mediaCards, String bgImage, AnalyticsData analyticsInfo, String theme, WidgetTheme widgetTheme, ContainerStyleV2 menuImagesContainerStyle, CTA searchCta) {
        mediaCards.getClass();
        return new MenuImages(title, mediaCards, bgImage, analyticsInfo, theme, widgetTheme, menuImagesContainerStyle, searchCta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MenuImages)) {
            return false;
        }
        MenuImages menuImages = (MenuImages) other;
        return Intrinsics.e(this.title, menuImages.title) && Intrinsics.e(this.mediaCards, menuImages.mediaCards) && Intrinsics.e(this.bgImage, menuImages.bgImage) && Intrinsics.e(this.analyticsInfo, menuImages.analyticsInfo) && Intrinsics.e(this.theme, menuImages.theme) && Intrinsics.e(this.widgetTheme, menuImages.widgetTheme) && Intrinsics.e(this.menuImagesContainerStyle, menuImages.menuImagesContainerStyle) && Intrinsics.e(this.searchCta, menuImages.searchCta);
    }

    public final AnalyticsData getAnalyticsInfo() {
        return this.analyticsInfo;
    }

    public final String getBgImage() {
        return this.bgImage;
    }

    @NotNull
    public final List<MediaCardData> getMediaCards() {
        return this.mediaCards;
    }

    public final ContainerStyleV2 getMenuImagesContainerStyle() {
        return this.menuImagesContainerStyle;
    }

    public final CTA getSearchCta() {
        return this.searchCta;
    }

    public final String getTheme() {
        return this.theme;
    }

    public final String getTitle() {
        return this.title;
    }

    public final WidgetTheme getWidgetTheme() {
        return this.widgetTheme;
    }

    public int hashCode() {
        String str = this.title;
        int iD = l.d((str == null ? 0 : str.hashCode()) * 31, 31, this.mediaCards);
        String str2 = this.bgImage;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        AnalyticsData analyticsData = this.analyticsInfo;
        int iHashCode2 = (iHashCode + (analyticsData == null ? 0 : analyticsData.hashCode())) * 31;
        String str3 = this.theme;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        WidgetTheme widgetTheme = this.widgetTheme;
        int iHashCode4 = (iHashCode3 + (widgetTheme == null ? 0 : widgetTheme.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.menuImagesContainerStyle;
        int iHashCode5 = (iHashCode4 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        CTA cta = this.searchCta;
        return iHashCode5 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        List<MediaCardData> list = this.mediaCards;
        String str2 = this.bgImage;
        AnalyticsData analyticsData = this.analyticsInfo;
        String str3 = this.theme;
        WidgetTheme widgetTheme = this.widgetTheme;
        ContainerStyleV2 containerStyleV2 = this.menuImagesContainerStyle;
        CTA cta = this.searchCta;
        StringBuilder sbQ = a1.q("MenuImages(title=", str, ", mediaCards=", list, ", bgImage=");
        sbQ.append(str2);
        sbQ.append(", analyticsInfo=");
        sbQ.append(analyticsData);
        sbQ.append(", theme=");
        sbQ.append(str3);
        sbQ.append(", widgetTheme=");
        sbQ.append(widgetTheme);
        sbQ.append(", menuImagesContainerStyle=");
        sbQ.append(containerStyleV2);
        sbQ.append(", searchCta=");
        sbQ.append(cta);
        sbQ.append(")");
        return sbQ.toString();
    }
}

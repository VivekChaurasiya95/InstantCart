package in.swiggy.android.tejas.commons.feature.dineout.pagesection.model;

import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\u001e\u001a\u00020\rHÆ\u0003JQ\u0010\u001f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/PageSectionNavigatorData;", "", "navSectionArrayList", "Ljava/util/ArrayList;", "Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/NavSection;", "Lkotlin/collections/ArrayList;", "containerStyle", "Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "autoscrollConfig", "Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "separatorConfig", "Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "uiStyle", "Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/PageSectionNavigatorUiStyle;", "<init>", "(Ljava/util/ArrayList;Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/PageSectionNavigatorUiStyle;)V", "getNavSectionArrayList", "()Ljava/util/ArrayList;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ContainerStyle;", "getAutoscrollConfig", "()Lin/swiggy/android/tejas/commons/home/model/AutoscrollConfig;", "getSeparatorConfig", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "getUiStyle", "()Lin/swiggy/android/tejas/commons/feature/dineout/pagesection/model/PageSectionNavigatorUiStyle;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PageSectionNavigatorData {
    private final AutoscrollConfig autoscrollConfig;
    private final ContainerStyle containerStyle;

    @NotNull
    private final ArrayList<NavSection> navSectionArrayList;
    private final SeparatorConfig separatorConfig;

    @NotNull
    private final PageSectionNavigatorUiStyle uiStyle;

    public /* synthetic */ PageSectionNavigatorData(ArrayList arrayList, ContainerStyle containerStyle, AutoscrollConfig autoscrollConfig, SeparatorConfig separatorConfig, PageSectionNavigatorUiStyle pageSectionNavigatorUiStyle, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(arrayList, (i2 & 2) != 0 ? null : containerStyle, (i2 & 4) != 0 ? null : autoscrollConfig, (i2 & 8) != 0 ? null : separatorConfig, (i2 & 16) != 0 ? PageSectionNavigatorUiStyle.PILL : pageSectionNavigatorUiStyle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageSectionNavigatorData copy$default(PageSectionNavigatorData pageSectionNavigatorData, ArrayList arrayList, ContainerStyle containerStyle, AutoscrollConfig autoscrollConfig, SeparatorConfig separatorConfig, PageSectionNavigatorUiStyle pageSectionNavigatorUiStyle, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            arrayList = pageSectionNavigatorData.navSectionArrayList;
        }
        if ((i2 & 2) != 0) {
            containerStyle = pageSectionNavigatorData.containerStyle;
        }
        if ((i2 & 4) != 0) {
            autoscrollConfig = pageSectionNavigatorData.autoscrollConfig;
        }
        if ((i2 & 8) != 0) {
            separatorConfig = pageSectionNavigatorData.separatorConfig;
        }
        if ((i2 & 16) != 0) {
            pageSectionNavigatorUiStyle = pageSectionNavigatorData.uiStyle;
        }
        PageSectionNavigatorUiStyle pageSectionNavigatorUiStyle2 = pageSectionNavigatorUiStyle;
        AutoscrollConfig autoscrollConfig2 = autoscrollConfig;
        return pageSectionNavigatorData.copy(arrayList, containerStyle, autoscrollConfig2, separatorConfig, pageSectionNavigatorUiStyle2);
    }

    @NotNull
    public final ArrayList<NavSection> component1() {
        return this.navSectionArrayList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AutoscrollConfig getAutoscrollConfig() {
        return this.autoscrollConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SeparatorConfig getSeparatorConfig() {
        return this.separatorConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PageSectionNavigatorUiStyle getUiStyle() {
        return this.uiStyle;
    }

    @NotNull
    public final PageSectionNavigatorData copy(@NotNull ArrayList<NavSection> navSectionArrayList, ContainerStyle containerStyle, AutoscrollConfig autoscrollConfig, SeparatorConfig separatorConfig, @NotNull PageSectionNavigatorUiStyle uiStyle) {
        navSectionArrayList.getClass();
        uiStyle.getClass();
        return new PageSectionNavigatorData(navSectionArrayList, containerStyle, autoscrollConfig, separatorConfig, uiStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageSectionNavigatorData)) {
            return false;
        }
        PageSectionNavigatorData pageSectionNavigatorData = (PageSectionNavigatorData) other;
        return Intrinsics.e(this.navSectionArrayList, pageSectionNavigatorData.navSectionArrayList) && Intrinsics.e(this.containerStyle, pageSectionNavigatorData.containerStyle) && Intrinsics.e(this.autoscrollConfig, pageSectionNavigatorData.autoscrollConfig) && Intrinsics.e(this.separatorConfig, pageSectionNavigatorData.separatorConfig) && this.uiStyle == pageSectionNavigatorData.uiStyle;
    }

    public final AutoscrollConfig getAutoscrollConfig() {
        return this.autoscrollConfig;
    }

    public final ContainerStyle getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final ArrayList<NavSection> getNavSectionArrayList() {
        return this.navSectionArrayList;
    }

    public final SeparatorConfig getSeparatorConfig() {
        return this.separatorConfig;
    }

    @NotNull
    public final PageSectionNavigatorUiStyle getUiStyle() {
        return this.uiStyle;
    }

    public int hashCode() {
        int iHashCode = this.navSectionArrayList.hashCode() * 31;
        ContainerStyle containerStyle = this.containerStyle;
        int iHashCode2 = (iHashCode + (containerStyle == null ? 0 : containerStyle.hashCode())) * 31;
        AutoscrollConfig autoscrollConfig = this.autoscrollConfig;
        int iHashCode3 = (iHashCode2 + (autoscrollConfig == null ? 0 : autoscrollConfig.hashCode())) * 31;
        SeparatorConfig separatorConfig = this.separatorConfig;
        return this.uiStyle.hashCode() + ((iHashCode3 + (separatorConfig != null ? separatorConfig.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        return "PageSectionNavigatorData(navSectionArrayList=" + this.navSectionArrayList + ", containerStyle=" + this.containerStyle + ", autoscrollConfig=" + this.autoscrollConfig + ", separatorConfig=" + this.separatorConfig + ", uiStyle=" + this.uiStyle + ")";
    }

    public PageSectionNavigatorData(@NotNull ArrayList<NavSection> arrayList, ContainerStyle containerStyle, AutoscrollConfig autoscrollConfig, SeparatorConfig separatorConfig, @NotNull PageSectionNavigatorUiStyle pageSectionNavigatorUiStyle) {
        arrayList.getClass();
        pageSectionNavigatorUiStyle.getClass();
        this.navSectionArrayList = arrayList;
        this.containerStyle = containerStyle;
        this.autoscrollConfig = autoscrollConfig;
        this.separatorConfig = separatorConfig;
        this.uiStyle = pageSectionNavigatorUiStyle;
    }
}

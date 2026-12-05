package in.swiggy.android.tejas.dinersone.feature.dineout.digitalMenu.model;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/CategoryParentTypeMapperData;", "", "parentTypes", "", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/ParentType;", "selectedStrokeConfig", "Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/StrokeConfig;", "unselectedStrokeConfig", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "<init>", "(Ljava/util/List;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/StrokeConfig;Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/StrokeConfig;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;)V", "getParentTypes", "()Ljava/util/List;", "getSelectedStrokeConfig", "()Lin/swiggy/android/tejas/dinersone/feature/dineout/digitalMenu/model/StrokeConfig;", "getUnselectedStrokeConfig", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CategoryParentTypeMapperData {
    private final ContainerStyleV2 containerStyle;

    @NotNull
    private final List<ParentType> parentTypes;
    private final StrokeConfig selectedStrokeConfig;
    private final StrokeConfig unselectedStrokeConfig;

    public CategoryParentTypeMapperData(@NotNull List<ParentType> list, StrokeConfig strokeConfig, StrokeConfig strokeConfig2, ContainerStyleV2 containerStyleV2) {
        list.getClass();
        this.parentTypes = list;
        this.selectedStrokeConfig = strokeConfig;
        this.unselectedStrokeConfig = strokeConfig2;
        this.containerStyle = containerStyleV2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CategoryParentTypeMapperData copy$default(CategoryParentTypeMapperData categoryParentTypeMapperData, List list, StrokeConfig strokeConfig, StrokeConfig strokeConfig2, ContainerStyleV2 containerStyleV2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = categoryParentTypeMapperData.parentTypes;
        }
        if ((i2 & 2) != 0) {
            strokeConfig = categoryParentTypeMapperData.selectedStrokeConfig;
        }
        if ((i2 & 4) != 0) {
            strokeConfig2 = categoryParentTypeMapperData.unselectedStrokeConfig;
        }
        if ((i2 & 8) != 0) {
            containerStyleV2 = categoryParentTypeMapperData.containerStyle;
        }
        return categoryParentTypeMapperData.copy(list, strokeConfig, strokeConfig2, containerStyleV2);
    }

    @NotNull
    public final List<ParentType> component1() {
        return this.parentTypes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StrokeConfig getSelectedStrokeConfig() {
        return this.selectedStrokeConfig;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StrokeConfig getUnselectedStrokeConfig() {
        return this.unselectedStrokeConfig;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final CategoryParentTypeMapperData copy(@NotNull List<ParentType> parentTypes, StrokeConfig selectedStrokeConfig, StrokeConfig unselectedStrokeConfig, ContainerStyleV2 containerStyle) {
        parentTypes.getClass();
        return new CategoryParentTypeMapperData(parentTypes, selectedStrokeConfig, unselectedStrokeConfig, containerStyle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryParentTypeMapperData)) {
            return false;
        }
        CategoryParentTypeMapperData categoryParentTypeMapperData = (CategoryParentTypeMapperData) other;
        return Intrinsics.e(this.parentTypes, categoryParentTypeMapperData.parentTypes) && Intrinsics.e(this.selectedStrokeConfig, categoryParentTypeMapperData.selectedStrokeConfig) && Intrinsics.e(this.unselectedStrokeConfig, categoryParentTypeMapperData.unselectedStrokeConfig) && Intrinsics.e(this.containerStyle, categoryParentTypeMapperData.containerStyle);
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final List<ParentType> getParentTypes() {
        return this.parentTypes;
    }

    public final StrokeConfig getSelectedStrokeConfig() {
        return this.selectedStrokeConfig;
    }

    public final StrokeConfig getUnselectedStrokeConfig() {
        return this.unselectedStrokeConfig;
    }

    public int hashCode() {
        int iHashCode = this.parentTypes.hashCode() * 31;
        StrokeConfig strokeConfig = this.selectedStrokeConfig;
        int iHashCode2 = (iHashCode + (strokeConfig == null ? 0 : strokeConfig.hashCode())) * 31;
        StrokeConfig strokeConfig2 = this.unselectedStrokeConfig;
        int iHashCode3 = (iHashCode2 + (strokeConfig2 == null ? 0 : strokeConfig2.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        return iHashCode3 + (containerStyleV2 != null ? containerStyleV2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CategoryParentTypeMapperData(parentTypes=" + this.parentTypes + ", selectedStrokeConfig=" + this.selectedStrokeConfig + ", unselectedStrokeConfig=" + this.unselectedStrokeConfig + ", containerStyle=" + this.containerStyle + ")";
    }
}

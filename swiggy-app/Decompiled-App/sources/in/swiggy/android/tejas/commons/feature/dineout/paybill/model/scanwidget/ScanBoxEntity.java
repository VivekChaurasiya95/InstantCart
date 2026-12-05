package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget;

import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;", "", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "cameraAccess", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "cameraAccessV2", "<init>", "(Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;)V", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getCameraAccess", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "getCameraAccessV2", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ScanBoxEntity {
    private final AccessInfoEntity cameraAccess;
    private final AccessInfoEntity cameraAccessV2;
    private final ContainerStyleV2 containerStyle;

    public ScanBoxEntity(ContainerStyleV2 containerStyleV2, AccessInfoEntity accessInfoEntity, AccessInfoEntity accessInfoEntity2) {
        this.containerStyle = containerStyleV2;
        this.cameraAccess = accessInfoEntity;
        this.cameraAccessV2 = accessInfoEntity2;
    }

    public static /* synthetic */ ScanBoxEntity copy$default(ScanBoxEntity scanBoxEntity, ContainerStyleV2 containerStyleV2, AccessInfoEntity accessInfoEntity, AccessInfoEntity accessInfoEntity2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            containerStyleV2 = scanBoxEntity.containerStyle;
        }
        if ((i2 & 2) != 0) {
            accessInfoEntity = scanBoxEntity.cameraAccess;
        }
        if ((i2 & 4) != 0) {
            accessInfoEntity2 = scanBoxEntity.cameraAccessV2;
        }
        return scanBoxEntity.copy(containerStyleV2, accessInfoEntity, accessInfoEntity2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccessInfoEntity getCameraAccess() {
        return this.cameraAccess;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AccessInfoEntity getCameraAccessV2() {
        return this.cameraAccessV2;
    }

    @NotNull
    public final ScanBoxEntity copy(ContainerStyleV2 containerStyle, AccessInfoEntity cameraAccess, AccessInfoEntity cameraAccessV2) {
        return new ScanBoxEntity(containerStyle, cameraAccess, cameraAccessV2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanBoxEntity)) {
            return false;
        }
        ScanBoxEntity scanBoxEntity = (ScanBoxEntity) other;
        return Intrinsics.e(this.containerStyle, scanBoxEntity.containerStyle) && Intrinsics.e(this.cameraAccess, scanBoxEntity.cameraAccess) && Intrinsics.e(this.cameraAccessV2, scanBoxEntity.cameraAccessV2);
    }

    public final AccessInfoEntity getCameraAccess() {
        return this.cameraAccess;
    }

    public final AccessInfoEntity getCameraAccessV2() {
        return this.cameraAccessV2;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public int hashCode() {
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode = (containerStyleV2 == null ? 0 : containerStyleV2.hashCode()) * 31;
        AccessInfoEntity accessInfoEntity = this.cameraAccess;
        int iHashCode2 = (iHashCode + (accessInfoEntity == null ? 0 : accessInfoEntity.hashCode())) * 31;
        AccessInfoEntity accessInfoEntity2 = this.cameraAccessV2;
        return iHashCode2 + (accessInfoEntity2 != null ? accessInfoEntity2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScanBoxEntity(containerStyle=" + this.containerStyle + ", cameraAccess=" + this.cameraAccess + ", cameraAccessV2=" + this.cameraAccessV2 + ")";
    }
}

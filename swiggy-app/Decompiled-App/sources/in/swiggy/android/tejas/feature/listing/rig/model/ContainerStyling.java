package in.swiggy.android.tejas.feature.listing.rig.model;

import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/ContainerStyling;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "containerPadding", "Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "getContainerPadding", "()Lin/swiggy/android/tejas/commons/reminderWidgetV2/models/PaddingInfo;", "", "arrowColor", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "itemSpacing", "Ljava/lang/Float;", "b", "()Ljava/lang/Float;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ContainerStyling implements Serializable {
    private final String arrowColor;
    private final PaddingInfo containerPadding;
    private final Float itemSpacing;

    public /* synthetic */ ContainerStyling(PaddingInfo paddingInfo, int i2) {
        this((i2 & 1) != 0 ? null : paddingInfo, null, (i2 & 4) != 0 ? null : Float.valueOf(b.DEFAULT_ASPECT_RATIO));
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getArrowColor() {
        return this.arrowColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Float getItemSpacing() {
        return this.itemSpacing;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContainerStyling)) {
            return false;
        }
        ContainerStyling containerStyling = (ContainerStyling) obj;
        return Intrinsics.e(this.containerPadding, containerStyling.containerPadding) && Intrinsics.e(this.arrowColor, containerStyling.arrowColor) && Intrinsics.e(this.itemSpacing, containerStyling.itemSpacing);
    }

    public final int hashCode() {
        PaddingInfo paddingInfo = this.containerPadding;
        int iHashCode = (paddingInfo == null ? 0 : paddingInfo.hashCode()) * 31;
        String str = this.arrowColor;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Float f2 = this.itemSpacing;
        return iHashCode2 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        return "ContainerStyling(containerPadding=" + this.containerPadding + ", arrowColor=" + this.arrowColor + ", itemSpacing=" + this.itemSpacing + ")";
    }

    public ContainerStyling() {
        this(null, 7);
    }

    public ContainerStyling(PaddingInfo paddingInfo, String str, Float f2) {
        this.containerPadding = paddingInfo;
        this.arrowColor = str;
        this.itemSpacing = f2;
    }
}

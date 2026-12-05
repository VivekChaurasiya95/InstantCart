package in.swiggy.android.tejas.feature.listing.rig.model;

import in.swiggy.android.tejas.commons.model.TextInfoV2;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/HeaderAction;", "Ljava/io/Serializable;", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "titleInfo", "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "b", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "Lin/swiggy/android/tejas/feature/listing/rig/model/ContainerStyling;", "containerStyling", "Lin/swiggy/android/tejas/feature/listing/rig/model/ContainerStyling;", "a", "()Lin/swiggy/android/tejas/feature/listing/rig/model/ContainerStyling;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HeaderAction implements Serializable {
    private final ContainerStyling containerStyling;
    private final TextInfoV2 titleInfo;

    public HeaderAction(TextInfoV2 textInfoV2, ContainerStyling containerStyling) {
        this.titleInfo = textInfoV2;
        this.containerStyling = containerStyling;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final ContainerStyling getContainerStyling() {
        return this.containerStyling;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextInfoV2 getTitleInfo() {
        return this.titleInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderAction)) {
            return false;
        }
        HeaderAction headerAction = (HeaderAction) obj;
        return Intrinsics.e(this.titleInfo, headerAction.titleInfo) && Intrinsics.e(this.containerStyling, headerAction.containerStyling);
    }

    public final int hashCode() {
        TextInfoV2 textInfoV2 = this.titleInfo;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        ContainerStyling containerStyling = this.containerStyling;
        return iHashCode + (containerStyling != null ? containerStyling.hashCode() : 0);
    }

    public final String toString() {
        return "HeaderAction(titleInfo=" + this.titleInfo + ", containerStyling=" + this.containerStyling + ")";
    }

    public HeaderAction() {
        this(null, null);
    }
}

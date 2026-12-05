package in.swiggy.android.tejas.commons.feature.dineout.dynamictooltip;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final FrequencyCapping cappingInfo;

    @NotNull
    private final String entityId;
    private final int maxCount;

    public a(String str, int i2, FrequencyCapping frequencyCapping) {
        str.getClass();
        this.entityId = str;
        this.maxCount = i2;
        this.cappingInfo = frequencyCapping;
    }

    public final FrequencyCapping a() {
        return this.cappingInfo;
    }

    public final String b() {
        return this.entityId;
    }

    public final int c() {
        return this.maxCount;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.entityId, aVar.entityId) && this.maxCount == aVar.maxCount && Intrinsics.e(this.cappingInfo, aVar.cappingInfo);
    }

    public final int hashCode() {
        int iB = l.b(this.maxCount, this.entityId.hashCode() * 31, 31);
        FrequencyCapping frequencyCapping = this.cappingInfo;
        return iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode());
    }

    public final String toString() {
        String str = this.entityId;
        int i2 = this.maxCount;
        FrequencyCapping frequencyCapping = this.cappingInfo;
        StringBuilder sbR = androidx.activity.a.r(i2, "DynamicTooltipFrequency(entityId=", str, ", maxCount=", ", cappingInfo=");
        sbR.append(frequencyCapping);
        sbR.append(")");
        return sbR.toString();
    }
}

package in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final String assetId;
    private final int height;
    private final PaddingInfo padding;
    private final int width;

    public d(String str, int i2, int i3, PaddingInfo paddingInfo) {
        str.getClass();
        this.assetId = str;
        this.width = i2;
        this.height = i3;
        this.padding = paddingInfo;
    }

    public final String a() {
        return this.assetId;
    }

    public final int b() {
        return this.height;
    }

    public final PaddingInfo c() {
        return this.padding;
    }

    public final int d() {
        return this.width;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.assetId, dVar.assetId) && this.width == dVar.width && this.height == dVar.height && Intrinsics.e(this.padding, dVar.padding);
    }

    public final int hashCode() {
        int iB = l.b(this.height, l.b(this.width, this.assetId.hashCode() * 31, 31), 31);
        PaddingInfo paddingInfo = this.padding;
        return iB + (paddingInfo == null ? 0 : paddingInfo.hashCode());
    }

    public final String toString() {
        String str = this.assetId;
        int i2 = this.width;
        int i3 = this.height;
        PaddingInfo paddingInfo = this.padding;
        StringBuilder sbR = androidx.activity.a.r(i2, "CrossAssetInfo(assetId=", str, ", width=", ", height=");
        sbR.append(i3);
        sbR.append(", padding=");
        sbR.append(paddingInfo);
        sbR.append(")");
        return sbR.toString();
    }
}

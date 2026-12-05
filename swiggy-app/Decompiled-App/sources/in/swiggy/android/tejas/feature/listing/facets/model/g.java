package in.swiggy.android.tejas.feature.listing.facets.model;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class g {
    private final String displayText;
    private final boolean enabled;

    @NotNull
    private final j ftueBehaviour;

    @NotNull
    private final String imageId;
    private final String tooltipFrequency;

    public g(boolean z, String str, String str2, String str3, j jVar) {
        str3.getClass();
        this.enabled = z;
        this.displayText = str;
        this.tooltipFrequency = str2;
        this.imageId = str3;
        this.ftueBehaviour = jVar;
    }

    public final boolean a() {
        return this.enabled;
    }

    public final j b() {
        return this.ftueBehaviour;
    }

    public final String c() {
        return this.imageId;
    }

    public final String d() {
        return this.tooltipFrequency;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.enabled == gVar.enabled && Intrinsics.e(this.displayText, gVar.displayText) && Intrinsics.e(this.tooltipFrequency, gVar.tooltipFrequency) && Intrinsics.e(this.imageId, gVar.imageId) && Intrinsics.e(this.ftueBehaviour, gVar.ftueBehaviour);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.enabled) * 31;
        String str = this.displayText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tooltipFrequency;
        return this.ftueBehaviour.hashCode() + w.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.imageId);
    }

    public final String toString() {
        boolean z = this.enabled;
        String str = this.displayText;
        String str2 = this.tooltipFrequency;
        String str3 = this.imageId;
        j jVar = this.ftueBehaviour;
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("FilterToolTip(enabled=", ", displayText=", str, z, ", tooltipFrequency=");
        androidx.compose.ui.unit.a.z(sbH, str2, ", imageId=", str3, ", ftueBehaviour=");
        sbH.append(jVar);
        sbH.append(")");
        return sbH.toString();
    }
}

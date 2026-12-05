package in.swiggy.android.tejas.im.configs;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    @NotNull
    private final String commsDescription;

    @NotNull
    private final String commsTitle;
    private final int maxUsage;
    private final int redeemedCount;

    @NotNull
    private final String spinId;

    public r(String str, String str2, int i2, int i3, String str3) {
        str.getClass();
        this.spinId = str;
        this.maxUsage = i2;
        this.redeemedCount = i3;
        this.commsTitle = str2;
        this.commsDescription = str3;
    }

    public final String a() {
        return this.commsDescription;
    }

    public final String b() {
        return this.commsTitle;
    }

    public final int c() {
        return this.maxUsage;
    }

    public final int d() {
        return this.redeemedCount;
    }

    public final String e() {
        return this.spinId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.spinId, rVar.spinId) && this.maxUsage == rVar.maxUsage && this.redeemedCount == rVar.redeemedCount && Intrinsics.e(this.commsTitle, rVar.commsTitle) && Intrinsics.e(this.commsDescription, rVar.commsDescription);
    }

    public final int hashCode() {
        return this.commsDescription.hashCode() + w.b(androidx.camera.camera2.internal.l.b(this.redeemedCount, androidx.camera.camera2.internal.l.b(this.maxUsage, this.spinId.hashCode() * 31, 31), 31), 31, this.commsTitle);
    }

    public final String toString() {
        String str = this.spinId;
        int i2 = this.maxUsage;
        int i3 = this.redeemedCount;
        String str2 = this.commsTitle;
        String str3 = this.commsDescription;
        StringBuilder sbR = androidx.activity.a.r(i2, "UserPassInfo(spinId=", str, ", maxUsage=", ", redeemedCount=");
        androidx.compose.ui.unit.a.x(sbR, i3, ", commsTitle=", str2, ", commsDescription=");
        return androidx.camera.camera2.internal.l.v(sbR, str3, ")");
    }
}

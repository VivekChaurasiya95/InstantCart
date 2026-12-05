package in.swiggy.android.mndutils.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Long f57195a;
    public final Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f57197d;

    public /* synthetic */ e(int i2, Long l2, Long l3, String str, Integer num) {
        if ((i2 & 1) == 0) {
            this.f57195a = null;
        } else {
            this.f57195a = l2;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = l3;
        }
        if ((i2 & 4) == 0) {
            this.f57196c = null;
        } else {
            this.f57196c = str;
        }
        if ((i2 & 8) == 0) {
            this.f57197d = null;
        } else {
            this.f57197d = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f57195a, eVar.f57195a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f57196c, eVar.f57196c) && Intrinsics.e(this.f57197d, eVar.f57197d);
    }

    public final int hashCode() {
        Long l2 = this.f57195a;
        int iHashCode = (l2 == null ? 0 : l2.hashCode()) * 31;
        Long l3 = this.b;
        int iHashCode2 = (iHashCode + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.f57196c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f57197d;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "FullscreenLottieData(startTime=" + this.f57195a + ", endTime=" + this.b + ", lottieUrl=" + this.f57196c + ", maxCount=" + this.f57197d + ")";
    }
}

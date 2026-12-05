package in.swiggy.android.instamart.config;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@kotlinx.serialization.g
public final class h {

    @NotNull
    public static final g Companion = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f53415a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f53416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f53417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f53418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f53419f;

    public /* synthetic */ h(int i2, String str, String str2, Integer num, Integer num2, Integer num3, Integer num4) {
        if ((i2 & 1) == 0) {
            this.f53415a = null;
        } else {
            this.f53415a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f53416c = null;
        } else {
            this.f53416c = num;
        }
        if ((i2 & 8) == 0) {
            this.f53417d = null;
        } else {
            this.f53417d = num2;
        }
        if ((i2 & 16) == 0) {
            this.f53418e = null;
        } else {
            this.f53418e = num3;
        }
        if ((i2 & 32) == 0) {
            this.f53419f = null;
        } else {
            this.f53419f = num4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f53415a, hVar.f53415a) && Intrinsics.e(this.b, hVar.b) && Intrinsics.e(this.f53416c, hVar.f53416c) && Intrinsics.e(this.f53417d, hVar.f53417d) && Intrinsics.e(this.f53418e, hVar.f53418e) && Intrinsics.e(this.f53419f, hVar.f53419f);
    }

    public final int hashCode() {
        String str = this.f53415a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f53416c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f53417d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f53418e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f53419f;
        return iHashCode5 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("IMReelConfig(shimmerTitle=", this.f53415a, ", shimmerIconId=", this.b, ", shimmerIconWidth=");
        a1.A(sbW, this.f53416c, ", shimmerIconHeight=", this.f53417d, ", shimmerIconToTitleSpacing=");
        sbW.append(this.f53418e);
        sbW.append(", errorIconToTitleSpacing=");
        sbW.append(this.f53419f);
        sbW.append(")");
        return sbW.toString();
    }
}

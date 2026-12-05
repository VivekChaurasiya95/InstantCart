package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77708a;
    public final RigBaseOneType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77710d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f77711e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f77712f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f77713g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f77714h;

    public i(String str, RigBaseOneType rigBaseOneType, String str2, float f2, float f3, float f4, float f5, float f6) {
        rigBaseOneType.getClass();
        this.f77708a = str;
        this.b = rigBaseOneType;
        this.f77709c = str2;
        this.f77710d = f2;
        this.f77711e = f3;
        this.f77712f = f4;
        this.f77713g = f5;
        this.f77714h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f77708a, iVar.f77708a) && this.b == iVar.b && Intrinsics.e(this.f77709c, iVar.f77709c) && Float.compare(this.f77710d, iVar.f77710d) == 0 && Float.compare(this.f77711e, iVar.f77711e) == 0 && Float.compare(this.f77712f, iVar.f77712f) == 0 && Float.compare(this.f77713g, iVar.f77713g) == 0 && Float.compare(this.f77714h, iVar.f77714h) == 0;
    }

    public final int hashCode() {
        String str = this.f77708a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        String str2 = this.f77709c;
        return Float.hashCode(this.f77714h) + androidx.appcompat.widget.a1.c(this.f77713g, androidx.appcompat.widget.a1.c(this.f77712f, androidx.appcompat.widget.a1.c(this.f77711e, androidx.appcompat.widget.a1.c(this.f77710d, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigBaseOneUiModel(text=");
        sb.append(this.f77708a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", logoText=");
        sb.append(this.f77709c);
        sb.append(", topSpacingDp=");
        sb.append(this.f77710d);
        sb.append(", leftLogoStartSpacingDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f77711e, ", leftLogoTopSpacingDp=", this.f77712f, ", offerTextStartSpacingDp=");
        return androidx.activity.a.m(sb, this.f77713g, ", rightLogoHeightDp=", this.f77714h, ")");
    }
}

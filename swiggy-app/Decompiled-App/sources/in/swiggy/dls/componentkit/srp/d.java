package in.swiggy.dls.componentkit.srp;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextColor f82099a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f82103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f82105h;

    public d(int i2, int i3, int i4, TextColor textColor, String str, String str2, String str3, boolean z) {
        textColor.getClass();
        str.getClass();
        str2.getClass();
        str3.getClass();
        this.f82099a = textColor;
        this.b = i2;
        this.f82100c = i3;
        this.f82101d = i4;
        this.f82102e = str;
        this.f82103f = str2;
        this.f82104g = str3;
        this.f82105h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f82099a == dVar.f82099a && this.b == dVar.b && this.f82100c == dVar.f82100c && this.f82101d == dVar.f82101d && Intrinsics.e(this.f82102e, dVar.f82102e) && Intrinsics.e(this.f82103f, dVar.f82103f) && Intrinsics.e(this.f82104g, dVar.f82104g) && this.f82105h == dVar.f82105h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82105h) + w.b(w.b(w.b(l.b(this.f82101d, l.b(this.f82100c, l.b(this.b, this.f82099a.hashCode() * 31, 31), 31), 31), 31, this.f82102e), 31, this.f82103f), 31, this.f82104g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishOfferValueData(textColor=");
        sb.append(this.f82099a);
        sb.append(", lockIconColor=");
        sb.append(this.b);
        sb.append(", gradientStartColor=");
        l.B(this.f82100c, this.f82101d, ", gradientEndColor=", ", offerAmount=", sb);
        androidx.compose.ui.unit.a.z(sb, this.f82102e, ", lockedMessage=", this.f82103f, ", unlockedMessage=");
        return x0.n(sb, this.f82104g, ", isUnLocked=", this.f82105h, ")");
    }
}

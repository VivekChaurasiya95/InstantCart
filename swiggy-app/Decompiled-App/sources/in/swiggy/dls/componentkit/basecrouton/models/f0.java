package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80021a;
    public final in.swiggy.android.dls.imageloading.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LeadingImageSize f80022c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LeadingImageCornerSize f80023d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f80024e;

    public f0(String str, in.swiggy.android.dls.imageloading.g gVar, LeadingImageSize leadingImageSize, LeadingImageCornerSize leadingImageCornerSize, Integer num) {
        gVar.getClass();
        leadingImageSize.getClass();
        this.f80021a = str;
        this.b = gVar;
        this.f80022c = leadingImageSize;
        this.f80023d = leadingImageCornerSize;
        this.f80024e = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f80021a.equals(f0Var.f80021a) && Intrinsics.e(this.b, f0Var.b) && this.f80022c == f0Var.f80022c && this.f80023d == f0Var.f80023d && Intrinsics.e(this.f80024e, f0Var.f80024e);
    }

    public final int hashCode() {
        int iHashCode = (this.f80022c.hashCode() + ((this.b.hashCode() + (this.f80021a.hashCode() * 31)) * 31)) * 31;
        LeadingImageCornerSize leadingImageCornerSize = this.f80023d;
        int iHashCode2 = (iHashCode + (leadingImageCornerSize == null ? 0 : leadingImageCornerSize.hashCode())) * 31;
        Integer num = this.f80024e;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageUrl(url=");
        sb.append(this.f80021a);
        sb.append(", imageLoader=");
        sb.append(this.b);
        sb.append(", size=");
        sb.append(this.f80022c);
        sb.append(", cornerRadius=");
        sb.append(this.f80023d);
        sb.append(", placeholderImageRes=");
        return a1.l(sb, this.f80024e, ")");
    }
}

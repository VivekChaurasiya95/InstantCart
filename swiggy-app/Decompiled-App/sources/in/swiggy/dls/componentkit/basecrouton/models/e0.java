package in.swiggy.dls.componentkit.basecrouton.models;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f80016a;
    public final LeadingImageSize b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f80017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LeadingImageCornerSize f80018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f80019e;

    public e0(ArrayList arrayList, LeadingImageSize leadingImageSize, int i2, LeadingImageCornerSize leadingImageCornerSize, in.swiggy.android.dls.cardcontainer.a aVar) {
        leadingImageSize.getClass();
        this.f80016a = arrayList;
        this.b = leadingImageSize;
        this.f80017c = i2;
        this.f80018d = leadingImageCornerSize;
        this.f80019e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f80016a.equals(e0Var.f80016a) && this.b == e0Var.b && this.f80017c == e0Var.f80017c && this.f80018d == e0Var.f80018d && this.f80019e.equals(e0Var.f80019e);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f80017c, (this.b.hashCode() + (this.f80016a.hashCode() * 31)) * 31, 31);
        LeadingImageCornerSize leadingImageCornerSize = this.f80018d;
        return this.f80019e.hashCode() + ((iB + (leadingImageCornerSize == null ? 0 : leadingImageCornerSize.hashCode())) * 31);
    }

    public final String toString() {
        return "ImageStack(images=" + this.f80016a + ", imageSize=" + this.b + ", overlapOffsetDp=" + this.f80017c + ", cornerRadius=" + this.f80018d + ", avatarCardModel=" + this.f80019e + ")";
    }
}

package in.swiggy.dls.componentkit.transitioningsearchbar.datamodel;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82208a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLineType f82211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f82212f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f82213g;

    public b(String str, String str2, int i2, TextColor textColor, BusinessLineType businessLineType, int i3, boolean z) {
        str.getClass();
        str2.getClass();
        textColor.getClass();
        businessLineType.getClass();
        this.f82208a = str;
        this.b = str2;
        this.f82209c = i2;
        this.f82210d = textColor;
        this.f82211e = businessLineType;
        this.f82212f = i3;
        this.f82213g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82208a, bVar.f82208a) && Intrinsics.e(this.b, bVar.b) && this.f82209c == bVar.f82209c && this.f82210d == bVar.f82210d && this.f82211e == bVar.f82211e && this.f82212f == bVar.f82212f && this.f82213g == bVar.f82213g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f82213g) + l.b(this.f82212f, (this.f82211e.hashCode() + x0.c(this.f82210d, l.b(this.f82209c, w.b(this.f82208a.hashCode() * 31, 31, this.b), 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BusinessLineIndicatorDataModel(text=", this.f82208a, ", subtitleText=", this.b, ", backgroundColor=");
        sbW.append(this.f82209c);
        sbW.append(", enlargedTextColor=");
        sbW.append(this.f82210d);
        sbW.append(", businessLineType=");
        sbW.append(this.f82211e);
        sbW.append(", enlargedBackgroundColor=");
        sbW.append(this.f82212f);
        sbW.append(", showFullTextOnCollapsed=");
        return w.q(sbW, this.f82213g, ")");
    }
}

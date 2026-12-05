package in.swiggy.dls.componentkit.progressbutton;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81533a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f81534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f81535d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f81536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f81537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f81538g;

    public a(int i2, int i3, TextColor textColor, TextColor textColor2, TextColor textColor3, TextColor textColor4, int i4) {
        textColor.getClass();
        textColor2.getClass();
        textColor3.getClass();
        textColor4.getClass();
        this.f81533a = i2;
        this.b = i3;
        this.f81534c = textColor;
        this.f81535d = textColor2;
        this.f81536e = textColor3;
        this.f81537f = textColor4;
        this.f81538g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f81533a == aVar.f81533a && this.b == aVar.b && this.f81534c == aVar.f81534c && this.f81535d == aVar.f81535d && this.f81536e == aVar.f81536e && this.f81537f == aVar.f81537f && this.f81538g == aVar.f81538g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f81538g) + x0.c(this.f81537f, x0.c(this.f81536e, x0.c(this.f81535d, x0.c(this.f81534c, l.b(this.b, Integer.hashCode(this.f81533a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("FloatingProgressButtonDataModel(minProgress=", ", maxProgress=", this.f81533a, this.b, ", defaultTrackColorRes=");
        x0.B(sbU, this.f81534c, ", selectedTrackColorRes=", this.f81535d, ", defaultCenterColorRes=");
        x0.B(sbU, this.f81536e, ", selectedCenterColorRes=", this.f81537f, ", iconResId=");
        return l.r(sbU, this.f81538g, ")");
    }
}

package in.swiggy.dls.componentkit.view.pageIndicator.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f82304a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82305c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f82306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82307e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextColor f82308f;

    public a(int i2, int i3, int i4, boolean z, boolean z2, TextColor textColor) {
        textColor.getClass();
        this.f82304a = i2;
        this.b = i3;
        this.f82305c = i4;
        this.f82306d = z;
        this.f82307e = z2;
        this.f82308f = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82304a == aVar.f82304a && this.b == aVar.b && this.f82305c == aVar.f82305c && this.f82306d == aVar.f82306d && this.f82307e == aVar.f82307e && this.f82308f == aVar.f82308f;
    }

    public final int hashCode() {
        return this.f82308f.hashCode() + w.c(w.c(l.b(this.f82305c, l.b(this.b, Integer.hashCode(this.f82304a) * 31, 31), 31), 31, this.f82306d), 31, this.f82307e);
    }

    public final String toString() {
        StringBuilder sbU = w.u("PageIndicatorDataModel(pageCount=", ", indicatorWidth=", this.f82304a, this.b, ", indicatorHeight=");
        h.B(sbU, this.f82305c, ", indicatorAnimationEnabled=", this.f82306d, ", hasScrollStyling=");
        sbU.append(this.f82307e);
        sbU.append(", textColor=");
        sbU.append(this.f82308f);
        sbU.append(")");
        return sbU.toString();
    }
}

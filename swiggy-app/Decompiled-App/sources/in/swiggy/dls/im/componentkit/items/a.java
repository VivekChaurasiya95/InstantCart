package in.swiggy.dls.im.componentkit.items;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83743a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextStyleV2 f83745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f83746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f83747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f83748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f83749h;

    public a(List list, TextColor textColor, int i2, TextStyleV2 textStyleV2, int i3, int i4, String str, int i5) {
        i2 = (i5 & 4) != 0 ? -1 : i2;
        boolean z = (i5 & 32) == 0;
        i4 = (i5 & 64) != 0 ? -1 : i4;
        str = (i5 & 128) != 0 ? "" : str;
        list.getClass();
        textColor.getClass();
        textStyleV2.getClass();
        this.f83743a = list;
        this.b = textColor;
        this.f83744c = i2;
        this.f83745d = textStyleV2;
        this.f83746e = i3;
        this.f83747f = z;
        this.f83748g = i4;
        this.f83749h = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f83743a, aVar.f83743a) && this.b == aVar.b && this.f83744c == aVar.f83744c && this.f83745d == aVar.f83745d && this.f83746e == aVar.f83746e && this.f83747f == aVar.f83747f && this.f83748g == aVar.f83748g && Intrinsics.e(this.f83749h, aVar.f83749h);
    }

    public final int hashCode() {
        return this.f83749h.hashCode() + androidx.camera.camera2.internal.l.b(this.f83748g, defpackage.w.c(androidx.camera.camera2.internal.l.b(this.f83746e, com.swiggy.gandalf.widgets.v2.h.b(this.f83745d, androidx.camera.camera2.internal.l.b(this.f83744c, com.swiggy.assure.v1.x0.c(this.b, this.f83743a.hashCode() * 31, 31), 31), 31), 31), 31, this.f83747f), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AttributesTagDataModel(text=");
        sb.append(this.f83743a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", backgroundColor=");
        sb.append(this.f83744c);
        sb.append(", textStyleV2=");
        sb.append(this.f83745d);
        sb.append(", backgroundRes=");
        com.swiggy.gandalf.widgets.v2.h.B(sb, this.f83746e, ", showBackground=", this.f83747f, ", backgroundTint=");
        return com.google.android.gms.internal.ads.a.h(sb, this.f83748g, ", tagIcon=", this.f83749h, ")");
    }
}

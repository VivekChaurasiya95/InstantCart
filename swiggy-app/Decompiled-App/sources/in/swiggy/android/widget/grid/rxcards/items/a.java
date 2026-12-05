package in.swiggy.android.widget.grid.rxcards.items;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.restaurants.a f72983a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f72984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f72986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.grid.rxcards.a f72987f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72988g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f72989h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f72990i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f72991j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f72992k;

    public a(in.swiggy.android.tejas.feature.home.grid.model.restaurants.a aVar, String str, int i2, int i3, String str2, in.swiggy.android.widget.grid.rxcards.a aVar2, String str3, int i4, int i5, String str4, String str5) {
        aVar.getClass();
        str.getClass();
        str3.getClass();
        str4.getClass();
        this.f72983a = aVar;
        this.b = str;
        this.f72984c = i2;
        this.f72985d = i3;
        this.f72986e = str2;
        this.f72987f = aVar2;
        this.f72988g = str3;
        this.f72989h = i4;
        this.f72990i = i5;
        this.f72991j = str4;
        this.f72992k = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f72983a, aVar.f72983a) && Intrinsics.e(this.b, aVar.b) && this.f72984c == aVar.f72984c && this.f72985d == aVar.f72985d && this.f72986e.equals(aVar.f72986e) && this.f72987f == aVar.f72987f && Intrinsics.e(this.f72988g, aVar.f72988g) && this.f72989h == aVar.f72989h && this.f72990i == aVar.f72990i && Intrinsics.e(this.f72991j, aVar.f72991j) && Intrinsics.e(this.f72992k, aVar.f72992k)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = w.b(l.b(this.f72990i, l.b(this.f72989h, w.b((this.f72987f.hashCode() + w.b(l.b(this.f72985d, l.b(this.f72984c, w.b(l.b(0, w.c(w.c(this.f72983a.hashCode() * 31, 31, true), 31, false), 31), 31, this.b), 31), 31), 31, this.f72986e)) * 31, 31, this.f72988g), 31), 31), 31, this.f72991j);
        String str = this.f72992k;
        return iB + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RestaurantItemContext(section=");
        sb.append(this.f72983a);
        sb.append(", hasRating=true, isEnlarged=false, position=0, screenName=");
        sb.append(this.b);
        sb.append(", dimensionWidth=");
        l.B(this.f72984c, this.f72985d, ", dimensionHeight=", ", requestId=", sb);
        sb.append(this.f72986e);
        sb.append(", sectionViewModel=");
        sb.append(this.f72987f);
        sb.append(", widgetId=");
        androidx.compose.ui.unit.a.y(sb, this.f72988g, ", numOfRows=", this.f72989h, ", numOfColumns=");
        androidx.compose.ui.unit.a.x(sb, this.f72990i, ", gridWidgetId=", this.f72991j, ", theme=");
        return l.v(sb, this.f72992k, ")");
    }
}

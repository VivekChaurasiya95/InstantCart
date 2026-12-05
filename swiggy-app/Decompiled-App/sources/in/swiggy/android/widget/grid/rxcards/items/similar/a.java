package in.swiggy.android.widget.grid.rxcards.items.similar;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.widget.grid.rxcards.similar.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GridSimilarRestaurantSection f73009a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f73010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f73011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73012e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f73013f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f73014g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f73015h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73016i;

    public a(GridSimilarRestaurantSection gridSimilarRestaurantSection, String str, int i2, int i3, String str2, b bVar, String str3, int i4, int i5) {
        gridSimilarRestaurantSection.getClass();
        str.getClass();
        str3.getClass();
        this.f73009a = gridSimilarRestaurantSection;
        this.b = str;
        this.f73010c = i2;
        this.f73011d = i3;
        this.f73012e = str2;
        this.f73013f = bVar;
        this.f73014g = str3;
        this.f73015h = i4;
        this.f73016i = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Intrinsics.e(this.f73009a, aVar.f73009a) && Intrinsics.e(this.b, aVar.b) && this.f73010c == aVar.f73010c && this.f73011d == aVar.f73011d && this.f73012e.equals(aVar.f73012e) && this.f73013f == aVar.f73013f && Intrinsics.e(this.f73014g, aVar.f73014g) && this.f73015h == aVar.f73015h && this.f73016i == aVar.f73016i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return l.b(this.f73016i, l.b(this.f73015h, w.b((this.f73013f.hashCode() + w.b(l.b(this.f73011d, l.b(this.f73010c, w.b(l.b(0, w.c(w.c(this.f73009a.hashCode() * 31, 31, true), 31, false), 31), 31, this.b), 31), 31), 31, this.f73012e)) * 31, 31, this.f73014g), 31), 961);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimilarRestaurantItemContext(section=");
        sb.append(this.f73009a);
        sb.append(", hasRating=true, isEnlarged=false, position=0, screenName=");
        sb.append(this.b);
        sb.append(", dimensionWidth=");
        l.B(this.f73010c, this.f73011d, ", dimensionHeight=", ", requestId=", sb);
        sb.append(this.f73012e);
        sb.append(", sectionViewModel=");
        sb.append(this.f73013f);
        sb.append(", widgetId=");
        androidx.compose.ui.unit.a.y(sb, this.f73014g, ", numOfRows=", this.f73015h, ", numOfColumns=");
        return l.r(sb, this.f73016i, ", gridWidgetId=, theme=null)");
    }
}

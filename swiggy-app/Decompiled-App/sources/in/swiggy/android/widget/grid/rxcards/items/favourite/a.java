package in.swiggy.android.widget.grid.rxcards.items.favourite;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.grid.rxcards.favourite.c;
import in.swiggy.android.widget.grid.rxcards.favourite.d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.favourite.b f72997a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f72998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f72999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f73000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f73001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f73002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f73003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f73004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f73005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f73006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f73007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f73008m;
    public final int n;
    public final String o;
    public final String p;
    public final String q;
    public final Function0 r;

    public /* synthetic */ a(in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar, int i2, String str, Integer num, Integer num2, String str2, c cVar, d dVar, boolean z, String str3, int i3, int i4, String str4, String str5, Function0 function0, int i5) {
        this(bVar, true, false, i2, str, num, num2, str2, (i5 & 256) != 0 ? null : cVar, (i5 & 512) != 0 ? null : dVar, z, str3, i3, i4, (i5 & 16384) != 0 ? "" : str4, null, str5, function0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f72997a, aVar.f72997a) && this.b == aVar.b && this.f72998c == aVar.f72998c && this.f72999d == aVar.f72999d && Intrinsics.e(this.f73000e, aVar.f73000e) && Intrinsics.e(this.f73001f, aVar.f73001f) && Intrinsics.e(this.f73002g, aVar.f73002g) && Intrinsics.e(this.f73003h, aVar.f73003h) && Intrinsics.e(this.f73004i, aVar.f73004i) && Intrinsics.e(this.f73005j, aVar.f73005j) && this.f73006k == aVar.f73006k && Intrinsics.e(this.f73007l, aVar.f73007l) && this.f73008m == aVar.f73008m && this.n == aVar.n && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && Intrinsics.e(this.q, aVar.q) && Intrinsics.e(this.r, aVar.r);
    }

    public final int hashCode() {
        int iB = w.b(l.b(this.f72999d, w.c(w.c(this.f72997a.hashCode() * 31, 31, this.b), 31, this.f72998c), 31), 31, this.f73000e);
        Integer num = this.f73001f;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f73002g;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f73003h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        c cVar = this.f73004i;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        d dVar = this.f73005j;
        int iB2 = w.b(l.b(this.n, l.b(this.f73008m, w.b(w.c((iHashCode4 + (dVar == null ? 0 : dVar.hashCode())) * 31, 31, this.f73006k), 31, this.f73007l), 31), 31), 31, this.o);
        String str2 = this.p;
        return this.r.hashCode() + w.b((iB2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FavouriteRestaurantItemContext(section=");
        sb.append(this.f72997a);
        sb.append(", hasRating=");
        sb.append(this.b);
        sb.append(", isEnlarged=");
        h.C(sb, this.f72998c, ", position=", this.f72999d, ", screenName=");
        androidx.activity.a.y(this.f73001f, this.f73000e, ", dimensionWidth=", ", dimensionHeight=", sb);
        a1.y(this.f73002g, ", requestId=", this.f73003h, ", sectionViewModel=", sb);
        sb.append(this.f73004i);
        sb.append(", stackSectionViewModel=");
        sb.append(this.f73005j);
        sb.append(", adaptive=");
        androidx.compose.ui.unit.a.B(sb, this.f73006k, ", widgetId=", this.f73007l, ", numOfRows=");
        l.B(this.f73008m, this.n, ", numOfColumns=", ", gridWidgetId=", sb);
        androidx.compose.ui.unit.a.z(sb, this.o, ", theme=", this.p, ", tabId=");
        sb.append(this.q);
        sb.append(", isISPEnabled=");
        sb.append(this.r);
        sb.append(")");
        return sb.toString();
    }

    public a(in.swiggy.android.tejas.feature.home.grid.model.favourite.b bVar, boolean z, boolean z2, int i2, String str, Integer num, Integer num2, String str2, c cVar, d dVar, boolean z3, String str3, int i3, int i4, String str4, String str5, String str6, Function0 function0) {
        bVar.getClass();
        str.getClass();
        str3.getClass();
        str4.getClass();
        str6.getClass();
        this.f72997a = bVar;
        this.b = z;
        this.f72998c = z2;
        this.f72999d = i2;
        this.f73000e = str;
        this.f73001f = num;
        this.f73002g = num2;
        this.f73003h = str2;
        this.f73004i = cVar;
        this.f73005j = dVar;
        this.f73006k = z3;
        this.f73007l = str3;
        this.f73008m = i3;
        this.n = i4;
        this.o = str4;
        this.p = str5;
        this.q = str6;
        this.r = function0;
    }
}

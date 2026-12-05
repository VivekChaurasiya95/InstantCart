package in.swiggy.dls.do_component_kit.dineout.rdp.datamodel;

import androidx.camera.camera2.internal.l;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82753a;
    public final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f82754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f82756e;

    public a(int i2, int i3, int i4, String str, ArrayList arrayList) {
        str.getClass();
        this.f82753a = str;
        this.b = arrayList;
        this.f82754c = i2;
        this.f82755d = i3;
        this.f82756e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f82753a, aVar.f82753a) && this.b.equals(aVar.b) && this.f82754c == aVar.f82754c && this.f82755d == aVar.f82755d && this.f82756e == aVar.f82756e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f82756e) + l.b(this.f82755d, l.b(this.f82754c, androidx.activity.a.c(this.b, this.f82753a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutRestaurantHighlightDataModel(title=");
        sb.append(this.f82753a);
        sb.append(", contents=");
        sb.append(this.b);
        sb.append(", rowCount=");
        l.B(this.f82754c, this.f82755d, ", colCount=", ", backgroundColor=", sb);
        return l.r(sb, this.f82756e, ")");
    }
}

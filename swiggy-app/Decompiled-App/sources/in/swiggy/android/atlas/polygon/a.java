package in.swiggy.android.atlas.polygon;

import androidx.compose.ui.graphics.a0;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.u;
import kotlin.v;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f30480a;
    public final Integer b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f30481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a0 f30482d;

    public a(ArrayList arrayList, Integer num, a0 a0Var, a0 a0Var2) {
        this.f30480a = arrayList;
        this.b = num;
        this.f30481c = a0Var;
        this.f30482d = a0Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f30480a.equals(aVar.f30480a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f30481c, aVar.f30481c) && Intrinsics.e(this.f30482d, aVar.f30482d);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f30480a.hashCode() * 31;
        int iHashCode3 = 0;
        Integer num = this.b;
        int iHashCode4 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        a0 a0Var = this.f30481c;
        if (a0Var == null) {
            iHashCode = 0;
        } else {
            long j2 = a0Var.f7017a;
            u uVar = v.b;
            iHashCode = Long.hashCode(j2);
        }
        int i2 = (iHashCode4 + iHashCode) * 31;
        a0 a0Var2 = this.f30482d;
        if (a0Var2 != null) {
            long j3 = a0Var2.f7017a;
            u uVar2 = v.b;
            iHashCode3 = Long.hashCode(j3);
        }
        return i2 + iHashCode3;
    }

    public final String toString() {
        return "PolygonConfig(polygonList=" + this.f30480a + ", selectedIndex=" + this.b + ", selectionStrokeColor=" + this.f30481c + ", selectionFillColor=" + this.f30482d + ")";
    }
}

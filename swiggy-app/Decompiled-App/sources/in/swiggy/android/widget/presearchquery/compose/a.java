package in.swiggy.android.widget.presearchquery.compose;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f76140a;
    public final List b;

    public a(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f76140a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        Object obj2 = 8;
        Object objValueOf = Float.valueOf(-0.32f);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f76140a, aVar.f76140a) && Intrinsics.e(this.b, aVar.b) && objValueOf.equals(objValueOf) && obj2.equals(obj2);
    }

    public final int hashCode() {
        int iHashCode = (Float.valueOf(-0.32f).hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(13, this.f76140a.hashCode() * 31, 31), 31, this.b), 31, true)) * 31;
        Integer num = 8;
        return num.hashCode() + iHashCode;
    }

    public final String toString() {
        Float fValueOf = Float.valueOf(-0.32f);
        StringBuilder sbN = com.appsflyer.internal.k.n(this.f76140a, this.b, "Gradient(labelTextColor=", ", textSizeDp=13, borderColors=", ", showInnerShadow=true, letterSpacingPx=");
        sbN.append(fValueOf);
        sbN.append(", borderRadius=");
        sbN.append((Object) 8);
        sbN.append(")");
        return sbN.toString();
    }
}

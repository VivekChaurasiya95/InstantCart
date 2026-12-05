package in.swiggy.android.blpathways.datamodel;

import androidx.camera.camera2.internal.l;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30572a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f30574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f30575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f30576f;

    public b(String str, int i2, int i3, LinkedHashMap linkedHashMap, int i4, int i5) {
        str.getClass();
        this.f30572a = str;
        this.b = i2;
        this.f30573c = i3;
        this.f30574d = linkedHashMap;
        this.f30575e = i4;
        this.f30576f = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f30572a, bVar.f30572a) && this.b == bVar.b && this.f30573c == bVar.f30573c && this.f30574d.equals(bVar.f30574d) && this.f30575e == bVar.f30575e && this.f30576f == bVar.f30576f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30576f) + l.b(this.f30575e, (this.f30574d.hashCode() + l.b(this.f30573c, l.b(this.b, this.f30572a.hashCode() * 31, 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "Lottie(url=", this.f30572a, ", width=", ", height=");
        sbR.append(this.f30573c);
        sbR.append(", dynamicValuesMap=");
        sbR.append(this.f30574d);
        sbR.append(", repeatCount=");
        return androidx.compose.ui.unit.a.h(this.f30575e, this.f30576f, ", repeatMode=", ")", sbR);
    }
}

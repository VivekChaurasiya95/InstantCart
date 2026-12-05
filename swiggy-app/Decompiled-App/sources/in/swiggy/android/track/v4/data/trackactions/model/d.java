package in.swiggy.android.track.v4.data.trackactions.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VegClassifier f66769a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f66770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f66771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f66772e;

    public d(VegClassifier vegClassifier, String str, int i2, String str2, String str3) {
        vegClassifier.getClass();
        str.getClass();
        str2.getClass();
        this.f66769a = vegClassifier;
        this.b = str;
        this.f66770c = i2;
        this.f66771d = str2;
        this.f66772e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66769a, dVar.f66769a) && Intrinsics.e(this.b, dVar.b) && this.f66770c == dVar.f66770c && Intrinsics.e(this.f66771d, dVar.f66771d) && Intrinsics.e(this.f66772e, dVar.f66772e);
    }

    public final int hashCode() {
        int iB = w.b(l.b(this.f66770c, w.b(this.f66769a.hashCode() * 31, 31, this.b), 31), 31, this.f66771d);
        String str = this.f66772e;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderDetailsBillingItemData(vegClassifier=");
        sb.append(this.f66769a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", quantity=");
        androidx.compose.ui.unit.a.x(sb, this.f66770c, ", price=", this.f66771d, ", customisationText=");
        return l.v(sb, this.f66772e, ")");
    }
}

package in.swiggy.android.composer.feature.calendar.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37841a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37843d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f37844e;

    public b(int i2, int i3, int i4, String str, ArrayList arrayList) {
        this.f37841a = i2;
        this.b = i3;
        this.f37842c = str;
        this.f37843d = i4;
        this.f37844e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f37841a == bVar.f37841a && this.b == bVar.b && this.f37842c.equals(bVar.f37842c) && this.f37843d == bVar.f37843d && this.f37844e.equals(bVar.f37844e);
    }

    public final int hashCode() {
        return this.f37844e.hashCode() + l.b(this.f37843d, w.b(l.b(this.b, Integer.hashCode(this.f37841a) * 31, 31), 31, this.f37842c), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("CalendarMonth(index=", ", monthId=", this.f37841a, this.b, ", monthName=");
        androidx.compose.ui.unit.a.y(sbU, this.f37842c, ", year=", this.f37843d, ", items=");
        return androidx.activity.a.l(")", sbU, this.f37844e);
    }
}

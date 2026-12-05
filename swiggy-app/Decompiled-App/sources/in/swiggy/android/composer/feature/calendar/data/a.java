package in.swiggy.android.composer.feature.calendar.data;

import androidx.camera.camera2.internal.l;
import androidx.compose.runtime.h1;
import com.appsflyer.internal.k;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37836a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h1 f37838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37840f;

    public a(int i2, int i3, String str, h1 h1Var, boolean z, boolean z2) {
        str.getClass();
        this.f37836a = i2;
        this.b = i3;
        this.f37837c = str;
        this.f37838d = h1Var;
        this.f37839e = z;
        this.f37840f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f37836a == aVar.f37836a && this.b == aVar.b && Intrinsics.e(this.f37837c, aVar.f37837c) && this.f37838d == aVar.f37838d && this.f37839e == aVar.f37839e && this.f37840f == aVar.f37840f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f37840f) + w.c((this.f37838d.hashCode() + w.b(l.b(this.b, Integer.hashCode(this.f37836a) * 31, 31), 31, this.f37837c)) * 31, 31, this.f37839e);
    }

    public final String toString() {
        StringBuilder sbU = w.u("CalendarDate(index=", ", day=", this.f37836a, this.b, ", dayText=");
        sbU.append(this.f37837c);
        sbU.append(", selected=");
        sbU.append(this.f37838d);
        sbU.append(", enabled=");
        return k.k(sbU, this.f37839e, ", isCurrentDay=", this.f37840f, ")");
    }
}

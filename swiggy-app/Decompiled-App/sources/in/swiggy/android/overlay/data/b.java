package in.swiggy.android.overlay.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f61254a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OverlayType f61255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Function0 f61256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient Function0 f61257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient boolean f61258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f61259g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f61260h;

    public /* synthetic */ b(int i2, List list, OverlayType overlayType, Function0 function0, Function0 function1, boolean z, String str, int i3) {
        this(i2, list, overlayType, function0, function1, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? "--" : str, true);
    }

    public final Function0 a() {
        return this.f61257e;
    }

    public final OverlayType b() {
        return this.f61255c;
    }

    public final int c() {
        return this.f61254a;
    }

    public final List d() {
        return this.b;
    }

    public final Function0 e() {
        return this.f61256d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f61254a == bVar.f61254a && Intrinsics.e(this.b, bVar.b) && this.f61255c == bVar.f61255c && Intrinsics.e(this.f61256d, bVar.f61256d) && Intrinsics.e(this.f61257e, bVar.f61257e) && this.f61258f == bVar.f61258f && Intrinsics.e(this.f61259g, bVar.f61259g) && this.f61260h == bVar.f61260h;
    }

    public final boolean f() {
        return this.f61258f;
    }

    public final boolean g() {
        return this.f61260h;
    }

    public final int hashCode() {
        int iHashCode = (this.f61255c.hashCode() + l.d(Integer.hashCode(this.f61254a) * 31, 31, this.b)) * 31;
        Function0 function0 = this.f61256d;
        return Boolean.hashCode(this.f61260h) + w.b(w.c(androidx.activity.a.e(this.f61257e, (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31, 31), 31, this.f61258f), 31, this.f61259g);
    }

    public final String toString() {
        return this.f61254a + ", " + this.b + ", " + this.f61255c + ", " + (this.f61256d != null) + ", " + this.f61258f + ", " + this.f61259g + ", " + this.f61260h;
    }

    public b(int i2, List list, OverlayType overlayType, Function0 function0, Function0 function1, boolean z, String str, boolean z2) {
        list.getClass();
        overlayType.getClass();
        str.getClass();
        this.f61254a = i2;
        this.b = list;
        this.f61255c = overlayType;
        this.f61256d = function0;
        this.f61257e = function1;
        this.f61258f = z;
        this.f61259g = str;
        this.f61260h = z2;
    }
}

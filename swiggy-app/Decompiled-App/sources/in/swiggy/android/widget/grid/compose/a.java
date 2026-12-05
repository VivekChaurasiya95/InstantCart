package in.swiggy.android.widget.grid.compose;

import android.graphics.Color;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f71477a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f71478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f71479d;

    public a(float f2, float f3, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f71477a = f2;
        this.b = f3;
        this.f71478c = str;
        this.f71479d = str2;
    }

    public final long a() {
        long jB;
        String str = this.f71479d;
        str.getClass();
        String str2 = this.f71478c;
        if (str2 == null) {
            jB = androidx.compose.ui.graphics.i0.b(Color.parseColor(str));
        } else {
            try {
                jB = androidx.compose.ui.graphics.i0.b(Color.parseColor(str2));
            } catch (Exception unused) {
                jB = androidx.compose.ui.graphics.i0.b(Color.parseColor(str));
            }
        }
        return androidx.compose.ui.graphics.a0.c(this.b, jB, 14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f71477a, aVar.f71477a) == 0 && Float.compare(this.b, aVar.b) == 0 && Intrinsics.e(this.f71478c, aVar.f71478c) && Intrinsics.e(this.f71479d, aVar.f71479d);
    }

    public final int hashCode() {
        return this.f71479d.hashCode() + defpackage.w.b(androidx.appcompat.widget.a1.c(this.b, Float.hashCode(this.f71477a) * 31, 31), 31, this.f71478c);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.w(defpackage.w.t("DotDataModel(height=", this.f71477a, ", alpha=", this.b, ", color="), this.f71478c, ", defaultColor=", this.f71479d, ")");
    }
}

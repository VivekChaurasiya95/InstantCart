package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82384a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f82385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f82386d;

    public b(String str, float f2, float f3, float f4) {
        str.getClass();
        this.f82384a = str;
        this.b = f2;
        this.f82385c = f3;
        this.f82386d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82384a, bVar.f82384a) && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.f82385c, bVar.f82385c) == 0 && Float.compare(this.f82386d, bVar.f82386d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f82386d) + a1.c(this.f82385c, a1.c(this.b, this.f82384a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(com.google.android.gms.internal.ads.a.j("BorderStyle(color=", this.f82384a, ", height=", this.b, ", blurValue="), this.f82385c, ", opacity=", this.f82386d, ")");
    }
}

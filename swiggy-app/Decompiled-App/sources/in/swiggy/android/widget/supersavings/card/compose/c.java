package in.swiggy.android.widget.supersavings.card.compose;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78782a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78784d;

    public c(String str, String str2, String str3, String str4) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f78782a = str;
        this.b = str2;
        this.f78783c = str3;
        this.f78784d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78782a, cVar.f78782a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f78783c, cVar.f78783c) && Intrinsics.e(this.f78784d, cVar.f78784d);
    }

    public final int hashCode() {
        return this.f78784d.hashCode() + w.b(w.b(this.f78782a.hashCode() * 31, 31, this.b), 31, this.f78783c);
    }

    public final String toString() {
        return l.w(w.w("SuperSavingsBreakUpItemData(title=", this.f78782a, ", subtitle=", this.b, ", titleColor="), this.f78783c, ", subtitleColor=", this.f78784d, ")");
    }
}

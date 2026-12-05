package in.swiggy.android.dogallery.ui;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47106a;
    public final Rect b;

    public f(String str, Rect rect) {
        str.getClass();
        this.f47106a = str;
        this.b = rect;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f47106a, fVar.f47106a) && this.b.equals(fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f47106a.hashCode() * 31);
    }

    public final String toString() {
        return "RecognizedLine(text=" + this.f47106a + ", bounds=" + this.b + ")";
    }
}

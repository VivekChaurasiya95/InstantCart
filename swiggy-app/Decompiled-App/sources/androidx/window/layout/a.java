package androidx.window.layout;

import android.graphics.Rect;
import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.window.core.a f12319a;
    public final float b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Rect rect, float f2) {
        this(new androidx.window.core.a(rect), f2);
        rect.getClass();
    }

    public final Rect a() {
        androidx.window.core.a aVar = this.f12319a;
        aVar.getClass();
        return new Rect(aVar.f12316a, aVar.b, aVar.f12317c, aVar.f12318d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!a.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        a aVar = (a) obj;
        return Intrinsics.e(this.f12319a, aVar.f12319a) && this.b == aVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.f12319a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WindowMetrics(_bounds=");
        sb.append(this.f12319a);
        sb.append(", density=");
        return a1.k(sb, this.b, ')');
    }

    public a(androidx.window.core.a aVar, float f2) {
        this.f12319a = aVar;
        this.b = f2;
    }
}

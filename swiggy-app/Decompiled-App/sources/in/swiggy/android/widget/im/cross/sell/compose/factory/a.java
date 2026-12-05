package in.swiggy.android.widget.im.cross.sell.compose.factory;

import in.swiggy.android.commonsui.bindingadapters.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73461a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b0 f73462c;

    public a(String str, int i2, b0 b0Var) {
        str.getClass();
        this.f73461a = str;
        this.b = i2;
        this.f73462c = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f73461a, aVar.f73461a) && this.b == aVar.b && this.f73462c == aVar.f73462c;
        }
        return false;
    }

    public final int hashCode() {
        return this.f73462c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f73461a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "ChildEntry(hostSlotId=", this.f73461a, ", columnIndex=", ", tokenProvider=");
        sbR.append(this.f73462c);
        sbR.append(")");
        return sbR.toString();
    }
}

package in.swiggy.android.dogallery.ui;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f47104a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f47105c;

    public e(int i2, int i3, List list) {
        list.getClass();
        this.f47104a = i2;
        this.b = i3;
        this.f47105c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f47104a == eVar.f47104a && this.b == eVar.b && Intrinsics.e(this.f47105c, eVar.f47105c);
    }

    public final int hashCode() {
        return this.f47105c.hashCode() + l.b(this.b, Integer.hashCode(this.f47104a) * 31, 31);
    }

    public final String toString() {
        return a1.m(w.u("PageOcrData(width=", ", height=", this.f47104a, this.b, ", lines="), this.f47105c, ")");
    }
}

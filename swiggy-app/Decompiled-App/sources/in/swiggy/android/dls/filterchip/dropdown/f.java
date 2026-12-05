package in.swiggy.android.dls.filterchip.dropdown;

import android.view.View;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f45054a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f45055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dls.a f45056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f45057e;

    public f(boolean z, View view, in.swiggy.android.dls.a aVar, boolean z2) {
        view.getClass();
        this.f45054a = z;
        this.b = true;
        this.f45055c = view;
        this.f45056d = aVar;
        this.f45057e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f45054a == fVar.f45054a && this.b == fVar.b && Intrinsics.e(this.f45055c, fVar.f45055c) && Intrinsics.e(this.f45056d, fVar.f45056d) && this.f45057e == fVar.f45057e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f45057e) + ((this.f45056d.hashCode() + ((this.f45055c.hashCode() + w.c(Boolean.hashCode(this.f45054a) * 31, 31, this.b)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbQ = x0.q("Chip(isSelected=", ", isEnabled=", ", view=", this.f45054a, this.b);
        sbQ.append(this.f45055c);
        sbQ.append(", componentAccessibilityInfo=");
        sbQ.append(this.f45056d);
        sbQ.append(", isDropDownChevronVisible=");
        return w.q(sbQ, this.f45057e, ")");
    }
}

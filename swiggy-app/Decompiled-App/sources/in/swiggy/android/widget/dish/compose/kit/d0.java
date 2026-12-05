package in.swiggy.android.widget.dish.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements in.swiggy.android.widget.compose.kit.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70882a;
    public final MenuCategoryHeaderKind b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70883c;

    public d0(String str, MenuCategoryHeaderKind menuCategoryHeaderKind, boolean z) {
        str.getClass();
        menuCategoryHeaderKind.getClass();
        this.f70882a = str;
        this.b = menuCategoryHeaderKind;
        this.f70883c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f70882a, d0Var.f70882a) && this.b == d0Var.b && this.f70883c == d0Var.f70883c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f70883c) + ((this.b.hashCode() + (this.f70882a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuCategoryExpansionChangedHostEvent(headerId=");
        sb.append(this.f70882a);
        sb.append(", kind=");
        sb.append(this.b);
        sb.append(", isExpanded=");
        return defpackage.w.q(sb, this.f70883c, ")");
    }
}

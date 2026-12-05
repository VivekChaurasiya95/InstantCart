package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.g f2836a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.animation.core.b0 f2837c;

    public t(androidx.compose.animation.core.b0 b0Var, androidx.compose.ui.g gVar, Function1 function1) {
        this.f2836a = gVar;
        this.b = function1;
        this.f2837c = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.f2836a.equals(tVar.f2836a) && this.b.equals(tVar.b) && Intrinsics.e(this.f2837c, tVar.f2837c);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f2837c.hashCode() + androidx.activity.a.b(this.f2836a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f2836a + ", size=" + this.b + ", animationSpec=" + this.f2837c + ", clip=true)";
    }
}

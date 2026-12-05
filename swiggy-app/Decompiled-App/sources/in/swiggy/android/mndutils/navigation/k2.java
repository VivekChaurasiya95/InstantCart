package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57312a;
    public final in.swiggy.android.tejas.feature.instamart.pathways.model.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f57313c;

    public k2(boolean z, in.swiggy.android.tejas.feature.instamart.pathways.model.b bVar, Function1 function1) {
        bVar.getClass();
        this.f57312a = z;
        this.b = bVar;
        this.f57313c = function1;
    }

    public final Function1 a() {
        return this.f57313c;
    }

    public final in.swiggy.android.tejas.feature.instamart.pathways.model.b b() {
        return this.b;
    }

    public final boolean c() {
        return this.f57312a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k2)) {
            return false;
        }
        k2 k2Var = (k2) obj;
        return this.f57312a == k2Var.f57312a && Intrinsics.e(this.b, k2Var.b) && this.f57313c.equals(k2Var.f57313c);
    }

    public final int hashCode() {
        return this.f57313c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.f57312a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PathwayOnboarding(show=");
        sb.append(this.f57312a);
        sb.append(", dataModel=");
        sb.append(this.b);
        sb.append(", action=");
        return androidx.activity.a.q(sb, this.f57313c, ")");
    }
}

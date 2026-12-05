package in.swiggy.dls.im.componentkit.items;

import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f83989a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f83990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f83991d;

    public s0(List list, Function0 function0, boolean z, boolean z2) {
        list.getClass();
        this.f83989a = list;
        this.b = function0;
        this.f83990c = z;
        this.f83991d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return Intrinsics.e(this.f83989a, s0Var.f83989a) && this.b.equals(s0Var.b) && this.f83990c == s0Var.f83990c && this.f83991d == s0Var.f83991d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f83991d) + defpackage.w.c(androidx.activity.a.e(this.b, this.f83989a.hashCode() * 31, 31), 31, this.f83990c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QATagDataModel(tags=");
        sb.append(this.f83989a);
        sb.append(", onClickListener=");
        sb.append(this.b);
        sb.append(", inStock=");
        return com.appsflyer.internal.k.k(sb, this.f83990c, ", isAIAttributesAvailable=", this.f83991d, ")");
    }
}

package androidx.navigation;

import android.os.Bundle;
import androidx.core.view.d2;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f11046a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11048d;

    public j(o0 o0Var, boolean z, Object obj, boolean z2) {
        if (!o0Var.f11077a && z) {
            kotlinx.io.a.q(o0Var.b().concat(" does not allow nullable values"));
            throw null;
        }
        if (!z && z2 && obj == null) {
            d2.h(o0Var.b(), "Argument with type ", " has null value but is not nullable.");
            throw null;
        }
        this.f11046a = o0Var;
        this.b = z;
        this.f11048d = obj;
        this.f11047c = z2;
    }

    public final o0 a() {
        return this.f11046a;
    }

    public final boolean b() {
        return this.f11047c;
    }

    public final void c(Bundle bundle, String str) {
        Object obj;
        str.getClass();
        if (!this.f11047c || (obj = this.f11048d) == null) {
            return;
        }
        this.f11046a.e(bundle, str, obj);
    }

    public final boolean d(Bundle bundle, String str) {
        str.getClass();
        if (!this.b && bundle.containsKey(str) && com.google.android.play.core.appupdate.b.w0(bundle, str)) {
            return false;
        }
        try {
            this.f11046a.a(bundle, str);
            return true;
        } catch (IllegalStateException unused) {
            return false;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (this.b != jVar.b || this.f11047c != jVar.f11047c || !this.f11046a.equals(jVar.f11046a)) {
            return false;
        }
        Object obj2 = jVar.f11048d;
        Object obj3 = this.f11048d;
        if (obj3 != null) {
            return obj3.equals(obj2);
        }
        return obj2 == null;
    }

    public final int hashCode() {
        int iHashCode = ((((this.f11046a.hashCode() * 31) + (this.b ? 1 : 0)) * 31) + (this.f11047c ? 1 : 0)) * 31;
        Object obj = this.f11048d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(kotlin.jvm.internal.q.a(j.class).f());
        sb.append(" Type: " + this.f11046a);
        sb.append(" Nullable: " + this.b);
        if (this.f11047c) {
            sb.append(" DefaultValue: " + this.f11048d);
        }
        return sb.toString();
    }
}

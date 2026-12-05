package in.swiggy.android.commons.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f32015a;
    public boolean b;

    public l(Object obj) {
        this.f32015a = obj;
    }

    public final Object a() {
        if (this.b) {
            return null;
        }
        this.b = true;
        return this.f32015a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!l.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        l lVar = (l) obj;
        return Intrinsics.e(this.f32015a, lVar.f32015a) && this.b == lVar.b;
    }

    public final int hashCode() {
        Object obj = this.f32015a;
        return Boolean.hashCode(this.b) + ((obj != null ? obj.hashCode() : 0) * 31);
    }
}

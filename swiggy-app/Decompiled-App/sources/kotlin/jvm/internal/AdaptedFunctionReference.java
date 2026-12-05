package kotlin.jvm.internal;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class AdaptedFunctionReference implements k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f87417a;
    public final Class b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f87418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f87419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f87420e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f87421f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f87422g;

    public AdaptedFunctionReference(int i2, Object obj, Class cls, String str, String str2, int i3) {
        this.f87417a = obj;
        this.b = cls;
        this.f87418c = str;
        this.f87419d = str2;
        this.f87420e = (i3 & 1) == 1;
        this.f87421f = i2;
        this.f87422g = i3 >> 1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdaptedFunctionReference)) {
            return false;
        }
        AdaptedFunctionReference adaptedFunctionReference = (AdaptedFunctionReference) obj;
        return this.f87420e == adaptedFunctionReference.f87420e && this.f87421f == adaptedFunctionReference.f87421f && this.f87422g == adaptedFunctionReference.f87422g && Intrinsics.e(this.f87417a, adaptedFunctionReference.f87417a) && this.b.equals(adaptedFunctionReference.b) && this.f87418c.equals(adaptedFunctionReference.f87418c) && this.f87419d.equals(adaptedFunctionReference.f87419d);
    }

    @Override // kotlin.jvm.internal.k
    public final int getArity() {
        return this.f87421f;
    }

    public final int hashCode() {
        Object obj = this.f87417a;
        return ((((defpackage.w.b(defpackage.w.b((this.b.hashCode() + ((obj != null ? obj.hashCode() : 0) * 31)) * 31, 31, this.f87418c), 31, this.f87419d) + (this.f87420e ? 1231 : 1237)) * 31) + this.f87421f) * 31) + this.f87422g;
    }

    public final String toString() {
        q.f87457a.getClass();
        return r.a(this);
    }
}

package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends o0 {
    public final Class r;

    public k0(Class cls) {
        super(true);
        if (!Parcelable.class.isAssignableFrom(cls)) {
            coil.request.f.h(cls, " does not implement Parcelable.");
            throw null;
        }
        try {
            this.r = Class.forName("[L" + cls.getName() + ';');
        } catch (ClassNotFoundException e2) {
            kotlinx.io.a.n(e2);
            throw null;
        }
    }

    @Override // androidx.navigation.o0
    public final Object a(Bundle bundle, String str) {
        bundle.getClass();
        str.getClass();
        return (Parcelable[]) bundle.get(str);
    }

    @Override // androidx.navigation.o0
    public final String b() {
        return this.r.getName();
    }

    @Override // androidx.navigation.o0
    /* JADX INFO: renamed from: d */
    public final Object h(String str) {
        str.getClass();
        throw new UnsupportedOperationException("Arrays don't support default values.");
    }

    @Override // androidx.navigation.o0
    public final void e(Bundle bundle, String str, Object obj) {
        Parcelable[] parcelableArr = (Parcelable[]) obj;
        str.getClass();
        this.r.cast(parcelableArr);
        bundle.putParcelableArray(str, parcelableArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !k0.class.equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.e(this.r, ((k0) obj).r);
    }

    @Override // androidx.navigation.o0
    public final boolean g(Object obj, Object obj2) {
        return kotlin.collections.t.b((Parcelable[]) obj, (Parcelable[]) obj2);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }
}

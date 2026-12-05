package androidx.navigation;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends o0 {
    public final Class r;

    public m0(Class cls) {
        super(true);
        if (!Serializable.class.isAssignableFrom(cls)) {
            coil.request.f.h(cls, " does not implement Serializable.");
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
        return (Serializable[]) bundle.get(str);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.Serializable, java.io.Serializable[], java.lang.Object] */
    @Override // androidx.navigation.o0
    public final void e(Bundle bundle, String str, Object obj) {
        ?? r3 = (Serializable[]) obj;
        str.getClass();
        this.r.cast(r3);
        bundle.putSerializable(str, r3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !m0.class.equals(obj.getClass())) {
            return false;
        }
        return Intrinsics.e(this.r, ((m0) obj).r);
    }

    @Override // androidx.navigation.o0
    public final boolean g(Object obj, Object obj2) {
        return kotlin.collections.t.b((Serializable[]) obj, (Serializable[]) obj2);
    }

    public final int hashCode() {
        return this.r.hashCode();
    }
}

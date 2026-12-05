package kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements kotlin.reflect.c, d, n {

    @NotNull
    public static final e b = new e(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Map f87437c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f87438a;

    static {
        List listJ = kotlin.collections.a0.j(Function0.class, Function1.class, Function2.class, kotlin.jvm.functions.c.class, kotlin.jvm.functions.d.class, kotlin.jvm.functions.e.class, kotlin.jvm.functions.f.class, kotlin.jvm.functions.g.class, kotlin.jvm.functions.h.class, kotlin.jvm.functions.i.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, kotlin.jvm.functions.a.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, androidx.compose.runtime.internal.c.class, kotlin.jvm.functions.b.class);
        ArrayList arrayList = new ArrayList(b0.q(listJ, 10));
        int i2 = 0;
        for (Object obj : listJ) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            arrayList.add(new Pair((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        f87437c = p0.n(arrayList);
    }

    public f(Class cls) {
        cls.getClass();
        this.f87438a = cls;
    }

    @Override // kotlin.jvm.internal.d
    public final Class d() {
        return this.f87438a;
    }

    public final String e() {
        String strA;
        b.getClass();
        Class cls = this.f87438a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String strA2 = e.a(cls.getName());
            return strA2 == null ? cls.getCanonicalName() : strA2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (strA = e.a(componentType.getName())) != null) {
            strConcat = strA.concat("Array");
        }
        return strConcat == null ? "kotlin.Array" : strConcat;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof f) && com.facebook.appevents.internal.e.v(this).equals(com.facebook.appevents.internal.e.v((kotlin.reflect.c) obj));
    }

    public final String f() {
        String strB;
        b.getClass();
        Class cls = this.f87438a;
        cls.getClass();
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String strB2 = e.b(cls.getName());
                return strB2 == null ? cls.getSimpleName() : strB2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (strB = e.b(componentType.getName())) != null) {
                strConcat = strB.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return StringsKt.j0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            return StringsKt.i0('$', simpleName, simpleName);
        }
        return StringsKt.j0(simpleName, enclosingConstructor.getName() + '$', simpleName);
    }

    @Override // kotlin.jvm.internal.n
    public final GenericDeclaration findJavaDeclaration() {
        return this.f87438a;
    }

    public final boolean g(Object obj) {
        b.getClass();
        Class clsV = this.f87438a;
        clsV.getClass();
        Map map = f87437c;
        map.getClass();
        Integer num = (Integer) map.get(clsV);
        if (num != null) {
            return u.H(num.intValue(), obj);
        }
        if (clsV.isPrimitive()) {
            clsV = com.facebook.appevents.internal.e.v(q.a(clsV));
        }
        return clsV.isInstance(obj);
    }

    public final int hashCode() {
        return com.facebook.appevents.internal.e.v(this).hashCode();
    }

    public final String toString() {
        return this.f87438a.toString() + " (Kotlin reflection is not available)";
    }
}

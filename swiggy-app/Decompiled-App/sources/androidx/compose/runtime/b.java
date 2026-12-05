package androidx.compose.runtime;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    void a(int i2, int i3, int i4);

    void b(int i2, int i3);

    default void c(Object obj, Function2 function2) {
        function2.invoke(f(), obj);
    }

    void d(int i2, Object obj);

    default void e() {
    }

    Object f();

    void h(int i2, Object obj);

    void i(Object obj);

    default void j() {
        Object objF = f();
        k kVar = objF instanceof k ? (k) objF : null;
        if (kVar != null) {
            kVar.b();
        }
    }

    void l();
}

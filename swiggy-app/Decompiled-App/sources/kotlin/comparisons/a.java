package kotlin.comparisons;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static androidx.camera.core.internal.compat.workaround.a a(Function1... function1Arr) {
        if (function1Arr.length > 0) {
            return new androidx.camera.core.internal.compat.workaround.a(function1Arr, 7);
        }
        com.google.gson.internal.c.t("Failed requirement.");
        return null;
    }

    public static int b(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }
}

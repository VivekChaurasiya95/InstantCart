package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public interface l1 {
    Object a();

    Object b();

    default boolean c(Object obj, Object obj2) {
        return Intrinsics.e(obj, b()) && Intrinsics.e(obj2, a());
    }
}

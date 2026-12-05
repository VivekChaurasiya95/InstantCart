package kotlin.coroutines;

import androidx.compose.foundation.text.h2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {
    public static CoroutineContext.Element a(CoroutineContext.Element element, h hVar) {
        hVar.getClass();
        if (Intrinsics.e(element.getKey(), hVar)) {
            return element;
        }
        return null;
    }

    public static CoroutineContext b(CoroutineContext.Element element, h hVar) {
        hVar.getClass();
        return Intrinsics.e(element.getKey(), hVar) ? EmptyCoroutineContext.f87364a : element;
    }

    public static CoroutineContext c(CoroutineContext.Element element, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        return coroutineContext == EmptyCoroutineContext.f87364a ? element : (CoroutineContext) coroutineContext.fold(element, new h2(6));
    }
}

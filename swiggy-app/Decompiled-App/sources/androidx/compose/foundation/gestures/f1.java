package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public interface f1 {
    boolean a();

    default boolean b() {
        return true;
    }

    Object c(MutatePriority mutatePriority, Function2 function2, kotlin.coroutines.d dVar);

    default boolean d() {
        return true;
    }

    float e(float f2);
}

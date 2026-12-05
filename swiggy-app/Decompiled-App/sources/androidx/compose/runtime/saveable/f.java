package androidx.compose.runtime.saveable;

import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public interface f {
    e a(String str, Function0 function0);

    Map c();

    boolean canBeSaved(Object obj);

    Object d(String str);
}

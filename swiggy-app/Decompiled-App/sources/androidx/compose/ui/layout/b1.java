package androidx.compose.ui.layout;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface b1 extends w {
    a1 C0(int i2, int i3, Map map, Function1 function1, Function1 function2);

    default a1 c0(int i2, int i3, Map map, Function1 function1) {
        return C0(i2, i3, map, null, function1);
    }
}

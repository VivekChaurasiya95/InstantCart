package in.swiggy.android.bottombar.interfaces;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    default void D0(String str, String str2, Function1 function1) {
        function1.invoke(Boolean.TRUE);
    }
}

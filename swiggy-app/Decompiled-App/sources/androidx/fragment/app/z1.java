package androidx.fragment.app;

import androidx.lifecycle.ViewModelLazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z1 {
    public static final ViewModelLazy a(Fragment fragment, kotlin.jvm.internal.f fVar, Function0 function0, Function0 function1, Function0 function2) {
        return new ViewModelLazy(fVar, function0, function2, function1);
    }
}

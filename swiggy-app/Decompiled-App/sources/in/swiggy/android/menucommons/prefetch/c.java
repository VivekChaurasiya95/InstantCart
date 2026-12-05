package in.swiggy.android.menucommons.prefetch;

import java.util.function.BiFunction;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56144a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ c(int i2, Function2 function2) {
        this.f56144a = i2;
        this.b = function2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i2 = this.f56144a;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                return (d) ((b) function2).invoke(obj, obj2);
            case 1:
                return (d) ((in.swiggy.android.instamartcommons.fragments.b) function2).invoke(obj, obj2);
            default:
                return (Integer) ((in.swiggy.android.mvvm.viewmodels.address.e) function2).invoke(obj, obj2);
        }
    }
}

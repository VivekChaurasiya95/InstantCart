package in.swiggy.android.commons.rxjava;

import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31916a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ a(int i2, Function0 function0) {
        this.f31916a = i2;
        this.b = function0;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.f31916a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            default:
                function0.invoke();
                break;
        }
        return Boolean.TRUE;
    }
}

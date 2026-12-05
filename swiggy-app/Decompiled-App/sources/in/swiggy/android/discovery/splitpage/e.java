package in.swiggy.android.discovery.splitpage;

import in.swiggy.android.discovery.pageviewmodels.z;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42518a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ e(int i2, Function1 function1) {
        this.f42518a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f42518a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((c) function1).invoke(obj);
                break;
            case 1:
                ((z) function1).invoke(obj);
                break;
            default:
                ((c) function1).invoke(obj);
                break;
        }
    }
}

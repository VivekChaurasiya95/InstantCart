package in.swiggy.android.discovery.usecases;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class v implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42985a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ v(int i2, Function1 function1) {
        this.f42985a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f42985a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((t) function1).invoke(obj);
                break;
            case 1:
                ((t) function1).invoke(obj);
                break;
            case 2:
                ((t) function1).invoke(obj);
                break;
            case 3:
                ((a0) function1).invoke(obj);
                break;
            case 4:
                ((a0) function1).invoke(obj);
                break;
            case 5:
                ((k0) function1).invoke(obj);
                break;
            case 6:
                ((in.swiggy.android.discovery.pageviewmodels.z) function1).invoke(obj);
                break;
            default:
                ((p1) function1).invoke(obj);
                break;
        }
    }
}

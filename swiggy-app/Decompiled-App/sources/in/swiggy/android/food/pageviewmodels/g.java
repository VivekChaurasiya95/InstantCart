package in.swiggy.android.food.pageviewmodels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50934a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ g(int i2, Function1 function1) {
        this.f50934a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f50934a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((d) function1).invoke(obj);
                break;
            case 1:
                ((d) function1).invoke(obj);
                break;
            case 2:
                ((d) function1).invoke(obj);
                break;
            case 3:
                ((d) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.dls.span.d) function1).invoke(obj);
                break;
        }
    }
}

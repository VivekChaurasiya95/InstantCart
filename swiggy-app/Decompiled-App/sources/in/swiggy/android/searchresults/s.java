package in.swiggy.android.searchresults;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class s implements io.reactivex.functions.b, io.reactivex.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64107a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ s(int i2, Function1 function1) {
        this.f64107a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f64107a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.orderdetails.viewmodel.account.c) function1).invoke(obj);
                break;
            case 1:
                ((p) function1).invoke(obj);
                break;
            case 2:
            default:
                ((p) function1).invoke(obj);
                break;
            case 3:
                ((v) function1).invoke(obj);
                break;
            case 4:
                ((androidx.compose.foundation.lazy.layout.c0) function1).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        t tVar = (t) this.b;
        obj.getClass();
        return (in.swiggy.android.searchkit.h) tVar.invoke(obj);
    }
}

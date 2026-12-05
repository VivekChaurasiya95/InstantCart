package in.swiggy.android.orderdetails.viewmodel.account;

import io.reactivex.t;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class i implements io.reactivex.functions.c, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61212a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ i(int i2, Function1 function1) {
        this.f61212a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f61212a;
        j jVar = (j) this.b;
        switch (i2) {
            case 1:
                jVar.invoke(obj);
                break;
            default:
                jVar.invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        j jVar = (j) this.b;
        obj.getClass();
        return (t) jVar.invoke(obj);
    }
}

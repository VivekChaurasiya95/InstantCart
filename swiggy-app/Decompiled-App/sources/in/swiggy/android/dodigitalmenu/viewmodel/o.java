package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46465a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ o(int i2, Function1 function1) {
        this.f46465a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f46465a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((n) function1).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.dls.compose.addbutton.u) function1).invoke(obj);
                break;
            case 2:
                ((s) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.dls.compose.addbutton.u) function1).invoke(obj);
                break;
        }
    }
}

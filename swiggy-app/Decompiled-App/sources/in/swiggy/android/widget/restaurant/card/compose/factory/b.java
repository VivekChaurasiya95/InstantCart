package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76846a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f76846a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f76846a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((a) function1).invoke(obj);
                break;
            case 1:
                ((f) function1).invoke(obj);
                break;
            case 2:
                ((f) function1).invoke(obj);
                break;
            case 3:
                ((t) function1).invoke(obj);
                break;
            default:
                ((t) function1).invoke(obj);
                break;
        }
    }
}

package in.swiggy.android.partialcart;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements io.reactivex.functions.c, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61671a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ g(int i2, Function1 function1) {
        this.f61671a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f61671a;
        Function1 function1 = this.b;
        switch (i2) {
            case 1:
                ((h) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) function1).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.c
    public Object apply(Object obj) {
        h hVar = (h) this.b;
        obj.getClass();
        return (Pair) hVar.invoke(obj);
    }
}

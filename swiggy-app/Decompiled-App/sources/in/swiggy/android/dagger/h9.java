package in.swiggy.android.dagger;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h9 implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39735a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ h9(int i2, Function1 function1) {
        this.f39735a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final /* synthetic */ void accept(Object obj) {
        int i2 = this.f39735a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(obj);
                break;
            default:
                function1.invoke(obj);
                break;
        }
    }
}

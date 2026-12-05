package in.swiggy.android.widget.grid.dish.first.compose.factory;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class l implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71997a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ l(int i2, Function1 function1) {
        this.f71997a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f71997a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((j) function1).invoke(obj);
                break;
            default:
                ((androidx.activity.compose.c) function1).invoke(obj);
                break;
        }
    }
}

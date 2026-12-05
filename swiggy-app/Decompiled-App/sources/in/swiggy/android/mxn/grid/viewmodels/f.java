package in.swiggy.android.mxn.grid.viewmodels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59577a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(int i2, Function1 function1) {
        this.f59577a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f59577a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((e) function1).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) function1).invoke(obj);
                break;
            case 2:
                ((e) function1).invoke(obj);
                break;
            case 3:
                ((s) function1).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.mxn.feature.reels.analytics.a) function1).invoke(obj);
                break;
            case 5:
                ((s) function1).invoke(obj);
                break;
            default:
                ((v) function1).invoke(obj);
                break;
        }
    }
}

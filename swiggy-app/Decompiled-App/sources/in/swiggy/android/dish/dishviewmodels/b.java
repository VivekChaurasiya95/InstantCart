package in.swiggy.android.dish.dishviewmodels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43519a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f43519a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f43519a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((a) function1).invoke(obj);
                break;
            case 1:
                ((in.swiggy.android.discovery.pageviewmodels.z) function1).invoke(obj);
                break;
            case 2:
                ((a) function1).invoke(obj);
                break;
            case 3:
                ((in.swiggy.android.discovery.pageviewmodels.z) function1).invoke(obj);
                break;
            case 4:
                ((z) function1).invoke(obj);
                break;
            case 5:
                ((in.swiggy.android.discovery.pageviewmodels.z) function1).invoke(obj);
                break;
            case 6:
                ((z) function1).invoke(obj);
                break;
            case 7:
                ((in.swiggy.android.discovery.pageviewmodels.z) function1).invoke(obj);
                break;
            case 8:
                ((a) function1).invoke(obj);
                break;
            case 9:
                ((f0) function1).invoke(obj);
                break;
            case 10:
                ((androidx.compose.foundation.i) function1).invoke(obj);
                break;
            case 11:
                ((f0) function1).invoke(obj);
                break;
            case 12:
                ((m0) function1).invoke(obj);
                break;
            case 13:
                ((f0) function1).invoke(obj);
                break;
            case 14:
                ((m0) function1).invoke(obj);
                break;
            default:
                ((f0) function1).invoke(obj);
                break;
        }
    }
}

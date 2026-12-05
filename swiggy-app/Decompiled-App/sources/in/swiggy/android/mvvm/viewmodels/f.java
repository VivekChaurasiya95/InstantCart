package in.swiggy.android.mvvm.viewmodels;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f58106a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(int i2, Function1 function1) {
        this.f58106a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f58106a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((g) function1).invoke(obj);
                break;
            case 1:
                ((g) function1).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.dls.compose.filterchip.dropdown.a) function1).invoke(obj);
                break;
            case 3:
                ((g) function1).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.dls.compose.filterchip.dropdown.a) function1).invoke(obj);
                break;
            case 5:
                ((g) function1).invoke(obj);
                break;
            case 6:
                ((g) function1).invoke(obj);
                break;
            case 7:
                ((g) function1).invoke(obj);
                break;
            case 8:
                ((g) function1).invoke(obj);
                break;
            default:
                ((in.swiggy.android.menupage.viewmodel.q) function1).invoke(obj);
                break;
        }
    }
}

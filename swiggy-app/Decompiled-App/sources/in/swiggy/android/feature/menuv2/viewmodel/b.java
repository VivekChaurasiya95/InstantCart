package in.swiggy.android.feature.menuv2.viewmodel;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49587a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ b(int i2, Function1 function1) {
        this.f49587a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f49587a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.dosplitbill.presentation.ui.b) function1).invoke(obj);
                break;
            case 1:
                ((a) function1).invoke(obj);
                break;
            case 2:
                ((c) function1).invoke(obj);
                break;
            case 3:
                ((a) function1).invoke(obj);
                break;
            case 4:
                ((c) function1).invoke(obj);
                break;
            case 5:
                ((a) function1).invoke(obj);
                break;
            case 6:
                ((a) function1).invoke(obj);
                break;
            default:
                ((c) function1).invoke(obj);
                break;
        }
    }
}

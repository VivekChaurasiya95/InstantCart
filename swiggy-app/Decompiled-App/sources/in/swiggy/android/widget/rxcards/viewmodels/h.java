package in.swiggy.android.widget.rxcards.viewmodels;

import in.swiggy.android.widget.rig.compose.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77960a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ h(int i2, Function1 function1) {
        this.f77960a = i2;
        this.b = function1;
    }

    @Override // io.reactivex.functions.b
    public final void accept(Object obj) {
        int i2 = this.f77960a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                ((f) function1).invoke(obj);
                break;
            case 1:
                ((p0) function1).invoke(obj);
                break;
            case 2:
                ((f) function1).invoke(obj);
                break;
            case 3:
                ((p0) function1).invoke(obj);
                break;
            case 4:
                ((p0) function1).invoke(obj);
                break;
            case 5:
                ((l) function1).invoke(obj);
                break;
            case 6:
                ((p0) function1).invoke(obj);
                break;
            default:
                ((l) function1).invoke(obj);
                break;
        }
    }
}

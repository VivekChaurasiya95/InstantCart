package in.swiggy.android.feature.search;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.searchutils.SearchEntryPoint;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements io.reactivex.functions.b, androidx.swiperefreshlayout.widget.l, io.reactivex.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50471a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(Object obj, int i2) {
        this.f50471a = i2;
        this.b = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        v vVar = (v) this.b;
        e0 e0VarC5 = vVar.c5();
        ObservableBoolean observableBoolean = vVar.c3;
        r1 r1Var = e0VarC5.q2;
        if (e0VarC5.f50236d != SearchEntryPoint.INSTAMART && ((r1Var.p() instanceof in.swiggy.android.searchlanding.y) || (r1Var.p() instanceof in.swiggy.android.searchsuggestion.g0))) {
            vVar.c5().b0(270);
        }
        observableBoolean.f(false);
        observableBoolean.b();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) throws CloneNotSupportedException {
        int i2 = this.f50471a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((o) obj2).invoke(obj);
                break;
            case 1:
            case 2:
            default:
                ((a0) obj2).invoke(obj);
                break;
            case 3:
                ((o) obj2).invoke(obj);
                break;
            case 4:
                ((in.swiggy.android.feature.menuv2.viewmodel.c) obj2).invoke(obj);
                break;
            case 5:
                ((o) obj2).invoke(obj);
                break;
            case 6:
                ((o) obj2).invoke(obj);
                break;
            case 7:
                ((o) obj2).invoke(obj);
                break;
            case 8:
                ((o) obj2).invoke(obj);
                break;
        }
    }

    @Override // io.reactivex.functions.d
    public boolean test(Object obj) {
        in.swiggy.android.feature.menuv2.viewmodel.c cVar = (in.swiggy.android.feature.menuv2.viewmodel.c) this.b;
        obj.getClass();
        return ((Boolean) cVar.invoke(obj)).booleanValue();
    }
}

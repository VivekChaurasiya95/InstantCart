package in.swiggy.android.floatingcta;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.m;
import androidx.databinding.n;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50715a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ c(int i2, Function0 function0) {
        this.f50715a = i2;
        this.b = function0;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f50715a;
        Function0 function0 = this.b;
        switch (i3) {
            case 0:
                function0.invoke();
                break;
            case 1:
                function0.invoke();
                break;
            default:
                ObservableBoolean observableBoolean = nVar instanceof ObservableBoolean ? (ObservableBoolean) nVar : null;
                if (observableBoolean != null && observableBoolean.b) {
                    function0.invoke();
                    break;
                }
                break;
        }
    }
}

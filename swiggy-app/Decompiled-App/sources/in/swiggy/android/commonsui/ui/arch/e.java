package in.swiggy.android.commonsui.ui.arch;

import in.swiggy.android.commonsui.ui.j;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.k;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32396a;
    public final /* synthetic */ BaseMvvmActivity b;

    public /* synthetic */ e(BaseMvvmActivity baseMvvmActivity, int i2) {
        this.f32396a = i2;
        this.b = baseMvvmActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f32396a;
        BaseMvvmActivity baseMvvmActivity = this.b;
        switch (i2) {
            case 0:
                obj.getClass();
                Function1 function1 = (Function1) obj;
                try {
                    k kVar = Result.b;
                    int i3 = BaseMvvmActivity.u;
                    function1.invoke(baseMvvmActivity.J0(j.navHostFragment));
                } catch (Throwable th) {
                    k kVar2 = Result.b;
                    new Result.Failure(th);
                }
                break;
            default:
                obj.getClass();
                ((Function1) obj).invoke(baseMvvmActivity);
                break;
        }
        return Unit.f87273a;
    }
}

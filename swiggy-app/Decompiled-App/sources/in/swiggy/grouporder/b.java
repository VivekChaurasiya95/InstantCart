package in.swiggy.grouporder;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84384a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f84384a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f84384a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                ((Function0) obj).invoke();
                break;
            default:
                kotlin.reflect.k[] kVarArr = GroupOrderInteractionFragment.X;
                ((GroupOrderInteractionFragment) obj).u1().L3();
                break;
        }
        return Unit.f87273a;
    }
}

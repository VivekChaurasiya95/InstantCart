package in.swiggy.android.composer.feature.referral.ui.toing;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class r implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38698a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ r(int i2, Function1 function1) {
        this.f38698a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38698a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                function1.invoke(str);
                break;
            default:
                String str2 = (String) obj;
                str2.getClass();
                function1.invoke(str2);
                break;
        }
        return Unit.f87273a;
    }
}

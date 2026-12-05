package in.swiggy.android.composer.feature.referral.ui.pop;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38544a;
    public final /* synthetic */ Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38545c;

    public /* synthetic */ n(Function1 function1, String str, int i2) {
        this.f38544a = i2;
        this.b = function1;
        this.f38545c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f38544a;
        String str = this.f38545c;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                if (str == null) {
                    str = "";
                }
                function1.invoke(str);
                break;
            default:
                function1.invoke(str);
                break;
        }
        return Unit.f87273a;
    }
}

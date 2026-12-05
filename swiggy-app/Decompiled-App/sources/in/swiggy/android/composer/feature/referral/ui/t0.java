package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38603a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f38604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f38605d;

    public /* synthetic */ t0(h1 h1Var, Function1 function1, String str, int i2) {
        this.f38603a = i2;
        this.b = h1Var;
        this.f38604c = function1;
        this.f38605d = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f38603a;
        String str = this.f38605d;
        Function1 function1 = this.f38604c;
        h1 h1Var = this.b;
        ((Boolean) obj).getClass();
        switch (i2) {
            case 0:
                h1Var.setValue(q0.f38580a);
                if (function1 != null) {
                    function1.invoke(str);
                }
                break;
            default:
                h1Var.setValue(r0.f38590a);
                if (function1 != null) {
                    function1.invoke(str);
                }
                break;
        }
        return Unit.f87273a;
    }
}

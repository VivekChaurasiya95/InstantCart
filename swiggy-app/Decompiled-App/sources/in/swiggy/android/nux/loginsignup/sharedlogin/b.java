package in.swiggy.android.nux.loginsignup.sharedlogin;

import in.swiggy.android.nux.databinding.r;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60806a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f60806a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f60806a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.componentkit.snackbar.helpers.e eVar = ((c) obj).b;
                if (eVar != null) {
                    eVar.b();
                }
                return Unit.f87273a;
            default:
                return (r) ((SharedLoginOnboardingFragment) obj).t1();
        }
    }
}

package in.swiggy.android.compose.screen.host.composable;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.viewmodelfactoryutils.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34764a;
    public final /* synthetic */ f b;

    public /* synthetic */ b(f fVar, int i2) {
        this.f34764a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f34764a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = fVar.f68436k;
                if (e0Var != null) {
                    e0Var.run();
                }
                break;
            default:
                int i3 = AddressFragment.C0;
                fVar.f68436k.run();
                break;
        }
        return Unit.f87273a;
    }
}

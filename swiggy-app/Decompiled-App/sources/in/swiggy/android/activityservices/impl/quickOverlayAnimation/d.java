package in.swiggy.android.activityservices.impl.quickOverlayAnimation;

import androidx.fragment.app.FragmentActivity;
import in.swiggy.android.databinding.b2;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29900a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f29900a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29900a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                FragmentActivity activity = ((LocationChangeFragment) obj).getActivity();
                if (activity != null) {
                    activity.onBackPressed();
                }
                return Unit.f87273a;
            default:
                b2 b2Var = ((l) obj).b;
                return a0.j(b2Var.D.N, b2Var.y, b2Var.z.f10142e);
        }
    }
}

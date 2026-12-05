package in.swiggy.android.widget.instamart.item.component;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class g0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73956a;
    public final /* synthetic */ i0 b;

    public /* synthetic */ g0(i0 i0Var, int i2) {
        this.f73956a = i2;
        this.b = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        int i2 = this.f73956a;
        i0 i0Var = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.im.componentkit.items.z zVar = (in.swiggy.dls.im.componentkit.items.z) obj;
                in.swiggy.dls.im.componentkit.items.n0 n0Var = i0Var.f73963e;
                if (n0Var != null && (function1 = n0Var.v) != null) {
                    function1.invoke(zVar);
                }
                break;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                i0Var.f73964f = iIntValue;
                ((MediaDotsView) i0Var.b.f31335f).a(i0Var.f73965g.size(), iIntValue);
                break;
            default:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                lottieAnimationView.getClass();
                in.swiggy.android.dinersone.dineoutHalfCard.f fVar = i0Var.o;
                if (fVar != null) {
                    lottieAnimationView.setOutlineProvider(new com.google.android.material.chip.b(fVar));
                }
                lottieAnimationView.setClipToOutline(true);
                break;
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.widget.instamart.item.component;

import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class y0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74121a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ y0(a1 a1Var, int i2) {
        this.f74121a = i2;
        this.b = a1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        int i2 = this.f74121a;
        a1 a1Var = this.b;
        switch (i2) {
            case 0:
                LottieAnimationView lottieAnimationView = (LottieAnimationView) obj;
                lottieAnimationView.getClass();
                com.google.android.material.chip.b bVar = a1Var.n;
                if (bVar != null) {
                    lottieAnimationView.setOutlineProvider(new com.google.android.material.chip.b(bVar));
                }
                lottieAnimationView.setClipToOutline(true);
                break;
            case 1:
                in.swiggy.dls.im.componentkit.items.z zVar = (in.swiggy.dls.im.componentkit.items.z) obj;
                in.swiggy.dls.im.componentkit.items.n0 n0Var = a1Var.f73879d;
                if (n0Var != null && (function1 = n0Var.v) != null) {
                    function1.invoke(zVar);
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                a1Var.f73880e = iIntValue;
                ((MediaDotsView) a1Var.b.f79029f).a(a1Var.f73881f.size(), iIntValue);
                break;
        }
        return Unit.f87273a;
    }
}

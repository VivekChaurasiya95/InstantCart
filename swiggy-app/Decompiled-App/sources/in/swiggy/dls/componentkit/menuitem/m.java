package in.swiggy.dls.componentkit.menuitem;

import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.dls.componentkit.databinding.t2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81101a;
    public final /* synthetic */ t2 b;

    public /* synthetic */ m(t2 t2Var, int i2) {
        this.f81101a = i2;
        this.b = t2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81101a;
        t2 t2Var = this.b;
        switch (i2) {
            case 0:
                int i3 = HorizontalMenuItemV2.f80945g;
                ConstraintLayout constraintLayout = t2Var.f80721a;
                constraintLayout.getClass();
                return constraintLayout;
            default:
                int i4 = RecommendedMenuItemValueOffer.f80999g;
                ConstraintLayout constraintLayout2 = t2Var.f80721a;
                constraintLayout2.getClass();
                return constraintLayout2;
        }
    }
}

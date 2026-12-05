package in.swiggy.android.dogallery.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47103a;
    public final /* synthetic */ DineoutMenuFragment b;

    public /* synthetic */ d(DineoutMenuFragment dineoutMenuFragment, int i2) {
        this.f47103a = i2;
        this.b = dineoutMenuFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f47103a;
        DineoutMenuFragment dineoutMenuFragment = this.b;
        switch (i2) {
            case 0:
                int i3 = DineoutMenuFragment.A1;
                if (((Boolean) obj).booleanValue()) {
                    dineoutMenuFragment.D1();
                    dineoutMenuFragment.F1();
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                int i4 = DineoutMenuFragment.A1;
                dineoutMenuFragment.C1(iIntValue);
                break;
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.fragments;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51360a;
    public final /* synthetic */ AddressFragment b;

    public /* synthetic */ a(AddressFragment addressFragment, int i2) {
        this.f51360a = i2;
        this.b = addressFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f51360a;
        AddressFragment addressFragment = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = AddressFragment.C0;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.menupage.fragment.g.c(androidx.compose.runtime.internal.g.d(-1141978245, new a(addressFragment, i3), i0Var), i0Var, 6);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int i5 = AddressFragment.C0;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    addressFragment.C1(((in.swiggy.android.mvvm.viewmodels.account.i) addressFragment.u1()).A0, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}

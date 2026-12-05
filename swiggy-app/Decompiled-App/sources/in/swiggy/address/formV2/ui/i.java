package in.swiggy.address.formV2.ui;

import android.view.View;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.w2;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28254a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28255c;

    public /* synthetic */ i(int i2, Object obj, Object obj2) {
        this.f28254a = i2;
        this.b = obj;
        this.f28255c = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f28254a;
        Object obj2 = this.f28255c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                l lVar = (l) obj3;
                AddressFormFocusField addressFormFocusField = (AddressFormFocusField) obj2;
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                c0Var.getClass();
                androidx.compose.ui.layout.c0 c0VarY = c0Var.Y();
                int iB = kotlin.math.c.b(Float.intBitsToFloat((int) ((c0VarY != null ? c0VarY.d(c0Var, 0L) : 0L) & 4294967295L)));
                addressFormFocusField.getClass();
                int i3 = k.f28257a[addressFormFocusField.ordinal()];
                if (i3 == 1) {
                    ((s2) lVar.f28258a).j(iB);
                    ((w2) lVar.f28261e).setValue(Boolean.TRUE);
                } else if (i3 == 2 || i3 == 3) {
                    ((s2) lVar.b).j(iB);
                    ((w2) lVar.f28262f).setValue(Boolean.TRUE);
                } else if (i3 == 4) {
                    ((s2) lVar.f28259c).j(iB);
                    ((w2) lVar.f28263g).setValue(Boolean.TRUE);
                } else {
                    if (i3 != 5) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    ((s2) lVar.f28260d).j(iB);
                    ((w2) lVar.f28264h).setValue(Boolean.TRUE);
                }
                return Unit.f87273a;
            case 1:
                ((h1) obj2).setValue(new androidx.compose.ui.unit.g(((androidx.compose.ui.unit.d) obj3).n0((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L)) - 10.0f));
                return Unit.f87273a;
            default:
                ((Boolean) obj).booleanValue();
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((Function0) obj2).invoke();
                return Unit.f87273a;
        }
    }
}

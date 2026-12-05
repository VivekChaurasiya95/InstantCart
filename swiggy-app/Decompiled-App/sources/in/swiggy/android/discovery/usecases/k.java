package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableInt;
import in.swiggy.android.mndutils.navigation.m4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42861a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i2) {
        this.f42861a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f42861a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((o) obj2).u = str;
                break;
            case 1:
                v0 v0Var = (v0) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                if (!Intrinsics.e(v0Var.r, bool)) {
                    v0Var.r = bool;
                    v0Var.n.setValue(new in.swiggy.android.commons.utils.l(new m4("default", 4, zBooleanValue, false)));
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                ObservableInt observableInt = ((m1) obj2).f42891e;
                observableInt.f(iIntValue);
                observableInt.b();
                break;
        }
        return Unit.f87273a;
    }
}

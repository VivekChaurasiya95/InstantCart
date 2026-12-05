package in.swiggy.address.formV2.ui.common;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import in.swiggy.address.formV2.statemanagers.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28209a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f28210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f28211d;

    public /* synthetic */ a(l lVar, Function0 function0, Function0 function1) {
        this.f28209a = 0;
        this.b = lVar;
        this.f28210c = function0;
        this.f28211d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28209a;
        Function0 function0 = this.f28211d;
        Function0 function1 = this.f28210c;
        l lVar = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.b(lVar, function1, function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                e.a(lVar, function1, function0, mVar, j.t(1));
                break;
            default:
                num.getClass();
                e.b(lVar, function1, function0, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(l lVar, Function0 function0, Function0 function1, int i2, int i3) {
        this.f28209a = i3;
        this.b = lVar;
        this.f28210c = function0;
        this.f28211d = function1;
    }
}

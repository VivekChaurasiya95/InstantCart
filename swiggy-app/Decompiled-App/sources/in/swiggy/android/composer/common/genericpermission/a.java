package in.swiggy.android.composer.common.genericpermission;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37678a = 0;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f37679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37680d;

    public /* synthetic */ a(List list, Function1 function1, Function0 function0) {
        this.b = list;
        this.f37679c = function1;
        this.f37680d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37678a;
        Function0 function0 = this.f37680d;
        Function1 function1 = this.f37679c;
        List list = this.b;
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.widget.list.expandable.cta.di.a.c(list, function1, function0, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.c(list, function1, function0, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(List list, Function1 function1, Function0 function0, int i2) {
        this.b = list;
        this.f37679c = function1;
        this.f37680d = function0;
    }
}

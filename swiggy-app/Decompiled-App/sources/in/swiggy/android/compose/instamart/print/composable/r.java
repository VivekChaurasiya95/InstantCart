package in.swiggy.android.compose.instamart.print.composable;

import androidx.compose.runtime.i0;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33579a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f33580c;

    public /* synthetic */ r(y yVar, List list) {
        this.f33579a = 0;
        this.b = yVar;
        this.f33580c = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33579a;
        List list = this.f33580c;
        y yVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    t.a(yVar, list, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 1:
                num.getClass();
                t.b(yVar, list, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                num.getClass();
                t.a(yVar, list, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ r(y yVar, List list, int i2, int i3) {
        this.f33579a = i3;
        this.b = yVar;
        this.f33580c = list;
    }
}

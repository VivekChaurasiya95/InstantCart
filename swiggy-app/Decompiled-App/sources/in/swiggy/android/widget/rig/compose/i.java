package in.swiggy.android.widget.rig.compose;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77615a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(androidx.compose.runtime.h1 h1Var) {
        this.f77615a = 1;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77615a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                q.e((in.swiggy.android.widget.rig.compose.kit.h) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                List list = (List) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                list.getClass();
                ((androidx.compose.runtime.h1) obj3).setValue(new e(list, zBooleanValue));
                break;
            default:
                ((Integer) obj2).getClass();
                t0.c((in.swiggy.android.widget.rig.compose.kit.p0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(Object obj, int i2, int i3) {
        this.f77615a = i3;
        this.b = obj;
    }
}

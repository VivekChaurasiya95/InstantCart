package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.rig.compose.kit.l1;
import in.swiggy.android.widget.rig.compose.kit.v1;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77875a;
    public final /* synthetic */ List b;

    public /* synthetic */ n(List list, int i2) {
        this.f77875a = i2;
        this.b = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77875a;
        List list = this.b;
        switch (i2) {
            case 0:
                return "rig_nested_dish";
            case 1:
                return ((c2) ((l1) list.get(((Number) obj).intValue())).b.f69889a.getValue()).i();
            case 2:
                return ((c2) ((l1) list.get(((Number) obj).intValue())).b.f69889a.getValue()).i();
            default:
                return ((c2) ((v1) list.get(((Number) obj).intValue())).f77828c.f69889a.getValue()).i();
        }
    }
}

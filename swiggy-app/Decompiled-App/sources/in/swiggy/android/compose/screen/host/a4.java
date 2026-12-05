package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34620a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a4(Object obj, int i2) {
        this.f34620a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f34620a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((androidx.compose.runtime.s2) ((androidx.compose.runtime.g1) obj2)).j((int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L));
                return Unit.f87273a;
            default:
                return ((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) ((kotlinx.collections.immutable.b) obj2).get(((Number) obj).intValue())).f69889a.getValue()).i();
        }
    }
}

package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.widget.rig.compose.kit.p1;
import in.swiggy.android.widget.rig.compose.kit.r1;
import in.swiggy.android.widget.rig.compose.kit.x1;
import in.swiggy.android.widget.rig.compose.kit.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77442a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i2) {
        this.f77442a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f77442a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.widget.rig.compose.kit.m) obj).f77755h.invoke(in.swiggy.android.widget.rig.compose.kit.j.f77730a);
                return Unit.f87273a;
            case 1:
                ((Function0) obj).invoke();
                return Unit.f87273a;
            case 2:
                ((in.swiggy.android.widget.rig.compose.kit.w) obj).f77839l.invoke(in.swiggy.android.widget.rig.compose.kit.u.f77821a);
                return Unit.f87273a;
            case 3:
                return Float.valueOf(((com.airbnb.lottie.compose.f) obj).i());
            case 4:
                ((r1) obj).f77797l.invoke(p1.f77770a);
                return Unit.f87273a;
            default:
                ((z1) obj).f77863k.invoke(x1.f77846a);
                return Unit.f87273a;
        }
    }
}

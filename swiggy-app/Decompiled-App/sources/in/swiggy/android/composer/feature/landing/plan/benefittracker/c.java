package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37941a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f37942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37943d;

    public /* synthetic */ c(q qVar, l lVar, int i2, int i3) {
        this.f37941a = i3;
        this.b = qVar;
        this.f37942c = lVar;
        this.f37943d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37941a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                d.a(this.b, this.f37942c, mVar, j.t(this.f37943d | 1));
                break;
            case 1:
                e.a(this.b, this.f37942c, mVar, j.t(this.f37943d | 1));
                break;
            default:
                d.d(this.b, this.f37942c, mVar, j.t(this.f37943d | 1));
                break;
        }
        return Unit.f87273a;
    }
}

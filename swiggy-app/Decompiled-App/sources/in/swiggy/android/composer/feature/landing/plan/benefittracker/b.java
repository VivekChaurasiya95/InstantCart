package in.swiggy.android.composer.feature.landing.plan.benefittracker;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.tejas.feature.restaurant.model.l;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37939a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f37940c;

    public /* synthetic */ b(q qVar, l lVar, int i2, int i3) {
        this.f37939a = i3;
        this.b = qVar;
        this.f37940c = lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f37939a;
        m mVar = (m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                d.c(this.b, this.f37940c, mVar, j.t(1));
                break;
            default:
                e.b(this.b, this.f37940c, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}

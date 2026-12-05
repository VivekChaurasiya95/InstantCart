package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import androidx.camera.camera2.internal.f2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class u implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72563a;
    public final /* synthetic */ f2 b;

    public /* synthetic */ u(f2 f2Var, int i2) {
        this.f72563a = i2;
        this.b = f2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f72563a;
        f2 f2Var = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.widget.instamart.item.kit.analytics.b) f2Var.f1071f).c((String) ((a) f2Var.b).invoke(), (AnalyticsData) ((a) f2Var.f1068c).invoke());
                break;
            default:
                ((in.swiggy.android.widget.instamart.item.kit.analytics.b) f2Var.f1071f).b((String) ((a) f2Var.b).invoke(), (AnalyticsData) ((a) f2Var.f1068c).invoke());
                break;
        }
        return Unit.f87273a;
    }
}

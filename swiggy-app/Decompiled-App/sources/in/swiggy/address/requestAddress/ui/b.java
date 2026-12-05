package in.swiggy.address.requestAddress.ui;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.foundation.lazy.u;
import androidx.compose.foundation.lazy.z;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28413a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f28414c;

    public /* synthetic */ b(d0 d0Var, float f2, int i2) {
        this.f28413a = i2;
        this.b = d0Var;
        this.f28414c = f2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f28413a;
        boolean z = true;
        float f2 = this.f28414c;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                u uVarI = d0Var.i();
                z zVar = d0Var.f3759e;
                boolean zIsEmpty = uVarI.f4270k.isEmpty();
                float fC = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (!zIsEmpty) {
                    fC = r.c(((zVar.a() * f2) + zVar.b()) / ((uVarI.f4272m - uVarI.f4271l) * 0.4f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                return Float.valueOf(fC);
            case 1:
                if (d0Var.f3759e.b() <= f2 && d0Var.h() == 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                if (d0Var.f3759e.b() <= f2 && d0Var.h() == 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}

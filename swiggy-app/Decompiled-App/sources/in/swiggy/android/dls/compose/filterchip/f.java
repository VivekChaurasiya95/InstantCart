package in.swiggy.android.dls.compose.filterchip;

import androidx.compose.foundation.layout.k;
import androidx.compose.material.q5;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import androidx.compose.ui.text.b1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f44254a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f44255c;

    public f(float f2, String str, b1 b1Var) {
        this.f44254a = f2;
        this.b = str;
        this.f44255c = b1Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                q5.b(this.b, k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f44254a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0L, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f44255c, mVar, 0, 0, 65532);
            }
        } else {
            q5.b(this.b, k.o(n.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, this.f44254a, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), 0L, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, this.f44255c, mVar, 0, 0, 65532);
        }
        return Unit.f87273a;
    }
}

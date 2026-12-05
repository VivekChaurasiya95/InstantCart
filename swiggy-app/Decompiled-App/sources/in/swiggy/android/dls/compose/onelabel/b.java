package in.swiggy.android.dls.compose.onelabel;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.p;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.n;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.dls.onelabel.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f44455a;
    public final /* synthetic */ float b;

    public b(f fVar, float f2) {
        this.f44455a = fVar;
        this.b = f2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            i0 i0Var = (i0) mVar;
            if (i0Var.I()) {
                i0Var.c0();
            } else {
                p.a(com.google.android.play.core.appupdate.b.A0(this.f44455a.f45183c, mVar, 0), null, n2.g(n.b, this.b), null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, mVar, 24624, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            }
        } else {
            p.a(com.google.android.play.core.appupdate.b.A0(this.f44455a.f45183c, mVar, 0), null, n2.g(n.b, this.b), null, o.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, mVar, 24624, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        }
        return Unit.f87273a;
    }
}

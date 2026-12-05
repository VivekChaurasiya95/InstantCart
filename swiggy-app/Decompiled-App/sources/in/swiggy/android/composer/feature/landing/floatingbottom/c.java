package in.swiggy.android.composer.feature.landing.floatingbottom;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.text.h;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.tejas.feature.listing.collection.model.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37914a = 0;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f37915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f37916d;

    public /* synthetic */ c(h hVar, g gVar, Function0 function0) {
        this.b = hVar;
        this.f37915c = gVar;
        this.f37916d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        m mVar = (m) obj;
        Integer num = (Integer) obj2;
        switch (this.f37914a) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    h0.d(this.b, this.f37915c, this.f37916d, null, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                h0.c(this.b, this.f37915c, this.f37916d, mVar, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(h hVar, g gVar, Function0 function0, int i2) {
        this.b = hVar;
        this.f37915c = gVar;
        this.f37916d = function0;
    }
}

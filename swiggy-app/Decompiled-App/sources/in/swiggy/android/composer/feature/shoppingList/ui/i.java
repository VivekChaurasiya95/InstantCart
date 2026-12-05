package in.swiggy.android.composer.feature.shoppingList.ui;

import androidx.compose.runtime.q2;
import androidx.compose.ui.input.pointer.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38945a;
    public final /* synthetic */ q2 b;

    public /* synthetic */ i(q2 q2Var, int i2) {
        this.f38945a = i2;
        this.b = q2Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38945a;
        q2 q2Var = this.b;
        switch (i2) {
            case 0:
                q qVar = (q) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                qVar.getClass();
                qVar.a();
                q2Var.j(r.c(q2Var.i() + fFloatValue, -150.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                break;
            default:
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).floatValue();
                in.swiggy.android.dodigitalmenu.ui.compose.g gVar = in.swiggy.android.dodigitalmenu.ui.compose.g.f46166a;
                q2Var.j(fFloatValue2);
                break;
        }
        return Unit.f87273a;
    }
}

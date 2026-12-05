package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.runtime.h1;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29567a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f29568c;

    public /* synthetic */ r(Function0 function0, h1 h1Var, int i2) {
        this.f29567a = i2;
        this.b = function0;
        this.f29568c = h1Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        int i2 = this.f29567a;
        Function0 function0 = this.b;
        h1 h1Var = this.f29568c;
        switch (i2) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                h1Var.setValue(bool);
                if (zBooleanValue) {
                    function0.invoke();
                }
                break;
            default:
                Integer num = (Integer) obj;
                ArrayList arrayList = ((in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.a) h1Var.getValue()).b;
                if (num != null && !arrayList.isEmpty() && num.intValue() >= arrayList.size() - 2) {
                    function0.invoke();
                }
                break;
        }
        return Unit.f87273a;
    }
}

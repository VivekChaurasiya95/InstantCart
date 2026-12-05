package in.swiggy.android.mxn.feature.dynamicwidget;

import androidx.databinding.ObservableBoolean;
import com.swiggy.android.dw.schema.model.v2.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DynamicCreativeViewModel$dynamicWidgetViewModel$2$vm$2 extends FunctionReferenceImpl implements Function1<l, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean boolValueOf;
        l lVar = (l) obj;
        lVar.getClass();
        e eVar = (e) this.receiver;
        a aVar = eVar.T1;
        aVar.getClass();
        boolean z = false;
        aVar.f58772e = false;
        Boolean boolValueOf2 = Boolean.valueOf(a.a(lVar.f26066d));
        aVar.f58770c = boolValueOf2;
        Boolean bool = Boolean.TRUE;
        if (boolValueOf2.equals(bool)) {
            Function0 function0 = aVar.f58769a;
            boolValueOf = Boolean.valueOf(function0 != null ? ((Boolean) function0.invoke()).booleanValue() : true);
        } else {
            boolValueOf = bool;
        }
        aVar.f58771d = boolValueOf;
        ObservableBoolean observableBoolean = eVar.U1;
        if (Intrinsics.e(aVar.f58770c, bool) && Intrinsics.e(aVar.f58771d, Boolean.FALSE) && !aVar.f58772e) {
            z = true;
        }
        observableBoolean.f(z);
        eVar.X0();
        return Unit.f87273a;
    }
}

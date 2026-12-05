package in.swiggy.android.irctc.header;

import androidx.lifecycle.MediatorLiveData;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class IrctcHeaderViewModel$discoverySearchViewModelHeaderDelegate$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b bVar = (b) this.receiver;
        MediatorLiveData mediatorLiveData = bVar.f55301l;
        if (mediatorLiveData != null) {
            mediatorLiveData.setValue(new l(new i2(bVar.c())));
            return Unit.f87273a;
        }
        Intrinsics.l("discoveryEventHandler");
        throw null;
    }
}

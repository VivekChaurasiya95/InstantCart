package in.swiggy.android.discovery.usecases;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mndutils.navigation.i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DiscoveryLandingUseCase$discoverySearchViewModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        MutableLiveData mutableLiveData = yVar.f43013e;
        q qVar = yVar.f43012d;
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new i2(qVar.c(), qVar.s())));
        return Unit.f87273a;
    }
}

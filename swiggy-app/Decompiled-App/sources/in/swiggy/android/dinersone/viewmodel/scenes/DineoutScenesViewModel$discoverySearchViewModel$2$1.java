package in.swiggy.android.dinersone.viewmodel.scenes;

import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutScenesViewModel$discoverySearchViewModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        i iVar = (i) this.receiver;
        iVar.y.setValue(new l(new i2(iVar.f41619d)));
        return Unit.f87273a;
    }
}

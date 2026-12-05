package in.swiggy.android.feature.search.srp.improductdescription;

import androidx.databinding.ObservableInt;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class InstamartProductDescriptionViewModel$instamartViewCartViewModel$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b bVar = (b) this.receiver;
        boolean z = bVar.D.f50503c.getActivity() instanceof HomeActivity;
        ObservableInt observableInt = bVar.Z;
        k kVarY3 = bVar.Y3();
        if (z && zBooleanValue) {
            i2 = g.dimen_160dp;
        } else if (z) {
            i2 = g.dimen_80dp;
        } else {
            i2 = zBooleanValue ? g.dimen_104dp : g.dimen_24dp;
        }
        observableInt.f(kVarY3.n(i2));
        return Unit.f87273a;
    }
}

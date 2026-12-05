package in.swiggy.android.activities;

import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivity$postCallSuperOnCreate$5 extends FunctionReferenceImpl implements Function0<in.swiggy.android.feature.bottombar.a> {
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.feature.bottombar.a aVarT3;
        HomeActivity homeActivity = (HomeActivity) this.receiver;
        int i2 = HomeActivity.r2;
        LifecycleOwner lifecycleOwnerV = ((in.swiggy.android.mvvm.home.services.o) ((in.swiggy.android.mndutils.interfaces.t) homeActivity.u1().get())).v();
        in.swiggy.android.discovery.interfaces.j jVar = lifecycleOwnerV instanceof in.swiggy.android.discovery.interfaces.j ? (in.swiggy.android.discovery.interfaces.j) lifecycleOwnerV : null;
        if (jVar == null) {
            aVarT3 = null;
        } else {
            if (((DiscoveryWrapperFragment) jVar).J1()) {
                jVar = null;
            }
            if (jVar != null) {
                aVarT3 = ((in.swiggy.android.discovery.pageviewmodels.m) ((DiscoveryWrapperFragment) jVar).u1()).T3();
            } else {
                aVarT3 = null;
            }
        }
        if (aVarT3 != null) {
            return aVarT3;
        }
        in.swiggy.android.feature.bottombar.a aVarP4 = ((in.swiggy.android.mvvm.home.viewmodel.w) homeActivity.D0()).p4();
        if (aVarP4.f47760a.b) {
            return aVarP4;
        }
        return null;
    }
}

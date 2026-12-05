package in.swiggy.android.discovery.services;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42404a;
    public final /* synthetic */ o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mndutils.model.h f42405c;

    public /* synthetic */ k(o oVar, in.swiggy.android.mndutils.model.h hVar, int i2) {
        this.f42404a = i2;
        this.b = oVar;
        this.f42405c = hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LifecycleCoroutineScope lifecycleScope;
        int i2 = this.f42404a;
        in.swiggy.android.mndutils.model.h hVar = this.f42405c;
        o oVar = this.b;
        switch (i2) {
            case 0:
                LifecycleOwner value = oVar.f42409a.getViewLifecycleOwnerLiveData().getValue();
                if (value != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(value)) != null) {
                    kotlinx.coroutines.n.w(lifecycleScope, null, null, new DiscoveryFragmentService$onItemPassConfigAvailable$2$1(oVar, hVar, null), 3);
                }
                break;
            default:
                oVar.N0(hVar.f57208j);
                break;
        }
        return Unit.f87273a;
    }
}

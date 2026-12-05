package in.swiggy.android.feature.inAppUpi;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.inAppUpi.InAppUPIManager", f = "InAppUPIManager.kt", l = {208}, m = "clientAuthTokenV3Handling", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class InAppUPIManager$clientAuthTokenV3Handling$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f49180a;
    public in.swiggy.android.payment.utility.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f49181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f49182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f49183e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InAppUPIManager$clientAuthTokenV3Handling$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f49182d = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49181c = obj;
        this.f49183e |= Integer.MIN_VALUE;
        return this.f49182d.a(null, null, this);
    }
}

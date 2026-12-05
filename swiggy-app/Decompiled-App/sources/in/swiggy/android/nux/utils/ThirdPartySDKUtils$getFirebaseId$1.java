package in.swiggy.android.nux.utils;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.utils.ThirdPartySDKUtils", f = "ThirdPartySDKUtils.kt", l = {43}, m = "getFirebaseId", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ThirdPartySDKUtils$getFirebaseId$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f61009a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61010c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartySDKUtils$getFirebaseId$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61009a = obj;
        this.f61010c |= Integer.MIN_VALUE;
        return this.b.d(this);
    }
}

package in.swiggy.android.nux.utils;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.utils.ThirdPartySDKUtils", f = "ThirdPartySDKUtils.kt", l = {74, 76}, m = "storeLaunchHeaders", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ThirdPartySDKUtils$storeLaunchHeaders$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f61011a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f61012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f61013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f61014e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPartySDKUtils$storeLaunchHeaders$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f61013d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f61012c = obj;
        this.f61014e |= Integer.MIN_VALUE;
        return this.f61013d.e(this);
    }
}

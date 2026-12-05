package in.swiggy.android.feature.moengage;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@c(c = "in.swiggy.android.feature.moengage.MoEngageUtil", f = "MoEngageUtil.kt", l = {249}, m = "buildAppInstallContext", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MoEngageUtil$buildAppInstallContext$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f49618a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f49619c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f49620d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49619c = obj;
        this.f49620d |= Integer.MIN_VALUE;
        return b.a(null, this);
    }
}

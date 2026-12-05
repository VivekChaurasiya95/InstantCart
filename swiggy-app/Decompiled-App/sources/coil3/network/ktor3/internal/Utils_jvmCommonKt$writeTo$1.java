package coil3.network.ktor3.internal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.ktor3.internal.Utils_jvmCommonKt", f = "utils.jvmCommon.kt", l = {11}, m = "writeTo", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class Utils_jvmCommonKt$writeTo$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13751a;
    public int b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13751a = obj;
        this.b |= Integer.MIN_VALUE;
        return e.a(null, null, this);
    }
}

package coil3.network.ktor3.internal;

import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okio.i0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.network.ktor3.internal.Utils_jvmCommonKt", f = "utils.jvmCommon.kt", l = {18, 23}, m = "writeTo", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class Utils_jvmCommonKt$writeTo$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RandomAccessFile f13752a;
    public i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f13753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13754d;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13753c = obj;
        this.f13754d |= Integer.MIN_VALUE;
        return e.b(null, null, null, this);
    }
}

package androidx.work.multiprocess;

import android.os.IBinder;
import android.os.IInterface;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.multiprocess.RemoteExecuteKt", f = "RemoteExecute.kt", l = {61}, m = "execute")
@Metadata(k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RemoteExecuteKt$execute$2<T extends IInterface> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IInterface f12840a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public IBinder f12841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f12842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12843e;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f12842d = obj;
        this.f12843e |= Integer.MIN_VALUE;
        return o.b(null, null, this);
    }
}

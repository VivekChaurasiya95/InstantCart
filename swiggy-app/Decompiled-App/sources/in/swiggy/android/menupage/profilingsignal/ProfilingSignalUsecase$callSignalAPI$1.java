package in.swiggy.android.menupage.profilingsignal;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.menupage.profilingsignal.ProfilingSignalUsecase", f = "ProfilingSignalUsecase.kt", l = {23}, m = "callSignalAPI", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ProfilingSignalUsecase$callSignalAPI$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f56487a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f56488c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfilingSignalUsecase$callSignalAPI$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56487a = obj;
        this.f56488c |= Integer.MIN_VALUE;
        return this.b.a(null, this);
    }
}

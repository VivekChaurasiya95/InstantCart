package coil3.intercept;

import coil3.request.f;
import coil3.request.l;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "coil3.intercept.EngineInterceptorKt", f = "EngineInterceptor.kt", l = {259}, m = "transform", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class EngineInterceptorKt$transform$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f13652a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f13653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public coil3.f f13654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f13655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f13656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f13657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f13658h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13659i;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f13658h = obj;
        this.f13659i |= Integer.MIN_VALUE;
        return c.a(null, null, null, null, this);
    }
}

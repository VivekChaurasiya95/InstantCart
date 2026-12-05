package androidx.compose.material;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.material.SnackbarHostState", f = "SnackbarHost.kt", l = {368, 371}, m = "showSnackbar", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SnackbarHostState$showSnackbar$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5408a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SnackbarDuration f5409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f5410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q3 f5413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5414h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnackbarHostState$showSnackbar$1(q3 q3Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f5413g = q3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f5412f = obj;
        this.f5414h |= Integer.MIN_VALUE;
        return this.f5413g.a(null, null, null, this);
    }
}

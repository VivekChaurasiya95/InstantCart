package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.internal.SafeCollector;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {115, 119}, m = "collect", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f87829a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f87830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f87831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SafeCollector f87832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f87833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1$1(q qVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f87830c = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f87829a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f87830c.collect(null, this);
    }
}

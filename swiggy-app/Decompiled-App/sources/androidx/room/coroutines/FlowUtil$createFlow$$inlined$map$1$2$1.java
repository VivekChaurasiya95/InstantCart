package androidx.room.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2", f = "FlowBuilder.kt", l = {224, 223}, m = "emit")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FlowUtil$createFlow$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f11708a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.flow.h f11709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f11710d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowUtil$createFlow$$inlined$map$1$2$1(f fVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f11710d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11708a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f11710d.emit(null, this);
    }
}

package kotlinx.coroutines.flow;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f87959a;
    public final Function2 b;

    public e(Function2 function2, g gVar) {
        this.f87959a = gVar;
        this.b = function2;
    }

    @Override // kotlinx.coroutines.flow.g
    public final Object collect(h hVar, kotlin.coroutines.d dVar) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.f87429a = kotlinx.coroutines.flow.internal.b.b;
        Object objCollect = this.f87959a.collect(new d(this, ref$ObjectRef, hVar), dVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f87273a;
    }
}

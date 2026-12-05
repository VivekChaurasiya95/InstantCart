package androidx.datastore.core;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.datastore.core.DataStoreImpl$readDataOrHandleCorruption$3", f = "DataStoreImpl.kt", l = {387, 388, 390}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T"}, k = 3, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreImpl$readDataOrHandleCorruption$3 extends SuspendLambda implements Function1<kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Serializable f10235a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref$ObjectRef f10236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f10237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f10238e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$readDataOrHandleCorruption$3(Ref$ObjectRef ref$ObjectRef, k kVar, Ref$IntRef ref$IntRef, kotlin.coroutines.d dVar) {
        super(1, dVar);
        this.f10236c = ref$ObjectRef;
        this.f10237d = kVar;
        this.f10238e = ref$IntRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(kotlin.coroutines.d dVar) {
        return new DataStoreImpl$readDataOrHandleCorruption$3(this.f10236c, this.f10237d, this.f10238e, dVar);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((DataStoreImpl$readDataOrHandleCorruption$3) create((kotlin.coroutines.d) obj)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        if (r9 == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRef;
        Ref$IntRef ref$IntRef;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Ref$IntRef ref$IntRef2 = this.f10238e;
        Ref$ObjectRef ref$ObjectRef2 = this.f10236c;
        k kVar = this.f10237d;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                this.f10235a = ref$ObjectRef2;
                this.b = 1;
                obj = kVar.i(this);
                if (obj != coroutineSingletons) {
                    ref$ObjectRef = ref$ObjectRef2;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                ref$ObjectRef = (Ref$ObjectRef) this.f10235a;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ref$IntRef2 = (Ref$IntRef) this.f10235a;
                    kotlin.l.b(obj);
                    ref$IntRef2.f87427a = ((Number) obj).intValue();
                    return Unit.f87273a;
                }
                ref$IntRef = (Ref$IntRef) this.f10235a;
                kotlin.l.b(obj);
            }
            ref$IntRef.f87427a = ((Number) obj).intValue();
            return Unit.f87273a;
            ref$ObjectRef.f87429a = obj;
            t tVarG = kVar.g();
            this.f10235a = ref$IntRef2;
            this.b = 2;
            obj = tVarG.a();
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$IntRef = ref$IntRef2;
            ref$IntRef.f87427a = ((Number) obj).intValue();
            return Unit.f87273a;
        } catch (CorruptionException unused) {
            Object obj2 = ref$ObjectRef2.f87429a;
            this.f10235a = ref$IntRef2;
            this.b = 3;
            obj = kVar.j(obj2, true, this);
        }
    }
}

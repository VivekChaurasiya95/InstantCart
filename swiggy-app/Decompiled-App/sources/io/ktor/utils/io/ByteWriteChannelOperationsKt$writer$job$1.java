package io.ktor.utils.io;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.h1;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt$writer$job$1", f = "ByteWriteChannelOperations.kt", l = {185, 195, 196, 195, 196, 195, 196}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 3, 0})
final class ByteWriteChannelOperationsKt$writer$job$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f86371a;
    public Throwable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f86373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f86374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f86375f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteWriteChannelOperationsKt$writer$job$1(Function2 function2, h hVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f86374e = function2;
        this.f86375f = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ByteWriteChannelOperationsKt$writer$job$1 byteWriteChannelOperationsKt$writer$job$1 = new ByteWriteChannelOperationsKt$writer$job$1(this.f86374e, this.f86375f, dVar);
        byteWriteChannelOperationsKt$writer$job$1.f86373d = obj;
        return byteWriteChannelOperationsKt$writer$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ByteWriteChannelOperationsKt$writer$job$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0089 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #2 {all -> 0x0047, blocks: (B:21:0x0043, B:29:0x0078, B:31:0x0089, B:26:0x005a), top: B:69:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #4 {all -> 0x00bc, blocks: (B:17:0x0038, B:38:0x00b9, B:35:0x00a7), top: B:69:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x0122  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.m1] */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.h1, kotlinx.coroutines.m1] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Throwable th2;
        d0 d0Var = (d0) this.f86373d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r2 = this.f86372c;
        h hVar = this.f86375f;
        try {
            try {
                try {
                    switch (r2) {
                        case 0:
                            kotlin.l.b(obj);
                            h1 h1Var = new h1(kotlinx.coroutines.n.r(d0Var.getCoroutineContext()));
                            Function2 function2 = this.f86374e;
                            w wVar = new w(hVar, d0Var.getCoroutineContext().plus(h1Var));
                            this.f86373d = d0Var;
                            this.f86371a = h1Var;
                            this.f86372c = 1;
                            r2 = h1Var;
                            if (function2.invoke(wVar, this) != coroutineSingletons) {
                                r2.i0();
                                if (kotlinx.coroutines.n.r(d0Var.getCoroutineContext()).isCancelled()) {
                                    hVar.b(kotlinx.coroutines.n.r(d0Var.getCoroutineContext()).q());
                                }
                                this.f86373d = d0Var;
                                this.f86371a = null;
                                this.f86372c = 2;
                                if (r2.M(this) != coroutineSingletons) {
                                    kotlin.k kVar = Result.b;
                                    this.f86373d = null;
                                    this.f86371a = null;
                                    this.b = null;
                                    this.f86372c = 3;
                                    if (hVar.d(this) == coroutineSingletons) {
                                    }
                                    kotlin.k kVar2 = Result.b;
                                    return Unit.f87273a;
                                }
                                break;
                            }
                            return coroutineSingletons;
                        case 1:
                            h1 h1Var2 = this.f86371a;
                            kotlin.l.b(obj);
                            r2 = h1Var2;
                            r2.i0();
                            if (kotlinx.coroutines.n.r(d0Var.getCoroutineContext()).isCancelled()) {
                                hVar.b(kotlinx.coroutines.n.r(d0Var.getCoroutineContext()).q());
                                break;
                            }
                            this.f86373d = d0Var;
                            this.f86371a = null;
                            this.f86372c = 2;
                            if (r2.M(this) != coroutineSingletons) {
                                kotlin.k kVar3 = Result.b;
                                this.f86373d = null;
                                this.f86371a = null;
                                this.b = null;
                                this.f86372c = 3;
                                if (hVar.d(this) == coroutineSingletons) {
                                }
                                kotlin.k kVar4 = Result.b;
                                return Unit.f87273a;
                            }
                            return coroutineSingletons;
                        case 2:
                            kotlin.l.b(obj);
                            kotlin.k kVar5 = Result.b;
                            this.f86373d = null;
                            this.f86371a = null;
                            this.b = null;
                            this.f86372c = 3;
                            if (hVar.d(this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            kotlin.k kVar6 = Result.b;
                            return Unit.f87273a;
                        case 3:
                            kotlin.l.b(obj);
                            kotlin.k kVar7 = Result.b;
                            return Unit.f87273a;
                        case 4:
                            kotlin.l.b(obj);
                            kotlin.k kVar8 = Result.b;
                            this.f86373d = null;
                            this.f86371a = null;
                            this.b = null;
                            this.f86372c = 5;
                            if (hVar.d(this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            kotlin.k kVar9 = Result.b;
                            return Unit.f87273a;
                        case 5:
                            kotlin.l.b(obj);
                            kotlin.k kVar10 = Result.b;
                            return Unit.f87273a;
                        case 6:
                            Throwable th3 = this.b;
                            kotlin.l.b(obj);
                            th = th3;
                            try {
                                kotlin.k kVar11 = Result.b;
                                this.f86373d = null;
                                this.f86371a = null;
                                this.b = th;
                                this.f86372c = 7;
                                if (hVar.d(this) != coroutineSingletons) {
                                    th2 = th;
                                    kotlin.k kVar12 = Result.b;
                                    throw th2;
                                }
                                return coroutineSingletons;
                            } catch (Throwable th4) {
                                Throwable th5 = th;
                                th = th4;
                                th2 = th5;
                                kotlin.k kVar13 = Result.b;
                                new Result.Failure(th);
                                throw th2;
                            }
                        case 7:
                            th2 = this.b;
                            try {
                                kotlin.l.b(obj);
                                kotlin.k kVar14 = Result.b;
                                throw th2;
                            } catch (Throwable th6) {
                                th = th6;
                                kotlin.k kVar15 = Result.b;
                                new Result.Failure(th);
                                throw th2;
                            }
                        default:
                            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th7) {
                    kotlin.k kVar16 = Result.b;
                    new Result.Failure(th7);
                }
            } catch (Throwable th8) {
                try {
                    r2.e(kotlinx.coroutines.f.a("Exception thrown while writing to channel", th8));
                    hVar.b(th8);
                    this.f86373d = d0Var;
                    this.f86371a = null;
                    this.f86372c = 4;
                    if (r2.M(this) != coroutineSingletons) {
                        kotlin.k kVar17 = Result.b;
                        this.f86373d = null;
                        this.f86371a = null;
                        this.b = null;
                        this.f86372c = 5;
                        if (hVar.d(this) == coroutineSingletons) {
                        }
                        kotlin.k kVar18 = Result.b;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    this.f86373d = d0Var;
                    this.f86371a = null;
                    this.b = th;
                    this.f86372c = 6;
                    if (r2.M(this) != coroutineSingletons) {
                        kotlin.k kVar19 = Result.b;
                        this.f86373d = null;
                        this.f86371a = null;
                        this.b = th;
                        this.f86372c = 7;
                        if (hVar.d(this) != coroutineSingletons) {
                            th2 = th;
                            kotlin.k kVar110 = Result.b;
                            throw th2;
                        }
                    }
                }
                return coroutineSingletons;
            }
        } catch (Throwable th10) {
            kotlin.k kVar20 = Result.b;
            new Result.Failure(th10);
        }
    }
}

package com.bureau.devicefingerprint.usecases;

import androidx.annotation.Keep;
import defpackage.b2;
import defpackage.e;
import defpackage.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\\\u0010\r\u001a\u00020\f2&\b\u0002\u0010\n\u001a \b\u0001\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00062\"\u0010\u000b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/bureau/devicefingerprint/usecases/IOCoroutineDispatcher;", "", "Lkotlinx/coroutines/d0;", "coroutineScopeIO", "<init>", "(Lkotlinx/coroutines/d0;)V", "Lkotlin/Function2;", "", "Lkotlin/coroutines/d;", "", "onCatch", "onTry", "Lkotlinx/coroutines/g1;", "launch", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/g1;", "Lkotlinx/coroutines/d0;", "devicefingerprint_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IOCoroutineDispatcher {

    @NotNull
    private final d0 coroutineScopeIO;

    @c(c = "com.bureau.devicefingerprint.usecases.IOCoroutineDispatcher$launch$1", f = "IOCoroutineDispatcher.kt", l = {18, 26}, m = "invokeSuspend")
    public static final class LPT9 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15740a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2 f15741c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Function2 f15742d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LPT9(Function2 function2, Function2 function3, d dVar) {
            super(2, dVar);
            this.f15741c = function2;
            this.f15742d = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            LPT9 lpt9 = new LPT9(this.f15741c, this.f15742d, dVar);
            lpt9.b = obj;
            return lpt9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((LPT9) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x002c, code lost:
        
            if (r4 == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0047, code lost:
        
            if (r1.invoke(r5, r4) == r0) goto L24;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v7 */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f15740a;
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        l.b(obj);
                        this = this;
                    } else {
                        if (i2 != 2) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        l.b(obj);
                    }
                    return Unit.f87273a;
                }
                l.b(obj);
                d0 d0Var = (d0) this.b;
                Function2 function2 = this.f15741c;
                this.f15740a = 1;
                Object objInvoke = function2.invoke(d0Var, this);
                this = objInvoke;
            } catch (Throwable th) {
                b2.z.getClass();
                o1 o1Var = b2.C;
                if (o1Var != null) {
                    o1Var.b("HandledCrash", th);
                }
                Function2 function3 = this.f15742d;
                if (function3 != null) {
                    this.f15740a = 2;
                }
            }
            return Unit.f87273a;
        }
    }

    public IOCoroutineDispatcher(@NotNull d0 d0Var) {
        d0Var.getClass();
        this.coroutineScopeIO = d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ g1 launch$default(IOCoroutineDispatcher iOCoroutineDispatcher, Function2 function2, Function2 function3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function2 = null;
        }
        return iOCoroutineDispatcher.launch(function2, function3);
    }

    @NotNull
    public final g1 launch(Function2<? super Throwable, ? super d<? super Unit>, ? extends Object> onCatch, @NotNull Function2<? super d0, ? super d<? super Unit>, ? extends Object> onTry) {
        onTry.getClass();
        return n.w(this.coroutineScopeIO, null, null, new LPT9(onTry, onCatch, null), 3);
    }
}

package androidx.compose.foundation.text.contextmenu.modifier;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode$show$1", f = "TextContextMenuToolbarHandlerModifier.kt", l = {MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR, 208, 208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 1, 0})
final class TextContextMenuToolbarHandlerNode$show$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f4659a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f4660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.text.contextmenu.provider.f f4661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextContextMenuToolbarHandlerNode$show$1(p pVar, androidx.compose.foundation.text.contextmenu.provider.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f4660c = pVar;
        this.f4661d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TextContextMenuToolbarHandlerNode$show$1(this.f4660c, this.f4661d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextContextMenuToolbarHandlerNode$show$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        if (r8.invoke(r7) == r0) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        Function1 function1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        p pVar = this.f4660c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                Function1 function2 = pVar.r;
                if (function2 != null) {
                    this.b = 1;
                    if (function2.invoke(this) == coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else if (i2 == 2) {
                kotlin.l.b(obj);
                function1 = pVar.s;
                if (function1 != null) {
                    this.b = 3;
                }
            } else {
                if (i2 != 3) {
                    if (i2 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = this.f4659a;
                    kotlin.l.b(obj);
                    throw th;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            androidx.compose.foundation.text.contextmenu.provider.f fVar = this.f4661d;
            this.b = 2;
            if (fVar.a(pVar, this) != coroutineSingletons) {
                function1 = pVar.s;
                if (function1 != null) {
                    this.b = 3;
                }
                return Unit.f87273a;
            }
        } catch (Throwable th2) {
            Function1 function3 = pVar.s;
            if (function3 == null) {
                throw th2;
            }
            this.f4659a = th2;
            this.b = 4;
            if (function3.invoke(this) != coroutineSingletons) {
                th = th2;
            }
            return coroutineSingletons;
        }
        return coroutineSingletons;
    }
}

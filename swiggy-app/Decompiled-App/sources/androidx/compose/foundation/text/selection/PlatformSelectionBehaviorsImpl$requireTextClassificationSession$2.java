package androidx.compose.foundation.text.selection;

import android.view.textclassifier.TextClassifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2", f = "PlatformSelectionBehaviors.android.kt", l = {369, 273, 282}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f5053a;
    public p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f5055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f5056e;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$1", f = "PlatformSelectionBehaviors.android.kt", l = {283}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lkotlinx/coroutines/d0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5057a;
        public final /* synthetic */ TextClassifier b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2 f5058c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextClassifier textClassifier, Function2 function2, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = textClassifier;
            this.f5058c = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f5058c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f5057a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            TextClassifier textClassifier = this.b;
            if (textClassifier == null) {
                return null;
            }
            this.f5057a = 1;
            Object objInvoke = this.f5058c.invoke(textClassifier, this);
            return objInvoke == coroutineSingletons ? coroutineSingletons : objInvoke;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2(p pVar, Function2 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f5055d = pVar;
        this.f5056e = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2(this.f5055d, this.f5056e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0082 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        p pVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        TextClassifier textClassifierD;
        Object objH;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f5054c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                pVar = this.f5055d;
                aVar = pVar.f5189e;
                this.f5053a = aVar;
                this.b = pVar;
                this.f5054c = 1;
                if (aVar.a(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        kotlin.l.b(obj);
                        return obj;
                    }
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                aVar2 = this.f5053a;
                try {
                    kotlin.l.b(obj);
                    textClassifierD = androidx.appcompat.app.c0.d(obj);
                    aVar = aVar2;
                    aVar.e(null);
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(textClassifierD, this.f5056e, null);
                    this.f5053a = null;
                    this.b = null;
                    this.f5054c = 3;
                    objH = kotlinx.coroutines.f0.h(200L, anonymousClass1, this);
                    if (objH == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return objH;
                } catch (Throwable th) {
                    th = th;
                    aVar2.e(null);
                    throw th;
                }
            }
            pVar = this.b;
            kotlinx.coroutines.sync.a aVar3 = this.f5053a;
            kotlin.l.b(obj);
            aVar = aVar3;
            textClassifierD = pVar.f5190f;
            if (textClassifierD == null || textClassifierD.isDestroyed()) {
                PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1 platformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1 = new PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1(pVar, null);
                this.f5053a = aVar;
                this.b = null;
                this.f5054c = 2;
                Object objH2 = kotlinx.coroutines.f0.h(300L, platformSelectionBehaviorsImpl$requireTextClassificationSession$2$textClassificationSession$1$1, this);
                if (objH2 != coroutineSingletons) {
                    aVar2 = aVar;
                    obj = objH2;
                    textClassifierD = androidx.appcompat.app.c0.d(obj);
                    aVar = aVar2;
                    aVar.e(null);
                    AnonymousClass1 anonymousClass2 = new AnonymousClass1(textClassifierD, this.f5056e, null);
                    this.f5053a = null;
                    this.b = null;
                    this.f5054c = 3;
                    objH = kotlinx.coroutines.f0.h(200L, anonymousClass2, this);
                    if (objH == coroutineSingletons) {
                        return objH;
                    }
                }
            } else {
                aVar.e(null);
                AnonymousClass1 anonymousClass3 = new AnonymousClass1(textClassifierD, this.f5056e, null);
                this.f5053a = null;
                this.b = null;
                this.f5054c = 3;
                objH = kotlinx.coroutines.f0.h(200L, anonymousClass3, this);
                if (objH == coroutineSingletons) {
                    return objH;
                }
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            aVar2.e(null);
            throw th;
        }
    }
}

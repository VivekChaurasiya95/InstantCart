package androidx.compose.ui.platform;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.z2 f8010a = new androidx.compose.runtime.z2(PlatformTextInputModifierNodeKt$LocalChainedPlatformTextInputInterceptor$1.b);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons a(androidx.compose.foundation.text.input.internal.p pVar, Function2 function2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$establishTextInputSession$1 platformTextInputModifierNodeKt$establishTextInputSession$1;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$establishTextInputSession$1) {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = (PlatformTextInputModifierNodeKt$establishTextInputSession$1) continuationImpl;
            int i2 = platformTextInputModifierNodeKt$establishTextInputSession$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$establishTextInputSession$1.b = i2 - Integer.MIN_VALUE;
            } else {
                platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
            }
        } else {
            platformTextInputModifierNodeKt$establishTextInputSession$1 = new PlatformTextInputModifierNodeKt$establishTextInputSession$1(continuationImpl);
        }
        Object obj = platformTextInputModifierNodeKt$establishTextInputSession$1.f7961a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = platformTextInputModifierNodeKt$establishTextInputSession$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (!pVar.f7911a.n) {
                com.google.gson.internal.c.t("establishTextInputSession called from an unattached node");
                return null;
            }
            androidx.compose.ui.node.o1 o1VarK = androidx.compose.ui.node.k.k(pVar);
            androidx.compose.runtime.internal.k kVar = (androidx.compose.runtime.internal.k) androidx.compose.ui.node.k.j(pVar).C;
            kVar.getClass();
            if (androidx.compose.runtime.t.u(kVar, f8010a) != null) {
                defpackage.e.c();
                return null;
            }
            platformTextInputModifierNodeKt$establishTextInputSession$1.b = 1;
            if (b(o1VarK, function2, platformTextInputModifierNodeKt$establishTextInputSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final CoroutineSingletons b(androidx.compose.ui.node.o1 o1Var, Function2 function2, ContinuationImpl continuationImpl) {
        PlatformTextInputModifierNodeKt$interceptedTextInputSession$1 platformTextInputModifierNodeKt$interceptedTextInputSession$1;
        if (continuationImpl instanceof PlatformTextInputModifierNodeKt$interceptedTextInputSession$1) {
            platformTextInputModifierNodeKt$interceptedTextInputSession$1 = (PlatformTextInputModifierNodeKt$interceptedTextInputSession$1) continuationImpl;
            int i2 = platformTextInputModifierNodeKt$interceptedTextInputSession$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                platformTextInputModifierNodeKt$interceptedTextInputSession$1.b = i2 - Integer.MIN_VALUE;
            } else {
                platformTextInputModifierNodeKt$interceptedTextInputSession$1 = new PlatformTextInputModifierNodeKt$interceptedTextInputSession$1(continuationImpl);
            }
        } else {
            platformTextInputModifierNodeKt$interceptedTextInputSession$1 = new PlatformTextInputModifierNodeKt$interceptedTextInputSession$1(continuationImpl);
        }
        Object obj = platformTextInputModifierNodeKt$interceptedTextInputSession$1.f7962a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = platformTextInputModifierNodeKt$interceptedTextInputSession$1.b;
        if (i3 == 0) {
            kotlin.l.b(obj);
            platformTextInputModifierNodeKt$interceptedTextInputSession$1.b = 1;
            if (((u) o1Var).J(function2, platformTextInputModifierNodeKt$interceptedTextInputSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                androidx.work.impl.model.p.e();
                return null;
            }
            kotlin.l.b(obj);
        }
        androidx.work.impl.model.p.e();
        return null;
    }
}

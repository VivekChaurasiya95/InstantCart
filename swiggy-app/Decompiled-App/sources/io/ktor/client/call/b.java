package io.ktor.client.call;

import io.ktor.utils.io.j;
import io.ktor.utils.io.m;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.io.k;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(a aVar, ContinuationImpl continuationImpl) throws Throwable {
        SavedCallKt$save$1 savedCallKt$save$1;
        if (continuationImpl instanceof SavedCallKt$save$1) {
            savedCallKt$save$1 = (SavedCallKt$save$1) continuationImpl;
            int i2 = savedCallKt$save$1.f85812c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                savedCallKt$save$1.f85812c = i2 - Integer.MIN_VALUE;
            } else {
                savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
            }
        } else {
            savedCallKt$save$1 = new SavedCallKt$save$1(continuationImpl);
        }
        Object objK = savedCallKt$save$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = savedCallKt$save$1.f85812c;
        if (i3 == 0) {
            l.b(objK);
            if (aVar instanceof c) {
                return aVar;
            }
            m mVarA = aVar.d().a();
            savedCallKt$save$1.f85811a = aVar;
            savedCallKt$save$1.f85812c = 1;
            objK = j.k(mVarA, savedCallKt$save$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            aVar = savedCallKt$save$1.f85811a;
            l.b(objK);
        }
        k kVar = (k) objK;
        kVar.getClass();
        return new c(aVar.f85815a, aVar.c(), aVar.d(), kotlinx.io.l.d(kVar, -1));
    }
}

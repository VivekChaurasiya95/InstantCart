package org.mobilenativefoundation.store.store5.impl.extensions;

import defpackage.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.i;
import org.mobilenativefoundation.store.store5.f;
import org.mobilenativefoundation.store.store5.h;
import org.mobilenativefoundation.store.store5.impl.c;
import org.mobilenativefoundation.store.store5.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(f fVar, Object obj, ContinuationImpl continuationImpl) {
        StoreKt$get$1 storeKt$get$1;
        if (continuationImpl instanceof StoreKt$get$1) {
            storeKt$get$1 = (StoreKt$get$1) continuationImpl;
            int i2 = storeKt$get$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                storeKt$get$1.b = i2 - Integer.MIN_VALUE;
            } else {
                storeKt$get$1 = new StoreKt$get$1(continuationImpl);
            }
        } else {
            storeKt$get$1 = new StoreKt$get$1(continuationImpl);
        }
        Object objK = storeKt$get$1.f90610a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = storeKt$get$1.b;
        int i4 = 1;
        if (i3 == 0) {
            l.b(objK);
            androidx.work.impl.workers.a aVar = new androidx.work.impl.workers.a(((c) fVar).b(new h(obj, false)), i4);
            storeKt$get$1.b = 1;
            objK = i.k(aVar, storeKt$get$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        return ((m) objK).b();
    }
}

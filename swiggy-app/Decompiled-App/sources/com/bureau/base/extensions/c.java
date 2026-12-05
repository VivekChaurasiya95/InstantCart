package com.bureau.base.extensions;

import androidx.datastore.core.f;
import androidx.datastore.preferences.core.e;
import androidx.datastore.preferences.core.g;
import androidx.datastore.preferences.core.j;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.k;
import kotlin.l;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final b a(f fVar, e eVar) {
        fVar.getClass();
        eVar.getClass();
        return new b(new n(fVar.getData(), new DataStoreExtensionsKt$getValueAsFlow$1(3, null), 1), eVar, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(f fVar, e eVar, String str, ContinuationImpl continuationImpl) {
        DataStoreExtensionsKt$setValue$1 dataStoreExtensionsKt$setValue$1;
        if (continuationImpl instanceof DataStoreExtensionsKt$setValue$1) {
            dataStoreExtensionsKt$setValue$1 = (DataStoreExtensionsKt$setValue$1) continuationImpl;
            int i2 = dataStoreExtensionsKt$setValue$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dataStoreExtensionsKt$setValue$1.b = i2 - Integer.MIN_VALUE;
            } else {
                dataStoreExtensionsKt$setValue$1 = new DataStoreExtensionsKt$setValue$1(continuationImpl);
            }
        } else {
            dataStoreExtensionsKt$setValue$1 = new DataStoreExtensionsKt$setValue$1(continuationImpl);
        }
        Object objA = dataStoreExtensionsKt$setValue$1.f15676a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = dataStoreExtensionsKt$setValue$1.b;
        try {
            if (i3 == 0) {
                l.b(objA);
                k kVar = Result.b;
                DataStoreExtensionsKt$setValue$2$1 dataStoreExtensionsKt$setValue$2$1 = new DataStoreExtensionsKt$setValue$2$1(eVar, str, null);
                dataStoreExtensionsKt$setValue$1.b = 1;
                objA = j.a(fVar, dataStoreExtensionsKt$setValue$2$1, dataStoreExtensionsKt$setValue$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            g gVar = (g) objA;
            k kVar2 = Result.b;
            return gVar;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            return new Result.Failure(th);
        }
    }
}

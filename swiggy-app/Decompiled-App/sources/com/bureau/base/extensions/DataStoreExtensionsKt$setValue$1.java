package com.bureau.base.extensions;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.base.extensions.DataStoreExtensionsKt", f = "DataStoreExtensions.kt", l = {15}, m = "setValue")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DataStoreExtensionsKt$setValue$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15676a;
    public int b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15676a = obj;
        this.b |= Integer.MIN_VALUE;
        Object objB = c.b(null, null, null, this);
        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : new Result(objB);
    }
}

package com.bureau.base.extensions;

import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.base.extensions.DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2", f = "DataStoreExtensions.kt", l = {224}, m = "emit")
@Metadata(k = 3, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15673a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f15674c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreExtensionsKt$getValueAsFlow$$inlined$map$1$2$1(a aVar, d dVar) {
        super(dVar);
        this.f15674c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15673a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f15674c.emit(null, this);
    }
}

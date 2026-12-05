package org.mobilenativefoundation.store.store5.impl.extensions;

import com.google.mlkit.vision.common.InputImage;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@c(c = "org.mobilenativefoundation.store.store5.impl.extensions.StoreKt", f = "store.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "get")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class StoreKt$get$1<Key, Output> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f90610a;
    public int b;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90610a = obj;
        this.b |= Integer.MIN_VALUE;
        return a.a(null, null, this);
    }
}

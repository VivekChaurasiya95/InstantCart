package com.google.accompanist.pager;

import androidx.navigation3.ui.j;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.google.accompanist.pager.Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2", f = "Pager.kt", l = {224}, m = "emit")
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16565a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f16566c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Pager$Pager$4$1$invokeSuspend$$inlined$filter$1$2$1(j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f16566c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f16565a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f16566c.emit(null, this);
    }
}

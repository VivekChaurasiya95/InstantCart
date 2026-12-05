package com.google.accompanist.pager;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.google.accompanist.pager.PagerState", f = "PagerState.kt", l = {217, 222, 225, 233, 240, 252}, m = "animateScrollToPage")
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PagerState$animateScrollToPage$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f16588a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f16590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f16591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16592f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagerState$animateScrollToPage$2(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f16591e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f16590d = obj;
        this.f16592f |= Integer.MIN_VALUE;
        return this.f16591e.f(0, this);
    }
}

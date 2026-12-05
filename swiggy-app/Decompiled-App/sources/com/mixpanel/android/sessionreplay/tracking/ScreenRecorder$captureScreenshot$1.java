package com.mixpanel.android.sessionreplay.tracking;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.tracking.ScreenRecorder", f = "ScreenRecorder.kt", l = {284, 292}, m = "captureScreenshot")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenRecorder$captureScreenshot$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f23777a;
    public a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f23778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f23779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23780e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecorder$captureScreenshot$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23779d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23778c = obj;
        this.f23780e |= Integer.MIN_VALUE;
        return this.f23779d.a(null, this);
    }
}

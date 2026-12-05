package com.mixpanel.android.sessionreplay.tracking;

import android.graphics.Bitmap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.tracking.ScreenRecorder", f = "ScreenRecorder.kt", l = {175}, m = "captureUsingPixelCopy")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenRecorder$captureUsingPixelCopy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23783a;
    public Bitmap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f23784c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f23785d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23786e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecorder$captureUsingPixelCopy$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23785d = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23784c = obj;
        this.f23786e |= Integer.MIN_VALUE;
        return this.f23785d.b(null, null, null, this);
    }
}

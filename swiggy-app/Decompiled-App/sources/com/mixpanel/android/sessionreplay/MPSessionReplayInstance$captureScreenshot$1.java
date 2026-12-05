package com.mixpanel.android.sessionreplay;

import com.google.mlkit.common.MlKitException;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$BooleanRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.MPSessionReplayInstance", f = "MPSessionReplayInstance.kt", l = {MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "captureScreenshot")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MPSessionReplayInstance$captureScreenshot$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h f23599a;
    public Ref$BooleanRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f23600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f23602e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f23603f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f23604g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f23605h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MPSessionReplayInstance$captureScreenshot$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23604g = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23603f = obj;
        this.f23605h |= Integer.MIN_VALUE;
        return h.a(this.f23604g, false, this);
    }
}

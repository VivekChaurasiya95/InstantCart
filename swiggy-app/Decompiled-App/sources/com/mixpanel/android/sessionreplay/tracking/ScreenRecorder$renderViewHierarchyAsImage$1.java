package com.mixpanel.android.sessionreplay.tracking;

import android.view.View;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.mixpanel.android.sessionreplay.tracking.ScreenRecorder", f = "ScreenRecorder.kt", l = {222}, m = "renderViewHierarchyAsImage")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ScreenRecorder$renderViewHierarchyAsImage$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f23790a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f23791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.mixpanel.android.sessionreplay.sensitive_views.d f23792d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f23793e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f23794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23795g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecorder$renderViewHierarchyAsImage$1(g gVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23794f = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23793e = obj;
        this.f23795g |= Integer.MIN_VALUE;
        return this.f23794f.e(null, null, this);
    }
}

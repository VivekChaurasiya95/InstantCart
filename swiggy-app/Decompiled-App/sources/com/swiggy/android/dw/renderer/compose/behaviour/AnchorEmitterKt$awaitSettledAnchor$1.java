package com.swiggy.android.dw.renderer.compose.behaviour;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.android.dw.renderer.compose.behaviour.AnchorEmitterKt", f = "AnchorEmitter.kt", l = {20}, m = "awaitSettledAnchor", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AnchorEmitterKt$awaitSettledAnchor$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function0 f25470a;
    public androidx.compose.ui.geometry.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f25471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25472d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25473e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f25474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25475g;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f25474f = obj;
        this.f25475g |= Integer.MIN_VALUE;
        return b.a(null, 0L, 0L, this);
    }
}

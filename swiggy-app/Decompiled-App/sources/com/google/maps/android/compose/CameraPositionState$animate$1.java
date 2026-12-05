package com.google.maps.android.compose;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.g1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.google.maps.android.compose.CameraPositionState", f = "CameraPositionState.kt", l = {314}, m = "animate")
@Metadata(k = 3, mv = {1, 7, 1}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CameraPositionState$animate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f23275a;
    public g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f23276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f23277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CameraPositionState$animate$1(c cVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23277d = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23276c = obj;
        this.f23278e |= Integer.MIN_VALUE;
        return this.f23277d.b(null, 0, this);
    }
}

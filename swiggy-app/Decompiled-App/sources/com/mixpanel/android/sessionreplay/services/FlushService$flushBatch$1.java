package com.mixpanel.android.sessionreplay.services;

import com.mixpanel.android.sessionreplay.utils.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.mixpanel.android.sessionreplay.services.FlushService", f = "FlushService.kt", l = {132}, m = "flushBatch")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class FlushService$flushBatch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f23737a;
    public List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f23738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f23739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f23740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f23741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23742g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlushService$flushBatch$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23741f = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23740e = obj;
        this.f23742g |= Integer.MIN_VALUE;
        return a.a(this.f23741f, false, this);
    }
}

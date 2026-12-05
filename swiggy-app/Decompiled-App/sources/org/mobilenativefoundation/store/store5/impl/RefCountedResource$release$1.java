package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RefCountedResource", f = "RefCountedResource.kt", l = {71, 51}, m = "release")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RefCountedResource$release$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f90578a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f90579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f90580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f90581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f90582f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f90583g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefCountedResource$release$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f90582f = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90581e = obj;
        this.f90583g |= Integer.MIN_VALUE;
        return this.f90582f.b(null, null, this);
    }
}

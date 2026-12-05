package org.mobilenativefoundation.store.store5.impl;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "org.mobilenativefoundation.store.store5.impl.RefCountedResource", f = "RefCountedResource.kt", l = {71, 34}, m = "acquire")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class RefCountedResource$acquire$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f90573a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f90574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f90575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f90576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f90577f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefCountedResource$acquire$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f90576e = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f90575d = obj;
        this.f90577f |= Integer.MIN_VALUE;
        return this.f90576e.a(null, this);
    }
}

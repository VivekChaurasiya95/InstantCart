package com.bureau.backendconfig.data.remote;

import com.bureau.backendconfig.models.BackendConfigDto;
import com.bureau.base.models.BureauHeader;
import defpackage.e;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.k;
import kotlin.l;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bureau.backendconfig.network.a f15643a;
    public final String b;

    /* JADX INFO: renamed from: com.bureau.backendconfig.data.remote.a$a, reason: collision with other inner class name */
    @c(c = "com.bureau.backendconfig.data.remote.BackendConfigRemoteDataSource", f = "BackendConfigRemoteDataSource.kt", l = {24}, m = "fetchBackendConfig")
    public final class C0028a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15644a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15645c;

        public C0028a(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15644a = obj;
            this.f15645c |= Integer.MIN_VALUE;
            return a.this.a(null, null, this);
        }
    }

    public a(com.bureau.backendconfig.network.a aVar, String str) {
        aVar.getClass();
        str.getClass();
        this.f15643a = aVar;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, ContinuationImpl continuationImpl) {
        C0028a c0028a;
        Object failure;
        if (continuationImpl instanceof C0028a) {
            c0028a = (C0028a) continuationImpl;
            int i2 = c0028a.f15645c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0028a.f15645c = i2 - Integer.MIN_VALUE;
            } else {
                c0028a = new C0028a(continuationImpl);
            }
        } else {
            c0028a = new C0028a(continuationImpl);
        }
        Object objA = c0028a.f15644a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = c0028a.f15645c;
        try {
            if (i3 == 0) {
                l.b(objA);
                k kVar = Result.b;
                com.bureau.backendconfig.network.a aVar = this.f15643a;
                Map<String, String> mapG = p0.g(new Pair(BureauHeader.CONTENT_TYPE.getValue(), "application/json"), new Pair(BureauHeader.X_BUREAU_AUTH_CREDENTIAL_ID.getValue(), this.b));
                c0028a.f15645c = 1;
                objA = aVar.a(mapG, str, str2, c0028a);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            Response response = (Response) objA;
            failure = response.isSuccessful() ? (BackendConfigDto) response.body() : null;
            k kVar2 = Result.b;
        } catch (Throwable th) {
            k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            return null;
        }
        return failure;
    }
}

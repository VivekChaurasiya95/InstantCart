package com.bureau.backendconfig;

import com.bureau.backendconfig.models.BackendConfig;
import defpackage.e;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.l;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/bureau/backendconfig/BureauBackendConfigInternal;", "", "Lcom/bureau/backendconfig/data/repository/a;", "repository", "<init>", "(Lcom/bureau/backendconfig/data/repository/a;)V", "Lcom/bureau/backendconfig/models/BackendConfig;", "getBackendConfigFromCache", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "updateBackendConfigIfRequired", "Lcom/bureau/backendconfig/data/repository/a;", "backendconfig_release"}, k = 1, mv = {1, 6, 0})
public final class BureauBackendConfigInternal {

    @NotNull
    private final com.bureau.backendconfig.data.repository.a repository;

    @c(c = "com.bureau.backendconfig.BureauBackendConfigInternal", f = "BureauBackendConfigInternal.kt", l = {23}, m = "updateBackendConfigIfRequired")
    public static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f15630a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f15631c;

        public a(d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f15630a = obj;
            this.f15631c |= Integer.MIN_VALUE;
            return BureauBackendConfigInternal.this.updateBackendConfigIfRequired(this);
        }
    }

    public BureauBackendConfigInternal(@NotNull com.bureau.backendconfig.data.repository.a aVar) {
        aVar.getClass();
        this.repository = aVar;
    }

    public final Object getBackendConfigFromCache(@NotNull d<? super BackendConfig> dVar) {
        return this.repository.b(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object updateBackendConfigIfRequired(@NotNull d<? super Unit> dVar) {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i2 = aVar.f15631c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.f15631c = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f15630a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = aVar.f15631c;
        if (i3 == 0) {
            l.b(obj);
            com.bureau.backendconfig.data.repository.a aVar2 = this.repository;
            aVar.f15631c = 1;
            if (aVar2.c(aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
            ((Result) obj).getClass();
        }
        return Unit.f87273a;
    }
}

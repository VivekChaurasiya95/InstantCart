package in.swiggy.android.services;

import android.content.Context;
import androidx.camera.core.impl.utils.executor.i;
import androidx.work.impl.model.p;
import androidx.work.m;
import in.swiggy.android.commons.utils.w;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FetchUserProfileWorker f64391a;
    public final /* synthetic */ Ref$ObjectRef b;

    public e(FetchUserProfileWorker fetchUserProfileWorker, Ref$ObjectRef ref$ObjectRef) {
        this.f64391a = fetchUserProfileWorker;
        this.b = ref$ObjectRef;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object emit(in.swiggy.android.tejas.f fVar, kotlin.coroutines.d dVar) {
        FetchUserProfileWorker$doWork$2$1$emit$1 fetchUserProfileWorker$doWork$2$1$emit$1;
        if (dVar instanceof FetchUserProfileWorker$doWork$2$1$emit$1) {
            fetchUserProfileWorker$doWork$2$1$emit$1 = (FetchUserProfileWorker$doWork$2$1$emit$1) dVar;
            int i2 = fetchUserProfileWorker$doWork$2$1$emit$1.f64281d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fetchUserProfileWorker$doWork$2$1$emit$1.f64281d = i2 - Integer.MIN_VALUE;
            } else {
                fetchUserProfileWorker$doWork$2$1$emit$1 = new FetchUserProfileWorker$doWork$2$1$emit$1(this, dVar);
            }
        } else {
            fetchUserProfileWorker$doWork$2$1$emit$1 = new FetchUserProfileWorker$doWork$2$1$emit$1(this, dVar);
        }
        Object obj = fetchUserProfileWorker$doWork$2$1$emit$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = fetchUserProfileWorker$doWork$2$1$emit$1.f64281d;
        FetchUserProfileWorker fetchUserProfileWorker = this.f64391a;
        if (i3 == 0) {
            l.b(obj);
            if (fVar instanceof in.swiggy.android.tejas.h) {
                Context applicationContext = fetchUserProfileWorker.getApplicationContext();
                applicationContext.getClass();
                i.h0(applicationContext, fetchUserProfileWorker.f64271g, (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar).c(), fetchUserProfileWorker.f64274j, false, fetchUserProfileWorker.f64275k);
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    p.j();
                    return null;
                }
                in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                if (gVar.a() instanceof in.swiggy.android.tejas.commons.error.d) {
                    in.swiggy.android.feature.logout.b bVar = fetchUserProfileWorker.f64273i;
                    Context applicationContext2 = fetchUserProfileWorker.getApplicationContext();
                    applicationContext2.getClass();
                    n nVar = new n(bVar.a(applicationContext2), new FetchUserProfileWorker$doWork$2$1$1(fetchUserProfileWorker, null), 0);
                    fetchUserProfileWorker$doWork$2$1$emit$1.f64279a = gVar;
                    fetchUserProfileWorker$doWork$2$1$emit$1.f64281d = 1;
                    if (nVar.collect(d.f64352a, fetchUserProfileWorker$doWork$2$1$emit$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    w.l("FetchUserProfileWorker", new Throwable(gVar.a().toString()));
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fVar = fetchUserProfileWorker$doWork$2$1$emit$1.f64279a;
        l.b(obj);
        this.b.f87429a = new m(FetchUserProfileWorker.d(fetchUserProfileWorker, ((in.swiggy.android.tejas.g) fVar).a().toString()));
        return Unit.f87273a;
    }
}

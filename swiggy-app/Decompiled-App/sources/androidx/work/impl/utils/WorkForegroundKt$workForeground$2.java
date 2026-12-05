package androidx.work.impl.utils;

import android.content.Context;
import defpackage.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", l = {42, 50}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/d0;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/d0;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
final class WorkForegroundKt$workForeground$2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Void>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12721a;
    public final /* synthetic */ androidx.work.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.work.impl.model.s f12722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f12723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f12724e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkForegroundKt$workForeground$2(androidx.work.q qVar, androidx.work.impl.model.s sVar, s sVar2, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = qVar;
        this.f12722c = sVar;
        this.f12723d = sVar2;
        this.f12724e = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new WorkForegroundKt$workForeground$2(this.b, this.f12722c, this.f12723d, this.f12724e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WorkForegroundKt$workForeground$2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str = this.f12722c.f12655c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f12721a;
        androidx.work.q qVar = this.b;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.google.common.util.concurrent.j foregroundInfoAsync = qVar.getForegroundInfoAsync();
            foregroundInfoAsync.getClass();
            this.f12721a = 1;
            obj = androidx.work.impl.d0.a(foregroundInfoAsync, qVar, this);
            if (obj != coroutineSingletons) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        androidx.work.j jVar = (androidx.work.j) obj;
        if (jVar == null) {
            defpackage.e.f(w.D("Worker was marked important (", str, ") but did not provide ForegroundInfo"));
            return null;
        }
        String str2 = r.f12770a;
        androidx.work.r.e().a(str2, "Updating notification for " + str);
        androidx.concurrent.futures.m mVarA = this.f12723d.a(this.f12724e, qVar.getId(), jVar);
        this.f12721a = 2;
        Object objA = androidx.concurrent.futures.n.a(mVarA, this);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }
}

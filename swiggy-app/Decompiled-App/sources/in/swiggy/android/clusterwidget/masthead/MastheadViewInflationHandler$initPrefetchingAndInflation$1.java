package in.swiggy.android.clusterwidget.masthead;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.clusterwidget.datamodel.AssetCacheStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$initPrefetchingAndInflation$1", f = "MastheadViewInflationHandler.kt", l = {51, 53}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MastheadViewInflationHandler$initPrefetchingAndInflation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31212a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f31213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f31214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f31215e;

    /* JADX INFO: renamed from: in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$initPrefetchingAndInflation$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.clusterwidget.masthead.MastheadViewInflationHandler$initPrefetchingAndInflation$1$1", f = "MastheadViewInflationHandler.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k f31216a;
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, String str, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f31216a = kVar;
            this.b = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f31216a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            LifecycleOwner lifecycleOwner = this.f31216a.f31268a;
            e eVar = lifecycleOwner instanceof e ? (e) lifecycleOwner : null;
            if (eVar != null) {
                eVar.K(this.b);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MastheadViewInflationHandler$initPrefetchingAndInflation$1(k kVar, List list, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f31213c = kVar;
        this.f31214d = list;
        this.f31215e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MastheadViewInflationHandler$initPrefetchingAndInflation$1 mastheadViewInflationHandler$initPrefetchingAndInflation$1 = new MastheadViewInflationHandler$initPrefetchingAndInflation$1(this.f31213c, this.f31214d, this.f31215e, dVar);
        mastheadViewInflationHandler$initPrefetchingAndInflation$1.b = obj;
        return mastheadViewInflationHandler$initPrefetchingAndInflation$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MastheadViewInflationHandler$initPrefetchingAndInflation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (kotlinx.coroutines.n.D(r9, r0, r8) == r1) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        d0 d0Var = (d0) this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f31212a;
        k kVar = this.f31213c;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        Context context = kVar.f31268a.getF30397e();
        if (context == null) {
            return Unit.f87273a;
        }
        j0 j0VarE = n.e(d0Var, null, null, new MastheadViewInflationHandler$initPrefetchingAndInflation$1$prefetchAssets$1(kVar, this.f31214d, context, null), 3);
        this.b = null;
        this.f31212a = 1;
        obj = j0VarE.w(this);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        if (((AssetCacheStatus) obj) == AssetCacheStatus.SUCCESS) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(kVar, this.f31215e, null);
            this.b = null;
            this.f31212a = 2;
        }
        return Unit.f87273a;
    }
}

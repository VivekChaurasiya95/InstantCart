package in.swiggy.android.referral;

import app.rive.runtime.kotlin.core.Loop;
import in.swiggy.android.composer.feature.referral.data.p0;
import in.swiggy.android.composer.feature.referral.data.r0;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralDynamicValues;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ToingReferralViewModel$initRiveRemoteMedia$9", f = "ToingReferralViewModel.kt", l = {676}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ToingReferralViewModel$initRiveRemoteMedia$9 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62554a;
    public final /* synthetic */ l0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f62555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MediaReferralData f62556d;

    /* JADX INFO: renamed from: in.swiggy.android.referral.ToingReferralViewModel$initRiveRemoteMedia$9$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.referral.ToingReferralViewModel$initRiveRemoteMedia$9$1", f = "ToingReferralViewModel.kt", l = {722}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public in.swiggy.android.rive.k f62557a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f62558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ MediaReferralData f62559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ l0 f62560e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ q0 f62561f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(l0 l0Var, MediaReferralData mediaReferralData, kotlin.coroutines.d dVar, q0 q0Var) {
            super(2, dVar);
            this.f62559d = mediaReferralData;
            this.f62560e = l0Var;
            this.f62561f = q0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f62560e, this.f62559d, dVar, this.f62561f);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00ca  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r14v0, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r3v1, types: [kotlin.collections.EmptyList] */
        /* JADX WARN: Type inference failed for: r3v2 */
        /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            in.swiggy.android.rive.k kVarC;
            Object objD;
            String str;
            String str2;
            Loop loop;
            ?? arrayList;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f62558c;
            MediaReferralData mediaReferralData = this.f62559d;
            l0 l0Var = this.f62560e;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kVarC = in.swiggy.android.rive.o.c(mediaReferralData.getUrl());
                String str3 = kVarC.f62930f;
                CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
                ToingReferralViewModel$initRiveRemoteMedia$9$1$invokeSuspend$$inlined$ioWith$1 toingReferralViewModel$initRiveRemoteMedia$9$1$invokeSuspend$$inlined$ioWith$1 = new ToingReferralViewModel$initRiveRemoteMedia$9$1$invokeSuspend$$inlined$ioWith$1(null, l0Var, str3);
                this.f62557a = kVarC;
                this.b = str3;
                this.f62558c = 1;
                objD = kotlinx.coroutines.n.D(coroutineContextI, toingReferralViewModel$initRiveRemoteMedia$9$1$invokeSuspend$$inlined$ioWith$1, this);
                if (objD == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str = str3;
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str = this.b;
                kVarC = this.f62557a;
                kotlin.l.b(obj);
                objD = obj;
            }
            in.swiggy.android.tejas.feature.home.grid.service.data.a aVar = (in.swiggy.android.tejas.feature.home.grid.service.data.a) objD;
            in.swiggy.android.analytics.newrelic.b bVar = l0Var.y;
            str.getClass();
            aVar.getClass();
            bVar.getClass();
            HashMap map = new HashMap();
            boolean z = aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.b;
            if (z) {
                str2 = in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            } else {
                if (!(aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                str2 = "true";
            }
            map.put("isSuccess", str2);
            map.put("asset", str);
            bVar.a("rive_download", map);
            q0 q0Var = this.f62561f;
            if (z) {
                in.swiggy.android.commons.utils.w.k(((in.swiggy.android.tejas.feature.home.grid.service.data.b) aVar).a());
                q0Var.l(null, p0.f38275a);
            } else {
                if (!(aVar instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                String str4 = kVarC.f62928d;
                if (str4 == null) {
                    loop = Loop.AUTO;
                } else {
                    int iHashCode = str4.hashCode();
                    if (iHashCode != -1321248128) {
                        if (iHashCode != -428309366) {
                            if (iHashCode == 3327652 && str4.equals("loop")) {
                                loop = Loop.LOOP;
                            } else {
                                loop = Loop.AUTO;
                            }
                        } else if (str4.equals("pingPong")) {
                            loop = Loop.PINGPONG;
                        } else {
                            loop = Loop.AUTO;
                        }
                    } else if (str4.equals("oneShot")) {
                        loop = Loop.ONESHOT;
                    } else {
                        loop = Loop.AUTO;
                    }
                }
                Loop loop2 = loop;
                in.swiggy.android.rive.r rVar = new in.swiggy.android.rive.r(((in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar).a());
                String str5 = kVarC.b;
                String str6 = kVarC.f62926a;
                String str7 = kVarC.f62927c;
                List<ReferralDynamicValues> dynamicValues = mediaReferralData.getConfig().getDynamicValues();
                if (dynamicValues != null) {
                    List<ReferralDynamicValues> list = dynamicValues;
                    arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    for (ReferralDynamicValues referralDynamicValues : list) {
                        arrayList.add(new Pair(referralDynamicValues.getKey(), referralDynamicValues.getValue()));
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                ?? r14 = arrayList;
                q0Var.l(null, new r0(new in.swiggy.android.rive.p(rVar, str5, str6, str7, com.facebook.appevents.j.O(kVarC.f62929e, false), loop2, r14, l0Var.y, kVarC.f62930f, null, null, null, null, 61648)));
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToingReferralViewModel$initRiveRemoteMedia$9(l0 l0Var, MediaReferralData mediaReferralData, kotlin.coroutines.d dVar, q0 q0Var) {
        super(2, dVar);
        this.b = l0Var;
        this.f62555c = q0Var;
        this.f62556d = mediaReferralData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        q0 q0Var = this.f62555c;
        return new ToingReferralViewModel$initRiveRemoteMedia$9(this.b, this.f62556d, dVar, q0Var);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ToingReferralViewModel$initRiveRemoteMedia$9) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        l0 l0Var = this.b;
        Lazy lazy = l0Var.E;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62554a;
        q0 q0Var = this.f62555c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                long jLongValue = ((Number) lazy.getF87262a()).longValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(l0Var, this.f62556d, null, q0Var);
                this.f62554a = 1;
                if (kotlinx.coroutines.f0.g(jLongValue, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        } catch (TimeoutCancellationException unused) {
            if (q0Var.getValue() instanceof in.swiggy.android.composer.feature.referral.data.q0) {
                q0Var.l(null, p0.f38275a);
                in.swiggy.android.commons.utils.w.l("ReferralRiveView", new Exception(defpackage.w.h(((Number) lazy.getF87262a()).longValue(), "Timeout: Rive loading took > ", " ms")));
            }
        }
        return Unit.f87273a;
    }
}

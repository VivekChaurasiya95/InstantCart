package in.swiggy.android.instamart_tooltip_kit;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1", f = "TooltipUIHandler.kt", l = {88, 90, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU, BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f54308a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q1 f54309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f54310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.concurrent.futures.q f54311e;

    /* JADX INFO: renamed from: in.swiggy.android.instamart_tooltip_kit.TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart_tooltip_kit.TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$2", f = "TooltipUIHandler.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ q1 f54314a;
        public final /* synthetic */ androidx.concurrent.futures.q b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(q1 q1Var, androidx.concurrent.futures.q qVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f54314a = q1Var;
            this.b = qVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.f54314a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            q1 q1Var = this.f54314a;
            if (q1Var.f54420g == this.b) {
                q1Var.f54420g = null;
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1(q1 q1Var, boolean z, androidx.concurrent.futures.q qVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f54309c = q1Var;
        this.f54310d = z;
        this.f54311e = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1(this.f54309c, this.f54310d, this.f54311e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b6, code lost:
    
        if (kotlinx.coroutines.n.D(r12, r1, r11) == r0) goto L54;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        long jU;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        androidx.concurrent.futures.q qVar = this.f54311e;
        q1 q1Var = this.f54309c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                u.f54446f = false;
                ToolTipTargetData toolTipTargetData = q1Var.f54417d;
                if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) == ToolTipType.MENU_DYNAMIC_FILTER) {
                    jU = 0;
                } else {
                    if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) == ToolTipType.SRP_FILTER) {
                        jU = 0;
                    } else {
                        if ((toolTipTargetData != null ? toolTipTargetData.f57105a : null) == ToolTipType.MENU_SEARCH) {
                            jU = 0;
                        } else {
                            jU = com.facebook.appevents.j.U(com.facebook.appevents.j.U(-1L, "1000"), q1Var.b.getValue("handpicked_label_tooltip_idle_state_delay"));
                        }
                    }
                }
                this.b = 1;
                if (kotlinx.coroutines.n.l(jU, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else if (i2 == 2) {
                kotlin.l.b(obj);
                kotlinx.coroutines.q1 q1Var2 = kotlinx.coroutines.q1.f88180a;
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                CoroutineContext coroutineContextPlus = q1Var2.plus(kotlinx.coroutines.internal.m.f88127a);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(q1Var, qVar, null);
                this.f54308a = null;
                this.b = 3;
            } else {
                if (i2 != 3) {
                    if (i2 != 4) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Throwable th = this.f54308a;
                    kotlin.l.b(obj);
                    throw th;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            View view = q1Var.f54418e;
            if (view != null) {
                boolean z = this.f54310d;
                kotlinx.coroutines.scheduling.e eVar2 = kotlinx.coroutines.o0.f88175a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1 tooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1 = new TooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1(q1Var, view, z, null);
                this.f54308a = null;
                this.b = 2;
                if (kotlinx.coroutines.n.D(dVar, tooltipUIHandler$ifAnchorInIdleConditionsShowTooltip$1$1$1, this) == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
            u.D();
            kotlinx.coroutines.q1 q1Var3 = kotlinx.coroutines.q1.f88180a;
            kotlinx.coroutines.scheduling.e eVar3 = kotlinx.coroutines.o0.f88175a;
            CoroutineContext coroutineContextPlus2 = q1Var3.plus(kotlinx.coroutines.internal.m.f88127a);
            AnonymousClass2 anonymousClass3 = new AnonymousClass2(q1Var, qVar, null);
            this.f54308a = null;
            this.b = 3;
        } catch (Throwable th2) {
            kotlinx.coroutines.q1 q1Var4 = kotlinx.coroutines.q1.f88180a;
            kotlinx.coroutines.scheduling.e eVar4 = kotlinx.coroutines.o0.f88175a;
            CoroutineContext coroutineContextPlus3 = q1Var4.plus(kotlinx.coroutines.internal.m.f88127a);
            AnonymousClass2 anonymousClass4 = new AnonymousClass2(q1Var, qVar, null);
            this.f54308a = th2;
            this.b = 4;
            if (kotlinx.coroutines.n.D(coroutineContextPlus3, anonymousClass4, this) != coroutineSingletons) {
                throw th2;
            }
        }
    }
}

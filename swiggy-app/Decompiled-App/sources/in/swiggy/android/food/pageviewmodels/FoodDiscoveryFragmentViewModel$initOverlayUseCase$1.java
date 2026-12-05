package in.swiggy.android.food.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$initOverlayUseCase$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {4618, 4623, 4633}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$initOverlayUseCase$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public y f50859a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f50860c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$initOverlayUseCase$1(y yVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f50860c = yVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$initOverlayUseCase$1(this.f50860c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$initOverlayUseCase$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d3, code lost:
    
        if (r0 == r8) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        y yVar;
        Object objO;
        in.swiggy.android.feature.home.c cVarI4;
        boolean zBooleanValue2;
        y yVar2;
        Object objP;
        in.swiggy.android.feature.home.c cVarI5;
        Object objN;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        y yVar3 = this.f50860c;
        if (i2 != 0) {
            if (i2 == 1) {
                y yVar4 = this.f50859a;
                kotlin.l.b(obj);
                yVar = yVar4;
                objO = obj;
            } else {
                if (i2 == 2) {
                    y yVar5 = this.f50859a;
                    kotlin.l.b(obj);
                    yVar2 = yVar5;
                    objP = obj;
                    zBooleanValue2 = ((Boolean) objP).booleanValue();
                    yVar2.h6 = zBooleanValue2;
                    if (!yVar3.Y5() && (cVarI5 = yVar3.I4()) != null) {
                        String str = yVar3.E;
                        yVar3.W4();
                        int iC = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                        this.f50859a = null;
                        this.b = 3;
                        objN = in.swiggy.android.feature.home.c.n(cVarI5, str, 1, iC, null, false, this, 24);
                    }
                    return Unit.f87273a;
                }
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                objN = obj;
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (yVar3.W4().e()) {
            boolean z = in.swiggy.android.discovery.pageviewmodels.n.f42264a;
            if (!in.swiggy.android.discovery.pageviewmodels.n.a(BusinessLine.Food)) {
                yVar3.g6 = true;
                return Unit.f87273a;
            }
            if (yVar3.i6) {
                int i3 = y.B6;
                cVarI4 = yVar3.I4();
                if (cVarI4 == null) {
                    boolean zY5 = yVar3.Y5();
                    int iC2 = yVar3.W4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                    this.f50859a = yVar3;
                    this.b = 2;
                    objP = cVarI4.p(zY5, iC2, BusinessLine.Food, this);
                    if (objP != coroutineSingletons) {
                        yVar2 = yVar3;
                        zBooleanValue2 = ((Boolean) objP).booleanValue();
                        yVar2.h6 = zBooleanValue2;
                        if (!yVar3.Y5()) {
                            String str2 = yVar3.E;
                            yVar3.W4();
                            int iC3 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                            this.f50859a = null;
                            this.b = 3;
                            objN = in.swiggy.android.feature.home.c.n(cVarI5, str2, 1, iC3, null, false, this, 24);
                        }
                    }
                } else {
                    zBooleanValue2 = false;
                    yVar2 = yVar3;
                    yVar2.h6 = zBooleanValue2;
                    if (!yVar3.Y5()) {
                        String str3 = yVar3.E;
                        yVar3.W4();
                        int iC4 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                        this.f50859a = null;
                        this.b = 3;
                        objN = in.swiggy.android.feature.home.c.n(cVarI5, str3, 1, iC4, null, false, this, 24);
                    }
                }
            } else {
                in.swiggy.android.feature.home.c cVarI6 = yVar3.I4();
                if ((cVarI6 != null ? cVarI6.r : null) == null) {
                    int i4 = y.B6;
                    cVarI4 = yVar3.I4();
                    if (cVarI4 == null) {
                        boolean zY6 = yVar3.Y5();
                        int iC5 = yVar3.W4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                        this.f50859a = yVar3;
                        this.b = 2;
                        objP = cVarI4.p(zY6, iC5, BusinessLine.Food, this);
                        if (objP != coroutineSingletons) {
                            yVar2 = yVar3;
                            zBooleanValue2 = ((Boolean) objP).booleanValue();
                            yVar2.h6 = zBooleanValue2;
                            if (!yVar3.Y5()) {
                                String str4 = yVar3.E;
                                yVar3.W4();
                                int iC6 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                this.f50859a = null;
                                this.b = 3;
                                objN = in.swiggy.android.feature.home.c.n(cVarI5, str4, 1, iC6, null, false, this, 24);
                            }
                        }
                    } else {
                        zBooleanValue2 = false;
                        yVar2 = yVar3;
                        yVar2.h6 = zBooleanValue2;
                        if (!yVar3.Y5()) {
                            String str5 = yVar3.E;
                            yVar3.W4();
                            int iC7 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                            this.f50859a = null;
                            this.b = 3;
                            objN = in.swiggy.android.feature.home.c.n(cVarI5, str5, 1, iC7, null, false, this, 24);
                        }
                    }
                } else {
                    in.swiggy.android.feature.home.c cVarI7 = yVar3.I4();
                    if (cVarI7 != null) {
                        this.f50859a = yVar3;
                        this.b = 1;
                        objO = cVarI7.o(this);
                        if (objO != coroutineSingletons) {
                            yVar = yVar3;
                        }
                    } else {
                        zBooleanValue = false;
                        yVar = yVar3;
                        yVar.i6 = zBooleanValue;
                        int i5 = y.B6;
                        cVarI4 = yVar3.I4();
                        if (cVarI4 == null) {
                            boolean zY7 = yVar3.Y5();
                            int iC8 = yVar3.W4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                            this.f50859a = yVar3;
                            this.b = 2;
                            objP = cVarI4.p(zY7, iC8, BusinessLine.Food, this);
                            if (objP != coroutineSingletons) {
                                yVar2 = yVar3;
                                zBooleanValue2 = ((Boolean) objP).booleanValue();
                                yVar2.h6 = zBooleanValue2;
                                if (!yVar3.Y5()) {
                                    String str6 = yVar3.E;
                                    yVar3.W4();
                                    int iC9 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                    this.f50859a = null;
                                    this.b = 3;
                                    objN = in.swiggy.android.feature.home.c.n(cVarI5, str6, 1, iC9, null, false, this, 24);
                                }
                            }
                        } else {
                            zBooleanValue2 = false;
                            yVar2 = yVar3;
                            yVar2.h6 = zBooleanValue2;
                            if (!yVar3.Y5()) {
                                String str7 = yVar3.E;
                                yVar3.W4();
                                int iC10 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                this.f50859a = null;
                                this.b = 3;
                                objN = in.swiggy.android.feature.home.c.n(cVarI5, str7, 1, iC10, null, false, this, 24);
                            }
                        }
                    }
                }
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
        zBooleanValue = ((Boolean) objO).booleanValue();
        yVar.i6 = zBooleanValue;
        int i6 = y.B6;
        cVarI4 = yVar3.I4();
        if (cVarI4 == null) {
            zBooleanValue2 = false;
            yVar2 = yVar3;
            yVar2.h6 = zBooleanValue2;
            if (!yVar3.Y5()) {
                String str8 = yVar3.E;
                yVar3.W4();
                int iC11 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                this.f50859a = null;
                this.b = 3;
                objN = in.swiggy.android.feature.home.c.n(cVarI5, str8, 1, iC11, null, false, this, 24);
            }
            return Unit.f87273a;
        }
        boolean zY8 = yVar3.Y5();
        int iC12 = yVar3.W4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
        this.f50859a = yVar3;
        this.b = 2;
        objP = cVarI4.p(zY8, iC12, BusinessLine.Food, this);
        if (objP != coroutineSingletons) {
            yVar2 = yVar3;
            zBooleanValue2 = ((Boolean) objP).booleanValue();
            yVar2.h6 = zBooleanValue2;
            if (!yVar3.Y5()) {
                String str9 = yVar3.E;
                yVar3.W4();
                int iC13 = yVar3.W4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                this.f50859a = null;
                this.b = 3;
                objN = in.swiggy.android.feature.home.c.n(cVarI5, str9, 1, iC13, null, false, this, 24);
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}

package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.overlay.data.OverlayType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.pageviewmodels.HomeDiscoveryFragmentViewModel$initOverlayUseCase$1", f = "HomeDiscoveryFragmentViewModel.kt", l = {1551, 1556, 1565}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class HomeDiscoveryFragmentViewModel$initOverlayUseCase$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c0 f42150a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f42151c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeDiscoveryFragmentViewModel$initOverlayUseCase$1(c0 c0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f42151c = c0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new HomeDiscoveryFragmentViewModel$initOverlayUseCase$1(this.f42151c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HomeDiscoveryFragmentViewModel$initOverlayUseCase$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:35:0x008b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0095  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        c0 c0Var;
        Object objO;
        in.swiggy.android.feature.home.c cVar;
        boolean zBooleanValue2;
        c0 c0Var2;
        Object objP;
        in.swiggy.android.feature.home.c cVar2;
        c0 c0Var3;
        Object objN;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        boolean zBooleanValue3 = false;
        c0 c0Var4 = this.f42151c;
        if (i2 != 0) {
            if (i2 == 1) {
                c0 c0Var5 = this.f42150a;
                kotlin.l.b(obj);
                c0Var = c0Var5;
                objO = obj;
            } else {
                if (i2 == 2) {
                    c0 c0Var6 = this.f42150a;
                    kotlin.l.b(obj);
                    c0Var2 = c0Var6;
                    objP = obj;
                    zBooleanValue2 = ((Boolean) objP).booleanValue();
                    c0Var2.e4 = zBooleanValue2;
                    if (!c0Var4.N4()) {
                        cVar2 = c0Var4.a4;
                        if (cVar2 != null) {
                            String str = c0Var4.t;
                            c0Var4.u4();
                            int iC = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                            this.f42150a = c0Var4;
                            this.b = 3;
                            objN = in.swiggy.android.feature.home.c.n(cVar2, str, 0, iC, null, false, this, 24);
                            if (objN != coroutineSingletons) {
                                c0Var3 = c0Var4;
                            }
                            return coroutineSingletons;
                        }
                        c0Var3 = c0Var4;
                        c0Var3.f4 = zBooleanValue3;
                    }
                    c0Var4.h5();
                    return Unit.f87273a;
                }
                if (i2 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                c0 c0Var7 = this.f42150a;
                kotlin.l.b(obj);
                c0Var3 = c0Var7;
                objN = obj;
            }
            zBooleanValue3 = ((Boolean) objN).booleanValue();
            c0Var3.f4 = zBooleanValue3;
            c0Var4.h5();
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        if (c0Var4.u4().e()) {
            if (c0Var4.g4) {
                cVar = c0Var4.a4;
                if (cVar == null) {
                    boolean zN4 = c0Var4.N4();
                    int iC2 = c0Var4.u4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                    this.f42150a = c0Var4;
                    this.b = 2;
                    objP = cVar.p(zN4, iC2, BusinessLine.Food, this);
                    if (objP != coroutineSingletons) {
                        c0Var2 = c0Var4;
                        zBooleanValue2 = ((Boolean) objP).booleanValue();
                        c0Var2.e4 = zBooleanValue2;
                        if (!c0Var4.N4()) {
                            cVar2 = c0Var4.a4;
                            if (cVar2 != null) {
                                String str2 = c0Var4.t;
                                c0Var4.u4();
                                int iC3 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                this.f42150a = c0Var4;
                                this.b = 3;
                                objN = in.swiggy.android.feature.home.c.n(cVar2, str2, 0, iC3, null, false, this, 24);
                                if (objN != coroutineSingletons) {
                                    c0Var3 = c0Var4;
                                    zBooleanValue3 = ((Boolean) objN).booleanValue();
                                }
                            } else {
                                c0Var3 = c0Var4;
                            }
                            c0Var3.f4 = zBooleanValue3;
                        }
                        c0Var4.h5();
                    }
                } else {
                    zBooleanValue2 = false;
                    c0Var2 = c0Var4;
                    c0Var2.e4 = zBooleanValue2;
                    if (!c0Var4.N4()) {
                        cVar2 = c0Var4.a4;
                        if (cVar2 != null) {
                            String str3 = c0Var4.t;
                            c0Var4.u4();
                            int iC4 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                            this.f42150a = c0Var4;
                            this.b = 3;
                            objN = in.swiggy.android.feature.home.c.n(cVar2, str3, 0, iC4, null, false, this, 24);
                            if (objN != coroutineSingletons) {
                                c0Var3 = c0Var4;
                                zBooleanValue3 = ((Boolean) objN).booleanValue();
                            }
                        } else {
                            c0Var3 = c0Var4;
                        }
                        c0Var3.f4 = zBooleanValue3;
                    }
                    c0Var4.h5();
                }
            } else {
                in.swiggy.android.feature.home.c cVar3 = c0Var4.a4;
                if ((cVar3 != null ? cVar3.r : null) == null) {
                    cVar = c0Var4.a4;
                    if (cVar == null) {
                        boolean zN5 = c0Var4.N4();
                        int iC5 = c0Var4.u4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                        this.f42150a = c0Var4;
                        this.b = 2;
                        objP = cVar.p(zN5, iC5, BusinessLine.Food, this);
                        if (objP != coroutineSingletons) {
                            c0Var2 = c0Var4;
                            zBooleanValue2 = ((Boolean) objP).booleanValue();
                            c0Var2.e4 = zBooleanValue2;
                            if (!c0Var4.N4()) {
                                cVar2 = c0Var4.a4;
                                if (cVar2 != null) {
                                    String str4 = c0Var4.t;
                                    c0Var4.u4();
                                    int iC6 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                    this.f42150a = c0Var4;
                                    this.b = 3;
                                    objN = in.swiggy.android.feature.home.c.n(cVar2, str4, 0, iC6, null, false, this, 24);
                                    if (objN != coroutineSingletons) {
                                        c0Var3 = c0Var4;
                                        zBooleanValue3 = ((Boolean) objN).booleanValue();
                                    }
                                } else {
                                    c0Var3 = c0Var4;
                                }
                                c0Var3.f4 = zBooleanValue3;
                            }
                            c0Var4.h5();
                        }
                    } else {
                        zBooleanValue2 = false;
                        c0Var2 = c0Var4;
                        c0Var2.e4 = zBooleanValue2;
                        if (!c0Var4.N4()) {
                            cVar2 = c0Var4.a4;
                            if (cVar2 != null) {
                                String str5 = c0Var4.t;
                                c0Var4.u4();
                                int iC7 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                this.f42150a = c0Var4;
                                this.b = 3;
                                objN = in.swiggy.android.feature.home.c.n(cVar2, str5, 0, iC7, null, false, this, 24);
                                if (objN != coroutineSingletons) {
                                    c0Var3 = c0Var4;
                                    zBooleanValue3 = ((Boolean) objN).booleanValue();
                                }
                            } else {
                                c0Var3 = c0Var4;
                            }
                            c0Var3.f4 = zBooleanValue3;
                        }
                        c0Var4.h5();
                    }
                } else if (cVar3 != null) {
                    this.f42150a = c0Var4;
                    this.b = 1;
                    objO = cVar3.o(this);
                    if (objO != coroutineSingletons) {
                        c0Var = c0Var4;
                    }
                } else {
                    zBooleanValue = false;
                    c0Var = c0Var4;
                    c0Var.g4 = zBooleanValue;
                    cVar = c0Var4.a4;
                    if (cVar == null) {
                        boolean zN6 = c0Var4.N4();
                        int iC8 = c0Var4.u4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
                        this.f42150a = c0Var4;
                        this.b = 2;
                        objP = cVar.p(zN6, iC8, BusinessLine.Food, this);
                        if (objP != coroutineSingletons) {
                            c0Var2 = c0Var4;
                            zBooleanValue2 = ((Boolean) objP).booleanValue();
                            c0Var2.e4 = zBooleanValue2;
                            if (!c0Var4.N4()) {
                                cVar2 = c0Var4.a4;
                                if (cVar2 != null) {
                                    String str6 = c0Var4.t;
                                    c0Var4.u4();
                                    int iC9 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                    this.f42150a = c0Var4;
                                    this.b = 3;
                                    objN = in.swiggy.android.feature.home.c.n(cVar2, str6, 0, iC9, null, false, this, 24);
                                    if (objN != coroutineSingletons) {
                                        c0Var3 = c0Var4;
                                        zBooleanValue3 = ((Boolean) objN).booleanValue();
                                    }
                                } else {
                                    c0Var3 = c0Var4;
                                }
                                c0Var3.f4 = zBooleanValue3;
                            }
                            c0Var4.h5();
                        }
                    } else {
                        zBooleanValue2 = false;
                        c0Var2 = c0Var4;
                        c0Var2.e4 = zBooleanValue2;
                        if (!c0Var4.N4()) {
                            cVar2 = c0Var4.a4;
                            if (cVar2 != null) {
                                String str7 = c0Var4.t;
                                c0Var4.u4();
                                int iC10 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                                this.f42150a = c0Var4;
                                this.b = 3;
                                objN = in.swiggy.android.feature.home.c.n(cVar2, str7, 0, iC10, null, false, this, 24);
                                if (objN != coroutineSingletons) {
                                    c0Var3 = c0Var4;
                                    zBooleanValue3 = ((Boolean) objN).booleanValue();
                                }
                            } else {
                                c0Var3 = c0Var4;
                            }
                            c0Var3.f4 = zBooleanValue3;
                        }
                        c0Var4.h5();
                    }
                }
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
        zBooleanValue = ((Boolean) objO).booleanValue();
        c0Var.g4 = zBooleanValue;
        cVar = c0Var4.a4;
        if (cVar == null) {
            zBooleanValue2 = false;
            c0Var2 = c0Var4;
            c0Var2.e4 = zBooleanValue2;
            if (!c0Var4.N4()) {
                cVar2 = c0Var4.a4;
                if (cVar2 != null) {
                    String str8 = c0Var4.t;
                    c0Var4.u4();
                    int iC11 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                    this.f42150a = c0Var4;
                    this.b = 3;
                    objN = in.swiggy.android.feature.home.c.n(cVar2, str8, 0, iC11, null, false, this, 24);
                    if (objN != coroutineSingletons) {
                        c0Var3 = c0Var4;
                        zBooleanValue3 = ((Boolean) objN).booleanValue();
                    }
                } else {
                    c0Var3 = c0Var4;
                }
                c0Var3.f4 = zBooleanValue3;
            }
            c0Var4.h5();
            return Unit.f87273a;
        }
        boolean zN7 = c0Var4.N4();
        int iC12 = c0Var4.u4().c(OverlayType.FLOATING_VIDEO_OVERLAY);
        this.f42150a = c0Var4;
        this.b = 2;
        objP = cVar.p(zN7, iC12, BusinessLine.Food, this);
        if (objP != coroutineSingletons) {
            c0Var2 = c0Var4;
            zBooleanValue2 = ((Boolean) objP).booleanValue();
            c0Var2.e4 = zBooleanValue2;
            if (!c0Var4.N4()) {
                cVar2 = c0Var4.a4;
                if (cVar2 != null) {
                    String str9 = c0Var4.t;
                    c0Var4.u4();
                    int iC13 = c0Var4.u4().c(OverlayType.DYNAMIC_WIDGET_OVERLAY);
                    this.f42150a = c0Var4;
                    this.b = 3;
                    objN = in.swiggy.android.feature.home.c.n(cVar2, str9, 0, iC13, null, false, this, 24);
                    if (objN != coroutineSingletons) {
                        c0Var3 = c0Var4;
                        zBooleanValue3 = ((Boolean) objN).booleanValue();
                    }
                } else {
                    c0Var3 = c0Var4;
                }
                c0Var3.f4 = zBooleanValue3;
            }
            c0Var4.h5();
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }
}

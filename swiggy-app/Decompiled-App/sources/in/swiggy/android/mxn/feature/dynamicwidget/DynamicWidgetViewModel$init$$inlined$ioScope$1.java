package in.swiggy.android.mxn.feature.dynamicwidget;

import androidx.work.impl.model.t;
import com.facebook.appevents.j;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetConfig;
import in.swiggy.android.tejas.commons.feature.dynamicwidget.model.DynamicWidgetLoadType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mxn.feature.dynamicwidget.DynamicWidgetViewModel$init$$inlined$ioScope$1", f = "DynamicWidgetViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DynamicWidgetViewModel$init$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58761a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f58762c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetViewModel$init$$inlined$ioScope$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f58762c = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DynamicWidgetViewModel$init$$inlined$ioScope$1 dynamicWidgetViewModel$init$$inlined$ioScope$1 = new DynamicWidgetViewModel$init$$inlined$ioScope$1(this.f58762c, dVar);
        dynamicWidgetViewModel$init$$inlined$ioScope$1.b = obj;
        return dynamicWidgetViewModel$init$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetViewModel$init$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objH;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58761a;
        if (i2 == 0) {
            l.b(obj);
            this.b = null;
            this.f58761a = 1;
            i iVar = this.f58762c;
            DynamicWidgetConfig dynamicWidgetConfig = iVar.f58807e;
            if (Intrinsics.e(dynamicWidgetConfig.getLoadType(), DynamicWidgetLoadType.BACKEND.INSTANCE)) {
                objH = n.D(in.swiggy.android.commons.utils.f.b().R0(), new DynamicWidgetViewModel$loadJSON$2(iVar, dynamicWidgetConfig.getTemplate(), null), this);
                if (objH != coroutineSingletons) {
                    objH = Unit.f87273a;
                }
                if (objH != coroutineSingletons) {
                    objH = Unit.f87273a;
                }
            } else {
                String template = dynamicWidgetConfig.getTemplate();
                if (j.O(iVar.s.getValue("android_enable_dw_network_optim"), true)) {
                    objH = iVar.T3(template, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f87273a;
                    }
                } else {
                    objH = kotlinx.coroutines.flow.i.h(new kotlinx.coroutines.flow.n(new t(new coil.compose.h(kotlinx.coroutines.flow.i.n(iVar.q.a(template), in.swiggy.android.commons.utils.f.b().R0()), 16), 4), new DynamicWidgetViewModel$fetchJSONDirect$4(iVar, template, null), 1), new DynamicWidgetViewModel$fetchJSONDirect$5(iVar, template, null), this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f87273a;
                    }
                    if (objH != coroutineSingletons) {
                        objH = Unit.f87273a;
                    }
                }
                if (objH != coroutineSingletons) {
                    objH = Unit.f87273a;
                }
            }
            if (objH == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

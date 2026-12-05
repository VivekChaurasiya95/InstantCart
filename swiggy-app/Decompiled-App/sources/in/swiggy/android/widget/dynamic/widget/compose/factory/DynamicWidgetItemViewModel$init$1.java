package in.swiggy.android.widget.dynamic.widget.compose.factory;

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
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.dynamic.widget.compose.factory.DynamicWidgetItemViewModel$init$1", f = "DynamicWidgetItemViewModel.kt", l = {189}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DynamicWidgetItemViewModel$init$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71176a;
    public final /* synthetic */ i b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicWidgetItemViewModel$init$1(i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DynamicWidgetItemViewModel$init$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DynamicWidgetItemViewModel$init$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objH;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f71176a;
        if (i2 == 0) {
            l.b(obj);
            this.f71176a = 1;
            i iVar = this.b;
            DynamicWidgetConfig dynamicWidgetConfig = iVar.f71220a;
            if (Intrinsics.e(dynamicWidgetConfig.getLoadType(), DynamicWidgetLoadType.BACKEND.INSTANCE)) {
                String template = dynamicWidgetConfig.getTemplate();
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                objH = n.D(kotlinx.coroutines.scheduling.d.f88225a, new DynamicWidgetItemViewModel$loadJSON$2(iVar, template, null), this);
                if (objH != coroutineSingletons) {
                    objH = Unit.f87273a;
                }
                if (objH != coroutineSingletons) {
                    objH = Unit.f87273a;
                }
            } else {
                String template2 = dynamicWidgetConfig.getTemplate();
                if (j.O(iVar.f71228j.getValue("android_enable_dw_network_optim"), true)) {
                    objH = iVar.b(template2, this);
                    if (objH != coroutineSingletons) {
                        objH = Unit.f87273a;
                    }
                } else {
                    kotlinx.coroutines.flow.g gVarA = iVar.f71225g.a(template2);
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    objH = kotlinx.coroutines.flow.i.h(new kotlinx.coroutines.flow.n(new t(new coil.compose.h(kotlinx.coroutines.flow.i.n(gVarA, kotlinx.coroutines.scheduling.d.f88225a), 22), 10), new DynamicWidgetItemViewModel$fetchJSONDirect$4(iVar, template2, null), 1), new DynamicWidgetItemViewModel$fetchJSONDirect$5(iVar, template2, null), this);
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

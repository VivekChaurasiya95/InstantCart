package in.swiggy.android.compose.screen.host;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$8$1", f = "MenuComposeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuWidgetList$8$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pb f34336a;
    public final /* synthetic */ List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$8$1(pb pbVar, List list, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34336a = pbVar;
        this.b = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuWidgetList$8$1(this.f34336a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$8$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:26:0x0066  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        vb vbVar;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List list = this.b;
        list.getClass();
        pb pbVar = this.f34336a;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.u2;
        wb wbVar = (wb) q0Var.getValue();
        boolean z = true;
        if (!pbVar.f35370a.X || list.isEmpty()) {
            z = false;
        }
        String str2 = wbVar.f35842d;
        if (str2 != null) {
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                do {
                    if (!it.hasNext()) {
                        str2 = null;
                        break;
                    }
                } while (!((vb) it.next()).f35801a.equals(str2));
            } else {
                str2 = null;
                break;
            }
            if (str2 != null) {
                str = str2;
            } else {
                vbVar = (vb) CollectionsKt.firstOrNull(list);
                if (vbVar != null) {
                    str2 = vbVar.f35801a;
                    str = str2;
                } else {
                    str = null;
                }
            }
        } else {
            vbVar = (vb) CollectionsKt.firstOrNull(list);
            if (vbVar != null) {
                str2 = vbVar.f35801a;
                str = str2;
            } else {
                str = null;
            }
        }
        q0Var.l(null, wb.a(wbVar, z, wbVar.b && z, str, 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, list, 116));
        return Unit.f87273a;
    }
}

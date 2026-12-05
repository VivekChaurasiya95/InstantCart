package in.swiggy.android.widget.menu.filter.badge.compose;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75236a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f75237c;

    public /* synthetic */ h(Object obj, h1 h1Var, int i2) {
        this.f75236a = i2;
        this.f75237c = obj;
        this.b = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001d  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        MenuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1 menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1;
        int i2 = this.f75236a;
        h1 h1Var = this.b;
        Object obj2 = this.f75237c;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                in.swiggy.android.widget.menu.filter.badge.compose.kit.t tVar = ((in.swiggy.android.widget.menu.filter.badge.compose.kit.j) obj2).f75263g;
                if (tVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.s) {
                    in.swiggy.android.widget.menu.filter.badge.compose.kit.s sVar = (in.swiggy.android.widget.menu.filter.badge.compose.kit.s) tVar;
                    if (sVar.f75284d) {
                        ((Function1) h1Var.getValue()).invoke(sVar.f75282a);
                    }
                } else if (tVar instanceof in.swiggy.android.widget.menu.filter.badge.compose.kit.r) {
                    ((Function1) h1Var.getValue()).invoke(null);
                } else if (tVar != null) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                return Unit.f87273a;
            default:
                if (dVar instanceof MenuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1) {
                    menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1 = (MenuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1) dVar;
                    int i3 = menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                    }
                } else {
                    menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1 = new MenuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1(this, dVar);
                }
                Object obj3 = menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1.f75184a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj3);
                    kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) obj2;
                    if (((Boolean) obj).booleanValue() && !((Boolean) h1Var.getValue()).booleanValue()) {
                        menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1.b = 1;
                        if (hVar.emit(obj, menuFilterBadgeRendererKt$MenuFilterBadge$7$1$invokeSuspend$$inlined$filter$1$2$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
        }
    }
}

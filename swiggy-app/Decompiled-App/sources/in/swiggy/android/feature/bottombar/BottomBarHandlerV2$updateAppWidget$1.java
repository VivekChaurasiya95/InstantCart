package in.swiggy.android.feature.bottombar;

import android.content.Context;
import android.content.Intent;
import in.swiggy.android.launcherwidgets.SwiggyNavTileWidget;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.bottombar.BottomBarHandlerV2$updateAppWidget$1", f = "BottomBarHandlerV2.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class BottomBarHandlerV2$updateAppWidget$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f47756a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarHandlerV2$updateAppWidget$1(f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f47756a = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new BottomBarHandlerV2$updateAppWidget$1(this.f47756a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BottomBarHandlerV2$updateAppWidget$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        f fVar = this.f47756a;
        Context context = (Context) fVar.f47771c.get();
        if (context != null) {
            if (fVar.b.C == null) {
                Intrinsics.l("widgetUpdateHelper");
                throw null;
            }
            Intent intent = new Intent(context, (Class<?>) SwiggyNavTileWidget.class);
            intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            context.sendBroadcast(intent);
        }
        return Unit.f87273a;
    }
}

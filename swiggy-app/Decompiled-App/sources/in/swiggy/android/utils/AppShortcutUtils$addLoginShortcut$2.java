package in.swiggy.android.utils;

import android.content.Context;
import android.content.pm.ShortcutManager;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$addLoginShortcut$2", f = "AppShortcutUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$addLoginShortcut$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67946a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$addLoginShortcut$2(Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67946a = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$addLoginShortcut$2(this.f67946a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$addLoginShortcut$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppType appType;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Context context = this.f67946a;
        Object applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof in.swiggy.android.commoninterfaces.n ? (in.swiggy.android.commoninterfaces.n) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        j jVar = j.f68037a;
        if (!j.k() || !com.bumptech.glide.d.g0(appType)) {
            return Unit.f87273a;
        }
        ShortcutManager shortcutManagerJ = j.j(context);
        if (shortcutManagerJ == null) {
            return Unit.f87273a;
        }
        try {
            shortcutManagerJ.addDynamicShortcuts(kotlin.collections.z.c(j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.LOGIN, context, null, 2, null))));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("j", e2);
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ShortcutManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$removeAllDynamicShortcuts$2", f = "AppShortcutUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$removeAllDynamicShortcuts$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67954a;
    public final /* synthetic */ SharedPreferences b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$removeAllDynamicShortcuts$2(Context context, SharedPreferences sharedPreferences, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67954a = context;
        this.b = sharedPreferences;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$removeAllDynamicShortcuts$2(this.f67954a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$removeAllDynamicShortcuts$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        j jVar = j.f68037a;
        if (!j.k()) {
            return Unit.f87273a;
        }
        ShortcutManager shortcutManagerJ = j.j(this.f67954a);
        if (shortcutManagerJ == null) {
            return Unit.f87273a;
        }
        SharedPreferences sharedPreferences = this.b;
        try {
            shortcutManagerJ.removeAllDynamicShortcuts();
            sharedPreferences.edit().putBoolean("shortcutsCreated", false).remove("shortcuts_need_refresh").remove("existing_shortcuts_before_icon_change").remove("track_order_id_for_recreation").apply();
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("j", e2);
        }
        return Unit.f87273a;
    }
}

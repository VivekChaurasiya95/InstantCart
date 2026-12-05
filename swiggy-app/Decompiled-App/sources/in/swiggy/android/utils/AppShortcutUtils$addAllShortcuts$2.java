package in.swiggy.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$addAllShortcuts$2", f = "AppShortcutUtils.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$addAllShortcuts$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f67942a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f67943c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$addAllShortcuts$2(Context context, boolean z, SharedPreferences sharedPreferences, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67942a = context;
        this.b = z;
        this.f67943c = sharedPreferences;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$addAllShortcuts$2(this.f67942a, this.b, this.f67943c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$addAllShortcuts$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        j jVar = j.f68037a;
        Context context = this.f67942a;
        ShortcutManager shortcutManagerJ = j.j(context);
        if (shortcutManagerJ == null) {
            return Unit.f87273a;
        }
        ShortcutInfo shortcutInfoH = j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.WRITE_US, context, null, 2, null));
        ShortcutInfo shortcutInfoH2 = j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.SEARCH, context, null, 2, null));
        ShortcutInfo shortcutInfoH3 = j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.HELP, context, null, 2, null));
        ShortcutInfo shortcutInfoH4 = this.b ? j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.INSTAMART, context, null, 2, null)) : j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.FAVOURITES, context, null, 2, null));
        shortcutManagerJ.removeAllDynamicShortcuts();
        SharedPreferences.Editor editorEdit = this.f67943c.edit();
        editorEdit.putBoolean("shortcutsCreated", true);
        editorEdit.apply();
        try {
            shortcutManagerJ.setDynamicShortcuts(kotlin.collections.a0.j(shortcutInfoH, shortcutInfoH2, shortcutInfoH3, shortcutInfoH4));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("j", e2);
        }
        return Unit.f87273a;
    }
}

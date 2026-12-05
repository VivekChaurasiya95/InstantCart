package in.swiggy.android.utils;

import android.content.Context;
import android.content.pm.ShortcutManager;
import in.swiggy.android.commons.utils.AppType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$addIMShortcut$2", f = "AppShortcutUtils.kt", l = {319}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$addIMShortcut$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f67944a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f67945c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$addIMShortcut$2(Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67945c = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$addIMShortcut$2(this.f67945c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$addIMShortcut$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        AppType appType;
        ShortcutManager shortcutManagerB;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Context context = this.f67945c;
        if (i2 == 0) {
            kotlin.l.b(obj);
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
            List listC = kotlin.collections.z.c("shortcut_favourites");
            this.f67944a = shortcutManagerJ;
            this.b = 1;
            Object objD = kotlinx.coroutines.n.D(j.b, new AppShortcutUtils$removeShortcuts$2(context, listC, null), this);
            if (objD != obj2) {
                objD = Unit.f87273a;
            }
            if (objD == obj2) {
                return obj2;
            }
            shortcutManagerB = shortcutManagerJ;
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            shortcutManagerB = androidx.compose.runtime.f.b(this.f67944a);
            kotlin.l.b(obj);
        }
        j jVar2 = j.f68037a;
        try {
            shortcutManagerB.addDynamicShortcuts(kotlin.collections.z.c(j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.INSTAMART, context, null, 2, null))));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("j", e2);
        }
        return Unit.f87273a;
    }
}

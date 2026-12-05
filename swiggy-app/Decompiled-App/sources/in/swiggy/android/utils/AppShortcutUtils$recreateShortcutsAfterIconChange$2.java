package in.swiggy.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ShortcutManager;
import in.swiggy.android.commons.utils.AppType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$recreateShortcutsAfterIconChange$2", f = "AppShortcutUtils.kt", l = {433, 436}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$recreateShortcutsAfterIconChange$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set f67950a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f67951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f67952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f67953e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$recreateShortcutsAfterIconChange$2(Context context, SharedPreferences sharedPreferences, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67952d = context;
        this.f67953e = sharedPreferences;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$recreateShortcutsAfterIconChange$2(this.f67952d, this.f67953e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$recreateShortcutsAfterIconChange$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
    
        if (r11 == r0) goto L55;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AppType appType;
        boolean zContains;
        Set set;
        Unit unit;
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67951c;
        Context context = this.f67952d;
        SharedPreferences sharedPreferences = this.f67953e;
        if (i2 != 0) {
            if (i2 == 1) {
                zContains = this.b;
                set = this.f67950a;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Set set2 = this.f67950a;
                kotlin.l.b(obj);
            }
            sharedPreferences.edit().remove("existing_shortcuts_before_icon_change").remove("track_order_id_for_recreation").apply();
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        Object applicationContext = context.getApplicationContext();
        if ((applicationContext instanceof in.swiggy.android.commoninterfaces.n ? (in.swiggy.android.commoninterfaces.n) applicationContext : null) == null || (appType = AppType.Swiggy) == null) {
            appType = AppType.Swiggy;
        }
        j jVar = j.f68037a;
        if (!j.k() || !com.bumptech.glide.d.g0(appType)) {
            return Unit.f87273a;
        }
        String string2 = sharedPreferences.getString("existing_shortcuts_before_icon_change", "");
        Set setI0 = (string2 == null || string2.length() == 0) ? EmptySet.f87282a : CollectionsKt.I0(StringsKt__StringsKt.split$default(string2, new String[]{","}, false, 0, 6, null));
        zContains = setI0.contains("shortcut_instamart");
        this.f67950a = setI0;
        this.b = zContains;
        this.f67951c = 1;
        if (j.c(context, sharedPreferences, zContains, this) != coroutineSingletons) {
            set = setI0;
        }
        return coroutineSingletons;
        j jVar2 = j.f68037a;
        this.f67950a = null;
        this.b = zContains;
        this.f67951c = 2;
        ShortcutManager shortcutManagerJ = j.j(context);
        if (shortcutManagerJ == null) {
            unit = Unit.f87273a;
        } else {
            if (set.contains("shortcut_login")) {
                try {
                    j.b(shortcutManagerJ, j.h(context, AppShortcutUtils$ShortcutType.toConfig$default(AppShortcutUtils$ShortcutType.LOGIN, context, null, 2, null)));
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.l("j", e2);
                }
            }
            if (set.contains("shortcut_track") && (string = sharedPreferences.getString("track_order_id_for_recreation", null)) != null) {
                try {
                    j.a(shortcutManagerJ, j.h(context, AppShortcutUtils$ShortcutType.TRACK.toConfig(context, string)));
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.l("j", e3);
                }
            }
            unit = Unit.f87273a;
        }
    }
}

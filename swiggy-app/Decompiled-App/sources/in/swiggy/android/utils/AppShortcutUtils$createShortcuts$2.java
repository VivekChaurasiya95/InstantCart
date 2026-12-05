package in.swiggy.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.commons.utils.AppType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.AppShortcutUtils$createShortcuts$2", f = "AppShortcutUtils.kt", l = {177, 187, 199, 208}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AppShortcutUtils$createShortcuts$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f67947a;
    public final /* synthetic */ AppType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SharedPreferences f67948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f67949d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppShortcutUtils$createShortcuts$2(AppType appType, SharedPreferences sharedPreferences, Context context, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = appType;
        this.f67948c = sharedPreferences;
        this.f67949d = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AppShortcutUtils$createShortcuts$2(this.b, this.f67948c, this.f67949d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AppShortcutUtils$createShortcuts$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (in.swiggy.android.utils.j.c(r10, r7, r1, r9) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006e, code lost:
    
        if (in.swiggy.android.utils.j.c(r10, r7, r1, r9) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        if (in.swiggy.android.utils.j.c(r10, r7, r1, r9) == r0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a1, code lost:
    
        if (in.swiggy.android.utils.j.c(r10, r7, r1, r9) == r0) goto L44;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f67947a;
        SharedPreferences sharedPreferences = this.f67948c;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i2 == 2) {
                kotlin.l.b(obj);
                androidx.compose.ui.unit.a.s(sharedPreferences, "shortcuts_need_refresh");
                return Unit.f87273a;
            }
            if (i2 == 3) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            if (i2 == 4) {
                kotlin.l.b(obj);
                return Unit.f87273a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        j jVar = j.f68037a;
        if (!j.k() || !com.bumptech.glide.d.g0(this.b)) {
            return Unit.f87273a;
        }
        Context context = this.f67949d;
        if (j.d(context, sharedPreferences)) {
            boolean zE = j.e(context, "shortcut_instamart");
            this.f67947a = 1;
        } else if (sharedPreferences.getBoolean("shortcuts_need_refresh", false)) {
            boolean zE2 = j.e(context, "shortcut_instamart");
            this.f67947a = 2;
        } else {
            if (sharedPreferences.getBoolean("shortcutsCreated", false)) {
                if (!j.e(context, "shortcut_write_us")) {
                    boolean zE3 = j.e(context, "shortcut_instamart");
                    this.f67947a = 3;
                }
                return Unit.f87273a;
            }
            boolean zE4 = j.e(context, "shortcut_instamart");
            this.f67947a = 4;
        }
        return coroutineSingletons;
    }
}

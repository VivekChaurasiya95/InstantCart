package in.swiggy.android.utils;

import android.os.Build;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.utils.LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2", f = "LauncherIconsUtility.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
final class LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f67970a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2(s sVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f67970a = sVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2(this.f67970a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LauncherIconsUtility$isPinShortcutSupportedWithoutManufacturerCheck$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        return Boolean.valueOf(Build.VERSION.SDK_INT >= 26 && androidx.appcompat.app.d0.B(this.f67970a.b));
    }
}

package in.swiggy.android.compose.screen.host;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1", f = "AipPartialCartWebOverlaySlot.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f33858a;
    public final /* synthetic */ j1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1(Context context, j1 j1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33858a = context;
        this.b = j1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1(this.f33858a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        androidx.core.view.k2 k2VarA;
        int iMax;
        Resources resources;
        DisplayMetrics displayMetrics;
        Window window;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        Context context = this.f33858a;
        boolean z = context instanceof Activity;
        Activity activity = z ? (Activity) context : null;
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView != null) {
            WeakHashMap weakHashMap = androidx.core.view.x0.f10008a;
            k2VarA = androidx.core.view.p0.a(decorView);
        } else {
            k2VarA = null;
        }
        Activity activity2 = z ? (Activity) context : null;
        float f2 = (activity2 == null || (resources = activity2.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
        if (k2VarA != null) {
            androidx.core.view.h2 h2Var = k2VarA.f9964a;
            iMax = (int) (Math.max(h2Var.g(519).b, h2Var.g(128).b) / f2);
        } else {
            iMax = 0;
        }
        this.b.k3 = iMax;
        return Unit.f87273a;
    }
}

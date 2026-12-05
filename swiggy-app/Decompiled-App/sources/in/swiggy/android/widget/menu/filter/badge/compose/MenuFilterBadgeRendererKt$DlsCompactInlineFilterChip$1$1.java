package in.swiggy.android.widget.menu.filter.badge.compose;

import android.graphics.drawable.Drawable;
import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.filter.badge.compose.MenuFilterBadgeRendererKt$DlsCompactInlineFilterChip$1$1", f = "MenuFilterBadgeRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuFilterBadgeRendererKt$DlsCompactInlineFilterChip$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f75167a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.snapshots.s f75168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f75169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f75170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f75171f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuFilterBadgeRendererKt$DlsCompactInlineFilterChip$1$1(in.swiggy.android.dls.imageloading.a aVar, String str, androidx.compose.runtime.snapshots.s sVar, androidx.compose.ui.unit.d dVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f75167a = aVar;
        this.b = str;
        this.f75168c = sVar;
        this.f75169d = dVar;
        this.f75170e = h1Var;
        this.f75171f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuFilterBadgeRendererKt$DlsCompactInlineFilterChip$1$1(this.f75167a, this.b, this.f75168c, this.f75169d, this.f75170e, this.f75171f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuFilterBadgeRendererKt$DlsCompactInlineFilterChip$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.dls.imageloading.a aVar = this.f75167a;
        if (aVar == null) {
            return Unit.f87273a;
        }
        String str = this.b;
        if (str == null) {
            return Unit.f87273a;
        }
        h1 h1Var = this.f75170e;
        h1Var.setValue(str);
        androidx.compose.runtime.snapshots.s sVar = this.f75168c;
        Drawable drawable = (Drawable) sVar.get(str);
        h1 h1Var2 = this.f75171f;
        if (drawable != null) {
            h1Var2.setValue(drawable);
            return Unit.f87273a;
        }
        aVar.b.R(aVar.f45171a.b(0, this.f75169d.S(24.0f), str), new in.swiggy.android.accounts.fragmentservices.impl.e(sVar, str, h1Var, h1Var2, 27));
        return Unit.f87273a;
    }
}

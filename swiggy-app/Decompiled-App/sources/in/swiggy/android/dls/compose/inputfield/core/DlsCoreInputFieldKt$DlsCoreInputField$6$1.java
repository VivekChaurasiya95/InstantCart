package in.swiggy.android.dls.compose.inputfield.core;

import android.view.View;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.compose.inputfield.core.DlsCoreInputFieldKt$DlsCoreInputField$6$1", f = "DlsCoreInputField.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class DlsCoreInputFieldKt$DlsCoreInputField$6$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f44329a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Haptic f44330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f44331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCoreInputFieldKt$DlsCoreInputField$6$1(boolean z, View view, Haptic haptic, Function0 function0, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f44329a = z;
        this.b = view;
        this.f44330c = haptic;
        this.f44331d = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DlsCoreInputFieldKt$DlsCoreInputField$6$1(this.f44329a, this.b, this.f44330c, this.f44331d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DlsCoreInputFieldKt$DlsCoreInputField$6$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        if (this.f44329a) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(this.b, this.f44330c);
            this.f44331d.invoke();
        }
        return Unit.f87273a;
    }
}

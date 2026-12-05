package in.swiggy.android.composer.feature.settings.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.compose.s;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.settings.ui.SettingsScreenKt$SettingsScreen$1$3$1", f = "SettingsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SettingsScreenKt$SettingsScreen$1$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle.State f38845a;
    public final /* synthetic */ in.swiggy.android.composer.feature.settings.ui.state.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f38846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThemeType f38847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38848e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f38849f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f38850g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreenKt$SettingsScreen$1$3$1(Lifecycle.State state, in.swiggy.android.composer.feature.settings.ui.state.e eVar, AppCompatActivity appCompatActivity, ThemeType themeType, Function0 function0, Function1 function1, Function0 function2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38845a = state;
        this.b = eVar;
        this.f38846c = appCompatActivity;
        this.f38847d = themeType;
        this.f38848e = function0;
        this.f38849f = function1;
        this.f38850g = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SettingsScreenKt$SettingsScreen$1$3$1(this.f38845a, this.b, this.f38846c, this.f38847d, this.f38848e, this.f38849f, this.f38850g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsScreenKt$SettingsScreen$1$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (this.f38845a.isAtLeast(Lifecycle.State.STARTED)) {
            in.swiggy.android.composer.feature.settings.ui.state.b bVar = this.b.f38899c;
            String str = bVar.f38892e;
            String str2 = bVar.f38893f;
            int i2 = in.swiggy.android.composer.d.proceed;
            AppCompatActivity appCompatActivity = this.f38846c;
            CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, str, str2, appCompatActivity.getString(i2), appCompatActivity.getString(in.swiggy.android.composer.d.cancel), false, false, false, false, this.f38847d, new Integer(in.swiggy.android.composer.c.delete_account), 18048);
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, appCompatActivity.getSupportFragmentManager(), "DeleteDialog", false);
            customDialogV4M.Q = new s(this.f38849f);
            customDialogV4M.R = new d(this.f38850g);
            this.f38848e.invoke();
        }
        return Unit.f87273a;
    }
}

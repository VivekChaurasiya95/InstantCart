package in.swiggy.android.composer.feature.settings.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.composer.feature.settings.ui.SettingsScreenKt$SettingsScreen$1$4$1", f = "SettingsScreen.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SettingsScreenKt$SettingsScreen$1$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle.State f38851a;
    public final /* synthetic */ AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.composer.feature.settings.ui.state.e f38852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThemeType f38853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f38854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f38855f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsScreenKt$SettingsScreen$1$4$1(Lifecycle.State state, AppCompatActivity appCompatActivity, in.swiggy.android.composer.feature.settings.ui.state.e eVar, ThemeType themeType, Function0 function0, Function0 function1, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f38851a = state;
        this.b = appCompatActivity;
        this.f38852c = eVar;
        this.f38853d = themeType;
        this.f38854e = function0;
        this.f38855f = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SettingsScreenKt$SettingsScreen$1$4$1(this.f38851a, this.b, this.f38852c, this.f38853d, this.f38854e, this.f38855f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsScreenKt$SettingsScreen$1$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        if (this.f38851a.isAtLeast(Lifecycle.State.STARTED)) {
            int i2 = in.swiggy.android.composer.d.delete_account_error_message_title;
            AppCompatActivity appCompatActivity = this.b;
            String string = appCompatActivity.getString(i2);
            String str = this.f38852c.f38899c.f38890c;
            if (str == null) {
                str = "";
            }
            CustomDialogV4 customDialogV4M = in.swiggy.android.commonsui.ui.fragment.e.M(2, string, str, appCompatActivity.getString(in.swiggy.android.composer.d.delete_account_error_message_button_text), null, false, true, false, false, this.f38853d, new Integer(in.swiggy.android.composer.c.delete_account), 18048);
            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4M, appCompatActivity.getSupportFragmentManager(), "ErrorDialog", false);
            customDialogV4M.Q = new e(0, this.f38854e);
            customDialogV4M.R = new com.google.android.exoplayer2.text.pgs.c(this.f38855f, 24);
        }
        return Unit.f87273a;
    }
}

package in.swiggy.android.mvvm.viewmodels.settings;

import defpackage.e;
import in.swiggy.android.tejas.feature.user.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1", f = "SettingsActivityViewModel.kt", l = {156}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58215a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f58216c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f58216c = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1 settingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1 = new SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1(this.f58216c, dVar);
        settingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1.b = obj;
        return settingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$onDeleteAccountDialogClicked$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58215a;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.f58216c;
            r rVar = dVar.I;
            if (rVar == null) {
                Intrinsics.l("deleteCheckUseCase");
                throw null;
            }
            g gVarB = rVar.b(new Integer(1));
            c cVar = new c(dVar);
            this.b = null;
            this.f58215a = 1;
            if (gVarB.collect(cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}

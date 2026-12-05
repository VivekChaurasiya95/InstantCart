package in.swiggy.android.mvvm.viewmodels.settings;

import defpackage.e;
import in.swiggy.android.tejas.feature.user.f;
import in.swiggy.android.tejas.feature.user.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.flow.t;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.mvvm.viewmodels.settings.SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1", f = "SettingsActivityViewModel.kt", l = {157}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f58207a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f58208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f58209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f58210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f58211f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1(kotlin.coroutines.d dVar, d dVar2, f fVar, String str, boolean z) {
        super(2, dVar);
        this.f58208c = dVar2;
        this.f58209d = fVar;
        this.f58210e = str;
        this.f58211f = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1 settingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1 = new SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1(dVar, this.f58208c, this.f58209d, this.f58210e, this.f58211f);
        settingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1.b = obj;
        return settingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SettingsActivityViewModel$onCommunicationSettingChanged$$inlined$launch$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f58207a;
        if (i2 == 0) {
            l.b(obj);
            d dVar = this.f58208c;
            h hVar = dVar.G;
            if (hVar == null) {
                Intrinsics.l("manageConsentUseCase");
                throw null;
            }
            g gVarB = hVar.b(this.f58209d);
            SettingsActivityViewModel$onCommunicationSettingChanged$1$1 settingsActivityViewModel$onCommunicationSettingChanged$1$1 = new SettingsActivityViewModel$onCommunicationSettingChanged$1$1(dVar, this.f58210e, this.f58211f, null);
            this.b = null;
            this.f58207a = 1;
            Object objCollect = gVarB.collect(new t(r.f88037a, settingsActivityViewModel$onCommunicationSettingChanged$1$1), this);
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect != coroutineSingletons) {
                objCollect = Unit.f87273a;
            }
            if (objCollect == coroutineSingletons) {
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

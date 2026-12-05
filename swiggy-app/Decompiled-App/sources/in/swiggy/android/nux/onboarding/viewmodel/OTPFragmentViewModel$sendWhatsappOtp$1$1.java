package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.work.impl.model.p;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.error.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$sendWhatsappOtp$1$1", f = "OTPFragmentViewModel.kt", l = {1359}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$sendWhatsappOtp$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60964a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60967e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$sendWhatsappOtp$1$1(j jVar, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f60965c = str;
        this.f60966d = str2;
        this.f60967e = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$sendWhatsappOtp$1$1(this.b, this.f60965c, this.f60966d, this.f60967e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$sendWhatsappOtp$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar = this.b;
        ObservableBoolean observableBoolean = jVar.h2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60964a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.g gVarB = jVar.f60989f.b(new in.swiggy.android.tejas.feature.otprequest.models.a(this.f60965c));
            this.f60964a = 1;
            obj = kotlinx.coroutines.flow.i.t(gVarB, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        if (fVar instanceof in.swiggy.android.tejas.h) {
            jVar.h4();
            in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
            if (((in.swiggy.android.tejas.commons.api.models.b) hVar.c()).h()) {
                in.swiggy.android.tejas.commons.api.models.b bVar = (in.swiggy.android.tejas.commons.api.models.b) hVar.c();
                jVar.H4(jVar.d4().d(in.swiggy.android.nux_kit.c.yay_code_was_sent_via, jVar.d4().getString(in.swiggy.android.nux_kit.c.whatsapp)));
                if (jVar.q == null) {
                    Intrinsics.l("tidRecorder");
                    throw null;
                }
                String tid = bVar.getTid();
                String string = tid != null ? StringsKt.u0(tid).toString() : null;
                in.swiggy.android.commoninterfaces.l lVar = jVar.o;
                if (lVar == null) {
                    Intrinsics.l("webConstants");
                    throw null;
                }
                ((in.swiggy.android.feature.web.a) lVar).f50656c.getClass();
                v.y(string, "https://profile.swiggy.comapi/v3/app/whatsapp_otp", jVar.b4());
                jVar.K4(this.f60966d, this.f60967e);
            } else {
                observableBoolean.f(true);
                Object objC = hVar.c();
                j.T3(jVar, objC instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objC : null, "whatsapp");
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            observableBoolean.f(true);
            jVar.h4();
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (gVar.a() instanceof r) {
                Object objD = gVar.d();
                j.T3(jVar, objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null, "whatsapp");
            } else {
                jVar.g4(jVar.d4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later), gVar.b(), "whatsapp", gVar.c());
            }
        }
        return Unit.f87273a;
    }
}

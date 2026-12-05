package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.error.r;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.nux.onboarding.viewmodel.OTPFragmentViewModel$sendSmsOtp$1$1", f = "OTPFragmentViewModel.kt", l = {1314}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class OTPFragmentViewModel$sendSmsOtp$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60960a;
    public final /* synthetic */ j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f60962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f60963e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTPFragmentViewModel$sendSmsOtp$1$1(j jVar, String str, String str2, String str3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f60961c = str;
        this.f60962d = str2;
        this.f60963e = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new OTPFragmentViewModel$sendSmsOtp$1$1(this.b, this.f60961c, this.f60962d, this.f60963e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OTPFragmentViewModel$sendSmsOtp$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        j jVar = this.b;
        ObservableBoolean observableBoolean = jVar.h2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f60960a;
        if (i2 == 0) {
            l.b(obj);
            kotlinx.coroutines.flow.g gVarB = jVar.f60988e.b(new in.swiggy.android.tejas.feature.otprequest.models.a(this.f60961c));
            this.f60960a = 1;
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
                jVar.H4(jVar.d4().d(in.swiggy.android.nux_kit.c.yay_code_was_sent_via, jVar.d4().getString(in.swiggy.android.nux_kit.c.sms)));
                n.w(ViewModelKt.getViewModelScope(jVar), null, null, new OTPFragmentViewModel$handleRequestSmsOtpSuccessResponse$1(jVar, bVar, null), 3);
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
                v.y(string, "https://profile.swiggy.comapi/v3/app/sms_otp", jVar.b4());
                io.reactivex.disposables.b bVarL = io.reactivex.d.g(30000L, 30000L, TimeUnit.SECONDS, io.reactivex.schedulers.f.f86927c).l(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(jVar), 21), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.mxn.feature.reels.analytics.a(18), 22));
                jVar.Y = (LambdaSubscriber) bVarL;
                jVar.X.b(bVarL);
                jVar.K4(this.f60962d, this.f60963e);
            } else {
                observableBoolean.f(true);
                jVar.u4();
                Object objC = hVar.c();
                j.T3(jVar, objC instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objC : null, "sms");
            }
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            observableBoolean.f(true);
            jVar.h4();
            jVar.u4();
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            if (gVar.a() instanceof r) {
                Object objD = gVar.d();
                j.T3(jVar, objD instanceof in.swiggy.android.tejas.commons.api.models.b ? (in.swiggy.android.tejas.commons.api.models.b) objD : null, "sms");
            } else {
                jVar.g4(jVar.d4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again_later), gVar.b(), "sms", gVar.c());
            }
        }
        return Unit.f87273a;
    }
}

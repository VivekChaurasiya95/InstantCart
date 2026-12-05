package in.swiggy.android.nux.loginsignup.ephemeral;

import androidx.work.impl.model.p;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.gson.c f60656d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f60657e;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Unit R3(ContinuationImpl continuationImpl) {
        EphemeralOTPUseCase$handleEphemeralEnvUseCase$1 ephemeralOTPUseCase$handleEphemeralEnvUseCase$1;
        e eVar;
        if (continuationImpl instanceof EphemeralOTPUseCase$handleEphemeralEnvUseCase$1) {
            ephemeralOTPUseCase$handleEphemeralEnvUseCase$1 = (EphemeralOTPUseCase$handleEphemeralEnvUseCase$1) continuationImpl;
            int i2 = ephemeralOTPUseCase$handleEphemeralEnvUseCase$1.f60653c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ephemeralOTPUseCase$handleEphemeralEnvUseCase$1.f60653c = i2 - Integer.MIN_VALUE;
            } else {
                ephemeralOTPUseCase$handleEphemeralEnvUseCase$1 = new EphemeralOTPUseCase$handleEphemeralEnvUseCase$1(this, continuationImpl);
            }
        } else {
            ephemeralOTPUseCase$handleEphemeralEnvUseCase$1 = new EphemeralOTPUseCase$handleEphemeralEnvUseCase$1(this, continuationImpl);
        }
        Object obj = ephemeralOTPUseCase$handleEphemeralEnvUseCase$1.f60652a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = ephemeralOTPUseCase$handleEphemeralEnvUseCase$1.f60653c;
        if (i3 == 0) {
            l.b(obj);
            in.swiggy.android.commons.utils.a aVar = this.f60657e;
            if (aVar != null) {
                ((in.swiggy.android.dependencyconfig.d) aVar).f41467a.getClass();
                return Unit.f87273a;
            }
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        f fVar = (f) obj;
        if (!(fVar instanceof h)) {
            if (fVar instanceof g) {
                return Unit.f87273a;
            }
            p.j();
            return null;
        }
        in.swiggy.android.commons.utils.gson.c cVar = this.f60656d;
        if (cVar == null) {
            Intrinsics.l("gson");
            throw null;
        }
        String sessionData = ((a) ((h) fVar).c()).getSessionData();
        if (sessionData == null) {
            sessionData = "";
        }
        d dVar = (d) cVar.b(sessionData, new EphemeralOTPUseCase$handleEphemeralEnvUseCase$$inlined$fromJson$1().getType());
        if (dVar == null || (eVar = dVar.getIn.juspay.hyper.constants.LogSubCategory.Action.USER java.lang.String()) == null) {
            throw null;
        }
        eVar.getOtp();
        throw null;
    }
}

package in.swiggy.android.track.remindNudge;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RemindMeNudgeViewModel$getInfoData$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f66393d;
        String str = aVar.f66394e.f66389c;
        if (str == null) {
            str = "-";
        }
        aVar2.d(aVar2.t("track_v3", "click-track-remaining-screen", str, 9999));
        return Unit.f87273a;
    }
}

package in.swiggy.android.track.remindNudge;

import defpackage.w;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RemindMeNudgeViewModel$getInfoData$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a aVar = (a) this.receiver;
        aVar.getClass();
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'").format(new Date());
        in.swiggy.android.analytics.interfaces.a aVar2 = aVar.f66393d;
        String str2 = aVar.f66394e.f66389c;
        if (str2 == null) {
            str2 = "-";
        }
        aVar.f66393d.d(aVar2.f(9999, "track_v3", "click-track-popup-widget", str2, w.D("{\"currentTime\": \"", str, "\"}")));
        return Unit.f87273a;
    }
}

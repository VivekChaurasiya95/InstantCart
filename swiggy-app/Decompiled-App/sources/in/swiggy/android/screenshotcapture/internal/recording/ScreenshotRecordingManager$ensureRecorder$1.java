package in.swiggy.android.screenshotcapture.internal.recording;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ScreenshotRecordingManager$ensureRecorder$1 extends FunctionReferenceImpl implements Function1<Activity, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String strS;
        ComponentCallbacks2 componentCallbacks2 = (Activity) obj;
        d dVar = (d) this.receiver;
        dVar.getClass();
        String str = null;
        in.swiggy.android.commoninterfaces.c cVar = componentCallbacks2 instanceof in.swiggy.android.commoninterfaces.c ? (in.swiggy.android.commoninterfaces.c) componentCallbacks2 : null;
        if (cVar != null && (strS = cVar.s()) != null) {
            if (!StringsKt.T(strS) && !strS.equals("-")) {
                str = strS;
            }
            if (str != null) {
                return str;
            }
        }
        return dVar.f63115g;
    }
}

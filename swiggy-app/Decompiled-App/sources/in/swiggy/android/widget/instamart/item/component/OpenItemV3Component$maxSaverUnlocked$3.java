package in.swiggy.android.widget.instamart.item.component;

import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OpenItemV3Component$maxSaverUnlocked$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        OpenItemV3Component openItemV3Component = (OpenItemV3Component) this.receiver;
        int i2 = OpenItemV3Component.n;
        DlsTextView dlsTextView = openItemV3Component.org.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String.f79172l;
        dlsTextView.getPaint().setStrikeThruText(true);
        dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        return Unit.f87273a;
    }
}

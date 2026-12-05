package in.swiggy.android.referral.xml;

import android.content.Intent;
import android.content.res.Resources;
import in.swiggy.android.referral.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* synthetic */ class ReferralXMLActivity$openShareDialogDebounced$2$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ReferralXMLActivity referralXMLActivity = (ReferralXMLActivity) this.receiver;
        int i2 = ReferralXMLActivity.F;
        Resources resources = referralXMLActivity.getResources();
        int i3 = g.referral_email_subject;
        dagger.a aVar = referralXMLActivity.q;
        if (aVar == null) {
            Intrinsics.l("userDetailsUseCase");
            throw null;
        }
        String string = resources.getString(i3, ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e());
        string.getClass();
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.putExtra("android.intent.extra.SUBJECT", string);
        intent.setType("text/plain");
        Intent intentCreateChooser = Intent.createChooser(intent, "");
        intentCreateChooser.getClass();
        referralXMLActivity.startActivity(intentCreateChooser);
        return Unit.f87273a;
    }
}

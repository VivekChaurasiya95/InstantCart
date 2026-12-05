package in.swiggy.android.referral;

import android.content.Intent;
import android.content.res.Resources;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ReferralActivity$openShareDialog$debounceScope$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public ReferralActivity$openShareDialog$debounceScope$1(ReferralActivity referralActivity) {
        super(1, referralActivity, ReferralActivity.class, "openShareDialogWithIntent", "openShareDialogWithIntent(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        ReferralActivity referralActivity = (ReferralActivity) this.receiver;
        int i2 = ReferralActivity.I;
        Resources resources = referralActivity.getResources();
        int i3 = g.referral_email_subject;
        dagger.a aVar = referralActivity.r;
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
        referralActivity.startActivity(intentCreateChooser);
        return Unit.f87273a;
    }
}

package in.swiggy.android.nux.loginsignup.phonenumber;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$3$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public PhoneNumberTextFieldV2Kt$PhoneNumberTextFieldV2$1$3$1(Object obj) {
        super(1, obj, k.class, "validateMobileNumber", "validateMobileNumber(Ljava/lang/String;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        return Boolean.valueOf(((k) this.receiver).c4(str));
    }
}

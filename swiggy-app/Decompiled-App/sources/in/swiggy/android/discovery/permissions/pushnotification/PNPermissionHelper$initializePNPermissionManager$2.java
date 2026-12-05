package in.swiggy.android.discovery.permissions.pushnotification;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PNPermissionHelper$initializePNPermissionManager$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public PNPermissionHelper$initializePNPermissionManager$2(Fragment fragment) {
        super(3, fragment, e.class, "handlePNPermissionGranted", "handlePNPermissionGranted(ZLjava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj3;
        str.getClass();
        ((e) this.receiver).K0((String) obj2, str, zBooleanValue);
        return Unit.f87273a;
    }
}

package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingCollectionNavEntry$Content$21$6$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        j1 j1Var = (j1) this.receiver;
        SharedPreferences sharedPreferences = j1Var.p;
        String str = j1Var.n.f35035e;
        if (str == null) {
            str = "";
        }
        String strConcat = "ftue_".concat(str);
        com.facebook.appevents.internal.e.P(sharedPreferences, strConcat, Integer.valueOf(Integer.valueOf(sharedPreferences.getInt(strConcat, 0)).intValue() + 1));
        j1Var.e4("collection-ftue", true);
        return Unit.f87273a;
    }
}

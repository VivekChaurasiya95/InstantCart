package in.swiggy.android.suggesterpage.services;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentService$openVoiceSearchHalfCard$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AppCompatActivity appCompatActivityA0;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        a aVar = (a) this.receiver;
        aVar.getClass();
        String strM = w.m("swiggy://explore?query=" + str + "&randomTrackingId=" + str2 + "&submitAction=VOICE_SEARCH", "&category=", aVar.f64687g);
        if ((StringsKt.K(strM, "http", false) || StringsKt.K(strM, "swiggy://", false) || StringsKt.K(strM, "swiggydiners://", false) || StringsKt.K(strM, "swiggyirctc://", false) || StringsKt.K(strM, "toing://", false)) && (appCompatActivityA0 = aVar.f64682a.a0()) != null) {
            aVar.f64686f.getClass();
            Intent intent = new Intent(appCompatActivityA0, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(strM));
            intent.addFlags(603979776);
            aVar.f64684d.a(intent, appCompatActivityA0, true);
        }
        return Unit.f87273a;
    }
}

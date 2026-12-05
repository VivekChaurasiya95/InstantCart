package in.swiggy.android.fragmentservices.impl;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.feature.search.v;
import in.swiggy.android.fragments.SearchFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchControllerComponentService$openVoiceSearchHalfCard$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AppCompatActivity appCompatActivityA0;
        v vVar;
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        l lVar = (l) this.receiver;
        lVar.getClass();
        String str3 = "swiggy://explore?query=" + str + "&randomTrackingId=" + str2 + "&submitAction=VOICE_SEARCH";
        in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
        SearchFragment searchFragment = mVar instanceof SearchFragment ? (SearchFragment) mVar : null;
        String str4 = (searchFragment == null || (vVar = (v) searchFragment.u1()) == null) ? null : vVar.t3;
        String strConcat = str3.concat((str4 == null || StringsKt.T(str4)) ? "" : "&screenSource=".concat(str4));
        if ((StringsKt.K(strConcat, "http", false) || StringsKt.K(strConcat, "swiggy://", false) || StringsKt.K(strConcat, "swiggydiners://", false) || StringsKt.K(strConcat, "swiggyirctc://", false) || StringsKt.K(strConcat, "toing://", false)) && (appCompatActivityA0 = mVar.a0()) != null) {
            if (lVar.f51579j == null) {
                Intrinsics.l("kClassProvider");
                throw null;
            }
            Intent intent = new Intent(appCompatActivityA0, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(strConcat));
            intent.addFlags(603979776);
            in.swiggy.android.deeplink.c cVar = lVar.o;
            if (cVar == null) {
                Intrinsics.l("deepLinkHandler");
                throw null;
            }
            cVar.a(intent, appCompatActivityA0, true);
        }
        return Unit.f87273a;
    }
}

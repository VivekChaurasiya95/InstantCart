package in.swiggy.android.imshoppinglist.shoppingListV2.search.service;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mndutils.interfaces.p;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ShoppingListSearchService$showVoicePopup$1$delegate$1 extends FunctionReferenceImpl implements Function2<String, String, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        str.getClass();
        str2.getClass();
        e eVar = (e) this.receiver;
        dagger.a aVar = eVar.f53323e;
        if (aVar == null) {
            Intrinsics.l("clickAcNavigatorService");
            throw null;
        }
        Object obj3 = aVar.get();
        obj3.getClass();
        p pVar = (p) obj3;
        StringBuilder sb = new StringBuilder("swiggy://stores/instamart/shoppingListSearch");
        try {
            sb.append("?query=");
            sb.append(URLEncoder.encode(str, StandardCharsets.UTF_8.toString()));
        } catch (UnsupportedEncodingException e2) {
            w.g("Error encoding query: " + e2);
        }
        String string = sb.toString();
        String str3 = eVar.f53325g;
        if (str3 != null) {
            p.d(pVar, string, a0.e(p0.e(new Pair("parentData", str3), new Pair("randomTrackingId", str2))), 2);
            return Unit.f87273a;
        }
        Intrinsics.l("screenName");
        throw null;
    }
}

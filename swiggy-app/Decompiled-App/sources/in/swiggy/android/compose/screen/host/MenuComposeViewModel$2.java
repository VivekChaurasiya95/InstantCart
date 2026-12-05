package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuComposeViewModel$2 extends FunctionReferenceImpl implements Function1<String, String> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        oc ocVar = (oc) this.receiver;
        if (!((in.swiggy.android.repositories.saveablecontexts.f) ocVar.f35343i).T()) {
            return null;
        }
        Pair pairD = ocVar.b.d();
        String str2 = (String) pairD.f87263a;
        String str3 = (String) pairD.b;
        if (StringsKt.T(str2) || !Intrinsics.e(str2, ocVar.f35337c.f84377f) || StringsKt.T(str3) || !Intrinsics.e(str3, str)) {
            return null;
        }
        return str2;
    }
}

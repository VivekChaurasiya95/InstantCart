package in.swiggy.android.dodigitalmenu.curation;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DigitalMenuCandidateSelector$selectCuisineMatches$1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final DigitalMenuCandidateSelector$selectCuisineMatches$1 b = new DigitalMenuCandidateSelector$selectCuisineMatches$1(1, StringsKt.class, "isNotBlank", "isNotBlank(Ljava/lang/CharSequence;)Z", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        return Boolean.valueOf(!StringsKt.T(str));
    }
}

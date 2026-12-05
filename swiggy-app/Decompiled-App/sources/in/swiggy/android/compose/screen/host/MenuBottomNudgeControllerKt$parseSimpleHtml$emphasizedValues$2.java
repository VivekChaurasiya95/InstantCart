package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuBottomNudgeControllerKt$parseSimpleHtml$emphasizedValues$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final MenuBottomNudgeControllerKt$parseSimpleHtml$emphasizedValues$2 b = new MenuBottomNudgeControllerKt$parseSimpleHtml$emphasizedValues$2(1, StringsKt.class, "isNotBlank", "isNotBlank(Ljava/lang/CharSequence;)Z", 1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        return Boolean.valueOf(!StringsKt.T(str));
    }
}

package in.swiggy.kmm.asseturlbuilder.v2.transformer.core;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.text.CharsKt;
import kotlin.text.MatchResult;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "match", "Lkotlin/text/MatchResult;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ImageAssetId$decodedQueryComponent$1$1 extends Lambda implements Function1<MatchResult, CharSequence> {
    public static final ImageAssetId$decodedQueryComponent$1$1 b = new ImageAssetId$decodedQueryComponent$1$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MatchResult matchResult = (MatchResult) obj;
        matchResult.getClass();
        int length = matchResult.getValue().length() / 3;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 3;
            bArr[i2] = (byte) Integer.parseInt(matchResult.getValue().substring(i3 + 1, i3 + 3), CharsKt.checkRadix(16));
        }
        return x.n(0, bArr, 0, 3);
    }
}

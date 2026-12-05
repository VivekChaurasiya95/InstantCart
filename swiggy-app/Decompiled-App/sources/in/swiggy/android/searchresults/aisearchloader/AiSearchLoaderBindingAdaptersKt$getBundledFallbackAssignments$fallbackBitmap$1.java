package in.swiggy.android.searchresults.aisearchloader;

import android.graphics.Bitmap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AiSearchLoaderBindingAdaptersKt$getBundledFallbackAssignments$fallbackBitmap$1 extends FunctionReferenceImpl implements Function1<String, Bitmap> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        return (Bitmap) ((Map) this.receiver).get(str);
    }
}

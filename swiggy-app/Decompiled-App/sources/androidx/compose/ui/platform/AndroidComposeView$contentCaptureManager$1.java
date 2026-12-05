package androidx.compose.ui.platform;

import android.os.Build;
import android.view.View;
import android.view.contentcapture.ContentCaptureSession;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AndroidComposeView$contentCaptureManager$1 extends FunctionReferenceImpl implements Function0<androidx.compose.ui.contentcapture.f> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ContentCaptureSession contentCaptureSessionC;
        View view = (View) this.receiver;
        Function1 function1 = h0.f8055a;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            androidx.compose.ui.platform.coreshims.c.b(view);
        }
        if (i2 < 29 || (contentCaptureSessionC = androidx.compose.ui.graphics.b.c(view)) == null) {
            return null;
        }
        return androidx.compose.ui.platform.coreshims.a.g(contentCaptureSessionC, view);
    }
}

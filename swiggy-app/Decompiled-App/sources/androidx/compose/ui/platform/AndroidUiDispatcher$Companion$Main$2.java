package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lkotlin/coroutines/CoroutineContext;", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidUiDispatcher$Companion$Main$2 extends Lambda implements Function0<CoroutineContext> {
    public static final AndroidUiDispatcher$Companion$Main$2 b = new AndroidUiDispatcher$Companion$Main$2(0);

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Choreographer choreographer;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographer = Choreographer.getInstance();
        } else {
            kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
            choreographer = (Choreographer) kotlinx.coroutines.n.z(kotlinx.coroutines.internal.m.f88127a, new AndroidUiDispatcher$Companion$Main$2$dispatcher$1());
        }
        m0 m0Var = new m0(choreographer, com.facebook.appevents.internal.e.k(Looper.getMainLooper()));
        return m0Var.plus(m0Var.f8094j);
    }
}

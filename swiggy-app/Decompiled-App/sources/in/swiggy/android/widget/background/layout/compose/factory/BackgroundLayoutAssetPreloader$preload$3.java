package in.swiggy.android.widget.background.layout.compose.factory;

import com.airbnb.lottie.d0;
import com.airbnb.lottie.n;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.m;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BackgroundLayoutAssetPreloader$preload$3 extends FunctionReferenceImpl implements Function2<String, kotlin.coroutines.d<? super Boolean>, Object> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        c cVar = (c) this.receiver;
        cVar.getClass();
        m mVar = new m(1, kotlin.coroutines.intrinsics.a.c((kotlin.coroutines.d) obj2));
        mVar.t();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        d0 d0VarK = n.k(cVar.f68985a, (String) obj);
        d0VarK.b(new b(atomicBoolean, mVar, 0));
        d0VarK.a(new b(atomicBoolean, mVar, 1));
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }
}

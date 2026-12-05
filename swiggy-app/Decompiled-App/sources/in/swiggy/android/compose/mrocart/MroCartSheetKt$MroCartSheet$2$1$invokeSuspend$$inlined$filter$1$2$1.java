package in.swiggy.android.compose.mrocart;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2", f = "MroCartSheet.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33748a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.navigation3.ui.j f33749c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroCartSheetKt$MroCartSheet$2$1$invokeSuspend$$inlined$filter$1$2$1(androidx.navigation3.ui.j jVar, kotlin.coroutines.d dVar) {
        super(dVar);
        this.f33749c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33748a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f33749c.emit(null, this);
    }
}

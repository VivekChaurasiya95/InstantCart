package in.swiggy.android.feature.ozone;

import androidx.navigation3.ui.j;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.ozone.OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2", f = "OzoneTokenFetchAndRefreshManager.kt", l = {50}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f49667a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f49668c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzoneTokenFetchAndRefreshManager$signInWithTidHandling$$inlined$map$1$2$1(j jVar, d dVar) {
        super(dVar);
        this.f49668c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f49667a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f49668c.emit(null, this);
    }
}

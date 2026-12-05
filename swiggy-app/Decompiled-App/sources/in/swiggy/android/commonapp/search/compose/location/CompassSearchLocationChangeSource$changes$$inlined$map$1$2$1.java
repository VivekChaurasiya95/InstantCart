package in.swiggy.android.commonapp.search.compose.location;

import androidx.navigation3.ui.j;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "in.swiggy.android.commonapp.search.compose.location.CompassSearchLocationChangeSource$changes$$inlined$map$1$2", f = "CompassSearchLocationChangeSource.kt", l = {217}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31385a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f31386c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompassSearchLocationChangeSource$changes$$inlined$map$1$2$1(j jVar, d dVar) {
        super(dVar);
        this.f31386c = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f31385a = obj;
        this.b |= Integer.MIN_VALUE;
        return this.f31386c.emit(null, this);
    }
}

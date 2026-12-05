package in.swiggy.android.compass.reverseGeocode;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compass.reverseGeocode.ReverseGeocodeManager", f = "ReverseGeocodeManager.kt", l = {18}, m = "getReverseGeocode", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ReverseGeocodeManager$getReverseGeocode$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f33075a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33076c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReverseGeocodeManager$getReverseGeocode$1(q qVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = qVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f33075a = obj;
        this.f33076c |= Integer.MIN_VALUE;
        return this.b.a(null, null, this);
    }
}

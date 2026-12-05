package in.swiggy.android.splashcommon.usecase;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.usecase.IMReverseGeocodingUseCase", f = "IMReverseGeocodingUseCase.kt", l = {186}, m = "saveList", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMReverseGeocodingUseCase$saveList$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public List f64554a;
    public kotlinx.coroutines.sync.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f64555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f64556d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64557e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMReverseGeocodingUseCase$saveList$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64556d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64555c = obj;
        this.f64557e |= Integer.MIN_VALUE;
        return b.a(this.f64556d, null, this);
    }
}

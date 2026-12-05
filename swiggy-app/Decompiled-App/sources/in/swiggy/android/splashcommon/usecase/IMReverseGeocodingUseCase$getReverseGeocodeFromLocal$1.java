package in.swiggy.android.splashcommon.usecase;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.splashcommon.usecase.IMReverseGeocodingUseCase", f = "IMReverseGeocodingUseCase.kt", l = {62, 75}, m = "getReverseGeocodeFromLocal", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f64546a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f64547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f64548d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMReverseGeocodingUseCase$getReverseGeocodeFromLocal$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64547c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f64548d |= Integer.MIN_VALUE;
        return this.f64547c.c(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this);
    }
}

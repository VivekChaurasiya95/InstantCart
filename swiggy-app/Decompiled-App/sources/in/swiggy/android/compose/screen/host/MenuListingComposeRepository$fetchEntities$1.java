package in.swiggy.android.compose.screen.host;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuListingComposeRepository", f = "MenuListingComposeRepository.kt", l = {89, 96, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE, 131}, m = "fetchEntities", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuListingComposeRepository$fetchEntities$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34458a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ od f34459c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34460d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuListingComposeRepository$fetchEntities$1(od odVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34459c = odVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f34460d |= Integer.MIN_VALUE;
        return this.f34459c.a(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, false, false, false, null, null, null, null, null, null, null, null, false, null, null, null, null, false, null, null, null, this);
    }
}

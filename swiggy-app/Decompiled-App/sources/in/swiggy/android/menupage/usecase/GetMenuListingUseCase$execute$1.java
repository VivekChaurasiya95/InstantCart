package in.swiggy.android.menupage.usecase;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.usecase.GetMenuListingUseCase", f = "GetMenuListingUseCase.kt", l = {40}, m = "execute", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GetMenuListingUseCase$execute$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56679a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f56680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f56681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f56682e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56683f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMenuListingUseCase$execute$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56682e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56681d = obj;
        this.f56683f |= Integer.MIN_VALUE;
        return this.f56682e.a(false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, null, this);
    }
}

package in.swiggy.android.menupage.usecase;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.usecase.GetMenuListingUseCase", f = "GetMenuListingUseCase.kt", l = {81}, m = "executeResolveMenu", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GetMenuListingUseCase$executeResolveMenu$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f56684a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f56685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f56686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f56687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f56688f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMenuListingUseCase$executeResolveMenu$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f56687e = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f56686d = obj;
        this.f56688f |= Integer.MIN_VALUE;
        return this.f56687e.b(null, false, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, this);
    }
}

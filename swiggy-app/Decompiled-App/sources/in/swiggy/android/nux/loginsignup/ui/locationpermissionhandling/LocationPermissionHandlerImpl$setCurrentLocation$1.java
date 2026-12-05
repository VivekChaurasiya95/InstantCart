package in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling;

import in.swiggy.koordinates.core.e;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.LocationPermissionHandlerImpl", f = "LocationPermissionHandlerImpl.kt", l = {137, 145, 151}, m = "setCurrentLocation", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class LocationPermissionHandlerImpl$setCurrentLocation$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f60825a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f60826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f60827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f60828e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationPermissionHandlerImpl$setCurrentLocation$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f60827d = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f60826c = obj;
        this.f60828e |= Integer.MIN_VALUE;
        return a.a(this.f60827d, null, this);
    }
}

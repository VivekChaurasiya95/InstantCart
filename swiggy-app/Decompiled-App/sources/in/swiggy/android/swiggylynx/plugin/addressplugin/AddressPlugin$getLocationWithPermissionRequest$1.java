package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.addressplugin.AddressPlugin", f = "AddressPlugin.kt", l = {487, 490, 491}, m = "getLocationWithPermissionRequest", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressPlugin$getLocationWithPermissionRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GPSLocationV2RequestPayload f64955a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.swiggy.lynx.webinterface.a f64956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f64958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f64959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f64960g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressPlugin$getLocationWithPermissionRequest$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64959f = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64958e = obj;
        this.f64960g |= Integer.MIN_VALUE;
        return d.D(this.f64959f, null, null, null, this);
    }
}

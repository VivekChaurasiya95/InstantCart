package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.plugin.location.getLocation.GPSLocationV2RequestPayload;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.addressplugin.AddressPlugin", f = "AddressPlugin.kt", l = {593}, m = "getLocationWithAccuracy", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressPlugin$getLocationWithAccuracy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GPSLocationV2RequestPayload f64946a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.swiggy.lynx.webinterface.a f64947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f64948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f64949e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f64950f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressPlugin$getLocationWithAccuracy$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64949e = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64948d = obj;
        this.f64950f |= Integer.MIN_VALUE;
        return this.f64949e.E(null, null, null, this);
    }
}

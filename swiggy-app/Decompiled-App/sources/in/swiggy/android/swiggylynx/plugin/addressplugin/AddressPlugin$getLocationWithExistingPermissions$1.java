package in.swiggy.android.swiggylynx.plugin.addressplugin;

import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.addressplugin.AddressPlugin", f = "AddressPlugin.kt", l = {352}, m = "getLocationWithExistingPermissions", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AddressPlugin$getLocationWithExistingPermissions$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f64951a;
    public SwiggyLynxWebView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f64952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f64953d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f64954e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressPlugin$getLocationWithExistingPermissions$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f64953d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f64952c = obj;
        this.f64954e |= Integer.MIN_VALUE;
        return this.f64953d.F(null, null, this);
    }
}

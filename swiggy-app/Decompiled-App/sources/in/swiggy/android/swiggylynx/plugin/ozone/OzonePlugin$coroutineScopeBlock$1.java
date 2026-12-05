package in.swiggy.android.swiggylynx.plugin.ozone;

import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.ozone.OzonePlugin", f = "OzonePlugin.kt", l = {38}, m = "coroutineScopeBlock", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class OzonePlugin$coroutineScopeBlock$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f65429a;
    public SwiggyLynxWebView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f65430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f65431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f65432e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OzonePlugin$coroutineScopeBlock$1(d dVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f65431d = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f65430c = obj;
        this.f65432e |= Integer.MIN_VALUE;
        return this.f65431d.D(null, null, this);
    }
}

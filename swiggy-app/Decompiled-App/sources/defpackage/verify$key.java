package defpackage;

import com.bureau.devicefingerprint.models.PayLoadCallback;
import com.bureau.devicefingerprint.tools.DataCallback;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal", f = "BureauAPIInternal.kt", l = {309, 313}, m = "getPayloadIfRequiredAndSubmit")
public final class verify$key extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b2 f91139a;
    public DataCallback b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PayLoadCallback f91140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ref$ObjectRef f91141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f91142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f91143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f91144g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public verify$key(b2 b2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91143f = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f91142e = obj;
        this.f91144g |= Integer.MIN_VALUE;
        a aVar = b2.z;
        return this.f91143f.d(null, null, null, this);
    }
}

package defpackage;

import com.bureau.devicefingerprint.models.EncryptedDeviceData;
import com.bureau.devicefingerprint.models.PayLoadCallback;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.BureauAPIInternal", f = "BureauAPIInternal.kt", l = {745, 758}, m = "sendData")
public final class verify$public extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PayLoadCallback f91145a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EncryptedDeviceData f91146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f91147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f91148e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f91149f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public verify$public(b2 b2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91148e = b2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f91147d = obj;
        this.f91149f |= Integer.MIN_VALUE;
        a aVar = b2.z;
        return this.f91148e.c(null, null, null, null, this);
    }
}

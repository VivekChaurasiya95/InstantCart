package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.data.local.datastore.DevicePrefsStorage", f = "DevicePrefsStorage.kt", l = {JPAKEParticipant.STATE_ROUND_3_VALIDATED, 72, 73}, m = "prepareProxyCookieFieldsForSubmit")
public final class volatile$public extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f91158a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f91159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f91160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f91161e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public volatile$public(d2 d2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91160d = d2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f91159c = obj;
        this.f91161e |= Integer.MIN_VALUE;
        return this.f91160d.d(this);
    }
}

package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.data.local.datastore.DevicePrefsStorage", f = "DevicePrefsStorage.kt", l = {39, 42, 43}, m = "getOrCreateFactoryResetIdentifier")
public final class volatile$key extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f91154a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f91155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f91156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f91157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public volatile$key(d2 d2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91156d = d2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f91155c = obj;
        this.f91157e |= Integer.MIN_VALUE;
        return this.f91156d.b(this);
    }
}

package defpackage;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;

/* JADX INFO: loaded from: classes5.dex */
@c(c = "com.bureau.devicefingerprint.data.local.datastore.DevicePrefsStorage", f = "DevicePrefsStorage.kt", l = {49, 50}, m = "setFactoryResetIdentifierIfNotSet")
public final class volatile$finally extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d2 f91151a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d2 f91152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f91153d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public volatile$finally(d2 d2Var, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f91152c = d2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f91153d |= Integer.MIN_VALUE;
        return this.f91152c.e(this);
    }
}

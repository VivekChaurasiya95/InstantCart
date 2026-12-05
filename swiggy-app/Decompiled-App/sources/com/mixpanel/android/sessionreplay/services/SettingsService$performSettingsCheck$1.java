package com.mixpanel.android.sessionreplay.services;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@c(c = "com.mixpanel.android.sessionreplay.services.SettingsService", f = "SettingsService.kt", l = {52}, m = "performSettingsCheck")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class SettingsService$performSettingsCheck$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f23760a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f23761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f23762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f23763e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsService$performSettingsCheck$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f23762d = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f23761c = obj;
        this.f23763e |= Integer.MIN_VALUE;
        return this.f23762d.e(null, this);
    }
}

package com.swiggy.app.core.deviceid.lib;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.swiggy.app.core.deviceid.lib.DeviceIdGenerator", f = "DeviceIdGenerator.android.kt", l = {254, 259, 261}, m = "generate")
@Metadata(k = 3, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DeviceIdGenerator$generate$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f26349a;
    public Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Map f26350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f26351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f26352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26353f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceIdGenerator$generate$1(j jVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f26352e = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f26351d = obj;
        this.f26353f |= Integer.MIN_VALUE;
        return this.f26352e.a(null, null, this);
    }
}

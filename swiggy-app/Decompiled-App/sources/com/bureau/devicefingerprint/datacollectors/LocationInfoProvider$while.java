package com.bureau.devicefingerprint.datacollectors;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
@kotlin.coroutines.jvm.internal.c(c = "com.bureau.devicefingerprint.datacollectors.LocationInfoProvider", f = "LocationInfoProvider.kt", l = {147}, m = "getAddressFromLocationSafe")
public final class LocationInfoProvider$while extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f15716a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15717c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationInfoProvider$while(f fVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f15716a = obj;
        this.f15717c |= Integer.MIN_VALUE;
        return this.b.b(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, this);
    }
}

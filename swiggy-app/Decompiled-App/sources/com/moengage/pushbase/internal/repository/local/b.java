package com.moengage.pushbase.internal.repository.local;

import com.airbnb.lottie.network.f;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24721a;
    public final /* synthetic */ f b;

    public /* synthetic */ b(f fVar, int i2) {
        this.f24721a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24721a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.getClass();
                return "PushBase_9.5.0_MarshallingHelper templateBundleFromCursor() : ";
            default:
                fVar.getClass();
                return "PushBase_9.5.0_MarshallingHelper notificationBundleFromCursor() : ";
        }
    }
}

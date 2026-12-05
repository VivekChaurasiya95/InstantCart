package com.moengage.core.internal.featureusage;

import defpackage.w;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24104a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24105c;

    public /* synthetic */ b(int i2, Object obj, String str, String str2) {
        this.f24104a = i2;
        this.b = str;
        this.f24105c = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        switch (this.f24104a) {
            case 0:
                str = "Core_FeaturesUsageTracker addUsageInfo(): Adding key ";
                str2 = " with value ";
                break;
            default:
                str = "FCM_8.2.0_FcmController processToken() : Will try to process push token. Token:";
                str2 = " registered by: ";
                break;
        }
        return w.n(str, this.b, str2, this.f24105c);
    }
}

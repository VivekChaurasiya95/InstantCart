package com.appsflyer.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14956a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f14956a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f14956a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return ((AFa1tSDK.AFa1vSDK) obj).getRevenue();
            default:
                return ((AFc1eSDK) obj).m_();
        }
    }
}

package com.moengage.core.internal.notifier;

import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24478a = 1;
    public final /* synthetic */ LinkedHashMap b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24478a;
        LinkedHashMap linkedHashMap = this.b;
        switch (i2) {
            case 0:
                return "Core_Notifier onUserIdentitySet() : Identifiers: " + linkedHashMap;
            default:
                return "Core_StateNotifier onUserIdentitySet() : " + linkedHashMap;
        }
    }
}

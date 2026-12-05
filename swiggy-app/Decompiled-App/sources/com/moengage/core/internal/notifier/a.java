package com.moengage.core.internal.notifier;

import com.moengage.core.internal.model.analytics.d;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24471a = 0;
    public final /* synthetic */ d b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24471a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return "Core_Notifier onSessionChanged() : Session: " + dVar;
            default:
                return "Core_StateNotifier onSessionChanged() : session - " + dVar;
        }
    }
}

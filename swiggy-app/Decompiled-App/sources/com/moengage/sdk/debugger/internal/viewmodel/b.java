package com.moengage.sdk.debugger.internal.viewmodel;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24879a;
    public final /* synthetic */ d b;

    public /* synthetic */ b(d dVar, int i2) {
        this.f24879a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24879a;
        d dVar = this.b;
        switch (i2) {
            case 0:
                return l.v(new StringBuilder(), dVar.f24883d, " init(): ");
            case 1:
                return l.v(new StringBuilder(), dVar.f24883d, " init(): ");
            case 2:
                return l.v(new StringBuilder(), dVar.f24883d, " enableDebuggerLogs(): ");
            case 3:
                return l.v(new StringBuilder(), dVar.f24883d, " disableDebuggerLogs(): ");
            case 4:
                return l.v(new StringBuilder(), dVar.f24883d, " disableDebuggerLogs(): ");
            case 5:
                return l.v(new StringBuilder(), dVar.f24883d, " updateDebuggerExpiry(): ");
            default:
                return l.v(new StringBuilder(), dVar.f24883d, " updateDebuggerExpiry(): ");
        }
    }
}

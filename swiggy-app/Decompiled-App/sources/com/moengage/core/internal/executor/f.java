package com.moengage.core.internal.executor;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24087a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f24088c;

    public /* synthetic */ f(h hVar, e eVar, int i2) {
        this.f24087a = i2;
        this.b = hVar;
        this.f24088c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24087a;
        e eVar = this.f24088c;
        h hVar = this.b;
        switch (i2) {
            case 0:
                StringBuilder sb = new StringBuilder("Core_TaskHandlerImpl execute() : Job with tag ");
                hVar.getClass();
                return l.v(sb, eVar.f24085a, " will be added to queue if thread pool active");
            case 1:
                StringBuilder sb2 = new StringBuilder("Core_TaskHandlerImpl execute() : Job with tag ");
                hVar.getClass();
                return l.v(sb2, eVar.f24085a, " cannot be added to queue");
            case 2:
                StringBuilder sb3 = new StringBuilder("Core_TaskHandlerImpl submit() : Job with tag ");
                hVar.getClass();
                return l.v(sb3, eVar.f24085a, " will be added to queue if thread pool active");
            default:
                StringBuilder sb4 = new StringBuilder("Core_TaskHandlerImpl submit() : Job with tag ");
                hVar.getClass();
                return l.v(sb4, eVar.f24085a, " cannot be added to queue");
        }
    }
}

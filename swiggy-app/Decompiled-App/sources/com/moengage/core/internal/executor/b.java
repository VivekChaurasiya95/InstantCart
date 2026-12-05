package com.moengage.core.internal.executor;

import androidx.work.impl.model.m;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24081a;
    public final /* synthetic */ m b;

    public /* synthetic */ b(m mVar, int i2) {
        this.f24081a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24081a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                mVar.getClass();
                return "Core_AsyncHandler cancelAllJobs() : ";
            case 1:
                mVar.getClass();
                return "Core_AsyncHandler cancelAllJobs() : waiting for thread termination";
            case 2:
                mVar.getClass();
                return "Core_AsyncHandler cancelAllJobs() : Timed out waiting for executors to terminate";
            case 3:
                mVar.getClass();
                return "Core_AsyncHandler cancelAllJobs() : ";
            default:
                mVar.getClass();
                return "Core_AsyncHandler cancelAllJobs() : ";
        }
    }
}

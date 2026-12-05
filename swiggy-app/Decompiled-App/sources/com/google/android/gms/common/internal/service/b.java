package com.google.android.gms.common.internal.service;

import com.google.android.gms.auth.account.f;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.r;
import com.google.android.gms.internal.base.zad;
import com.google.android.gms.tasks.Task;
import in.swiggy.android.mvvm.home.e1;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends k implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f20792a = new i("ClientTelemetry.API", new f(5), new h());

    public final Task c(TelemetryData telemetryData) {
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zad.zaa};
        wVarBuilder.b = false;
        wVarBuilder.f20672a = new e1(telemetryData);
        return doBestEffortWrite(wVarBuilder.a());
    }
}

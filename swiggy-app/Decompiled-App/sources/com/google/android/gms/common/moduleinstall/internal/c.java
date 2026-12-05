package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.auth.account.f;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.internal.w;
import com.google.android.gms.common.api.internal.x;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.api.o;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.tasks.Task;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f20840a = new i("ModuleInstall.API", new f(6), new h());

    public final Task c(o... oVarArr) {
        c0.b(oVarArr.length > 0, "Please provide at least one OptionalModuleApi.");
        for (o oVar : oVarArr) {
            c0.j(oVar, "Requested API must not be null.");
        }
        ApiFeatureRequest apiFeatureRequestA = ApiFeatureRequest.a(Arrays.asList(oVarArr), false);
        if (apiFeatureRequestA.f20836a.isEmpty()) {
            return com.bumptech.glide.d.J(new ModuleAvailabilityResponse(true, 0));
        }
        w wVarBuilder = x.builder();
        wVarBuilder.f20673c = new Feature[]{zap.zaa};
        wVarBuilder.f20674d = 27301;
        wVarBuilder.b = false;
        wVarBuilder.f20672a = new com.google.android.exoplayer2.text.cea.i(this, apiFeatureRequestA);
        return doRead(wVarBuilder.a());
    }
}

package com.moengage.core.internal.data;

import androidx.work.impl.model.j;
import com.moengage.core.internal.data.userattributes.h;
import com.moengage.core.internal.data.userattributes.l;
import com.moengage.core.internal.model.t;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24010a;
    public final /* synthetic */ j b;

    public /* synthetic */ c(j jVar, int i2) {
        this.f24010a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24010a;
        j jVar = this.b;
        switch (i2) {
            case 0:
                return new l((t) jVar.f12629a);
            case 1:
                return new h((t) jVar.f12629a, (l) ((Lazy) jVar.f12630c).getF87262a());
            case 2:
                jVar.getClass();
                return "Core_DataTrackingHandler trackInstallOrUpdate() : sdk disabled or user not registered.";
            default:
                jVar.getClass();
                return "Core_DataTrackingHandler trackInstallOrUpdate() : ";
        }
    }
}

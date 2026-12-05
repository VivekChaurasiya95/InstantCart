package com.moengage.richnotification.internal.builder;

import androidx.camera.camera2.internal.f2;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24804a;
    public final /* synthetic */ f2 b;

    public /* synthetic */ l(f2 f2Var, int i2) {
        this.f24804a = i2;
        this.b = f2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24804a;
        f2 f2Var = this.b;
        switch (i2) {
            case 0:
                return "RichPush_6.4.1_TimerTemplateBuilder buildCollapsedTimerTemplate() : Template: " + ((io.ktor.client.plugins.api.c) ((com.moengage.richnotification.internal.models.m) f2Var.b).f11313f);
            case 1:
                return "RichPush_6.4.1_TimerTemplateBuilder buildExpandedProgressTemplate() : Template: " + ((androidx.browser.customtabs.d) ((com.moengage.richnotification.internal.models.m) f2Var.b).f11314g);
            case 2:
                return "RichPush_6.4.1_TimerTemplateBuilder buildExpandedTimerTemplate() : Template: " + ((androidx.browser.customtabs.d) ((com.moengage.richnotification.internal.models.m) f2Var.b).f11314g);
            default:
                return "RichPush_6.4.1_TimerTemplateBuilder buildCollapsedProgressTemplate() : Template: " + ((io.ktor.client.plugins.api.c) ((com.moengage.richnotification.internal.models.m) f2Var.b).f11313f);
        }
    }
}

package com.moengage.richnotification.internal.builder;

import com.google.android.gms.measurement.internal.x;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24802a;
    public final /* synthetic */ androidx.profileinstaller.a b;

    public /* synthetic */ j(x xVar, androidx.profileinstaller.a aVar, int i2) {
        this.f24802a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24802a;
        androidx.profileinstaller.a aVar = this.b;
        switch (i2) {
            case 0:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : Template: " + aVar;
            default:
                return "RichPush_6.4.1_TemplateBuilder buildBigTextStyleNotification() : Building big text notification. " + aVar;
        }
    }
}

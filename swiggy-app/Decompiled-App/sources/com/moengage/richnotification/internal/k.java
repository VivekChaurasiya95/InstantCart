package com.moengage.richnotification.internal;

import com.google.android.gms.measurement.internal.x;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24816a;
    public final /* synthetic */ com.moengage.richnotification.internal.models.j b;

    public /* synthetic */ k(x xVar, com.moengage.richnotification.internal.models.j jVar) {
        this.f24816a = 5;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24816a;
        com.moengage.richnotification.internal.models.j jVar = this.b;
        switch (i2) {
            case 0:
                return "RichPush_6.4.1_RichPushTimerUtils setupProgressbarComponentsIfRequired(): progressProperties: " + jVar;
            case 1:
                return "RichPush_6.4.1_RichPushTimerUtils: setUpTimerComponentsIfRequired(): alarmId: " + jVar.f24836h + ", triggerInMillis: " + jVar.f24830a;
            case 2:
                return "setProgressUpdateProperties() : " + jVar;
            case 3:
                return "setTimerExpiryAlarm() : progressProperties: " + jVar;
            case 4:
                return " shouldBuildTemplate() : template has expired " + jVar + FilenameUtils.EXTENSION_SEPARATOR;
            default:
                return "RichPush_6.4.1_TemplateBuilder buildTemplate() : progressAlarmId: " + jVar.f24837i;
        }
    }

    public /* synthetic */ k(com.moengage.richnotification.internal.models.j jVar, int i2) {
        this.f24816a = i2;
        this.b = jVar;
    }
}

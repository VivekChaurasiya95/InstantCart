package com.moengage.richnotification.internal;

import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.d0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24815a;
    public final /* synthetic */ int b;

    public /* synthetic */ j(int i2, int i3) {
        this.f24815a = i3;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f24815a;
        int i3 = this.b;
        switch (i2) {
            case 0:
                return l.i(i3, "RichPush_6.4.1_RichPushTimerUtils cancelTimerAlarmIfAny(): timerAlarmId: ");
            case 1:
                return l.i(i3, "RichPush_6.4.1_RichPushTimerUtils cancelProgressAlarmIfAny(): progressAlarmId: ");
            case 2:
                return l.i(i3, "RichPush_6.4.1_CarouselBuilder removeFailedImagesFromPayload() : Removing card as image download failed. Index: ");
            case 3:
                return l.i(i3, "RichPush_6.4.1_TemplateHelper scaleBitmap() : Max height: ");
            case 4:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar = (in.swiggy.klytics.transformer.c) gVar.b;
                cVar.getClass();
                return cVar.e(new in.swiggy.klytics.model.common.f("click", "help_pill", com.google.android.material.internal.l.r(i3), "-", new in.swiggy.klytics.model.input.e(), 16));
            case 5:
                in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar2 = in.swiggy.klytics.singleton.b.f84654a;
                if (gVar2 == null) {
                    Intrinsics.l("core");
                    throw null;
                }
                in.swiggy.klytics.transformer.c cVar2 = (in.swiggy.klytics.transformer.c) gVar2.b;
                cVar2.getClass();
                return cVar2.e(new in.swiggy.klytics.model.common.f("impression", "help_pill", com.google.android.material.internal.l.r(i3), "-", new in.swiggy.klytics.model.input.e(), 16));
            case 6:
                return Integer.valueOf(i3);
            case 7:
                return androidx.compose.runtime.j.p(i3);
            case 8:
                return androidx.compose.runtime.j.p(i3);
            default:
                return new d0(i3, 2, 0);
        }
    }

    public /* synthetic */ j(Object obj, int i2, int i3) {
        this.f24815a = i3;
        this.b = i2;
    }
}

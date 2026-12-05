package com.moengage.richnotification.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moengage/richnotification/internal/MoERichPushReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "rich-notification_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoERichPushReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24772a = "RichPush_6.4.1_MoERichPushReceiver";

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        final int i2 = 1;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            final int i3 = 0;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.c
                public final /* synthetic */ MoERichPushReceiver b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i4 = i3;
                    MoERichPushReceiver moERichPushReceiver = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = MoERichPushReceiver.b;
                            sb = new StringBuilder();
                            str = moERichPushReceiver.f24772a;
                            str2 = " onReceive() : Will attempt to process intent";
                            break;
                        default:
                            int i6 = MoERichPushReceiver.b;
                            sb = new StringBuilder();
                            str = moERichPushReceiver.f24772a;
                            str2 = " onReceive() : ";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 7);
            Bundle extras = intent.getExtras();
            if (extras != null) {
                com.moengage.core.internal.utils.d.t(extras, this.f24772a);
                String action = intent.getAction();
                if (action != null) {
                    in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = new in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a(context, action, extras);
                    try {
                        com.moengage.core.internal.global.b.a().submit(new com.appsflyer.internal.i(aVar, 19));
                    } catch (Throwable th) {
                        Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
                        com.moengage.firebase.a.q(1, th, null, new com.moengage.pushbase.internal.repository.local.a(aVar, 26), 4);
                    }
                }
            }
        } catch (Throwable th2) {
            Lazy lazy3 = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th2, null, new Function0(this) { // from class: com.moengage.richnotification.internal.c
                public final /* synthetic */ MoERichPushReceiver b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i4 = i2;
                    MoERichPushReceiver moERichPushReceiver = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = MoERichPushReceiver.b;
                            sb = new StringBuilder();
                            str = moERichPushReceiver.f24772a;
                            str2 = " onReceive() : Will attempt to process intent";
                            break;
                        default:
                            int i6 = MoERichPushReceiver.b;
                            sb = new StringBuilder();
                            str = moERichPushReceiver.f24772a;
                            str2 = " onReceive() : ";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 4);
        }
    }
}

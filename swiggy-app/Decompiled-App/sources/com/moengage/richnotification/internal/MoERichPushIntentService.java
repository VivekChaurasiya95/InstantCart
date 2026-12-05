package com.moengage.richnotification.internal;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.internal.o;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/moengage/richnotification/internal/MoERichPushIntentService;", "Landroid/app/IntentService;", "<init>", "()V", "rich-notification_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MoERichPushIntentService extends IntentService {
    public static final /* synthetic */ int b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24771a;

    public MoERichPushIntentService() {
        super("RichPushIntentService");
        this.f24771a = "RichPush_6.4.1_MoERichPushIntentService";
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        Bundle extras;
        final int i2 = 1;
        try {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            final int i3 = 0;
            com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.a
                public final /* synthetic */ MoERichPushIntentService b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i4 = i3;
                    MoERichPushIntentService moERichPushIntentService = this.b;
                    switch (i4) {
                        case 0:
                            int i5 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : Will attempt to process intent";
                            break;
                        case 1:
                            int i6 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : couldn't find SDK Instance.";
                            break;
                        case 2:
                            int i7 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : Current index is -1 resetting to starting position.";
                            break;
                        default:
                            int i8 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : ";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 7);
            if (intent != null && (extras = intent.getExtras()) != null) {
                com.moengage.core.internal.utils.d.t(extras, this.f24771a);
                com.moengage.core.internal.j.c(this, extras);
                in.swiggy.android.widget.grid.meals.view.di.a.B(extras);
                x.U();
                t tVarB = o.b(extras);
                if (tVarB == null) {
                    com.moengage.firebase.a.q(0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.a
                        public final /* synthetic */ MoERichPushIntentService b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            StringBuilder sb;
                            String str;
                            String str2;
                            int i4 = i2;
                            MoERichPushIntentService moERichPushIntentService = this.b;
                            switch (i4) {
                                case 0:
                                    int i5 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : Will attempt to process intent";
                                    break;
                                case 1:
                                    int i6 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : couldn't find SDK Instance.";
                                    break;
                                case 2:
                                    int i7 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : Current index is -1 resetting to starting position.";
                                    break;
                                default:
                                    int i8 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : ";
                                    break;
                            }
                            return l.v(sb, str, str2);
                        }
                    }, 7);
                    return;
                }
                Ref$IntRef ref$IntRef = new Ref$IntRef();
                ref$IntRef.f87427a = extras.getInt("image_index", -1);
                int i4 = extras.getInt("image_count", -1);
                String string = extras.getString("nav_dir", "next");
                com.moengage.core.internal.logger.g.a(tVarB.a(), 0, null, null, new b(this, string, ref$IntRef, i4, 0), 7);
                if (i4 == -1) {
                    return;
                }
                extras.putBoolean("moe_re_notify", true);
                if (ref$IntRef.f87427a == -1) {
                    final int i5 = 2;
                    com.moengage.core.internal.logger.g.a(tVarB.a(), 0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.a
                        public final /* synthetic */ MoERichPushIntentService b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            StringBuilder sb;
                            String str;
                            String str2;
                            int i6 = i5;
                            MoERichPushIntentService moERichPushIntentService = this.b;
                            switch (i6) {
                                case 0:
                                    int i7 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : Will attempt to process intent";
                                    break;
                                case 1:
                                    int i8 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : couldn't find SDK Instance.";
                                    break;
                                case 2:
                                    int i9 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : Current index is -1 resetting to starting position.";
                                    break;
                                default:
                                    int i10 = MoERichPushIntentService.b;
                                    sb = new StringBuilder();
                                    str = moERichPushIntentService.f24771a;
                                    str2 = " onHandleIntent() : ";
                                    break;
                            }
                            return l.v(sb, str, str2);
                        }
                    }, 7);
                    extras.putInt("image_index", 0);
                    o oVarU = x.U();
                    Context applicationContext = getApplicationContext();
                    applicationContext.getClass();
                    oVarU.c(applicationContext, extras);
                    return;
                }
                if (Intrinsics.e(string, "next")) {
                    int i6 = ref$IntRef.f87427a + 1;
                    ref$IntRef.f87427a = i6;
                    if (i6 >= i4) {
                        ref$IntRef.f87427a = 0;
                    }
                } else {
                    if (!Intrinsics.e(string, "previous")) {
                        throw new IllegalStateException("Not a valid direction");
                    }
                    int i7 = ref$IntRef.f87427a - 1;
                    ref$IntRef.f87427a = i7;
                    if (i7 < 0) {
                        ref$IntRef.f87427a = i4 - 1;
                    }
                }
                com.moengage.core.internal.logger.g.a(tVarB.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(this, ref$IntRef, false, 5), 7);
                extras.putInt("image_index", ref$IntRef.f87427a);
                o oVarU2 = x.U();
                Context applicationContext2 = getApplicationContext();
                applicationContext2.getClass();
                oVarU2.c(applicationContext2, extras);
            }
        } catch (Throwable th) {
            Lazy lazy2 = com.moengage.core.internal.logger.g.f24176c;
            final int i8 = 3;
            com.moengage.firebase.a.q(1, th, null, new Function0(this) { // from class: com.moengage.richnotification.internal.a
                public final /* synthetic */ MoERichPushIntentService b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    StringBuilder sb;
                    String str;
                    String str2;
                    int i9 = i8;
                    MoERichPushIntentService moERichPushIntentService = this.b;
                    switch (i9) {
                        case 0:
                            int i10 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : Will attempt to process intent";
                            break;
                        case 1:
                            int i11 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : couldn't find SDK Instance.";
                            break;
                        case 2:
                            int i12 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : Current index is -1 resetting to starting position.";
                            break;
                        default:
                            int i13 = MoERichPushIntentService.b;
                            sb = new StringBuilder();
                            str = moERichPushIntentService.f24771a;
                            str2 = " onHandleIntent() : ";
                            break;
                    }
                    return l.v(sb, str, str2);
                }
            }, 4);
        }
    }
}

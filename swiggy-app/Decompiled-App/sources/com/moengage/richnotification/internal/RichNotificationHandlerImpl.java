package com.moengage.richnotification.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.graphics.v0;
import com.moengage.core.internal.model.p;
import com.moengage.core.internal.model.t;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0016J'\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/moengage/richnotification/internal/RichNotificationHandlerImpl;", "<init>", "()V", "Landroid/content/Context;", LogCategory.CONTEXT, "Lcom/moengage/pushbase/internal/model/b;", APIConstants.PAYMENT_API_META_DATA, "Lcom/moengage/core/internal/model/t;", "sdkInstance", "Lcom/moengage/pushbase/internal/model/c;", "buildTemplate", "(Landroid/content/Context;Lcom/moengage/pushbase/internal/model/b;Lcom/moengage/core/internal/model/t;)Lcom/moengage/pushbase/internal/model/c;", "Lcom/moengage/pushbase/model/d;", PaymentConstants.PAYLOAD, "", "isTemplateSupported", "(Landroid/content/Context;Lcom/moengage/pushbase/model/d;Lcom/moengage/core/internal/model/t;)Z", "Landroid/os/Bundle;", "", "onNotificationDismissed", "(Landroid/content/Context;Landroid/os/Bundle;Lcom/moengage/core/internal/model/t;)V", "clearNotificationsAndCancelAlarms", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;)V", "", "Lcom/moengage/core/internal/model/p;", "getModuleInfo", "()Ljava/util/List;", "setup", "cancelAlarm", "(Landroid/content/Context;Lcom/moengage/core/internal/model/t;Landroid/os/Bundle;)V", "", "tag", "Ljava/lang/String;", "Lcom/moengage/richnotification/internal/observers/e;", "stateObserver", "Lcom/moengage/richnotification/internal/observers/e;", "rich-notification_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RichNotificationHandlerImpl implements com.moengage.core.internal.a {
    private com.moengage.richnotification.internal.observers.e stateObserver;

    @NotNull
    private final String tag = "RichPush_6.4.1_RichNotificationHandlerImpl";

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cancelAlarm$lambda$5(RichNotificationHandlerImpl richNotificationHandlerImpl, Bundle bundle) {
        return richNotificationHandlerImpl.tag + " cancelAlarm() : " + bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String clearNotificationsAndCancelAlarms$lambda$0(RichNotificationHandlerImpl richNotificationHandlerImpl) {
        return l.v(new StringBuilder(), richNotificationHandlerImpl.tag, " clearNotificationsAndCancelAlarms() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String clearNotificationsAndCancelAlarms$lambda$1(RichNotificationHandlerImpl richNotificationHandlerImpl) {
        return l.v(new StringBuilder(), richNotificationHandlerImpl.tag, " clearNotificationsAndCancelAlarms() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$4$lambda$2(RichNotificationHandlerImpl richNotificationHandlerImpl) {
        return l.v(new StringBuilder(), richNotificationHandlerImpl.tag, " setup() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String setup$lambda$4$lambda$3(RichNotificationHandlerImpl richNotificationHandlerImpl) {
        return l.v(new StringBuilder(), richNotificationHandlerImpl.tag, " setup() : setting up observer");
    }

    @NotNull
    public com.moengage.pushbase.internal.model.c buildTemplate(@NotNull Context context, @NotNull com.moengage.pushbase.internal.model.b metaData, @NotNull t sdkInstance) {
        context.getClass();
        metaData.getClass();
        sdkInstance.getClass();
        return g.a(sdkInstance).a(context, metaData);
    }

    public void cancelAlarm(@NotNull Context context, @NotNull t sdkInstance, @NotNull Bundle payload) {
        context.getClass();
        sdkInstance.getClass();
        payload.getClass();
        com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new com.moengage.pushbase.internal.action.b(this, payload, false, 6), 7);
        v0.c(context, payload, sdkInstance);
    }

    public void clearNotificationsAndCancelAlarms(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        try {
            final int i2 = 0;
            com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.e
                public final /* synthetic */ RichNotificationHandlerImpl b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i3 = i2;
                    RichNotificationHandlerImpl richNotificationHandlerImpl = this.b;
                    switch (i3) {
                        case 0:
                            return RichNotificationHandlerImpl.clearNotificationsAndCancelAlarms$lambda$0(richNotificationHandlerImpl);
                        default:
                            return RichNotificationHandlerImpl.clearNotificationsAndCancelAlarms$lambda$1(richNotificationHandlerImpl);
                    }
                }
            }, 7);
            in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.i(context, sdkInstance);
        } catch (Throwable th) {
            final int i3 = 1;
            com.moengage.core.internal.logger.g.a(sdkInstance.a(), 1, th, null, new Function0(this) { // from class: com.moengage.richnotification.internal.e
                public final /* synthetic */ RichNotificationHandlerImpl b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    RichNotificationHandlerImpl richNotificationHandlerImpl = this.b;
                    switch (i4) {
                        case 0:
                            return RichNotificationHandlerImpl.clearNotificationsAndCancelAlarms$lambda$0(richNotificationHandlerImpl);
                        default:
                            return RichNotificationHandlerImpl.clearNotificationsAndCancelAlarms$lambda$1(richNotificationHandlerImpl);
                    }
                }
            }, 4);
        }
    }

    @Override // com.moengage.core.internal.a
    @NotNull
    public List<p> getModuleInfo() {
        return z.c(new p("rich-notification", "6.4.1", false));
    }

    public boolean isTemplateSupported(@NotNull Context context, @NotNull com.moengage.pushbase.model.d payload, @NotNull t sdkInstance) {
        context.getClass();
        payload.getClass();
        sdkInstance.getClass();
        if (payload.e().a()) {
            return in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.F(payload, sdkInstance);
        }
        return false;
    }

    public void onNotificationDismissed(@NotNull Context context, @NotNull Bundle payload, @NotNull t sdkInstance) {
        context.getClass();
        payload.getClass();
        sdkInstance.getClass();
        cancelAlarm(context, sdkInstance, payload);
    }

    public void setup(@NotNull Context context, @NotNull t sdkInstance) {
        context.getClass();
        sdkInstance.getClass();
        synchronized (this) {
            try {
                final int i2 = 0;
                com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.f
                    public final /* synthetic */ RichNotificationHandlerImpl b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i3 = i2;
                        RichNotificationHandlerImpl richNotificationHandlerImpl = this.b;
                        switch (i3) {
                            case 0:
                                return RichNotificationHandlerImpl.setup$lambda$4$lambda$2(richNotificationHandlerImpl);
                            default:
                                return RichNotificationHandlerImpl.setup$lambda$4$lambda$3(richNotificationHandlerImpl);
                        }
                    }
                }, 7);
                if (this.stateObserver == null) {
                    final int i3 = 1;
                    com.moengage.core.internal.logger.g.a(sdkInstance.a(), 0, null, null, new Function0(this) { // from class: com.moengage.richnotification.internal.f
                        public final /* synthetic */ RichNotificationHandlerImpl b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i4 = i3;
                            RichNotificationHandlerImpl richNotificationHandlerImpl = this.b;
                            switch (i4) {
                                case 0:
                                    return RichNotificationHandlerImpl.setup$lambda$4$lambda$2(richNotificationHandlerImpl);
                                default:
                                    return RichNotificationHandlerImpl.setup$lambda$4$lambda$3(richNotificationHandlerImpl);
                            }
                        }
                    }, 7);
                    com.moengage.richnotification.internal.observers.e eVar = new com.moengage.richnotification.internal.observers.e(context, sdkInstance);
                    this.stateObserver = eVar;
                    com.moengage.core.internal.notifier.c.c(sdkInstance, eVar);
                    com.moengage.richnotification.internal.observers.e eVar2 = this.stateObserver;
                    if (eVar2 == null) {
                        Intrinsics.l("stateObserver");
                        throw null;
                    }
                    com.moengage.core.internal.notifier.c.b(sdkInstance, eVar2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

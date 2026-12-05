package in.swiggy.android.dodigitalmenu.liveupdate;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.compose.ui.graphics.i0;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.q1;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dodigitalmenu.ui.activity.DoDigitalMenuActivity;
import in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment;
import in.swiggy.android.dodigitalmenu.ui.fragment.j;
import in.swiggy.android.dodigitalmenu.viewmodel.l;
import in.swiggy.android.notificationkit.pushnotification.LiveUpdateTracker$PermissionEvent;
import in.swiggy.android.notificationkit.pushnotification.k;
import in.swiggy.android.notificationkit.utils.g;
import in.swiggy.android.notificationkit.utils.h;
import in.swiggy.android.notificationkit.utils.i;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuTheme;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.DigitalMenuVersion;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45932a;
    public final /* synthetic */ DoDigitalMenuActivity b;

    public /* synthetic */ c(DoDigitalMenuActivity doDigitalMenuActivity, int i2) {
        this.f45932a = i2;
        this.b = doDigitalMenuActivity;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        in.swiggy.android.dodigitalmenu.lda.a aVarH;
        DigitalMenuTheme digitalMenuTheme;
        String strName;
        Uri uri;
        String strN;
        String strK;
        String strI;
        Uri.Builder builderAppendQueryParameter;
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        int i2 = this.f45932a;
        char c2 = 1;
        final int i3 = 0;
        final DoDigitalMenuActivity doDigitalMenuActivity = this.b;
        switch (i2) {
            case 0:
                i iVar = (i) obj;
                iVar.getClass();
                if (!doDigitalMenuActivity.isFinishing() && !doDigitalMenuActivity.isDestroyed() && !iVar.equals(in.swiggy.android.notificationkit.utils.f.f60450a)) {
                    final int i4 = 2;
                    if (iVar.equals(h.f60453a)) {
                        if (Build.VERSION.SDK_INT >= 33 ? doDigitalMenuActivity.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS") : true) {
                            androidx.appcompat.app.i title = new androidx.appcompat.app.i(doDigitalMenuActivity).setTitle(doDigitalMenuActivity.getString(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_first_denial_title));
                            title.f265a.f236f = doDigitalMenuActivity.getString(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_first_denial_message);
                            title.setPositiveButton(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_first_denial_continue, new com.payu.threedsui.view.activities.c(doDigitalMenuActivity, i4)).setNegativeButton(in.swiggy.dls.dodigitalmenu.f.dm_live_perm_first_denial_skip, null).c();
                        } else {
                            in.swiggy.android.widget.grid.meals.view.di.a.K(doDigitalMenuActivity, in.swiggy.dls.dodigitalmenu.f.dm_live_perm_title_turn_on_notifications, in.swiggy.dls.dodigitalmenu.f.dm_live_perm_rationale, new Function0() { // from class: in.swiggy.android.dodigitalmenu.liveupdate.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    Object failure;
                                    Object failure2;
                                    Object failure3;
                                    int i5 = i3;
                                    DoDigitalMenuActivity doDigitalMenuActivity2 = doDigitalMenuActivity;
                                    switch (i5) {
                                        case 0:
                                            Context applicationContext = doDigitalMenuActivity2.getApplicationContext();
                                            applicationContext.getClass();
                                            com.bumptech.glide.d.H(applicationContext, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                            com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                            break;
                                        case 1:
                                            Context applicationContext2 = doDigitalMenuActivity2.getApplicationContext();
                                            applicationContext2.getClass();
                                            com.bumptech.glide.d.H(applicationContext2, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                            com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                            break;
                                        case 2:
                                            Context applicationContext3 = doDigitalMenuActivity2.getApplicationContext();
                                            applicationContext3.getClass();
                                            com.bumptech.glide.d.H(applicationContext3, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                            if (Build.VERSION.SDK_INT < 26) {
                                                com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                            } else {
                                                try {
                                                    kotlin.k kVar = Result.b;
                                                    Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                                                    intent.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                    intent.putExtra("android.provider.extra.CHANNEL_ID", "dm_live_notifications");
                                                    intent.addFlags(268435456);
                                                    doDigitalMenuActivity2.startActivity(intent);
                                                    failure = Boolean.TRUE;
                                                } catch (Throwable th) {
                                                    kotlin.k kVar2 = Result.b;
                                                    failure = new Result.Failure(th);
                                                }
                                                Throwable thA = Result.a(failure);
                                                if (thA != null) {
                                                    w.l("LiveUpdatePerm", thA);
                                                }
                                                Boolean bool = Boolean.FALSE;
                                                if (failure instanceof Result.Failure) {
                                                    failure = bool;
                                                }
                                            }
                                            break;
                                        default:
                                            Context applicationContext4 = doDigitalMenuActivity2.getApplicationContext();
                                            applicationContext4.getClass();
                                            com.bumptech.glide.d.H(applicationContext4, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                            if (Build.VERSION.SDK_INT >= 36) {
                                                for (String str : a0.j("android.settings.MANAGE_APP_PROMOTED_NOTIFICATIONS", "android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS")) {
                                                    try {
                                                        kotlin.k kVar3 = Result.b;
                                                        Intent intent2 = new Intent(str);
                                                        intent2.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                        intent2.addFlags(268435456);
                                                        doDigitalMenuActivity2.startActivity(intent2);
                                                        failure3 = Boolean.TRUE;
                                                    } catch (Throwable th2) {
                                                        kotlin.k kVar4 = Result.b;
                                                        failure3 = new Result.Failure(th2);
                                                    }
                                                    Object obj3 = Boolean.FALSE;
                                                    if (failure3 instanceof Result.Failure) {
                                                        failure3 = obj3;
                                                    }
                                                    if (((Boolean) failure3).booleanValue()) {
                                                    }
                                                    break;
                                                }
                                                try {
                                                    kotlin.k kVar5 = Result.b;
                                                    Intent intent3 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                                    intent3.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                    intent3.addFlags(268435456);
                                                    doDigitalMenuActivity2.startActivity(intent3);
                                                    failure2 = Boolean.TRUE;
                                                } catch (Throwable th3) {
                                                    kotlin.k kVar6 = Result.b;
                                                    failure2 = new Result.Failure(th3);
                                                }
                                                Throwable thA2 = Result.a(failure2);
                                                if (thA2 != null) {
                                                    w.l("LiveUpdatePromotion", thA2);
                                                }
                                                Boolean bool2 = Boolean.FALSE;
                                                if (failure2 instanceof Result.Failure) {
                                                    failure2 = bool2;
                                                }
                                            }
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            });
                        }
                        in.swiggy.android.widget.grid.meals.view.di.a.D(doDigitalMenuActivity);
                    } else if (iVar.equals(g.f60451a)) {
                        int i5 = in.swiggy.dls.dodigitalmenu.f.dm_live_perm_title_turn_on_notifications;
                        int i6 = in.swiggy.dls.dodigitalmenu.f.dm_live_perm_rationale;
                        final char c3 = c2 == true ? 1 : 0;
                        in.swiggy.android.widget.grid.meals.view.di.a.K(doDigitalMenuActivity, i5, i6, new Function0() { // from class: in.swiggy.android.dodigitalmenu.liveupdate.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object failure;
                                Object failure2;
                                Object failure3;
                                int i7 = c3;
                                DoDigitalMenuActivity doDigitalMenuActivity2 = doDigitalMenuActivity;
                                switch (i7) {
                                    case 0:
                                        Context applicationContext = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext.getClass();
                                        com.bumptech.glide.d.H(applicationContext, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 1:
                                        Context applicationContext2 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext2.getClass();
                                        com.bumptech.glide.d.H(applicationContext2, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 2:
                                        Context applicationContext3 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext3.getClass();
                                        com.bumptech.glide.d.H(applicationContext3, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT < 26) {
                                            com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        } else {
                                            try {
                                                kotlin.k kVar = Result.b;
                                                Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                                                intent.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent.putExtra("android.provider.extra.CHANNEL_ID", "dm_live_notifications");
                                                intent.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent);
                                                failure = Boolean.TRUE;
                                            } catch (Throwable th) {
                                                kotlin.k kVar2 = Result.b;
                                                failure = new Result.Failure(th);
                                            }
                                            Throwable thA = Result.a(failure);
                                            if (thA != null) {
                                                w.l("LiveUpdatePerm", thA);
                                            }
                                            Boolean bool = Boolean.FALSE;
                                            if (failure instanceof Result.Failure) {
                                                failure = bool;
                                            }
                                        }
                                        break;
                                    default:
                                        Context applicationContext4 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext4.getClass();
                                        com.bumptech.glide.d.H(applicationContext4, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT >= 36) {
                                            for (String str : a0.j("android.settings.MANAGE_APP_PROMOTED_NOTIFICATIONS", "android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS")) {
                                                try {
                                                    kotlin.k kVar3 = Result.b;
                                                    Intent intent2 = new Intent(str);
                                                    intent2.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                    intent2.addFlags(268435456);
                                                    doDigitalMenuActivity2.startActivity(intent2);
                                                    failure3 = Boolean.TRUE;
                                                } catch (Throwable th2) {
                                                    kotlin.k kVar4 = Result.b;
                                                    failure3 = new Result.Failure(th2);
                                                }
                                                Object obj3 = Boolean.FALSE;
                                                if (failure3 instanceof Result.Failure) {
                                                    failure3 = obj3;
                                                }
                                                if (((Boolean) failure3).booleanValue()) {
                                                }
                                                break;
                                            }
                                            try {
                                                kotlin.k kVar5 = Result.b;
                                                Intent intent3 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                                intent3.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent3.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent3);
                                                failure2 = Boolean.TRUE;
                                            } catch (Throwable th3) {
                                                kotlin.k kVar6 = Result.b;
                                                failure2 = new Result.Failure(th3);
                                            }
                                            Throwable thA2 = Result.a(failure2);
                                            if (thA2 != null) {
                                                w.l("LiveUpdatePromotion", thA2);
                                            }
                                            Boolean bool2 = Boolean.FALSE;
                                            if (failure2 instanceof Result.Failure) {
                                                failure2 = bool2;
                                            }
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        in.swiggy.android.widget.grid.meals.view.di.a.D(doDigitalMenuActivity);
                    } else if (iVar.equals(g.b)) {
                        in.swiggy.android.widget.grid.meals.view.di.a.K(doDigitalMenuActivity, in.swiggy.dls.dodigitalmenu.f.dm_live_perm_title_turn_on_live_updates, in.swiggy.dls.dodigitalmenu.f.dm_live_channel_rationale, new Function0() { // from class: in.swiggy.android.dodigitalmenu.liveupdate.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object failure;
                                Object failure2;
                                Object failure3;
                                int i7 = i4;
                                DoDigitalMenuActivity doDigitalMenuActivity2 = doDigitalMenuActivity;
                                switch (i7) {
                                    case 0:
                                        Context applicationContext = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext.getClass();
                                        com.bumptech.glide.d.H(applicationContext, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 1:
                                        Context applicationContext2 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext2.getClass();
                                        com.bumptech.glide.d.H(applicationContext2, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 2:
                                        Context applicationContext3 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext3.getClass();
                                        com.bumptech.glide.d.H(applicationContext3, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT < 26) {
                                            com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        } else {
                                            try {
                                                kotlin.k kVar = Result.b;
                                                Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                                                intent.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent.putExtra("android.provider.extra.CHANNEL_ID", "dm_live_notifications");
                                                intent.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent);
                                                failure = Boolean.TRUE;
                                            } catch (Throwable th) {
                                                kotlin.k kVar2 = Result.b;
                                                failure = new Result.Failure(th);
                                            }
                                            Throwable thA = Result.a(failure);
                                            if (thA != null) {
                                                w.l("LiveUpdatePerm", thA);
                                            }
                                            Boolean bool = Boolean.FALSE;
                                            if (failure instanceof Result.Failure) {
                                                failure = bool;
                                            }
                                        }
                                        break;
                                    default:
                                        Context applicationContext4 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext4.getClass();
                                        com.bumptech.glide.d.H(applicationContext4, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT >= 36) {
                                            for (String str : a0.j("android.settings.MANAGE_APP_PROMOTED_NOTIFICATIONS", "android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS")) {
                                                try {
                                                    kotlin.k kVar3 = Result.b;
                                                    Intent intent2 = new Intent(str);
                                                    intent2.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                    intent2.addFlags(268435456);
                                                    doDigitalMenuActivity2.startActivity(intent2);
                                                    failure3 = Boolean.TRUE;
                                                } catch (Throwable th2) {
                                                    kotlin.k kVar4 = Result.b;
                                                    failure3 = new Result.Failure(th2);
                                                }
                                                Object obj3 = Boolean.FALSE;
                                                if (failure3 instanceof Result.Failure) {
                                                    failure3 = obj3;
                                                }
                                                if (((Boolean) failure3).booleanValue()) {
                                                }
                                                break;
                                            }
                                            try {
                                                kotlin.k kVar5 = Result.b;
                                                Intent intent3 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                                intent3.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent3.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent3);
                                                failure2 = Boolean.TRUE;
                                            } catch (Throwable th3) {
                                                kotlin.k kVar6 = Result.b;
                                                failure2 = new Result.Failure(th3);
                                            }
                                            Throwable thA2 = Result.a(failure2);
                                            if (thA2 != null) {
                                                w.l("LiveUpdatePromotion", thA2);
                                            }
                                            Boolean bool2 = Boolean.FALSE;
                                            if (failure2 instanceof Result.Failure) {
                                                failure2 = bool2;
                                            }
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        in.swiggy.android.widget.grid.meals.view.di.a.D(doDigitalMenuActivity);
                    } else {
                        if (!iVar.equals(g.f60452c)) {
                            p.j();
                            return null;
                        }
                        final int i7 = 3;
                        in.swiggy.android.widget.grid.meals.view.di.a.K(doDigitalMenuActivity, in.swiggy.dls.dodigitalmenu.f.dm_live_perm_title_show_in_status_bar, in.swiggy.dls.dodigitalmenu.f.dm_live_promoted_rationale, new Function0() { // from class: in.swiggy.android.dodigitalmenu.liveupdate.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object failure;
                                Object failure2;
                                Object failure3;
                                int i8 = i7;
                                DoDigitalMenuActivity doDigitalMenuActivity2 = doDigitalMenuActivity;
                                switch (i8) {
                                    case 0:
                                        Context applicationContext = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext.getClass();
                                        com.bumptech.glide.d.H(applicationContext, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 1:
                                        Context applicationContext2 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext2.getClass();
                                        com.bumptech.glide.d.H(applicationContext2, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        break;
                                    case 2:
                                        Context applicationContext3 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext3.getClass();
                                        com.bumptech.glide.d.H(applicationContext3, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT < 26) {
                                            com.google.android.gms.common.wrappers.b.c(doDigitalMenuActivity2);
                                        } else {
                                            try {
                                                kotlin.k kVar = Result.b;
                                                Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
                                                intent.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent.putExtra("android.provider.extra.CHANNEL_ID", "dm_live_notifications");
                                                intent.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent);
                                                failure = Boolean.TRUE;
                                            } catch (Throwable th) {
                                                kotlin.k kVar2 = Result.b;
                                                failure = new Result.Failure(th);
                                            }
                                            Throwable thA = Result.a(failure);
                                            if (thA != null) {
                                                w.l("LiveUpdatePerm", thA);
                                            }
                                            Boolean bool = Boolean.FALSE;
                                            if (failure instanceof Result.Failure) {
                                                failure = bool;
                                            }
                                        }
                                        break;
                                    default:
                                        Context applicationContext4 = doDigitalMenuActivity2.getApplicationContext();
                                        applicationContext4.getClass();
                                        com.bumptech.glide.d.H(applicationContext4, new k(LiveUpdateTracker$PermissionEvent.SETTINGS_OPENED, null));
                                        if (Build.VERSION.SDK_INT >= 36) {
                                            for (String str : a0.j("android.settings.MANAGE_APP_PROMOTED_NOTIFICATIONS", "android.settings.APP_NOTIFICATION_PROMOTION_SETTINGS")) {
                                                try {
                                                    kotlin.k kVar3 = Result.b;
                                                    Intent intent2 = new Intent(str);
                                                    intent2.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                    intent2.addFlags(268435456);
                                                    doDigitalMenuActivity2.startActivity(intent2);
                                                    failure3 = Boolean.TRUE;
                                                } catch (Throwable th2) {
                                                    kotlin.k kVar4 = Result.b;
                                                    failure3 = new Result.Failure(th2);
                                                }
                                                Object obj3 = Boolean.FALSE;
                                                if (failure3 instanceof Result.Failure) {
                                                    failure3 = obj3;
                                                }
                                                if (((Boolean) failure3).booleanValue()) {
                                                }
                                                break;
                                            }
                                            try {
                                                kotlin.k kVar5 = Result.b;
                                                Intent intent3 = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                                                intent3.putExtra("android.provider.extra.APP_PACKAGE", doDigitalMenuActivity2.getPackageName());
                                                intent3.addFlags(268435456);
                                                doDigitalMenuActivity2.startActivity(intent3);
                                                failure2 = Boolean.TRUE;
                                            } catch (Throwable th3) {
                                                kotlin.k kVar6 = Result.b;
                                                failure2 = new Result.Failure(th3);
                                            }
                                            Throwable thA2 = Result.a(failure2);
                                            if (thA2 != null) {
                                                w.l("LiveUpdatePromotion", thA2);
                                            }
                                            Boolean bool2 = Boolean.FALSE;
                                            if (failure2 instanceof Result.Failure) {
                                                failure2 = bool2;
                                            }
                                        }
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        });
                        in.swiggy.android.widget.grid.meals.view.di.a.D(doDigitalMenuActivity);
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.dodigitalmenu.ui.activity.a aVar = DoDigitalMenuActivity.Companion;
                View view = doDigitalMenuActivity.E0().x.f10142e;
                view.getClass();
                view.setVisibility(Intrinsics.e((Boolean) obj, Boolean.TRUE) ? 0 : 8);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.dodigitalmenu.ui.activity.a aVar2 = DoDigitalMenuActivity.Companion;
                ((Unit) obj).getClass();
                doDigitalMenuActivity.D0();
                return Unit.f87273a;
            default:
                in.swiggy.android.dodigitalmenu.ui.activity.a aVar3 = DoDigitalMenuActivity.Companion;
                if (((Boolean) obj).booleanValue()) {
                    l lVar = doDigitalMenuActivity.r;
                    if (lVar == null) {
                        Intrinsics.l("viewModel");
                        throw null;
                    }
                    RestaurantMenuConfig restaurantMenuConfig = lVar.f46443k;
                    doDigitalMenuActivity.J0().b.f(true);
                    if ((restaurantMenuConfig != null ? restaurantMenuConfig.f65271a : null) == DigitalMenuVersion.DIGITAL_MENU_VERSION_V1 && !StringsKt.T(doDigitalMenuActivity.s) && !StringsKt.T(doDigitalMenuActivity.t)) {
                        a aVar4 = doDigitalMenuActivity.v;
                        if (aVar4 == null || (uri = aVar4.b) == null) {
                            String dataString = doDigitalMenuActivity.getIntent().getDataString();
                            uri = dataString != null ? Uri.parse(dataString) : null;
                        }
                        boolean z = uri != null && com.bumptech.glide.f.C(uri);
                        if (z) {
                            uri.getClass();
                            if (com.bumptech.glide.f.I(uri).equals("DO_DIGITAL_MENU_BILL_SUMMARY")) {
                                String queryParameter4 = uri.getQueryParameter("parentOrderId");
                                if (queryParameter4 == null) {
                                    queryParameter4 = "";
                                }
                                strK = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.g(doDigitalMenuActivity.s, doDigitalMenuActivity.t, queryParameter4, true);
                            } else {
                                strN = defpackage.w.n("https://www.swiggy.com/dineout-menu/", doDigitalMenuActivity.s, RemoteSettings.FORWARD_SLASH_STRING, doDigitalMenuActivity.t);
                                if (uri != null && com.bumptech.glide.f.C(uri)) {
                                    strI = com.bumptech.glide.f.I(uri);
                                    builderAppendQueryParameter = Uri.parse(strN).buildUpon().appendQueryParameter("userJourney", "LIVE_NOTIFICATION").appendQueryParameter("type", strI);
                                    if (strI.equals("DO_DIGITAL_MENU_QUICK_ACTION")) {
                                        queryParameter2 = uri.getQueryParameter("actionId");
                                        if (queryParameter2 != null) {
                                            if (StringsKt.T(queryParameter2)) {
                                                queryParameter2 = null;
                                            }
                                            if (queryParameter2 != null) {
                                                builderAppendQueryParameter.appendQueryParameter("actionId", queryParameter2);
                                            }
                                        }
                                        queryParameter3 = uri.getQueryParameter("actionName");
                                        if (queryParameter3 != null) {
                                            if (StringsKt.T(queryParameter3)) {
                                                queryParameter3 = null;
                                            }
                                            if (queryParameter3 != null) {
                                                builderAppendQueryParameter.appendQueryParameter("actionName", queryParameter3);
                                            }
                                        }
                                    }
                                    queryParameter = uri.getQueryParameter("parentOrderId");
                                    if (queryParameter != null) {
                                        if (StringsKt.T(queryParameter)) {
                                            queryParameter = null;
                                        }
                                        if (queryParameter != null) {
                                            builderAppendQueryParameter.appendQueryParameter("parentOrderId", queryParameter);
                                        }
                                    }
                                    strN = builderAppendQueryParameter.build().toString();
                                    strN.getClass();
                                }
                                w.e("DMLiveV1Url", "isLiveNotif=" + z + " webviewUrl=" + strN);
                                strK = defpackage.w.k("swiggy://webviewV2?webview_url=", Uri.encode(strN));
                            }
                        } else {
                            strN = defpackage.w.n("https://www.swiggy.com/dineout-menu/", doDigitalMenuActivity.s, RemoteSettings.FORWARD_SLASH_STRING, doDigitalMenuActivity.t);
                            if (uri != null) {
                                strI = com.bumptech.glide.f.I(uri);
                                builderAppendQueryParameter = Uri.parse(strN).buildUpon().appendQueryParameter("userJourney", "LIVE_NOTIFICATION").appendQueryParameter("type", strI);
                                if (strI.equals("DO_DIGITAL_MENU_QUICK_ACTION")) {
                                    queryParameter2 = uri.getQueryParameter("actionId");
                                    if (queryParameter2 != null) {
                                        if (StringsKt.T(queryParameter2)) {
                                            queryParameter2 = null;
                                        }
                                        if (queryParameter2 != null) {
                                            builderAppendQueryParameter.appendQueryParameter("actionId", queryParameter2);
                                        }
                                    }
                                    queryParameter3 = uri.getQueryParameter("actionName");
                                    if (queryParameter3 != null) {
                                        if (StringsKt.T(queryParameter3)) {
                                            queryParameter3 = null;
                                        }
                                        if (queryParameter3 != null) {
                                            builderAppendQueryParameter.appendQueryParameter("actionName", queryParameter3);
                                        }
                                    }
                                }
                                queryParameter = uri.getQueryParameter("parentOrderId");
                                if (queryParameter != null) {
                                    if (StringsKt.T(queryParameter)) {
                                        queryParameter = null;
                                    }
                                    if (queryParameter != null) {
                                        builderAppendQueryParameter.appendQueryParameter("parentOrderId", queryParameter);
                                    }
                                }
                                strN = builderAppendQueryParameter.build().toString();
                                strN.getClass();
                            }
                            w.e("DMLiveV1Url", "isLiveNotif=" + z + " webviewUrl=" + strN);
                            strK = defpackage.w.k("swiggy://webviewV2?webview_url=", Uri.encode(strN));
                        }
                        in.swiggy.android.navigation.a aVar5 = doDigitalMenuActivity.f46083m;
                        if (aVar5 == null) {
                            Intrinsics.l("navigationContext");
                            throw null;
                        }
                        aVar5.e(strK, doDigitalMenuActivity, true);
                        doDigitalMenuActivity.J0().b.f(false);
                        doDigitalMenuActivity.C0();
                        doDigitalMenuActivity.finish();
                    }
                    String str = "THEME_DEFAULT";
                    if (restaurantMenuConfig == null || (obj2 = restaurantMenuConfig.f65273d) == null) {
                        obj2 = "THEME_DEFAULT";
                    }
                    j jVar = DoDigitalMenuFragment.Companion;
                    String str2 = doDigitalMenuActivity.s;
                    String str3 = doDigitalMenuActivity.t;
                    String string = obj2.toString();
                    jVar.getClass();
                    str2.getClass();
                    str3.getClass();
                    string.getClass();
                    DoDigitalMenuFragment doDigitalMenuFragment = new DoDigitalMenuFragment();
                    Bundle bundleG = a1.g(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, str2, DineoutDigitalMenuDeeplinkProcessor.EXTRA_TABLE_ID, str3);
                    bundleG.putString(CollectionLinkProcessor.THEME, string);
                    doDigitalMenuFragment.setArguments(bundleG);
                    int id = doDigitalMenuActivity.E0().w.getId();
                    q1 q1VarBeginTransaction = doDigitalMenuActivity.getSupportFragmentManager().beginTransaction();
                    q1VarBeginTransaction.g(id, doDigitalMenuFragment, "DoDigitalMenuFragment", 1);
                    ((androidx.fragment.app.a) q1VarBeginTransaction).p(false);
                    ConstraintLayout constraintLayout = doDigitalMenuActivity.E0().x.B;
                    if (restaurantMenuConfig != null && (digitalMenuTheme = restaurantMenuConfig.f65273d) != null && (strName = digitalMenuTheme.name()) != null) {
                        str = strName;
                    }
                    in.swiggy.android.commons.utils.a aVar6 = doDigitalMenuActivity.q;
                    if (aVar6 == null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    Resources.Theme theme = new ContextThemeWrapper(doDigitalMenuActivity, in.swiggy.android.apputils.c.b(str, ((in.swiggy.android.dependencyconfig.d) aVar6).a())).getTheme();
                    theme.getClass();
                    int iN0 = doDigitalMenuActivity.N0(theme, in.swiggy.android.dls.f.colorSecondary, i0.o(androidx.compose.ui.graphics.a0.b));
                    constraintLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{doDigitalMenuActivity.N0(theme, in.swiggy.android.dls.f.colorPrimary, iN0), iN0}));
                    l lVar2 = doDigitalMenuActivity.r;
                    if (lVar2 == null) {
                        Intrinsics.l("viewModel");
                        throw null;
                    }
                    in.swiggy.android.dodigitalmenu.lda.d dVar = lVar2.f46438f;
                    MutableLiveData mutableLiveData = dVar.f45927k;
                    if (!dVar.x) {
                        T value = mutableLiveData.getValue();
                        Boolean bool = Boolean.TRUE;
                        if (!Intrinsics.e(value, bool) && (aVarH = coil3.svg.internal.a.H(dVar.t)) != null) {
                            int i8 = aVarH.f45912a;
                            dVar.w = i8;
                            dVar.f45921e.f(aVarH.b);
                            dVar.f45922f.f(String.valueOf(i8));
                            dVar.f45923g.f(aVarH.f45913c);
                            dVar.f45924h.f(aVarH.f45914d);
                            dVar.f45925i.f(new in.swiggy.android.dodineoutwidgets.viewmodels.footer.f(new in.swiggy.android.dls.button.c(ButtonType.Primary, aVarH.f45915e, null, null, true, null, 160), "", false, 17, ""));
                            dVar.f45926j.f(new in.swiggy.android.dodineoutwidgets.viewmodels.footer.f(new in.swiggy.android.dls.button.c(ButtonType.Tertiary, aVarH.f45916f, null, null, true, null, 160), "", false, 17, ""));
                            mutableLiveData.setValue(bool);
                            dVar.f45920d.p(dVar.e("screen-view"));
                        }
                    }
                    doDigitalMenuActivity.D0();
                }
                return Unit.f87273a;
        }
    }
}

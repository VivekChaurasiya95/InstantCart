package com.moengage.richnotification.internal.builder;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.appcompat.app.d0;
import androidx.compose.foundation.lazy.e0;
import androidx.compose.foundation.pager.h0;
import androidx.core.app.z;
import com.moengage.core.internal.model.DeviceType;
import com.moengage.core.internal.model.t;
import com.moengage.pushbase.activities.PushClickDialogTracker;
import com.moengage.pushbase.internal.CacheStrategy;
import com.moengage.pushbase.internal.MoEPushWorker;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.Calendar;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f24803a;
    public final int[] b;

    public k(t tVar) {
        tVar.getClass();
        this.f24803a = tVar;
        this.b = new int[]{com.moengage.richnotification.b.actionButton1, com.moengage.richnotification.b.actionButton2};
    }

    public static JSONObject a(com.moengage.pushbase.model.action.a[] aVarArr) throws JSONException {
        aVarArr.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (aVarArr.length == 0) {
            jSONObject.put("actions", jSONArray);
            return jSONObject;
        }
        for (com.moengage.pushbase.model.action.a aVar : aVarArr) {
            jSONArray.put(aVar.b);
        }
        jSONObject.put("actions", jSONArray);
        return jSONObject;
    }

    public static void c(RemoteViews remoteViews, Context context, com.moengage.pushbase.internal.model.b bVar) throws JSONException {
        context.getClass();
        bVar.getClass();
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        String str = (String) dVar.f24753a;
        String strU = dVar.f24762j.f24733l;
        if (strU == null || StringsKt.T(strU)) {
            strU = d0.u(str);
        }
        Intent intent = new Intent(context, (Class<?>) MoEPushWorker.class);
        Intent intentPutExtras = intent.putExtras((Bundle) dVar.f24754c);
        strU.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("name", "dismiss");
        jSONObject2.put("value", strU);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject2);
        jSONObject.put("actions", jSONArray);
        intentPutExtras.putExtra("moe_action", JSONObjectInstrumentation.toString(jSONObject)).setAction("ACTION_NOTIFICATION_CLOSE_CLICK");
        remoteViews.setOnClickPendingIntent(com.moengage.richnotification.b.closeButton, com.moengage.core.internal.utils.d.i(context, com.moengage.core.internal.utils.d.n(), intent));
    }

    public static void f(Context context, RemoteViews remoteViews, int i2, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar) {
        context.getClass();
        aVar.getClass();
        bVar.getClass();
        String str = aVar.b;
        str.getClass();
        Intent intentV = d0.v(context, (Bundle) bVar.f24696a.f24754c);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("templateName", str);
        jSONObject.put("cardId", -1);
        jSONObject.put("widgetId", -1);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        intentV.putExtra("moe_template_meta", string);
        PendingIntent pendingIntentG = com.moengage.core.internal.utils.d.g(context, com.moengage.core.internal.utils.d.n(), intentV);
        remoteViews.setOnClickPendingIntent(i2, pendingIntentG);
        bVar.b.f9694g = pendingIntentG;
    }

    public static boolean h(k kVar, Context context, com.moengage.pushbase.internal.model.b bVar, androidx.profileinstaller.a aVar, RemoteViews remoteViews, com.moengage.richnotification.internal.models.h hVar, com.moengage.richnotification.internal.models.a aVar2, Bitmap bitmap, int i2, int i3) {
        int i4;
        Bitmap bitmapK = (i3 & 64) != 0 ? null : bitmap;
        int i5 = (i3 & 128) != 0 ? 192 : i2;
        kVar.getClass();
        context.getClass();
        bVar.getClass();
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar.f11314g;
        if (dVar == null || (bitmapK == null && (bitmapK = in.swiggy.android.swiggylynx.utils.f.o(kVar.f24803a.b.d().f23938d, hVar.f24843c)) == null)) {
            return false;
        }
        if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
            int iS = !((List) dVar.f898e).isEmpty() ? d0.S(context, i5 - 40) : d0.S(context, i5);
            boolean z = com.moengage.core.internal.utils.d.d(context) == DeviceType.TABLET;
            if (!z) {
                bitmapK = kVar.k(context, bitmapK, iS);
            }
            if (z) {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.horizontalFitCenterImage, 8);
                remoteViews.setViewVisibility(com.moengage.richnotification.b.verticalImage, 8);
                i4 = com.moengage.richnotification.b.horizontalCenterCropImage;
            } else if (bitmapK.getHeight() >= bitmapK.getWidth()) {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.horizontalCenterCropImage, 8);
                remoteViews.setViewVisibility(com.moengage.richnotification.b.horizontalFitCenterImage, 8);
                i4 = com.moengage.richnotification.b.verticalImage;
            } else if (bitmapK.getHeight() >= iS) {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.horizontalFitCenterImage, 8);
                remoteViews.setViewVisibility(com.moengage.richnotification.b.verticalImage, 8);
                i4 = com.moengage.richnotification.b.horizontalCenterCropImage;
            } else {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.horizontalCenterCropImage, 8);
                remoteViews.setViewVisibility(com.moengage.richnotification.b.verticalImage, 8);
                i4 = com.moengage.richnotification.b.horizontalFitCenterImage;
            }
        } else if (hVar.f24828g == ImageView.ScaleType.CENTER_CROP) {
            remoteViews.setViewVisibility(com.moengage.richnotification.b.centerInsideImage, 8);
            r(kVar, remoteViews, com.moengage.richnotification.b.centerCropImage);
            i4 = com.moengage.richnotification.b.centerCropImage;
        } else {
            remoteViews.setViewVisibility(com.moengage.richnotification.b.centerCropImage, 8);
            i4 = com.moengage.richnotification.b.centerInsideImage;
        }
        int i6 = i4;
        remoteViews.setImageViewBitmap(i6, bitmapK);
        remoteViews.setViewVisibility(i6, 0);
        kVar.d(context, bVar, aVar, remoteViews, hVar, aVar2, i6, com.moengage.richnotification.b.card);
        com.moengage.campaigns.core.model.c cVar = hVar.f24846f;
        remoteViews.setContentDescription(i6, cVar != null ? cVar.f23919a : null);
        return true;
    }

    public static void j(com.moengage.richnotification.internal.models.i iVar, RemoteViews remoteViews, int i2) {
        if (iVar == null) {
            return;
        }
        String str = iVar.f24829c;
        if (StringsKt.T(str)) {
            return;
        }
        remoteViews.setInt(i2, "setBackgroundColor", Color.parseColor(str));
    }

    public static void m(RemoteViews remoteViews, com.moengage.pushbase.model.e eVar) {
        int i2 = com.moengage.richnotification.b.title;
        Spanned spannedFromHtml = Html.fromHtml(eVar.b, 63);
        spannedFromHtml.getClass();
        remoteViews.setTextViewText(i2, StringsKt.u0(spannedFromHtml));
        String str = eVar.f24767c;
        if (StringsKt.T(str)) {
            return;
        }
        int i3 = com.moengage.richnotification.b.message;
        Spanned spannedFromHtml2 = Html.fromHtml(str, 63);
        spannedFromHtml2.getClass();
        remoteViews.setTextViewText(i3, StringsKt.u0(spannedFromHtml2));
    }

    public static void n(RemoteViews remoteViews, com.moengage.pushbase.model.e eVar, String str, com.moengage.richnotification.internal.models.g gVar) {
        int i2 = com.moengage.richnotification.b.title;
        String str2 = eVar.b;
        String str3 = eVar.f24768d;
        Spanned spannedFromHtml = Html.fromHtml(str2, 63);
        spannedFromHtml.getClass();
        remoteViews.setTextViewText(i2, StringsKt.u0(spannedFromHtml));
        int i3 = com.moengage.richnotification.b.message;
        Spanned spannedFromHtml2 = Html.fromHtml(eVar.f24767c, 63);
        spannedFromHtml2.getClass();
        remoteViews.setTextViewText(i3, StringsKt.u0(spannedFromHtml2));
        if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
            return;
        }
        if (!StringsKt.T(str3)) {
            remoteViews.setViewVisibility(com.moengage.richnotification.b.summaryText, 0);
            remoteViews.setTextViewText(com.moengage.richnotification.b.summaryText, Html.fromHtml(str3, 63));
        }
        int i4 = com.moengage.richnotification.b.time;
        CharSequence charSequence = DateFormat.format("hh:mm aaa", Calendar.getInstance().getTime());
        charSequence.getClass();
        remoteViews.setTextViewText(i4, (String) charSequence);
        if (StringsKt.T(str)) {
            defpackage.e.f("App name cannot be empty");
        } else {
            remoteViews.setTextViewText(com.moengage.richnotification.b.appName, str);
            q(remoteViews, gVar);
        }
    }

    public static void o(k kVar, RemoteViews remoteViews, androidx.camera.camera2.internal.compat.workaround.b bVar) {
        boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
        kVar.getClass();
        if (zL) {
            remoteViews.setTextViewText(com.moengage.richnotification.b.closeButton, Html.fromHtml(bVar.b, 63));
        }
        remoteViews.setViewVisibility(com.moengage.richnotification.b.closeButton, 0);
    }

    public static void q(RemoteViews remoteViews, com.moengage.richnotification.internal.models.g gVar) {
        String str = gVar.b;
        if (str == null || StringsKt.T(str)) {
            return;
        }
        int color = Color.parseColor(str);
        remoteViews.setTextColor(com.moengage.richnotification.b.appName, color);
        remoteViews.setTextColor(com.moengage.richnotification.b.time, color);
    }

    public static void r(k kVar, RemoteViews remoteViews, int i2) {
        kVar.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            remoteViews.setViewOutlinePreferredRadius(i2, 4.0f, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0179  */
    public final void b(Context context, com.moengage.pushbase.internal.model.b bVar, androidx.profileinstaller.a aVar, RemoteViews remoteViews, List list, boolean z) {
        boolean z2;
        int i2;
        k kVar = this;
        List list2 = list;
        context.getClass();
        bVar.getClass();
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        list2.getClass();
        boolean zIsEmpty = list2.isEmpty();
        t tVar = kVar.f24803a;
        if (!zIsEmpty) {
            int size = context.getResources().getDisplayMetrics().widthPixels / list2.size();
            int iMin = Math.min(list2.size(), 2);
            int i3 = 0;
            while (i3 < iMin) {
                com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) list2.get(i3);
                String str = nVar.f24842a;
                com.google.common.base.k kVar2 = nVar.f24844d;
                com.moengage.pushbase.model.action.a[] aVarArr = nVar.f24845e;
                if (!"button".equals(str)) {
                    defpackage.e.f("Only button widget expected.");
                    return;
                }
                int[] iArr = kVar.b;
                remoteViews.setViewVisibility(iArr[i3], 0);
                if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                    remoteViews.setInt(iArr[i3], "setMaxWidth", size);
                }
                remoteViews.setTextViewText(iArr[i3], Html.fromHtml(nVar.f24843c, 63));
                if (kVar2 != null && !StringsKt.T(kVar2.b())) {
                    remoteViews.setInt(iArr[i3], "setBackgroundColor", Color.parseColor(kVar2.b()));
                }
                String str2 = aVar.b;
                int i4 = nVar.b;
                str2.getClass();
                Intent intentV = d0.v(context, (Bundle) dVar.f24754c);
                if (aVarArr != null) {
                    int i5 = 0;
                    while (true) {
                        if (i5 >= aVarArr.length) {
                            i2 = size;
                            break;
                        }
                        int i6 = i5 + 1;
                        try {
                            i2 = size;
                            if (Intrinsics.e(aVarArr[i5].f24738a, "remindLater")) {
                                Bundle bundle = (Bundle) dVar.f24754c;
                                bundle.getClass();
                                intentV = new Intent(context, (Class<?>) PushClickDialogTracker.class);
                                intentV.setFlags(268468224);
                                intentV.putExtras(bundle);
                                break;
                            }
                            i5 = i6;
                            size = i2;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            com.google.gson.internal.c.u(e2.getMessage());
                            return;
                        }
                    }
                } else {
                    i2 = size;
                    break;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("templateName", str2);
                jSONObject.put("cardId", -1);
                jSONObject.put("widgetId", i4);
                String string = JSONObjectInstrumentation.toString(jSONObject);
                string.getClass();
                intentV.putExtra("moe_template_meta", string);
                if (aVarArr.length != 0) {
                    new k(tVar);
                    intentV.putExtra("moe_action", JSONObjectInstrumentation.toString(a(aVarArr)));
                }
                remoteViews.setOnClickPendingIntent(iArr[i3], com.moengage.core.internal.utils.d.g(context, com.moengage.core.internal.utils.d.n(), intentV));
                i3++;
                kVar = this;
                list2 = list;
                size = i2;
            }
        }
        if (z) {
            if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                z2 = true;
            } else {
                tVar.a().getClass();
                io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f11313f;
                String str3 = cVar != null ? (String) cVar.b : null;
                androidx.browser.customtabs.d dVar2 = (androidx.browser.customtabs.d) aVar.f11314g;
                String str4 = dVar2 != null ? (String) dVar2.f896c : null;
                if (str3 == null || str4 == null || !(str3.equals("timer") || str4.equals("timer") || str3.equals("timerWithProgressbar") || str4.equals("timerWithProgressbar"))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            androidx.camera.camera2.internal.compat.workaround.b bVar2 = (androidx.camera.camera2.internal.compat.workaround.b) aVar.f11317j;
            if (z2) {
                remoteViews.setTextViewText(com.moengage.richnotification.b.closeButton, Html.fromHtml(bVar2.b, 63));
            }
            remoteViews.setViewVisibility(com.moengage.richnotification.b.closeButton, 0);
            c(remoteViews, context, bVar);
        }
    }

    public final void d(Context context, com.moengage.pushbase.internal.model.b bVar, androidx.profileinstaller.a aVar, RemoteViews remoteViews, com.moengage.richnotification.internal.models.h hVar, com.moengage.richnotification.internal.models.a aVar2, int i2, int i3) throws JSONException {
        String str = aVar.b;
        int i4 = aVar2.f24817a;
        com.moengage.pushbase.model.action.a[] aVarArr = aVar2.f24819d;
        context.getClass();
        bVar.getClass();
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        com.moengage.pushbase.model.action.a[] aVarArr2 = hVar.f24845e;
        if (aVarArr2.length == 0 && aVarArr.length == 0) {
            str.getClass();
            Intent intentV = d0.v(context, (Bundle) dVar.f24754c);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("templateName", str);
            jSONObject.put("cardId", i4);
            jSONObject.put("widgetId", -1);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            intentV.putExtra("moe_template_meta", string);
            remoteViews.setOnClickPendingIntent(i2, com.moengage.core.internal.utils.d.g(context, com.moengage.core.internal.utils.d.n(), intentV));
            return;
        }
        Bundle bundle = (Bundle) dVar.f24754c;
        str.getClass();
        if (aVarArr2.length != 0) {
            Intent intentV2 = d0.v(context, bundle);
            new k(this.f24803a);
            int i5 = hVar.b;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("templateName", str);
            jSONObject2.put("cardId", i4);
            jSONObject2.put("widgetId", i5);
            String string2 = JSONObjectInstrumentation.toString(jSONObject2);
            string2.getClass();
            intentV2.putExtra("moe_template_meta", string2).putExtra("moe_action", JSONObjectInstrumentation.toString(a(aVarArr2)));
            remoteViews.setOnClickPendingIntent(i2, com.moengage.core.internal.utils.d.g(context, com.moengage.core.internal.utils.d.n(), intentV2));
        }
        str.getClass();
        if (aVarArr.length == 0) {
            return;
        }
        Intent intentV3 = d0.v(context, bundle);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("templateName", str);
        jSONObject3.put("cardId", i4);
        jSONObject3.put("widgetId", -1);
        String string3 = JSONObjectInstrumentation.toString(jSONObject3);
        string3.getClass();
        intentV3.putExtra("moe_template_meta", string3).putExtra("moe_action", JSONObjectInstrumentation.toString(a(aVarArr)));
        remoteViews.setOnClickPendingIntent(i3, com.moengage.core.internal.utils.d.g(context, com.moengage.core.internal.utils.d.n(), intentV3));
    }

    public final void e(RemoteViews remoteViews, int i2, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar) {
        bVar.getClass();
        r(this, remoteViews, i2);
        z zVar = bVar.b;
        Spanned spannedFromHtml = Html.fromHtml(((com.moengage.pushbase.model.e) aVar.f11311d).f24768d, 63);
        spannedFromHtml.getClass();
        zVar.f9700m = z.d(StringsKt.u0(spannedFromHtml));
    }

    public final boolean g(Context context, RemoteViews remoteViews, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar) {
        context.getClass();
        bVar.getClass();
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar.f11314g;
        if (dVar != null) {
            com.moengage.richnotification.internal.models.a aVar2 = (com.moengage.richnotification.internal.models.a) ((List) dVar.f899f).get(0);
            if (!aVar2.b.isEmpty()) {
                com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) aVar2.b.get(0);
                if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar.f24842a)) {
                    return h(this, context, bVar, aVar, remoteViews, (com.moengage.richnotification.internal.models.h) nVar, aVar2, null, 0, 192);
                }
            }
        }
        return false;
    }

    public final void i(RemoteViews remoteViews, androidx.profileinstaller.a aVar, com.moengage.pushbase.model.d dVar) {
        com.moengage.pushbase.model.a aVar2 = dVar.f24762j;
        if (aVar.f11310c) {
            boolean zT = StringsKt.T(aVar2.f24730i);
            t tVar = this.f24803a;
            Bitmap bitmapB = !zT ? new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(tVar).B(aVar2.f24730i, CacheStrategy.MEMORY) : null;
            if (bitmapB != null) {
                remoteViews.setImageViewBitmap(com.moengage.richnotification.b.largeIcon, bitmapB);
            } else if (tVar.b.f().b.b != -1) {
                remoteViews.setImageViewResource(com.moengage.richnotification.b.largeIcon, tVar.b.f().b.b);
            }
            if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                r(this, remoteViews, com.moengage.richnotification.b.largeIcon);
            }
            remoteViews.setViewVisibility(com.moengage.richnotification.b.largeIcon, 0);
        }
    }

    public final Bitmap k(Context context, Bitmap bitmap, int i2) {
        t tVar = this.f24803a;
        context.getClass();
        bitmap.getClass();
        try {
            int height = bitmap.getHeight();
            int width = bitmap.getWidth();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.j(this, i2, 3), 7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(4, this, displayMetrics), 7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e0(this, width, height), 7);
            if (height < width) {
                int i3 = (height * displayMetrics.widthPixels) / width;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new h0(this, displayMetrics, i3, 4), 7);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, displayMetrics.widthPixels, i3, true);
                bitmapCreateScaledBitmap.getClass();
                return bitmapCreateScaledBitmap;
            }
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            int i4 = (width * i2) / height;
            ref$IntRef.f87427a = i4;
            int i5 = displayMetrics.widthPixels;
            if (i4 > i5) {
                ref$IntRef.f87427a = i5;
            }
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new h0(this, ref$IntRef, i2, 3), 7);
            Bitmap bitmapCreateScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, ref$IntRef.f87427a, i2, true);
            bitmapCreateScaledBitmap2.getClass();
            return bitmapCreateScaledBitmap2;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new i(this, 7), 4);
            return bitmap;
        }
    }

    public final void l(RemoteViews remoteViews, com.moengage.pushbase.model.d dVar, com.moengage.pushbase.model.e eVar, int i2, int i3) {
        if (d0.A(dVar, this.f24803a)) {
            remoteViews.setImageViewResource(com.moengage.richnotification.b.closeButton, i2);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.closeButton, 0);
            int i4 = com.moengage.richnotification.b.closeButton;
            com.moengage.campaigns.core.model.c cVar = dVar.f24762j.f24734m;
            remoteViews.setContentDescription(i4, cVar != null ? cVar.f23919a : null);
        }
        if (!StringsKt.T(eVar.f24768d)) {
            remoteViews.setImageViewResource(com.moengage.richnotification.b.separatorSummary, i3);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.separatorSummary, 0);
        }
        remoteViews.setImageViewResource(com.moengage.richnotification.b.separatorTime, i3);
    }

    public final void p(Context context, RemoteViews remoteViews, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar) {
        RemoteViews remoteViews2;
        com.moengage.pushbase.model.e eVar = (com.moengage.pushbase.model.e) aVar.f11311d;
        context.getClass();
        bVar.getClass();
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        String str = (String) aVar.f11315h;
        boolean zE = Intrinsics.e(str, "darkGrey");
        t tVar = this.f24803a;
        if (zE) {
            remoteViews2 = remoteViews;
            l(remoteViews2, dVar, eVar, com.moengage.richnotification.a.moe_rich_push_dark_cross, com.moengage.richnotification.a.moe_rich_push_dark_separator);
        } else {
            remoteViews2 = remoteViews;
            if (Intrinsics.e(str, "lightGrey")) {
                l(remoteViews2, dVar, eVar, com.moengage.richnotification.a.moe_rich_push_light_cross, com.moengage.richnotification.a.moe_rich_push_light_separator);
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new i(this, 6), 6);
                l(remoteViews2, dVar, eVar, com.moengage.richnotification.a.moe_rich_push_light_cross, com.moengage.richnotification.a.moe_rich_push_light_separator);
            }
        }
        if (tVar.b.f().b.f23948a != -1) {
            remoteViews2.setImageViewResource(com.moengage.richnotification.b.smallIcon, tVar.b.f().b.f23948a);
            context.getClass();
            if (tVar.b.f().b.f23949c <= 0) {
                return;
            }
            remoteViews2.setInt(com.moengage.richnotification.b.smallIcon, "setColorFilter", context.getResources().getColor(tVar.b.f().b.f23949c));
        }
    }
}

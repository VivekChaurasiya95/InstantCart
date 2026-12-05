package in.swiggy.android.notificationkit.pushnotification;

import android.R;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.app.q0;
import androidx.core.app.r0;
import androidx.core.app.s0;
import androidx.core.app.x;
import androidx.core.app.z;
import androidx.core.graphics.drawable.IconCompat;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.instamart_base.product.transformers.ImItemTransformer;
import in.swiggy.android.tejas.oldapi.models.autopay.AutoPayCTA;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f60405d = {in.swiggy.android.notificationkit.d.lu_action_0, in.swiggy.android.notificationkit.d.lu_action_1};
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f60406c;

    public f(Context context) {
        context.getClass();
        context.getClass();
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.b = applicationContext;
    }

    public static void i(RemoteViews remoteViews, Integer num) {
        if (num == null || Build.VERSION.SDK_INT < 33) {
            return;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(num.intValue());
        colorStateListValueOf.getClass();
        remoteViews.setColorStateList(in.swiggy.android.notificationkit.d.lu_bar, "setProgressTintList", colorStateListValueOf);
        remoteViews.setColorStateList(in.swiggy.android.notificationkit.d.lu_bar, "setIndeterminateTintList", colorStateListValueOf);
    }

    public static String p(in.swiggy.android.notificationkit.models.d dVar) {
        String string;
        Bundle extras = dVar.b.getExtras();
        if (extras == null || (string = extras.getString("widgetVariant")) == null || StringsKt.T(string)) {
            return null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0038  */
    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final NotificationChannel a(Uri uri, String str) {
        String string;
        String string2;
        in.swiggy.android.notificationkit.router.a aVarA = in.swiggy.android.notificationkit.router.b.a(this.f60406c);
        String str2 = this.f60406c;
        if (str2 == null) {
            str2 = "live_updates_channel";
        }
        Context context = this.b;
        if (aVarA == null || (string = aVarA.b) == null) {
            string = context.getString(in.swiggy.android.notificationkit.g.live_update_channel_name);
            string.getClass();
        } else {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                string = context.getString(in.swiggy.android.notificationkit.g.live_update_channel_name);
                string.getClass();
            }
        }
        if (aVarA == null || (string2 = aVarA.f60438c) == null) {
            string2 = context.getString(in.swiggy.android.notificationkit.g.live_update_channel_description);
            string2.getClass();
        } else {
            if (StringsKt.T(string2)) {
                string2 = null;
            }
            if (string2 == null) {
                string2 = context.getString(in.swiggy.android.notificationkit.g.live_update_channel_description);
                string2.getClass();
            }
        }
        NotificationChannel notificationChannel = new NotificationChannel(str2, string, 4);
        notificationChannel.setDescription(string2);
        notificationChannel.setShowBadge(true);
        notificationChannel.setSound(null, null);
        return notificationChannel;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final String b(String str) {
        String str2 = this.f60406c;
        return str2 == null ? "live_updates_channel" : str2;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final int c(in.swiggy.android.notificationkit.models.d dVar) {
        String str = this.f60406c;
        if (str == null) {
            str = "live_updates_channel";
        }
        return (str.hashCode() * 31) + dVar.f60392a;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:274:0x0734  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v6, types: [kotlin.Result$Failure] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    @Override // in.swiggy.android.notificationkit.pushnotification.c, in.swiggy.android.notificationkit.pushnotification.b
    public final z d(Context context, in.swiggy.android.notificationkit.models.d dVar, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        String string;
        Map mapC;
        ?? failure;
        List list;
        in.swiggy.android.notificationkit.models.b bVar;
        Intent intent;
        in.swiggy.android.notificationkit.models.d dVar2;
        String str;
        Bitmap bitmap;
        List list2;
        String str2;
        String str3;
        Object obj;
        Bitmap bitmap2;
        Integer num;
        int i2;
        String str4;
        z zVar;
        s0 s0Var;
        boolean z;
        boolean z2;
        int i3;
        RemoteViews remoteViews;
        Integer num2;
        String str5;
        int i4;
        Object obj2;
        Integer num3;
        int i5;
        int i6;
        Object obj3;
        String string2;
        Long lS0;
        f fVar = this;
        String str6 = dVar.f60394d;
        context.getClass();
        pendingIntent.getClass();
        Intent intent2 = dVar.b;
        Bundle extras = intent2.getExtras();
        if (extras == null || (string = extras.getString("category")) == null) {
            string = "live-notification";
        } else {
            if (StringsKt.T(string)) {
                string = null;
            }
            if (string == null) {
                string = "live-notification";
            }
        }
        String str7 = string;
        String str8 = dVar.f60393c;
        int i7 = dVar.f60392a;
        Bundle extras2 = intent2.getExtras();
        in.swiggy.android.notificationkit.models.c cVarH = in.swiggy.android.widgetlist.menufooter.di.a.H(extras2 != null ? extras2.getString("metaInfo") : null);
        String str9 = cVarH.f60389i;
        String str10 = cVarH.f60388h;
        boolean z3 = cVarH.f60387g;
        Integer num4 = cVarH.f60386f;
        Integer num5 = cVarH.f60385e;
        Bundle extras3 = intent2.getExtras();
        if (extras3 == null) {
            mapC = p0.c();
        } else {
            Set<String> setKeySet = extras3.keySet();
            setKeySet.getClass();
            Set<String> set = setKeySet;
            int iA = o0.a(b0.q(set, 10));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj4 : set) {
                linkedHashMap.put(obj4, extras3.getString((String) obj4));
            }
            mapC = linkedHashMap;
        }
        Object obj5 = mapC.get("cta_list");
        String str11 = (String) obj5;
        if (str11 == null || StringsKt.T(str11)) {
            obj5 = null;
        }
        String str12 = (String) obj5;
        if (str12 != null) {
            try {
                kotlin.k kVar = Result.b;
                Type type = in.swiggy.android.notificationkit.processors.a.f60401a;
                Iterable iterable = (List) kotlin.jvm.internal.m.t().b(str12, in.swiggy.android.notificationkit.processors.a.f60401a);
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                ArrayList arrayListS = CollectionsKt.S(iterable);
                failure = new ArrayList();
                for (Iterator it = arrayListS.iterator(); it.hasNext(); it = it) {
                    AutoPayCTA autoPayCTA = (AutoPayCTA) it.next();
                    String text = autoPayCTA.getText();
                    String str13 = (text == null || StringsKt.T(text)) ? null : text;
                    if (str13 != null) {
                        String landingActivity = autoPayCTA.getLandingActivity();
                        if (landingActivity == null || StringsKt.T(landingActivity)) {
                            landingActivity = null;
                        }
                        if (landingActivity == null) {
                            bVar = null;
                        } else {
                            String upperCase = landingActivity.toUpperCase(Locale.ROOT);
                            upperCase.getClass();
                            String strReplace = upperCase.replace('-', '_');
                            strReplace.getClass();
                            bVar = new in.swiggy.android.notificationkit.models.b(6, str13, null, null, strReplace, landingActivity);
                        }
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        failure.add(bVar);
                    }
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            EmptyList emptyList = EmptyList.f87280a;
            kotlin.k kVar3 = Result.b;
            boolean z4 = failure instanceof Result.Failure;
            ?? r2 = failure;
            if (z4) {
                r2 = emptyList;
            }
            list = (List) r2;
        } else {
            list = null;
        }
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list3 = list;
        if (list3.isEmpty()) {
            list3 = cVarH.f60391k;
        }
        List list4 = list3;
        z zVarD = super.d(context, dVar, pendingIntent, pendingIntent2);
        zVarD.j(2, true);
        zVarD.e(false);
        zVarD.f9698k = false;
        String str14 = str10;
        zVarD.j(8, !cVarH.f60383c);
        zVarD.t = "status";
        zVarD.q = androidx.camera.camera2.internal.l.i(i7, "live_update_");
        in.swiggy.android.notificationkit.router.b.a(fVar.f60406c);
        Integer numO = fVar.o(cVarH);
        if (numO != null) {
            zVarD.v = numO.intValue();
        }
        Bundle extras4 = intent2.getExtras();
        if (extras4 != null && (string2 = extras4.getString("ttl")) != null && (lS0 = StringsKt.s0(10, string2)) != null) {
            if (lS0.longValue() <= 0) {
                lS0 = null;
            }
            if (lS0 != null) {
                zVarD.A = lS0.longValue();
            }
        }
        String str15 = "dm_live_notifications";
        String str16 = "start";
        if (Build.VERSION.SDK_INT >= 36) {
            String str17 = str7;
            zVarD.c().putBoolean("android.requestPromotedOngoing", true);
            if (!list4.isEmpty()) {
                Iterator it2 = list4.iterator();
                int i8 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i9 = i8 + 1;
                    if (i8 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.notificationkit.models.b bVar2 = (in.swiggy.android.notificationkit.models.b) next;
                    String str18 = fVar.f60406c;
                    if (str18 == null) {
                        str18 = "live_updates_channel";
                    }
                    int iHashCode = (((str18.hashCode() * 31) + i7) * 31) + i8;
                    int i10 = i7;
                    String str19 = bVar2.f60379d;
                    in.swiggy.android.notificationkit.models.c cVar = cVarH;
                    String str20 = bVar2.b;
                    String str21 = str15;
                    String strP = p(dVar);
                    Integer num6 = num4;
                    String str22 = bVar2.f60380e;
                    Integer num7 = num5;
                    boolean z5 = bVar2.f60381f;
                    String str23 = str17;
                    zVarD.b.add(new androidx.camera.camera2.interop.c(null, bVar2.f60377a, fVar.j(context, dVar, str23, str19, str20, iHashCode, null, strP, str22, z5, z5), new Bundle()).a());
                    it2 = it2;
                    str15 = str21;
                    i7 = i10;
                    i8 = i9;
                    intent2 = intent2;
                    cVarH = cVar;
                    num4 = num6;
                    num5 = num7;
                    z3 = z3;
                    str9 = str9;
                    str14 = str14;
                    str16 = str16;
                    str17 = str23;
                    str8 = str8;
                    str6 = str6;
                }
            }
            dVar2 = dVar;
            String str24 = str9;
            String str25 = str16;
            Integer num8 = num4;
            Integer num9 = num5;
            boolean z6 = z3;
            String str26 = str6;
            String str27 = str8;
            String str28 = str14;
            str4 = str17;
            in.swiggy.android.notificationkit.models.c cVar2 = cVarH;
            intent = intent2;
            String str29 = str15;
            String string3 = StringsKt.u0(str26).toString();
            zVarD.i(str27);
            if (!StringsKt.T(string3)) {
                zVarD.h(string3);
                if (Intrinsics.e(fVar.f60406c, str29)) {
                    x xVar = new x(false);
                    xVar.b = z.d(str27);
                    xVar.f9683f = z.d(string3);
                    zVarD.p(xVar);
                }
            }
            Bitmap bitmapN = n(context, dVar);
            if (bitmapN != null) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.notification_large_icon_width);
                int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.notification_large_icon_height);
                if (bitmapN.getWidth() > dimensionPixelSize || bitmapN.getHeight() > dimensionPixelSize2) {
                    float fMin = Math.min(dimensionPixelSize / bitmapN.getWidth(), dimensionPixelSize2 / bitmapN.getHeight());
                    int width = (int) (bitmapN.getWidth() * fMin);
                    if (width < 1) {
                        width = 1;
                    }
                    int height = (int) (bitmapN.getHeight() * fMin);
                    if (height < 1) {
                        height = 1;
                    }
                    bitmapN = Bitmap.createScaledBitmap(bitmapN, width, height, true);
                    bitmapN.getClass();
                }
                zVarD.k(bitmapN);
            } else {
                zVarD.f9695h = null;
            }
            String str30 = cVar2.f60382a;
            if (str30 != null && !StringsKt.T(str30)) {
                zVarD.c().putString("android.shortCriticalText", str30);
            }
            Integer numO2 = fVar.o(cVar2);
            r0 r0Var = new r0();
            if (z6) {
                r0Var.f9659h = true;
            } else {
                if (num9 != null && num8 != null && num8.intValue() > 0) {
                    q0 q0Var = new q0(num8.intValue());
                    if (numO2 != null) {
                        q0Var.f9653c = numO2.intValue();
                    }
                    r0Var.f9658g = r.d(num9.intValue(), 0, num8.intValue());
                    List<q0> listC = kotlin.collections.z.c(q0Var);
                    if (r0Var.f9656e == null) {
                        r0Var.f9656e = new ArrayList();
                    }
                    r0Var.f9656e.clear();
                    for (q0 q0Var2 : listC) {
                        if (r0Var.f9656e == null) {
                            r0Var.f9656e = new ArrayList();
                        }
                        if (q0Var2.f9652a > 0) {
                            r0Var.f9656e.add(q0Var2);
                        }
                    }
                    IconCompat iconCompatL = fVar.l(context, dVar2, "tracker", cVar2.f60390j);
                    if (iconCompatL != null) {
                        r0Var.f9661j = iconCompatL;
                    }
                }
                zVar = zVarD;
                z = true;
                s0Var = null;
                z2 = false;
            }
            IconCompat iconCompatL2 = fVar.l(context, dVar2, str25, str28);
            if (iconCompatL2 != null) {
                r0Var.f9662k = iconCompatL2;
            }
            IconCompat iconCompatL3 = fVar.l(context, dVar2, "end", str24);
            if (iconCompatL3 != null) {
                r0Var.f9663l = iconCompatL3;
            }
            zVarD.p(r0Var);
            zVar = zVarD;
            z = true;
            s0Var = null;
            z2 = false;
        } else {
            intent = intent2;
            Context context2 = context;
            dVar2 = dVar;
            String string4 = StringsKt.u0(str6).toString();
            Integer numO3 = fVar.o(cVarH);
            if (Intrinsics.e(fVar.f60406c, "dm_live_notifications")) {
                Bitmap bitmapN2 = n(context, dVar);
                if (bitmapN2 == null) {
                    str = str7;
                    bitmapN2 = null;
                } else {
                    str = str7;
                    if (bitmapN2.getWidth() > 160 || bitmapN2.getHeight() > 160) {
                        float fMin2 = Math.min(160.0f / bitmapN2.getWidth(), 160.0f / bitmapN2.getHeight());
                        int width2 = (int) (bitmapN2.getWidth() * fMin2);
                        if (width2 < 1) {
                            width2 = 1;
                        }
                        int height2 = (int) (bitmapN2.getHeight() * fMin2);
                        if (height2 < 1) {
                            height2 = 1;
                        }
                        bitmapN2 = Bitmap.createScaledBitmap(bitmapN2, width2, height2, true);
                    }
                }
                bitmap = bitmapN2;
            } else {
                str = str7;
                zVarD = zVarD;
                bitmap = null;
            }
            RemoteViews remoteViews2 = new RemoteViews(context2.getPackageName(), Intrinsics.e(fVar.f60406c, "dm_live_notifications") ? in.swiggy.android.notificationkit.e.live_update_dm : in.swiggy.android.notificationkit.e.live_update_generic);
            remoteViews2.setTextViewText(in.swiggy.android.notificationkit.d.lu_title, str8);
            if (StringsKt.T(string4)) {
                remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_subtitle, 8);
            } else {
                remoteViews2.setTextViewText(in.swiggy.android.notificationkit.d.lu_subtitle, string4);
                remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_subtitle, 0);
            }
            if (Intrinsics.e(fVar.f60406c, "dm_live_notifications")) {
                int i11 = in.swiggy.android.notificationkit.d.lu_hero;
                if (bitmap != null) {
                    remoteViews2.setImageViewBitmap(i11, bitmap);
                    remoteViews2.setViewVisibility(i11, 0);
                } else {
                    remoteViews2.setViewVisibility(i11, 8);
                }
                boolean z7 = (num5 == null || num4 == null || num4.intValue() <= 0) ? false : true;
                if (z3) {
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_progress_row, 8);
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_indeterminate, 0);
                    list2 = list4;
                    num3 = numO3;
                    str2 = string4;
                    str3 = str8;
                    obj = "dm_live_notifications";
                    bitmap2 = bitmap;
                } else if (z7) {
                    num4.getClass();
                    int iIntValue = num4.intValue();
                    num5.getClass();
                    str2 = string4;
                    int iD = r.d(num5.intValue(), 0, iIntValue);
                    bitmap2 = bitmap;
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_indeterminate, 8);
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_progress_row, 0);
                    int i12 = in.swiggy.android.notificationkit.d.lu_bar;
                    int iIntValue2 = numO3 != null ? numO3.intValue() : -229351;
                    str3 = str8;
                    obj = "dm_live_notifications";
                    num3 = numO3;
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(480, 16, Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.getClass();
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    list2 = list4;
                    Paint paint = new Paint(1);
                    paint.setColor(864059520);
                    canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 480.0f, 16.0f), 8.0f, 8.0f, paint);
                    float fC = r.c((iD * 480.0f) / iIntValue, 16.0f, 480.0f);
                    Paint paint2 = new Paint(1);
                    paint2.setColor(iIntValue2);
                    canvas.drawRoundRect(new RectF(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fC, 16.0f), 8.0f, 8.0f, paint2);
                    remoteViews2.setImageViewBitmap(i12, bitmapCreateBitmap);
                    int i13 = in.swiggy.android.notificationkit.d.lu_start_icon;
                    fVar = this;
                    Bitmap bitmapM = fVar.m(context2, dVar2, "start", str14);
                    if (bitmapM != null) {
                        remoteViews2.setImageViewBitmap(i13, bitmapM);
                        i5 = 0;
                        remoteViews2.setViewVisibility(i13, 0);
                        i6 = 8;
                    } else {
                        i5 = 0;
                        i6 = 8;
                        remoteViews2.setViewVisibility(i13, 8);
                    }
                    int i14 = in.swiggy.android.notificationkit.d.lu_end_icon;
                    Bitmap bitmapM2 = fVar.m(context2, dVar2, "end", str9);
                    if (bitmapM2 != null) {
                        remoteViews2.setImageViewBitmap(i14, bitmapM2);
                        remoteViews2.setViewVisibility(i14, i5);
                    } else {
                        remoteViews2.setViewVisibility(i14, i6);
                    }
                } else {
                    list2 = list4;
                    num3 = numO3;
                    str2 = string4;
                    str3 = str8;
                    obj = "dm_live_notifications";
                    bitmap2 = bitmap;
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_progress_row, 8);
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_indeterminate, 8);
                }
                num = num3;
                i2 = 100;
            } else {
                list2 = list4;
                str2 = string4;
                str3 = str8;
                obj = "dm_live_notifications";
                bitmap2 = bitmap;
                boolean z8 = (num5 == null || num4 == null || num4.intValue() <= 0) ? false : true;
                if (z3) {
                    i2 = 100;
                    remoteViews2.setProgressBar(in.swiggy.android.notificationkit.d.lu_bar, 100, 0, true);
                    num = numO3;
                    i(remoteViews2, num);
                    remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_bar, 0);
                } else {
                    num = numO3;
                    i2 = 100;
                    if (z8) {
                        num4.getClass();
                        int iIntValue3 = num4.intValue();
                        num5.getClass();
                        remoteViews2.setProgressBar(in.swiggy.android.notificationkit.d.lu_bar, iIntValue3, r.d(num5.intValue(), 0, iIntValue3), false);
                        i(remoteViews2, num);
                        remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_bar, 0);
                    } else {
                        remoteViews2.setViewVisibility(in.swiggy.android.notificationkit.d.lu_bar, 8);
                    }
                }
            }
            int i15 = 0;
            int i16 = 2;
            int i17 = 0;
            while (i15 < i16) {
                int i18 = f60405d[i15];
                int i19 = i17 + 1;
                List list5 = list2;
                in.swiggy.android.notificationkit.models.b bVar3 = (in.swiggy.android.notificationkit.models.b) CollectionsKt.W(i17, list5);
                if (bVar3 == null) {
                    remoteViews2.setViewVisibility(i18, 8);
                    num2 = num;
                    i3 = i16;
                    remoteViews = remoteViews2;
                    str5 = str;
                    obj2 = obj;
                    i4 = i2;
                } else {
                    String str31 = bVar3.f60377a;
                    String str32 = fVar.f60406c;
                    if (str32 == null) {
                        str32 = "live_updates_channel";
                    }
                    int iHashCode2 = (((str32.hashCode() * 31) + i7) * 31) + i17;
                    int i20 = i2;
                    String str33 = bVar3.f60379d;
                    int i21 = i16;
                    String str34 = bVar3.b;
                    String strP2 = p(dVar2);
                    String str35 = bVar3.f60380e;
                    boolean z9 = bVar3.f60381f;
                    i3 = i21;
                    remoteViews = remoteViews2;
                    num2 = num;
                    str5 = str;
                    i4 = i20;
                    PendingIntent pendingIntentJ = fVar.j(context2, dVar2, str5, str33, str34, iHashCode2, null, strP2, str35, z9, z9);
                    remoteViews.setTextViewText(i18, str31);
                    obj2 = obj;
                    if (!Intrinsics.e(fVar.f60406c, obj2) && num2 != null) {
                        remoteViews.setTextColor(i18, num2.intValue());
                    }
                    remoteViews.setOnClickPendingIntent(i18, pendingIntentJ);
                    remoteViews.setViewVisibility(i18, 0);
                }
                str2 = str2;
                remoteViews2 = remoteViews;
                i15++;
                str = str5;
                obj = obj2;
                i2 = i4;
                i17 = i19;
                list2 = list5;
                num = num2;
                i16 = i3;
                context2 = context;
            }
            int i22 = i2;
            RemoteViews remoteViews3 = remoteViews2;
            str4 = str;
            zVar = zVarD;
            String str36 = str2;
            zVar.i(str3);
            if (!StringsKt.T(str36)) {
                zVar.h(str36);
            }
            if (bitmap2 != null) {
                zVar.k(bitmap2);
                s0Var = null;
            } else {
                s0Var = null;
                zVar.f9695h = null;
            }
            zVar.p(s0Var);
            if (z3) {
                zVar.n = i22;
                z2 = false;
                zVar.o = 0;
                z = true;
                zVar.p = true;
            } else {
                z = true;
                z2 = false;
                if (num5 != null && num4 != null && num4.intValue() > 0) {
                    int iIntValue4 = num4.intValue();
                    int iD2 = r.d(num5.intValue(), 0, num4.intValue());
                    zVar.n = iIntValue4;
                    zVar.o = iD2;
                    zVar.p = false;
                }
            }
            zVar.y = remoteViews3;
        }
        Intent intent3 = intent;
        String stringExtra = intent3.getStringExtra("landingActivity");
        String stringExtra2 = intent3.getStringExtra("landing_activity");
        if (stringExtra != null) {
            boolean zT = StringsKt.T(stringExtra);
            obj3 = stringExtra;
            if (zT) {
                obj3 = s0Var;
            }
        } else {
            obj3 = s0Var;
        }
        if (obj3 == null) {
            obj3 = (stringExtra2 == null || StringsKt.T(stringExtra2)) ? s0Var : stringExtra2;
        }
        boolean z10 = obj3 != null ? z : z2;
        String dataString = intent3.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        z zVar2 = zVar;
        zVar2.f9694g = fVar.j(context, dVar2, str4, "CONTENT", dataString, fVar.c(dVar2), "widget", p(dVar2), null, z10, false);
        return zVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    @Override // in.swiggy.android.notificationkit.pushnotification.b
    public final void f(Context context, in.swiggy.android.notificationkit.models.d dVar) {
        String str;
        Object failure;
        String string;
        context.getClass();
        Bundle extras = dVar.b.getExtras();
        this.f60406c = extras != null ? extras.getString("channel_id") : null;
        Bundle extras2 = dVar.b.getExtras();
        if (extras2 == null || (string = extras2.getString("category")) == null) {
            str = "live-notification";
        } else {
            str = StringsKt.T(string) ? null : string;
            if (str == null) {
                str = "live-notification";
            }
        }
        String str2 = str;
        try {
            kotlin.k kVar = Result.b;
            super.f(context, dVar);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        String str3 = this.f60406c;
        if (str3 == null) {
            str3 = "live_updates_channel";
        }
        String str4 = str3;
        if (failure instanceof Result.Failure) {
            Throwable thA = Result.a(failure);
            if (thA == null) {
                thA = new Exception("notify() failed");
            }
            w.l("LiveUpdatePN", thA);
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            com.bumptech.glide.d.H(applicationContext, new l(str2, str4, dVar.f60392a, LiveUpdateTracker$SkipReason.RENDER_FAILED));
            return;
        }
        in.swiggy.android.notificationkit.utils.e eVar = in.swiggy.android.notificationkit.utils.e.f60449a;
        int i2 = dVar.f60392a;
        synchronized (eVar) {
            try {
                SharedPreferences sharedPreferencesB = in.swiggy.android.notificationkit.utils.e.b(context);
                sharedPreferencesB.getClass();
                LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(in.swiggy.android.notificationkit.utils.e.c(sharedPreferencesB));
                if (linkedHashSetH0.add(Integer.valueOf(i2))) {
                    SharedPreferences.Editor editorEdit = sharedPreferencesB.edit();
                    ArrayList arrayList = new ArrayList(b0.q(linkedHashSetH0, 10));
                    Iterator it = linkedHashSetH0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                    }
                    editorEdit.putStringSet("tracked_notification_ids", CollectionsKt.I0(arrayList)).apply();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        com.bumptech.glide.d.H(applicationContext2, new j(str2, str4, dVar.f60392a, dVar.f60393c, p(dVar)));
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.c
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.notificationkit.pushnotification.c
    public final long h() {
        return System.currentTimeMillis();
    }

    public final PendingIntent j(Context context, in.swiggy.android.notificationkit.models.d dVar, String str, String str2, String str3, int i2, String str4, String str5, String str6, boolean z, boolean z2) {
        Object failure;
        in.swiggy.android.notificationkit.router.a aVarA = in.swiggy.android.notificationkit.router.b.a(this.f60406c);
        Intent intent = new Intent(dVar.b);
        intent.setAction("android.intent.action.VIEW");
        String stringExtra = intent.getStringExtra("landingActivity");
        String stringExtra2 = intent.getStringExtra("landing_activity");
        Uri uri = null;
        if (stringExtra == null || StringsKt.T(stringExtra)) {
            stringExtra = null;
        }
        if (stringExtra == null) {
            if (stringExtra2 == null || StringsKt.T(stringExtra2)) {
                stringExtra2 = null;
            }
            stringExtra = stringExtra2;
        }
        if (!z) {
            stringExtra = null;
        }
        String str7 = (str6 == null || StringsKt.T(str6)) ? null : str6;
        if (str7 == null) {
            if (stringExtra == null || StringsKt.T(stringExtra)) {
                stringExtra = null;
            }
            str7 = stringExtra;
        }
        String str8 = (str7 != null || z) ? null : str3;
        if (str7 != null) {
            intent.putExtra("landingActivity", str7);
            intent.putExtra("landing_activity", str7).getClass();
        } else {
            intent.removeExtra("landingActivity");
            intent.removeExtra("landing_activity");
        }
        if (z2) {
            if (str.equals("pay-on-delivery")) {
                intent.putExtra("fromAutoPay", true);
            } else if (str.equals(ImItemTransformer.CBCC_CASHBACK)) {
                intent.putExtra("fromCashback", true);
            }
        }
        if (str8 != null) {
            try {
                kotlin.k kVar = Result.b;
                failure = Uri.parse(str8);
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            uri = (Uri) (failure instanceof Result.Failure ? null : failure);
        }
        intent.setData(uri);
        intent.putExtra("live_category", str);
        intent.putExtra("action_key", str2);
        intent.putExtra("deeplink", str3);
        intent.putExtra("live_update_id", dVar.f60392a);
        intent.putExtra("live_object_value", str4);
        intent.putExtra("live_widget_variant", str5);
        intent.putExtra("live_update_channel_id", this.f60406c);
        if (aVarA != null) {
            intent.setComponent(aVarA.f60437a);
        }
        intent.addFlags(403177472);
        PendingIntent activity = PendingIntent.getActivity(context, i2, intent, 201326592);
        activity.getClass();
        return activity;
    }

    public final e k() {
        return in.swiggy.android.notificationkit.router.b.a(this.f60406c) != null ? in.swiggy.android.dodigitalmenu.liveupdate.b.b : new in.swiggy.android.docamerapaybill.fragments.a(28);
    }

    public final IconCompat l(Context context, in.swiggy.android.notificationkit.models.d dVar, String str, String str2) {
        Bitmap bitmap;
        if (str2 != null && !StringsKt.T(str2)) {
            if (kotlin.text.x.x(str2, "http", true)) {
                Map map = dVar.f60399i;
                if (map != null && (bitmap = (Bitmap) map.get(str)) != null) {
                    return IconCompat.d(bitmap);
                }
            } else if (!StringsKt.T(str2)) {
                int iResolve = k().resolve(str2);
                Integer numValueOf = Integer.valueOf(iResolve);
                if (iResolve == 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    PorterDuff.Mode mode = IconCompat.f9755k;
                    context.getClass();
                    return IconCompat.e(context.getResources(), context.getPackageName(), iIntValue);
                }
            }
        }
        return null;
    }

    public final Bitmap m(Context context, in.swiggy.android.notificationkit.models.d dVar, String str, String str2) {
        Drawable drawable;
        if (str2 != null && !StringsKt.T(str2)) {
            if (kotlin.text.x.x(str2, "http", true)) {
                Map map = dVar.f60399i;
                if (map != null) {
                    return (Bitmap) map.get(str);
                }
            } else {
                int iResolve = k().resolve(str2);
                Integer numValueOf = Integer.valueOf(iResolve);
                if (iResolve == 0) {
                    numValueOf = null;
                }
                if (numValueOf != null && (drawable = context.getDrawable(numValueOf.intValue())) != null) {
                    in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                    return in.swiggy.android.commons.utils.imageutil.g.c(drawable);
                }
            }
        }
        return null;
    }

    public final Bitmap n(Context context, in.swiggy.android.notificationkit.models.d dVar) {
        Object failure;
        Drawable drawable;
        if (dVar.f60400j) {
            Bitmap bitmap = dVar.f60395e;
            if (bitmap != null) {
                return bitmap;
            }
            Bundle extras = dVar.b.getExtras();
            String string = extras != null ? extras.getString("metaInfo") : null;
            try {
                kotlin.k kVar = Result.b;
                if (string == null || (failure = new JSONObject(string).optString("heroImage", "hero")) == null) {
                    failure = "hero";
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                failure = new Result.Failure(th);
            }
            int iResolve = k().resolve((String) (failure instanceof Result.Failure ? "hero" : failure));
            if (iResolve == 0 || (drawable = context.getDrawable(iResolve)) == null) {
                return null;
            }
            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
            return in.swiggy.android.commons.utils.imageutil.g.c(drawable);
        }
        return null;
    }

    public final Integer o(in.swiggy.android.notificationkit.models.c cVar) {
        String str = cVar.b;
        if (str == null) {
            str = in.swiggy.android.notificationkit.router.b.a(this.f60406c) != null ? "#FC8019" : null;
            if (str == null) {
                return null;
            }
        }
        try {
            return Integer.valueOf(Color.parseColor(str));
        } catch (Exception e2) {
            w.l("LiveUpdatePN", e2);
            return null;
        }
    }
}

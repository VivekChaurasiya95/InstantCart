package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Pair;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.RemoteViews;
import com.google.android.gms.internal.measurement.zzow;
import com.google.android.gms.internal.measurement.zzpc;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzpv;
import com.google.android.gms.internal.measurement.zzqb;
import com.google.android.gms.internal.measurement.zzqh;
import com.google.android.gms.internal.measurement.zzqt;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.android.material.tabs.TabLayout;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.pushbase.internal.MoEPushWorker;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.activities.QuickOverlayActivity;
import in.swiggy.android.categoryTab.TopNavigationTabBarV2;
import in.swiggy.android.imPdp.deeplink.NativePDPProcessor;
import in.swiggy.android.instamart_overlay_kit.util.PDPType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public /* synthetic */ class x implements z, com.google.android.material.transition.platform.a, com.google.android.material.transition.platform.c, com.google.android.play.integrity.internal.x, com.google.android.play.core.splitinstall.internal.f, com.nimbusds.jose.shaded.json.h, com.nimbusds.jose.shaded.json.g, rx.e, rx.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21705a;

    public /* synthetic */ x(int i2) {
        this.f21705a = i2;
    }

    public static final int j(float f2, int i2) {
        int i3 = TopNavigationTabBarV2.B;
        return Color.argb((int) (f2 * 255.0f), Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    public static final boolean m(String str) {
        int i2 = TopNavigationTabBarV2.B;
        return (str.length() == 0 || str.equalsIgnoreCase("#00000000")) ? false : true;
    }

    public static RectF o(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        if (tabLayout.A || !(view instanceof com.google.android.material.tabs.k)) {
            return new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
        com.google.android.material.tabs.k kVar = (com.google.android.material.tabs.k) view;
        int contentWidth = kVar.getContentWidth();
        int contentHeight = kVar.getContentHeight();
        int iP = (int) com.facebook.appevents.c.p(kVar.getContext(), 24);
        if (contentWidth < iP) {
            contentWidth = iP;
        }
        int right = (kVar.getRight() + kVar.getLeft()) / 2;
        int bottom = (kVar.getBottom() + kVar.getTop()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(right - i2, bottom - (contentHeight / 2), i2 + right, (right / 2) + bottom);
    }

    public static com.moengage.campaigns.core.internal.repository.entity.ulink.a p(Cursor cursor) {
        int i2 = cursor.getInt(0);
        String string = cursor.getString(1);
        string.getClass();
        long j2 = cursor.getLong(2);
        String string2 = cursor.getString(3);
        string2.getClass();
        String string3 = cursor.getString(4);
        string3.getClass();
        return new com.moengage.campaigns.core.internal.repository.entity.ulink.a(i2, j2, string, string2, string3);
    }

    public static void q(Activity activity, ProductCardWidgetDataModel productCardWidgetDataModel, String str, List list) {
        activity.getClass();
        list.getClass();
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
        PDPLaunchType pDPLaunchType = (hVar2.b && hVar2.f31892a.f31890e.f31898a) ? PDPLaunchType.FULL_SCREEN : (Build.VERSION.SDK_INT == 33 || list.isEmpty()) ? PDPLaunchType.HALFCARD : PDPLaunchType.HALFCARD_WITH_TRANSITION;
        List<in.swiggy.android.mndutils.model.j> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (in.swiggy.android.mndutils.model.j jVar : list2) {
            arrayList.add(Pair.create(jVar.b, jVar.f57218a));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        Intent intent = new Intent(activity, (Class<?>) QuickOverlayActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("KEY_GIFTING_ITEM", in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.g(new kotlin.Pair("type", productCardWidgetDataModel.getTypeName()), new kotlin.Pair("data", productCardWidgetDataModel))));
        if (str != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", str);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_LAUNCH_TYPE", pDPLaunchType.name());
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_PDP_TYPE", "GIFTING");
        intent.putExtras(bundle);
        if (pDPLaunchType == PDPLaunchType.HALFCARD_WITH_TRANSITION) {
            activity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(activity, (Pair[]) Arrays.copyOf(pairArr, pairArr.length)).toBundle());
        } else {
            activity.startActivity(intent);
        }
    }

    public static void t(Activity activity, IMProductWithAnalytics iMProductWithAnalytics, String str, ArrayList arrayList, HashMap map, List list) {
        int i2 = QuickOverlayActivity.L;
        activity.getClass();
        list.getClass();
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        com.swiggy.gandalf.widgets.v2.h.A("-", NativePDPProcessor.PERF_SCREEN_NAME_PDP);
        in.swiggy.android.commons.liteListing.h hVar = in.swiggy.android.commons.liteListing.g.f31891a;
        in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
        PDPLaunchType pDPLaunchType = ((hVar2.b && hVar2.f31892a.f31890e.f31898a) || Build.VERSION.SDK_INT == 33) ? PDPLaunchType.FULL_SCREEN : !list.isEmpty() ? PDPLaunchType.HALFCARD_WITH_TRANSITION : PDPLaunchType.HALFCARD;
        List<in.swiggy.android.mndutils.model.j> list2 = list;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (in.swiggy.android.mndutils.model.j jVar : list2) {
            arrayList2.add(Pair.create(jVar.b, jVar.f57218a));
        }
        Pair[] pairArr = (Pair[]) arrayList2.toArray(new Pair[0]);
        Intent intent = new Intent(activity, (Class<?>) QuickOverlayActivity.class);
        Bundle bundle = new Bundle();
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_ITEM", iMProductWithAnalytics);
        if (map != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentWidgetData", map);
        }
        if (arrayList != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "parentData", arrayList);
        }
        if (str != null) {
            in.swiggy.android.instamart_widgets.di.a.F(bundle, "product_id", str);
        }
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_LAUNCH_TYPE", pDPLaunchType.name());
        in.swiggy.android.instamart_widgets.di.a.F(bundle, "KEY_PDP_TYPE", PDPType.INSTAMART);
        intent.putExtras(bundle);
        if (pDPLaunchType == PDPLaunchType.HALFCARD_WITH_TRANSITION) {
            activity.startActivity(intent, ActivityOptions.makeSceneTransitionAnimation(activity, (Pair[]) Arrays.copyOf(pairArr, pairArr.length)).toBundle());
        } else {
            activity.startActivity(intent);
        }
    }

    public static ContentValues u(com.moengage.campaigns.core.internal.repository.entity.ulink.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("campaign_info", aVar.b);
        contentValues.put("event_timestamp", Long.valueOf(aVar.f23902c));
        contentValues.put("debug_meta", aVar.f23903d);
        contentValues.put("meta", aVar.f23904e);
        return contentValues;
    }

    public static void v(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar) throws JSONException {
        context.getClass();
        bVar.getClass();
        Intent intent = new Intent(context, (Class<?>) MoEPushWorker.class);
        intent.putExtras((Bundle) bVar.f24696a.f24754c);
        String str = aVar.b;
        str.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("templateName", str);
        jSONObject.put("cardId", -1);
        jSONObject.put("widgetId", -1);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        intent.putExtra("moe_template_meta", string);
        intent.setAction("ACTION_NOTIFICATION_CLEARED");
        bVar.b.C.deleteIntent = com.moengage.core.internal.utils.d.i(context, com.moengage.core.internal.utils.d.n() | GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE, intent);
    }

    @Override // com.google.android.material.transition.platform.c
    public boolean a(androidx.core.content.res.a aVar) {
        return aVar.f9712c > aVar.f9714e;
    }

    @Override // com.google.android.material.transition.platform.c
    public void b(RectF rectF, float f2, androidx.core.content.res.a aVar) {
        float fAbs = (Math.abs(aVar.f9714e - aVar.f9712c) / 2.0f) * f2;
        rectF.left += fAbs;
        rectF.right -= fAbs;
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public boolean c(ClassLoader classLoader, File file, File file2, boolean z) {
        return com.google.android.play.core.splitinstall.internal.o.m(classLoader, file, file2, z, new v(false, 18), "zip", new x(17));
    }

    @Override // com.nimbusds.jose.shaded.json.g
    public boolean e(String str) {
        return true;
    }

    @Override // rx.b
    public void f(rx.j jVar) {
        try {
            com.wibmo.threeds2.sdk.ui.a.w.e();
        } catch (Throwable th) {
            try {
                LogInstrumentation.e("wibmo.3dssdk.CllNative", "Error: " + th, th);
                jVar.onError(th);
            } finally {
                jVar.d();
            }
        }
    }

    @Override // com.google.android.play.integrity.internal.x
    public Object g(IBinder iBinder) {
        int i2 = com.google.android.play.integrity.internal.o.f22891a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        return iInterfaceQueryLocalInterface instanceof com.google.android.play.integrity.internal.p ? (com.google.android.play.integrity.internal.p) iInterfaceQueryLocalInterface : new com.google.android.play.integrity.internal.n(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    @Override // com.google.android.play.core.splitinstall.internal.f
    public void h(ClassLoader classLoader, HashSet hashSet) {
        in.swiggy.android.widget.rxcards.viewmodels.rdg.h.P(classLoader, hashSet, new w(18));
    }

    @Override // com.nimbusds.jose.shaded.json.h
    public void i(StringBuilder sb, String str) {
        try {
            int length = str.length();
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == '\f') {
                    sb.append("\\f");
                } else if (cCharAt == '\r') {
                    sb.append("\\r");
                } else if (cCharAt == '\"') {
                    sb.append("\\\"");
                } else if (cCharAt != '\\') {
                    switch (cCharAt) {
                        case '\b':
                            sb.append("\\b");
                            break;
                        case '\t':
                            sb.append("\\t");
                            break;
                        case '\n':
                            sb.append("\\n");
                            break;
                        default:
                            if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                                sb.append(cCharAt);
                            } else {
                                sb.append("\\u");
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\f') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> '\b') & 15));
                                sb.append("0123456789ABCDEF".charAt((cCharAt >> 4) & 15));
                                sb.append("0123456789ABCDEF".charAt(cCharAt & 15));
                            }
                            break;
                    }
                } else {
                    sb.append("\\\\");
                }
            }
        } catch (IOException unused) {
            kotlinx.io.a.s("Impossible Exeption");
        }
    }

    @Override // com.google.android.material.transition.platform.a
    public com.google.android.exoplayer2.metadata.id3.a k(float f2, float f3, float f4) {
        return new com.google.android.exoplayer2.metadata.id3.a(com.google.android.material.transition.platform.h.g(f3, f4, f2, 255, 0), com.google.android.material.transition.platform.h.g(f3, f4, f2, 0, 255), false);
    }

    @Override // com.google.android.material.transition.platform.c
    public androidx.core.content.res.a l(float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9 = com.google.android.material.transition.platform.h.f(f6, f8, f3, f4, f2, true);
        float f10 = f9 / f6;
        float f11 = f9 / f8;
        return new androidx.core.content.res.a(f10, f11, f5 * f10, f9, f7 * f11, f9);
    }

    public boolean n(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, com.moengage.core.internal.model.t tVar) {
        int i2;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.builder.j(this, aVar, 1), 7);
            RemoteViews remoteViews = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l() ? new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_text_decorated_style) : new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_text, com.moengage.richnotification.c.moe_rich_push_stylized_basic_big_text_big_layout, tVar));
            com.moengage.richnotification.internal.builder.k kVar = new com.moengage.richnotification.internal.builder.k(tVar);
            io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f11313f;
            com.moengage.richnotification.internal.builder.k.j(cVar != null ? (com.moengage.richnotification.internal.models.i) cVar.f85983c : null, remoteViews, com.moengage.richnotification.b.expandedRootView);
            int i3 = com.moengage.richnotification.b.message;
            boolean zL = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
            com.moengage.pushbase.model.d dVar = bVar.f24696a;
            boolean zA = androidx.appcompat.app.d0.A(dVar, tVar);
            if (zL) {
                i2 = !zA ? 11 : 9;
            } else {
                i2 = 13;
            }
            remoteViews.setInt(i3, "setMaxLines", i2);
            if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                kVar.e(remoteViews, com.moengage.richnotification.b.expandedRootView, aVar, bVar);
                if (androidx.appcompat.app.d0.A(dVar, tVar)) {
                    com.moengage.richnotification.internal.builder.k.o(kVar, remoteViews, (androidx.camera.camera2.internal.compat.workaround.b) aVar.f11317j);
                }
            } else {
                kVar.p(context, remoteViews, aVar, bVar);
            }
            com.moengage.richnotification.internal.builder.k.n(remoteViews, (com.moengage.pushbase.model.e) aVar.f11311d, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.p(context), (com.moengage.richnotification.internal.models.g) aVar.f11316i);
            kVar.i(remoteViews, aVar, dVar);
            if (androidx.appcompat.app.d0.A(dVar, tVar)) {
                com.moengage.richnotification.internal.builder.k.c(remoteViews, context, bVar);
            }
            com.moengage.richnotification.internal.builder.k.f(context, remoteViews, com.moengage.richnotification.b.expandedRootView, aVar, bVar);
            bVar.b.y = remoteViews;
            return true;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.richnotification.internal.builder.i(this, 5), 4);
            return false;
        }
    }

    public void r(TabLayout tabLayout, View view, View view2, float f2, Drawable drawable) {
        RectF rectFO = o(tabLayout, view);
        RectF rectFO2 = o(tabLayout, view2);
        int i2 = (int) rectFO.left;
        int i3 = (int) rectFO2.left;
        LinearInterpolator linearInterpolator = com.google.android.material.animation.a.f21828a;
        int iRound = Math.round((i3 - i2) * f2) + i2;
        int i4 = drawable.getBounds().top;
        int i5 = (int) rectFO.right;
        drawable.setBounds(iRound, i4, Math.round(f2 * (((int) rectFO2.right) - i5)) + i5, drawable.getBounds().bottom);
    }

    public void s(boolean z, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, com.moengage.core.internal.model.t tVar, com.moengage.richnotification.internal.models.j jVar) {
        int i2;
        int i3;
        if (z) {
            bVar.getClass();
            Bundle bundle = (Bundle) bVar.f24696a.f24754c;
            jVar.f24836h = bundle.getBoolean("moe_re_notify") ? bundle.getInt("timerAlarmId") : com.moengage.core.internal.utils.d.n();
            io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f11313f;
            if (Intrinsics.e(cVar != null ? (String) cVar.b : null, "timerWithProgressbar")) {
                jVar.f24837i = bundle.getBoolean("moe_re_notify") ? bundle.getInt("progressAlarmId") : com.moengage.core.internal.utils.d.n();
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.k(this, jVar), 7);
            }
            bundle.putInt("timerAlarmId", jVar.f24836h);
            bundle.putInt("progressAlarmId", jVar.f24837i);
            tVar.getClass();
            if (aVar instanceof com.moengage.richnotification.internal.models.m) {
                tVar.a().getClass();
                io.ktor.client.plugins.api.c cVar2 = (io.ktor.client.plugins.api.c) aVar.f11313f;
                String str = cVar2 != null ? (String) cVar2.b : null;
                androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar.f11314g;
                String str2 = dVar != null ? (String) dVar.f896c : null;
                if (str == null || str2 == null) {
                    return;
                }
                if ((str.equals("timerWithProgressbar") || str2.equals("timerWithProgressbar")) && jVar.f24830a > -1) {
                    if (bundle.getBoolean("moe_re_notify") && !bundle.getString("moe_n_r_s", "").equals("moe_source_r_l_s")) {
                        long j2 = bundle.getInt("progress_update_interval");
                        int i4 = bundle.getInt("progress_increment_value");
                        int i5 = bundle.getInt("current_progress_value");
                        int i6 = bundle.getInt("max_progress_updates_count");
                        int i7 = bundle.getInt("current_progress_updates_count");
                        jVar.f24831c = j2;
                        jVar.f24832d = i4;
                        jVar.f24833e = i5;
                        jVar.f24834f = i6;
                        jVar.f24835g = i7;
                        return;
                    }
                    long j3 = jVar.b.b;
                    long j4 = j3 - (jVar.f24830a / 1000);
                    if (j3 < 900 || j3 > 1800) {
                        if (j3 <= 1800 || j3 > 43200) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(2), 7);
                            i2 = -1;
                        } else {
                            i2 = 25;
                            i3 = 4;
                        }
                        if (i2 != -1 && i3 != -1) {
                            long j5 = j3 / ((long) i2);
                            int i8 = (int) ((j4 / j5) * ((long) i3));
                            jVar.f24831c = j5 * 1000;
                            jVar.f24832d = i3;
                            jVar.f24833e = i8;
                            jVar.f24834f = i2;
                            jVar.f24835g = i8 / i2;
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.k(jVar, 2), 7);
                        bundle.remove("moe_n_r_s");
                    }
                    i2 = 10;
                    i3 = i2;
                    if (i2 != -1) {
                        long j6 = j3 / ((long) i2);
                        int i9 = (int) ((j4 / j6) * ((long) i3));
                        jVar.f24831c = j6 * 1000;
                        jVar.f24832d = i3;
                        jVar.f24833e = i9;
                        jVar.f24834f = i2;
                        jVar.f24835g = i9 / i2;
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.k(jVar, 2), 7);
                    bundle.remove("moe_n_r_s");
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.z
    public Object zza() {
        switch (this.f21705a) {
            case 0:
                return zzow.zzat();
            case 1:
                return Boolean.valueOf(zzpd.zzd());
            case 2:
                return Boolean.valueOf(zzow.zzbb());
            case 3:
                return Boolean.valueOf(zzqb.zzb());
            case 4:
                return Boolean.valueOf(zzqb.zzd());
            case 5:
                return Integer.valueOf((int) zzpc.zza());
            case 6:
                return Boolean.valueOf(zzpv.zzb());
            case 7:
                return Boolean.valueOf(zzrw.zzc());
            case 8:
                return zzow.zzau();
            case 9:
                return Boolean.valueOf(zzqt.zzb());
            case 10:
                return Boolean.valueOf(zzqh.zzb());
            case 11:
                return Boolean.valueOf(zzrl.zze());
            default:
                return Boolean.valueOf(zzrl.zzj());
        }
    }

    @Override // rx.e
    public void d() {
    }

    @Override // rx.e
    public void onError(Throwable th) {
    }

    @Override // rx.e
    public void onNext(Object obj) {
    }
}

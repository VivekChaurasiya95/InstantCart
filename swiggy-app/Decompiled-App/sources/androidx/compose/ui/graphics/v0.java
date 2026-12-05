package androidx.compose.ui.graphics;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.fonts.Font;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i1;
import com.moengage.richnotification.internal.MoERichPushReceiver;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v0 {
    public static final void a(RecyclerView recyclerView, int i2) {
        View viewFindViewById;
        ViewParent parent = recyclerView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(i2)) == null) {
            return;
        }
        androidx.recyclerview.widget.d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            if (linearLayoutManager.p()) {
                float fComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                if (fComputeHorizontalScrollOffset < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fComputeHorizontalScrollOffset = 0.0f;
                }
                if (fComputeHorizontalScrollOffset <= 20.0f) {
                    e(viewFindViewById);
                    return;
                }
                int paddingStart = recyclerView.getPaddingStart();
                if (paddingStart < 1) {
                    paddingStart = 1;
                }
                float f2 = paddingStart - 20.0f;
                if (f2 < 1.0f) {
                    f2 = 1.0f;
                }
                float fC = kotlin.ranges.r.c((fComputeHorizontalScrollOffset - 20.0f) / f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                float f3 = recyclerView.getResources().getDisplayMetrics().density * 30.0f * fC;
                boolean z = i2 == in.swiggy.android.instamart_widgets.e.dw_left_wrapper;
                if (Build.VERSION.SDK_INT < 31) {
                    if (viewFindViewById.getTag(in.swiggy.android.instamart_widgets.e.instaup_blur_foreground_scrim) != null) {
                        viewFindViewById.setForeground(null);
                        viewFindViewById.setTag(in.swiggy.android.instamart_widgets.e.instaup_blur_foreground_scrim, null);
                    }
                    viewFindViewById.setAlpha(1.0f - ((float) (((double) fC) * 1.8d)));
                    return;
                }
                Shader.TileMode tileMode = z ? Shader.TileMode.DECAL : Shader.TileMode.CLAMP;
                viewFindViewById.setAlpha(z ? 1.0f - fC : 1.0f);
                if (f3 < 0.5f) {
                    viewFindViewById.setRenderEffect(null);
                    return;
                } else {
                    viewFindViewById.setRenderEffect(RenderEffect.createBlurEffect(f3, f3, tileMode));
                    return;
                }
            }
        }
        e(viewFindViewById);
    }

    public static final void b(RecyclerView recyclerView, in.swiggy.android.listingkit.rv.b bVar, boolean z) {
        Object tag = recyclerView.getTag(-30422);
        if (!Intrinsics.e(bVar, tag)) {
            i1 i1Var = tag instanceof i1 ? (i1) tag : null;
            if (i1Var != null) {
                recyclerView.p0(i1Var);
            }
            androidx.recyclerview.widget.f1 f1Var = tag instanceof androidx.recyclerview.widget.f1 ? (androidx.recyclerview.widget.f1) tag : null;
            if (f1Var != null) {
                recyclerView.n0(f1Var);
            }
            recyclerView.l(bVar);
            recyclerView.j(bVar);
        }
        bVar.f(recyclerView);
        recyclerView.setTag(-30422, bVar);
        if (z) {
            bVar.e(recyclerView);
        }
    }

    public static final void c(Context context, Bundle bundle, com.moengage.core.internal.model.t tVar) {
        context.getClass();
        bundle.getClass();
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(29), 7);
        int i2 = bundle.getInt("timerAlarmId");
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.j(i2, 0), 7);
        Intent intent = new Intent(context, (Class<?>) MoERichPushReceiver.class);
        intent.setFlags(268435456);
        intent.putExtra("timerAlarmId", bundle.getInt("timerAlarmId"));
        intent.putExtra("displayName", bundle.getString("displayName"));
        intent.putExtra("gcm_campaign_id", bundle.getString("gcm_campaign_id"));
        intent.putExtra("moe_app_id", bundle.getString("moe_app_id"));
        intent.setAction("action_timer_on_expiry");
        Object systemService = context.getSystemService("alarm");
        systemService.getClass();
        ((AlarmManager) systemService).cancel(com.moengage.core.internal.utils.d.h(context, i2, intent));
        int i3 = bundle.getInt("progressAlarmId");
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.j(i3, 1), 7);
        Intent intent2 = new Intent(context, (Class<?>) MoERichPushReceiver.class);
        intent2.setFlags(268435456);
        intent2.putExtra("gcm_campaign_id", bundle.getString("gcm_campaign_id"));
        intent2.putExtra("displayName", bundle.getString("displayName"));
        intent2.putExtra("progressAlarmId", i3);
        intent2.putExtra("moe_app_id", bundle.getString("moe_app_id"));
        intent2.setAction("action_progress_update");
        Object systemService2 = context.getSystemService("alarm");
        systemService2.getClass();
        ((AlarmManager) systemService2).cancel(com.moengage.core.internal.utils.d.h(context, i3, intent2));
    }

    public static int[] d(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] capabilities = networkRequest.getCapabilities();
        capabilities.getClass();
        return capabilities;
    }

    public static final void e(View view) {
        if (Build.VERSION.SDK_INT >= 31) {
            view.setRenderEffect(null);
        } else if (view.getTag(in.swiggy.android.instamart_widgets.e.instaup_blur_foreground_scrim) != null) {
            view.setForeground(null);
            view.setTag(in.swiggy.android.instamart_widgets.e.instaup_blur_foreground_scrim, null);
        }
        Object tag = view.getTag(in.swiggy.android.instamart_widgets.e.instaup_blur_foreground_scrim);
        ColorDrawable colorDrawable = tag instanceof ColorDrawable ? (ColorDrawable) tag : null;
        if (colorDrawable != null) {
            colorDrawable.setAlpha(0);
        }
        view.setAlpha(1.0f);
    }

    public static RenderEffect f(float f2, float f3, int i2) {
        return (f2 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && f3 == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? RenderEffect.createOffsetEffect(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : RenderEffect.createBlurEffect(f2, f3, in.swiggy.android.nux.loginlimit.h.X(i2));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 A[LOOP:0: B:15:0x0026->B:31:0x0050, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:51:0x0053 A[EDGE_INSN: B:51:0x0053->B:32:0x0053 BREAK  A[LOOP:0: B:15:0x0026->B:31:0x0050], SYNTHETIC] */
    public static final void g(RecyclerView recyclerView, in.swiggy.android.instamart_widgets.featuredproducts.l lVar) {
        int i2;
        androidx.recyclerview.widget.d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        int i3 = -1;
        if (iB1 == -1 || iD1 == -1) {
            return;
        }
        ArrayList arrayList = lVar.J;
        if (iB1 <= iD1) {
            int i4 = iB1;
            while (true) {
                Object objW = CollectionsKt.W(i4, arrayList);
                in.swiggy.android.widget.instamart.item.kit.g gVar = objW instanceof in.swiggy.android.widget.instamart.item.kit.g ? (in.swiggy.android.widget.instamart.item.kit.g) objW : null;
                if (gVar != null && gVar.b1() != null) {
                    View viewC = linearLayoutManager.C(i4);
                    if ((viewC != null ? (int) in.swiggy.android.widget.list.expandable.cta.di.a.F(viewC) : 0) < 50) {
                        if (i4 != iD1) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        i3 = i4;
                        break;
                    }
                } else {
                    if (i4 != iD1) {
                        break;
                        break;
                    }
                    i4++;
                }
            }
        }
        if (iB1 > iD1) {
            return;
        }
        while (true) {
            Object objW2 = CollectionsKt.W(iB1, arrayList);
            in.swiggy.android.widget.instamart.item.kit.g gVar2 = objW2 instanceof in.swiggy.android.widget.instamart.item.kit.g ? (in.swiggy.android.widget.instamart.item.kit.g) objW2 : null;
            if (gVar2 != null && gVar2.b1() != null) {
                if (iB1 == i3) {
                    i2 = lVar.N != 100 ? 0 : 100;
                }
                gVar2.e(i2);
            }
            if (iB1 == iD1) {
                return;
            } else {
                iB1++;
            }
        }
    }

    public static void h(Canvas canvas, int[] iArr, int i2, float[] fArr, int i3, int i4, Font font, Paint paint) {
        canvas.drawGlyphs(iArr, i2, fArr, i3, i4, font, paint);
    }

    public static void i(Canvas canvas, NinePatch ninePatch, Rect rect, Paint paint) {
        canvas.drawPatch(ninePatch, rect, paint);
    }

    public static void j(Canvas canvas, NinePatch ninePatch, RectF rectF, Paint paint) {
        canvas.drawPatch(ninePatch, rectF, paint);
    }

    public static final long k(long j2, long j3) {
        if (j2 < 900 || j2 > 43200) {
            return -1L;
        }
        long j4 = j2 * 1000;
        long jCurrentTimeMillis = (j3 * 1000) - System.currentTimeMillis();
        if (jCurrentTimeMillis <= 5000) {
            return -1L;
        }
        return jCurrentTimeMillis < j4 ? jCurrentTimeMillis : j4;
    }

    public static final boolean l(Context context) {
        boolean zCanScheduleExactAlarms;
        context.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
            zCanScheduleExactAlarms = alarmManager != null ? alarmManager.canScheduleExactAlarms() : false;
        } else {
            zCanScheduleExactAlarms = true;
        }
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.core.internal.data.reports.q(zCanScheduleExactAlarms, 4), 7);
        return zCanScheduleExactAlarms;
    }

    public static void m(RenderNode renderNode, v vVar) {
        renderNode.setRenderEffect(vVar != null ? vVar.a() : null);
    }

    public static void n(View view, v vVar) {
        view.setRenderEffect(vVar != null ? vVar.a() : null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0069  */
    public static final void o(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, com.moengage.core.internal.model.t tVar, com.moengage.richnotification.internal.models.j jVar) {
        context.getClass();
        bVar.getClass();
        tVar.getClass();
        androidx.core.app.z zVar = bVar.b;
        zVar.p(new androidx.core.app.g0());
        zVar.f9695h = null;
        zVar.f9700m = null;
        long j2 = jVar.f24830a;
        zVar.A = j2;
        if (j2 == -1) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(1), 7);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() + jVar.f24830a;
        Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
        com.moengage.firebase.a.q(0, null, null, new com.moengage.richnotification.internal.k(jVar, 1), 7);
        if (!((Bundle) bVar.f24696a.f24754c).getBoolean("moe_re_notify")) {
            com.moengage.richnotification.internal.models.m mVar = (com.moengage.richnotification.internal.models.m) aVar;
            if (l(context)) {
                com.moengage.pushbase.model.d dVar = bVar.f24696a;
                String str = mVar.b;
                Intent intent = new Intent(context, (Class<?>) MoERichPushReceiver.class);
                ((Bundle) dVar.f24754c).putString("displayName", str);
                intent.setFlags(268435456);
                intent.putExtra("timerAlarmId", jVar.f24836h);
                intent.putExtra("displayName", str);
                intent.putExtra("gcm_campaign_id", (String) dVar.f24753a);
                intent.putExtra("moe_app_id", ((Bundle) dVar.f24754c).getString("moe_app_id"));
                intent.setAction("action_timer_on_expiry");
                PendingIntent pendingIntentH = com.moengage.core.internal.utils.d.h(context, jVar.f24836h, intent);
                Object systemService = context.getSystemService("alarm");
                systemService.getClass();
                ((AlarmManager) systemService).setExactAndAllowWhileIdle(0, jCurrentTimeMillis, pendingIntentH);
                com.moengage.firebase.a.q(0, null, null, new com.moengage.richnotification.internal.k(jVar, 3), 7);
            }
        }
        tVar.a().getClass();
        io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f11313f;
        String str2 = cVar != null ? (String) cVar.b : null;
        androidx.browser.customtabs.d dVar2 = (androidx.browser.customtabs.d) aVar.f11314g;
        String str3 = dVar2 != null ? (String) dVar2.f896c : null;
        if (str2 != null && str3 != null && (str2.equals("timerWithProgressbar") || str3.equals("timerWithProgressbar"))) {
            if (jVar.f24835g == jVar.f24834f - 1) {
                jVar.f24831c = jVar.f24830a;
            }
            com.moengage.firebase.a.q(0, null, null, new com.moengage.richnotification.internal.k(jVar, 0), 7);
            com.moengage.richnotification.internal.models.m mVar2 = (com.moengage.richnotification.internal.models.m) aVar;
            if (l(context)) {
                com.moengage.pushbase.model.d dVar3 = bVar.f24696a;
                String str4 = mVar2.b;
                Intent intent2 = new Intent(context, (Class<?>) MoERichPushReceiver.class);
                Bundle bundle = (Bundle) dVar3.f24754c;
                bundle.putString("displayName", str4);
                bundle.putInt("current_progress_value", jVar.f24833e + jVar.f24832d);
                bundle.putInt("progress_increment_value", jVar.f24832d);
                bundle.putLong("progress_update_interval", jVar.f24831c);
                bundle.putInt("max_progress_updates_count", jVar.f24834f);
                bundle.putInt("current_progress_updates_count", jVar.f24835g + 1);
                intent2.setFlags(268435456);
                intent2.putExtra("gcm_campaign_id", (String) dVar3.f24753a);
                intent2.putExtra("displayName", str4);
                intent2.putExtra("progressAlarmId", jVar.f24837i);
                intent2.putExtra("moe_app_id", ((Bundle) dVar3.f24754c).getString("moe_app_id"));
                intent2.setAction("action_progress_update");
                PendingIntent pendingIntentH2 = com.moengage.core.internal.utils.d.h(context, jVar.f24837i, intent2);
                Object systemService2 = context.getSystemService("alarm");
                systemService2.getClass();
                ((AlarmManager) systemService2).setExactAndAllowWhileIdle(0, System.currentTimeMillis() + jVar.f24831c, pendingIntentH2);
            }
        }
        if (com.moengage.pushbase.internal.o.f24705a == null) {
            synchronized (com.moengage.pushbase.internal.o.class) {
                try {
                    com.moengage.pushbase.internal.o oVar = com.moengage.pushbase.internal.o.f24705a;
                    if (oVar == null) {
                        oVar = new com.moengage.pushbase.internal.o();
                    }
                    com.moengage.pushbase.internal.o.f24705a = oVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.moengage.pushbase.internal.o.e(context, tVar, bVar.f24696a, jCurrentTimeMillis);
    }

    public static final String p(androidx.compose.ui.text.font.s sVar, Context context) {
        List list = sVar.f8448a;
        androidx.compose.ui.unit.f fVarA = com.bumptech.glide.e.a(context);
        int i2 = (Build.VERSION.SDK_INT < 31 || context.getResources().getConfiguration().fontWeightAdjustment == Integer.MAX_VALUE) ? 0 : context.getResources().getConfiguration().fontWeightAdjustment;
        if (i2 == 0) {
            return androidx.compose.ui.util.a.b(list, null, new androidx.compose.ui.text.r0(fVarA), 31);
        }
        if (list.size() > 0) {
            list.get(0).getClass();
            defpackage.e.c();
            return null;
        }
        float fC = kotlin.ranges.r.c(i2 + 400.0f, 1.0f, 1000.0f);
        return (list.isEmpty() ? "" : "".concat(",")) + "'wght' " + fC;
    }

    public static int[] q(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] transportTypes = networkRequest.getTransportTypes();
        transportTypes.getClass();
        return transportTypes;
    }
}

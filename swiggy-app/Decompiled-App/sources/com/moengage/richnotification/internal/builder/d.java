package com.moengage.richnotification.internal.builder;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.appcompat.app.d0;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.android.exoplayer2.upstream.c0;
import com.moengage.core.internal.executor.ExecutorServiceType;
import com.moengage.core.internal.model.DeviceType;
import com.moengage.core.internal.model.t;
import com.moengage.richnotification.internal.MoERichPushIntentService;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f24781a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f24782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f24783d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f24784e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f24785f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f24786g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f24787h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f24788i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f24789j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f24790k;

    public d(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, t tVar) {
        context.getClass();
        bVar.getClass();
        tVar.getClass();
        this.f24781a = context;
        this.b = aVar;
        this.f24782c = bVar;
        this.f24783d = tVar;
        this.f24784e = new k(tVar);
        int i2 = com.moengage.richnotification.b.card11;
        int i3 = com.moengage.richnotification.b.verticalImage11;
        int i4 = com.moengage.richnotification.b.horizontalCenterCropImage11;
        this.f24785f = new c0[]{new c0(i2, i3, i4, i4, 1)};
        this.f24786g = new c0[]{new c0(com.moengage.richnotification.b.card21, com.moengage.richnotification.b.verticalImage21, com.moengage.richnotification.b.horizontalCenterCropImage21, com.moengage.richnotification.b.horizontalFitCenterImage21, 1), new c0(com.moengage.richnotification.b.card22, com.moengage.richnotification.b.verticalImage22, com.moengage.richnotification.b.horizontalCenterCropImage22, com.moengage.richnotification.b.horizontalFitCenterImage22, 1)};
        this.f24787h = new c0[]{new c0(com.moengage.richnotification.b.card31, com.moengage.richnotification.b.verticalImage31, com.moengage.richnotification.b.horizontalCenterCropImage31, com.moengage.richnotification.b.horizontalFitCenterImage31, 1), new c0(com.moengage.richnotification.b.card32, com.moengage.richnotification.b.verticalImage32, com.moengage.richnotification.b.horizontalCenterCropImage32, com.moengage.richnotification.b.horizontalFitCenterImage32, 1), new c0(com.moengage.richnotification.b.card33, com.moengage.richnotification.b.verticalImage33, com.moengage.richnotification.b.horizontalCenterCropImage33, com.moengage.richnotification.b.horizontalFitCenterImage33, 1)};
        this.f24788i = new c0[]{new c0(com.moengage.richnotification.b.card41, com.moengage.richnotification.b.verticalImage41, com.moengage.richnotification.b.horizontalCenterCropImage41, com.moengage.richnotification.b.horizontalFitCenterImage41, 1), new c0(com.moengage.richnotification.b.card42, com.moengage.richnotification.b.verticalImage42, com.moengage.richnotification.b.horizontalCenterCropImage42, com.moengage.richnotification.b.horizontalFitCenterImage42, 1), new c0(com.moengage.richnotification.b.card43, com.moengage.richnotification.b.verticalImage43, com.moengage.richnotification.b.horizontalCenterCropImage43, com.moengage.richnotification.b.horizontalFitCenterImage43, 1), new c0(com.moengage.richnotification.b.card44, com.moengage.richnotification.b.verticalImage44, com.moengage.richnotification.b.horizontalCenterCropImage44, com.moengage.richnotification.b.horizontalFitCenterImage44, 1)};
        this.f24789j = new c0[]{new c0(com.moengage.richnotification.b.card51, com.moengage.richnotification.b.verticalImage51, com.moengage.richnotification.b.horizontalCenterCropImage51, com.moengage.richnotification.b.horizontalFitCenterImage51, 1), new c0(com.moengage.richnotification.b.card52, com.moengage.richnotification.b.verticalImage52, com.moengage.richnotification.b.horizontalCenterCropImage52, com.moengage.richnotification.b.horizontalFitCenterImage52, 1), new c0(com.moengage.richnotification.b.card53, com.moengage.richnotification.b.verticalImage53, com.moengage.richnotification.b.horizontalCenterCropImage53, com.moengage.richnotification.b.horizontalFitCenterImage53, 1), new c0(com.moengage.richnotification.b.card54, com.moengage.richnotification.b.verticalImage54, com.moengage.richnotification.b.horizontalCenterCropImage54, com.moengage.richnotification.b.horizontalFitCenterImage54, 1), new c0(com.moengage.richnotification.b.card55, com.moengage.richnotification.b.verticalImage55, com.moengage.richnotification.b.horizontalCenterCropImage55, com.moengage.richnotification.b.horizontalFitCenterImage55, 1)};
        this.f24790k = new int[]{com.moengage.richnotification.b.marker1, com.moengage.richnotification.b.marker2, com.moengage.richnotification.b.marker3, com.moengage.richnotification.b.marker4, com.moengage.richnotification.b.marker5};
    }

    public static Intent f(Context context, Bundle bundle, String str, int i2, int i3) {
        Intent intent = new Intent(context, (Class<?>) MoERichPushIntentService.class);
        intent.setFlags(268435456);
        intent.putExtras(bundle).putExtra("nav_dir", str).putExtra("image_index", i2).putExtra("image_count", i3);
        return intent;
    }

    public static in.swiggy.android.widget.rig.compose.kit.e g(d dVar, String str, BucketKey$BucketKeyValue bucketKey$BucketKeyValue) {
        dVar.getClass();
        bucketKey$BucketKeyValue.getClass();
        return new in.swiggy.android.widget.rig.compose.kit.e(str, new in.swiggy.android.dls.imageloading.a((x.x(str, "http://", false) || x.x(str, "https://", false)) ? (in.swiggy.android.commonapp.search.compose.result.filters.i) dVar.f24790k : in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) dVar.f24787h, false, null, null, false, false, 511), new com.mixpanel.android.util.b(dVar, true, null, bucketKey$BucketKeyValue, false)), null);
    }

    public static String i(RIGEntity rIGEntity) {
        String id = rIGEntity.getData().getId();
        if (id != null) {
            if (StringsKt.T(id)) {
                id = null;
            }
            if (id != null) {
                return id;
            }
        }
        String widgetId = rIGEntity.getWidgetId();
        String str = StringsKt.T(widgetId) ? null : widgetId;
        return str == null ? w.k("rig_", rIGEntity.getData().getRestaurant().mId) : str;
    }

    public void a(RemoteViews remoteViews, int i2, List list) throws JSONException {
        int i3;
        c0[] c0VarArr;
        int i4;
        RemoteViews remoteViews2 = remoteViews;
        Object obj = this.f24781a;
        Context context = (Context) obj;
        t tVar = (t) this.f24783d;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(this, 16), 7);
        if (i2 == 1) {
            i3 = com.moengage.richnotification.b.card11;
            c0VarArr = (c0[]) this.f24785f;
        } else if (i2 == 2) {
            i3 = com.moengage.richnotification.b.viewFlipperTwo;
            c0VarArr = (c0[]) this.f24786g;
        } else if (i2 == 3) {
            i3 = com.moengage.richnotification.b.viewFlipperThree;
            c0VarArr = (c0[]) this.f24787h;
        } else if (i2 == 4) {
            i3 = com.moengage.richnotification.b.viewFlipperFour;
            c0VarArr = (c0[]) this.f24788i;
        } else if (i2 != 5) {
            defpackage.e.f("Not a valid state");
            return;
        } else {
            i3 = com.moengage.richnotification.b.viewFlipperFive;
            c0VarArr = (c0[]) this.f24789j;
        }
        c0[] c0VarArr2 = c0VarArr;
        int i5 = 0;
        remoteViews2.setViewVisibility(i3, 0);
        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b(context, tVar);
        int i6 = 0;
        int i7 = 0;
        while (i6 < c0VarArr2.length && i7 < list.size()) {
            com.moengage.richnotification.internal.models.a aVar = (com.moengage.richnotification.internal.models.a) list.get(i7);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(29, this, aVar), 7);
            com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) aVar.b.get(i5);
            if (!CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar.f24842a)) {
                defpackage.e.f("Only image widgets are supported in carousel.");
                return;
            }
            String str = nVar.f24843c;
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Object obj2 = this.f24782c;
            Bitmap bitmapA = bVar.A((String) ((com.moengage.pushbase.internal.model.b) obj2).f24696a.f24753a, str);
            ref$ObjectRef.f87429a = bitmapA;
            if (bitmapA == null) {
                i7++;
                i5 = 0;
            } else {
                Object obj3 = this.f24784e;
                int i8 = i6;
                int i9 = i7;
                ref$ObjectRef.f87429a = ((k) obj3).k(context, bitmapA, d0.S(context, 192));
                int iS = d0.S(context, 192);
                if (com.moengage.core.internal.utils.d.d(context) == DeviceType.TABLET) {
                    i4 = c0VarArr2[i8].f19496d;
                } else if (((Bitmap) ref$ObjectRef.f87429a).getHeight() >= ((Bitmap) ref$ObjectRef.f87429a).getWidth()) {
                    i4 = c0VarArr2[i8].f19495c;
                } else {
                    i4 = ((Bitmap) ref$ObjectRef.f87429a).getHeight() >= iS ? c0VarArr2[i8].f19496d : c0VarArr2[i8].f19497e;
                }
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new b(this, ref$ObjectRef), 7);
                remoteViews2.setViewVisibility(i4, 0);
                remoteViews2.setImageViewBitmap(i4, (Bitmap) ref$ObjectRef.f87429a);
                i5 = 0;
                ((k) obj3).d((Context) obj, (com.moengage.pushbase.internal.model.b) obj2, (androidx.profileinstaller.a) this.b, remoteViews2, (com.moengage.richnotification.internal.models.h) nVar, aVar, i4, c0VarArr2[i8].b);
                i7 = i9 + 1;
                i6 = i8 + 1;
                remoteViews2 = remoteViews;
            }
        }
    }

    public void b(RemoteViews remoteViews, List list) {
        Object obj = this.f24781a;
        Context context = (Context) obj;
        Object obj2 = this.f24782c;
        com.moengage.pushbase.internal.model.b bVar = (com.moengage.pushbase.internal.model.b) obj2;
        int i2 = ((Bundle) bVar.f24696a.f24754c).getInt("image_index", 0);
        com.moengage.pushbase.model.d dVar = bVar.f24696a;
        int i3 = ((Bundle) dVar.f24754c).getInt("image_count", -1);
        if (i3 == -1 || i2 > i3) {
            return;
        }
        Bundle bundle = (Bundle) dVar.f24754c;
        bundle.remove("image_index");
        bundle.remove("nav_dir");
        com.google.net.cronet.okhttptransport.b bVar2 = new com.google.net.cronet.okhttptransport.b(context, (t) this.f24783d);
        com.moengage.richnotification.internal.models.a aVar = (com.moengage.richnotification.internal.models.a) list.get(i2);
        com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) aVar.b.get(0);
        if (!CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar.f24842a)) {
            defpackage.e.f("Only image widgets support in carousel.");
            return;
        }
        Bitmap bitmapA = bVar2.A((String) dVar.f24753a, nVar.f24843c);
        if (bitmapA == null) {
            return;
        }
        k.h((k) this.f24784e, (Context) obj, (com.moengage.pushbase.internal.model.b) obj2, (androidx.profileinstaller.a) this.b, remoteViews, (com.moengage.richnotification.internal.models.h) nVar, aVar, bitmapA, 0, 128);
        if (i3 > 1) {
            remoteViews.setViewVisibility(com.moengage.richnotification.b.arrowRight, 0);
            remoteViews.setViewVisibility(com.moengage.richnotification.b.arrowLeft, 0);
            int[] iArr = (int[]) this.f24790k;
            if (i3 >= 2) {
                remoteViews.setViewVisibility(com.moengage.richnotification.b.markerLayout, 0);
                if (i3 <= iArr.length) {
                    for (int i4 = 0; i4 < i3; i4++) {
                        remoteViews.setViewVisibility(iArr[i4], 0);
                        remoteViews.setImageViewResource(iArr[i4], com.moengage.richnotification.a.moe_rich_push_other_items);
                    }
                    remoteViews.setImageViewResource(iArr[i2], com.moengage.richnotification.a.moe_rich_push_current_position);
                }
            }
            remoteViews.setOnClickPendingIntent(com.moengage.richnotification.b.arrowRight, com.moengage.core.internal.utils.d.i(context, com.moengage.core.internal.utils.d.n(), f(context, (Bundle) dVar.f24754c, "next", i2, i3)));
            remoteViews.setOnClickPendingIntent(com.moengage.richnotification.b.arrowLeft, com.moengage.core.internal.utils.d.i(context, com.moengage.core.internal.utils.d.n(), f(context, (Bundle) dVar.f24754c, "previous", i2, i3)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.moengage.richnotification.internal.builder.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13, types: [com.moengage.richnotification.internal.builder.d] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.google.android.gms.common.util.concurrent.a, java.util.concurrent.ThreadFactory] */
    public int c(List list) {
        ?? aVar;
        InterruptedException interruptedException;
        d dVar;
        InterruptedException interruptedException2;
        ExecutorService executorServiceNewCachedThreadPool;
        t tVar = (t) this.f24783d;
        int[] iArr = {0};
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(this, 10), 7);
            ExecutorServiceType executorServiceType = ExecutorServiceType.UNRESTRICTED_POOL_SIZE;
            try {
                aVar = new com.google.android.gms.common.util.concurrent.a(com.facebook.appevents.f.C("Notification-Asset-Download", (String) tVar.f24465e.getF87262a()), 1);
                int i2 = c.f24780a[executorServiceType.ordinal()];
                if (i2 != 1) {
                    try {
                        if (i2 == 2) {
                            executorServiceNewCachedThreadPool = Executors.newFixedThreadPool(Integer.MAX_VALUE, aVar);
                        } else {
                            if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            executorServiceNewCachedThreadPool = Executors.newScheduledThreadPool(Integer.MAX_VALUE, aVar);
                        }
                    } catch (InterruptedException e2) {
                        interruptedException = e2;
                        dVar = this;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, interruptedException, null, new com.moengage.richnotification.internal.i(dVar, 11), 4);
                    }
                } else {
                    executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(aVar);
                }
                try {
                    if (executorServiceNewCachedThreadPool == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.util.concurrent.ExecutorService");
                    }
                    try {
                        com.google.net.cronet.okhttptransport.b bVar = new com.google.net.cronet.okhttptransport.b((Context) this.f24781a, tVar);
                        Iterator it = list.iterator();
                        this = this;
                        while (it.hasNext()) {
                            ?? r4 = this;
                            executorServiceNewCachedThreadPool.submit(new androidx.camera.camera2.internal.compat.c(r4, (String) it.next(), bVar, iArr, 11));
                            this = r4;
                        }
                        executorServiceNewCachedThreadPool.shutdown();
                        executorServiceNewCachedThreadPool.awaitTermination(10L, TimeUnit.SECONDS);
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(26, this, iArr), 7);
                    } catch (InterruptedException e3) {
                        interruptedException2 = e3;
                        interruptedException = interruptedException2;
                        this = this;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, interruptedException, null, new com.moengage.richnotification.internal.i(dVar, 11), 4);
                    }
                    return iArr[0];
                } catch (InterruptedException e4) {
                    e = e4;
                    interruptedException = e;
                    dVar = aVar;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, interruptedException, null, new com.moengage.richnotification.internal.i(dVar, 11), 4);
                }
            } catch (InterruptedException e5) {
                interruptedException2 = e5;
            }
        } catch (InterruptedException e6) {
            e = e6;
            aVar = this;
        }
        interruptedException = e;
        dVar = aVar;
        com.moengage.core.internal.logger.g.a(tVar.a(), 1, interruptedException, null, new com.moengage.richnotification.internal.i(dVar, 11), 4);
        return iArr[0];
    }

    public List d() {
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) ((androidx.profileinstaller.a) this.b).f11314g;
        if (dVar == null || ((List) dVar.f899f) == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList(((List) dVar.f899f).size());
        Iterator it = ((List) dVar.f899f).iterator();
        while (it.hasNext()) {
            ArrayList arrayList2 = ((com.moengage.richnotification.internal.models.a) it.next()).b;
            if (arrayList2.isEmpty()) {
                defpackage.e.f("Widget list should not be empty");
                return null;
            }
            if (arrayList2.size() > 1) {
                defpackage.e.f("Given card should have only one widget");
                return null;
            }
            com.moengage.richnotification.internal.models.n nVar = (com.moengage.richnotification.internal.models.n) arrayList2.get(0);
            if (!CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar.f24842a)) {
                defpackage.e.f("Widget type should be image.");
                return null;
            }
            arrayList.add(nVar.f24843c);
        }
        return arrayList;
    }

    public RemoteViews e(boolean z, boolean z2) {
        t tVar = (t) this.f24783d;
        Context context = (Context) this.f24781a;
        if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
            return z2 ? new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_simple_carousel_decorated_style_expanded_view_with_dismiss_cta_layout) : new RemoteViews(context.getPackageName(), com.moengage.richnotification.c.moe_rich_push_simple_carousel_decorated_style_expanded_view_without_dismiss_cta_layout);
        }
        return z ? new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_simple_carousel_auto_start_expanded_view, com.moengage.richnotification.c.moe_rich_push_simple_carousel_auto_start_expanded_view_layout_big, tVar)) : new RemoteViews(context.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.y(com.moengage.richnotification.c.moe_rich_push_simple_carousel_manual_expanded_view, com.moengage.richnotification.c.moe_rich_push_simple_carousel_manual_expanded_view_layout_big, tVar));
    }

    public void h() throws JSONException {
        boolean zG;
        androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) ((androidx.profileinstaller.a) this.b).f11314g;
        t tVar = (t) this.f24783d;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(this, 15), 7);
        com.moengage.pushbase.internal.model.b bVar = (com.moengage.pushbase.internal.model.b) this.f24782c;
        com.moengage.pushbase.model.d dVar2 = bVar.f24696a;
        com.moengage.pushbase.model.d dVar3 = bVar.f24696a;
        String string = ((Bundle) dVar2.f24754c).getString("moeFeatures");
        if (string == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject(string);
        JSONObject jSONObject2 = jSONObject.getJSONObject("richPush");
        JSONObject jSONObject3 = jSONObject2.getJSONObject("expanded");
        JSONArray jSONArray = jSONObject3.getJSONArray("cards");
        JSONArray jSONArray2 = new JSONArray();
        com.google.net.cronet.okhttptransport.b bVar2 = new com.google.net.cronet.okhttptransport.b((Context) this.f24781a, tVar);
        ArrayList arrayList = new ArrayList();
        dVar.getClass();
        int size = ((List) dVar.f899f).size();
        int i2 = 0;
        while (i2 < size) {
            int i3 = size;
            com.moengage.richnotification.internal.models.a aVar = (com.moengage.richnotification.internal.models.a) ((List) dVar.f899f).get(i2);
            String str = (String) dVar3.f24753a;
            com.moengage.pushbase.model.d dVar4 = dVar3;
            JSONObject jSONObject4 = jSONObject;
            String str2 = ((com.moengage.richnotification.internal.models.n) aVar.b.get(0)).f24843c;
            str2.getClass();
            try {
                zG = ((in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) bVar2.b).G(str, com.moengage.core.internal.utils.d.m(str2));
            } catch (Throwable th) {
                com.moengage.core.internal.logger.g.a(((t) bVar2.f23455a).a(), 1, th, null, new i(bVar2, 16), 4);
                zG = false;
            }
            if (zG) {
                jSONArray2.put(jSONArray.getJSONObject(i2));
                arrayList.add(aVar);
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.j(this, i2, 2), 7);
            }
            i2++;
            size = i3;
            dVar3 = dVar4;
            jSONObject = jSONObject4;
        }
        JSONObject jSONObject5 = jSONObject;
        dVar.getClass();
        dVar.f899f = arrayList;
        jSONObject3.put("cards", jSONArray2);
        jSONObject2.put("expanded", jSONObject3);
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(28, this, jSONObject2), 7);
        jSONObject5.put("richPush", jSONObject2);
        ((Bundle) dVar3.f24754c).putString("moeFeatures", JSONObjectInstrumentation.toString(jSONObject5));
    }

    public d(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar, in.swiggy.android.repositories.interfaces.b bVar2, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar3, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.apputils.usecase.d dVar, d dVar2) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        bVar2.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        this.f24781a = cVar;
        this.b = kVar;
        this.f24782c = bVar;
        this.f24783d = bVar2;
        this.f24784e = sharedPreferences;
        this.f24785f = bVar3;
        this.f24786g = iFeatureFlags;
        this.f24787h = iVar;
        this.f24788i = jVar;
        this.f24789j = dVar;
        this.f24790k = dVar2;
    }

    public d(in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.repositories.interfaces.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.apputils.configurablerating.b bVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.apputils.usecase.d dVar, in.swiggy.android.discovery.pageskeleton.datamanager.b bVar3) {
        cVar.getClass();
        kVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        iVar.getClass();
        jVar.getClass();
        bVar3.getClass();
        this.f24781a = cVar;
        this.b = kVar;
        this.f24782c = bVar;
        this.f24783d = sharedPreferences;
        this.f24784e = bVar2;
        this.f24785f = iFeatureFlags;
        this.f24786g = iVar;
        this.f24787h = jVar;
        this.f24788i = dVar;
        this.f24789j = bVar3;
        this.f24790k = new in.swiggy.android.commonapp.search.compose.result.filters.i(8);
    }
}

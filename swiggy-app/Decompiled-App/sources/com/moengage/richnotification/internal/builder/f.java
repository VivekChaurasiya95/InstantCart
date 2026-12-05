package com.moengage.richnotification.internal.builder;

import android.content.Context;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.widget.RemoteViews;
import androidx.appcompat.app.d0;
import androidx.camera.camera2.internal.f2;
import androidx.compose.ui.graphics.v0;
import androidx.core.app.z;
import com.moengage.core.exceptions.PermissionMissingError;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24792a;
    public final Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.profileinstaller.a f24793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.moengage.pushbase.internal.model.b f24794d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f24795e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.moengage.richnotification.internal.models.j f24796f;

    public f(Context context, androidx.profileinstaller.a aVar, com.moengage.pushbase.internal.model.b bVar, t tVar, com.moengage.richnotification.internal.models.j jVar, int i2) {
        this.f24792a = i2;
        context.getClass();
        bVar.getClass();
        tVar.getClass();
        switch (i2) {
            case 1:
                this.b = context;
                this.f24793c = aVar;
                this.f24794d = bVar;
                this.f24795e = tVar;
                this.f24796f = jVar;
                break;
            default:
                this.b = context;
                this.f24793c = aVar;
                this.f24794d = bVar;
                this.f24795e = tVar;
                this.f24796f = jVar;
                break;
        }
    }

    private final boolean b() {
        t tVar;
        int i2;
        Throwable th;
        boolean zG;
        com.moengage.pushbase.internal.model.b bVar;
        Context context;
        RemoteViews remoteViews;
        boolean zH;
        int i3;
        RemoteViews remoteViews2;
        boolean zH2;
        int iC;
        com.moengage.richnotification.internal.models.a aVar;
        RemoteViews remoteViews3;
        k kVar;
        androidx.profileinstaller.a aVar2 = this.f24793c;
        final androidx.browser.customtabs.d dVar = (androidx.browser.customtabs.d) aVar2.f11314g;
        final int i4 = 0;
        if (dVar != null) {
            String str = (String) dVar.f896c;
            int iHashCode = str.hashCode();
            int i5 = 27;
            com.moengage.richnotification.internal.models.j jVar = this.f24796f;
            Context context2 = this.b;
            com.moengage.pushbase.internal.model.b bVar2 = this.f24794d;
            Context context3 = this.b;
            Object obj = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
            t tVar2 = this.f24795e;
            final int i6 = 1;
            switch (iHashCode) {
                case -283517494:
                    tVar = tVar2;
                    i2 = 1;
                    if (str.equals("stylizedBasic")) {
                        h hVar = new h(context3, aVar2, bVar2, tVar, 1);
                        com.moengage.pushbase.model.e eVar = (com.moengage.pushbase.model.e) aVar2.f11311d;
                        if (dVar == null) {
                            return false;
                        }
                        try {
                            List list = (List) dVar.f898e;
                            tVar.a().getClass();
                            try {
                                if (StringsKt.T(eVar.b) || StringsKt.T(eVar.f24767c)) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new com.moengage.richnotification.internal.i(hVar, 27), 6);
                                    return false;
                                }
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(hVar, 28), 7);
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(hVar, 3), 7);
                                boolean z = !list.isEmpty();
                                com.moengage.pushbase.model.d dVar2 = bVar2.f24696a;
                                RemoteViews remoteViewsI = hVar.i(z, d0.A(dVar2, tVar));
                                if (((List) dVar.f899f).isEmpty()) {
                                    try {
                                        if (list.isEmpty() && (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l() || !d0.A(dVar2, tVar))) {
                                            return false;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        obj = hVar;
                                    }
                                }
                                k kVar2 = new k(tVar);
                                k.j((com.moengage.richnotification.internal.models.i) dVar.f897d, remoteViewsI, com.moengage.richnotification.b.expandedRootView);
                                k.n(remoteViewsI, eVar, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.p(context3), (com.moengage.richnotification.internal.models.g) aVar2.f11316i);
                                if (((List) dVar.f899f).isEmpty()) {
                                    if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                        remoteViewsI.setViewVisibility(com.moengage.richnotification.b.centerInsideImage, 8);
                                        remoteViewsI.setViewVisibility(com.moengage.richnotification.b.centerCropImage, 8);
                                    } else {
                                        remoteViewsI.setViewVisibility(com.moengage.richnotification.b.horizontalFitCenterImage, 8);
                                        remoteViewsI.setViewVisibility(com.moengage.richnotification.b.verticalImage, 8);
                                        remoteViewsI.setViewVisibility(com.moengage.richnotification.b.horizontalCenterCropImage, 8);
                                    }
                                    zG = false;
                                } else {
                                    zG = kVar2.g(context3, remoteViewsI, aVar2, bVar2);
                                }
                                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                    hVar.a(d0.A(dVar2, tVar), aVar2, remoteViewsI, kVar2, zG);
                                } else {
                                    hVar.d(aVar2, remoteViewsI, kVar2, zG);
                                }
                                kVar2.i(remoteViewsI, aVar2, dVar2);
                                if (!list.isEmpty() || d0.A(dVar2, tVar)) {
                                    bVar = bVar2;
                                    context = context3;
                                    kVar2.b(context, bVar, aVar2, remoteViewsI, (List) dVar.f898e, d0.A(bVar2.f24696a, tVar));
                                } else {
                                    bVar = bVar2;
                                    context = context3;
                                }
                                k.f(context, remoteViewsI, com.moengage.richnotification.b.collapsedRootView, aVar2, bVar);
                                bVar.b.y = remoteViewsI;
                                return true;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            obj = hVar;
                        }
                        th = th;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.richnotification.internal.i(obj, 29), 4);
                        return false;
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                    return false;
                case 110364485:
                    tVar = tVar2;
                    i2 = 1;
                    if (str.equals("timer")) {
                        if (aVar2 instanceof com.moengage.richnotification.internal.models.m) {
                            com.moengage.richnotification.internal.models.m mVar = (com.moengage.richnotification.internal.models.m) aVar2;
                            androidx.browser.customtabs.d dVar3 = (androidx.browser.customtabs.d) mVar.f11314g;
                            Context context4 = this.b;
                            com.moengage.pushbase.internal.model.b bVar3 = this.f24794d;
                            t tVar3 = this.f24795e;
                            f2 f2Var = new f2(context4, mVar, bVar3, tVar3, jVar);
                            com.moengage.pushbase.model.d dVar4 = bVar3.f24696a;
                            com.moengage.pushbase.model.e eVar2 = (com.moengage.pushbase.model.e) mVar.f11311d;
                            if (dVar3 != null) {
                                tVar3.a().getClass();
                                if (StringsKt.T(eVar2.b) || StringsKt.T(eVar2.f24767c)) {
                                    com.moengage.core.internal.logger.g.a(tVar3.a(), 2, null, null, new i(f2Var, 11), 6);
                                    return false;
                                }
                                com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new l(f2Var, 2), 7);
                                List list2 = (List) dVar3.f899f;
                                List list3 = (List) dVar3.f898e;
                                if (!list2.isEmpty()) {
                                    boolean z2 = !list3.isEmpty() || d0.A(dVar4, tVar3);
                                    RemoteViews remoteViews4 = new RemoteViews(context4.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l() ? z2 ? com.moengage.richnotification.c.moe_rich_push_timer_expanded_decorated_style_with_action_buttons : com.moengage.richnotification.c.moe_rich_push_timer_expanded_decorated_style_without_action_buttons : z2 ? com.moengage.richnotification.c.moe_rich_push_timer_expanded_with_action_buttons : com.moengage.richnotification.c.moe_rich_push_timer_expanded_without_action_buttons);
                                    if (!((List) dVar3.f899f).isEmpty() || !list3.isEmpty()) {
                                        ((k) f2Var.f1071f).getClass();
                                        k.m(remoteViews4, eVar2);
                                        if (z2) {
                                            ((k) f2Var.f1071f).b(context4, bVar3, mVar, remoteViews4, (List) dVar3.f898e, d0.A(dVar4, tVar3));
                                            remoteViews = remoteViews4;
                                        } else {
                                            remoteViews = remoteViews4;
                                        }
                                        if (((List) dVar3.f899f).isEmpty()) {
                                            zH = false;
                                        } else {
                                            com.moengage.richnotification.internal.models.a aVar3 = (com.moengage.richnotification.internal.models.a) ((List) dVar3.f899f).get(0);
                                            zH = false;
                                            for (com.moengage.richnotification.internal.models.n nVar : aVar3.b) {
                                                if (nVar.b == 0 && Intrinsics.e(nVar.f24842a, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
                                                    zH = k.h((k) f2Var.f1071f, (Context) f2Var.f1067a, (com.moengage.pushbase.internal.model.b) f2Var.f1068c, (com.moengage.richnotification.internal.models.m) f2Var.b, remoteViews, (com.moengage.richnotification.internal.models.h) nVar, aVar3, null, 0, 192);
                                                } else {
                                                    com.moengage.richnotification.internal.models.a aVar4 = aVar3;
                                                    RemoteViews remoteViews5 = remoteViews;
                                                    if (nVar.b == 1 && (nVar instanceof com.moengage.richnotification.internal.models.d)) {
                                                        f2Var.C(remoteViews5, (com.moengage.richnotification.internal.models.d) nVar);
                                                    }
                                                    remoteViews = remoteViews5;
                                                    aVar3 = aVar4;
                                                }
                                            }
                                        }
                                        RemoteViews remoteViews6 = remoteViews;
                                        f2.g0(remoteViews6, z2, zH);
                                        k kVar3 = (k) f2Var.f1071f;
                                        Context context5 = (Context) f2Var.f1067a;
                                        int i7 = com.moengage.richnotification.b.expandedRootView;
                                        com.moengage.richnotification.internal.models.m mVar2 = (com.moengage.richnotification.internal.models.m) f2Var.b;
                                        com.moengage.pushbase.internal.model.b bVar4 = (com.moengage.pushbase.internal.model.b) f2Var.f1068c;
                                        kVar3.getClass();
                                        k.f(context5, remoteViews6, i7, mVar2, bVar4);
                                        bVar3.b.y = remoteViews6;
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                    return false;
                case 1346137115:
                    tVar = tVar2;
                    if (str.equals("timerWithProgressbar")) {
                        if (aVar2 instanceof com.moengage.richnotification.internal.models.m) {
                            com.moengage.richnotification.internal.models.m mVar3 = (com.moengage.richnotification.internal.models.m) aVar2;
                            androidx.browser.customtabs.d dVar5 = (androidx.browser.customtabs.d) mVar3.f11314g;
                            Context context6 = this.b;
                            com.moengage.pushbase.internal.model.b bVar5 = this.f24794d;
                            t tVar4 = this.f24795e;
                            final f2 f2Var2 = new f2(context6, mVar3, bVar5, tVar4, jVar);
                            k kVar4 = (k) f2Var2.f1071f;
                            com.moengage.pushbase.model.d dVar6 = bVar5.f24696a;
                            com.moengage.pushbase.model.e eVar3 = (com.moengage.pushbase.model.e) mVar3.f11311d;
                            if (dVar5 != null) {
                                if (StringsKt.T(eVar3.b)) {
                                    com.moengage.core.internal.logger.g.a(tVar4.a(), 2, null, null, new i(f2Var2, 10), 6);
                                    return false;
                                }
                                com.moengage.core.internal.logger.g.a(tVar4.a(), 0, null, null, new l(f2Var2, i6), 7);
                                List list4 = (List) dVar5.f899f;
                                List list5 = (List) dVar5.f898e;
                                if (!list4.isEmpty()) {
                                    final boolean z3 = !list5.isEmpty() || d0.A(dVar6, tVar4);
                                    PermissionMissingError permissionMissingError = new PermissionMissingError("Timer with Progress bar push template received but doesn't have the permission to Schedule Exact Alarm");
                                    if (com.google.android.play.core.appupdate.b.f22620c && !v0.l(context6)) {
                                        com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(permissionMissingError, 0));
                                    }
                                    String packageName = context6.getPackageName();
                                    if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                        final boolean zL = v0.l(context6);
                                        com.moengage.core.internal.logger.g.a(tVar4.a(), 0, null, null, new Function0(f2Var2, z3, zL) { // from class: com.moengage.richnotification.internal.builder.m

                                            /* JADX INFO: renamed from: a, reason: collision with root package name */
                                            public final /* synthetic */ boolean f24805a;
                                            public final /* synthetic */ boolean b;

                                            {
                                                this.f24805a = z3;
                                                this.b = zL;
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return "RichPush_6.4.1_TimerTemplateBuilder getDecoratedStyleExpandedProgressbarLayoutId() : hasButton: " + this.f24805a + ", hasExactAlarmPermission: " + this.b;
                                            }
                                        }, 7);
                                        i3 = z3 ? zL ? com.moengage.richnotification.c.moe_rich_push_progressbar_expanded_with_action_buttons_decorated_style : com.moengage.richnotification.c.moe_rich_push_timer_with_title_expanded_with_action_buttons_decorated_style : zL ? com.moengage.richnotification.c.moe_rich_push_progressbar_expanded_without_action_buttons_decorated_style : com.moengage.richnotification.c.moe_rich_push_timer_with_title_expanded_without_action_buttons_decorated_style;
                                    } else {
                                        i3 = z3 ? com.moengage.richnotification.c.moe_rich_push_progressbar_expanded_with_action_buttons : com.moengage.richnotification.c.moe_rich_push_progressbar_expanded_without_action_buttons;
                                    }
                                    RemoteViews remoteViews7 = new RemoteViews(packageName, i3);
                                    if (!((List) dVar5.f899f).isEmpty() || !list5.isEmpty()) {
                                        kVar4.getClass();
                                        k.m(remoteViews7, eVar3);
                                        if (z3) {
                                            ((k) f2Var2.f1071f).b(context6, bVar5, mVar3, remoteViews7, (List) dVar5.f898e, d0.A(dVar6, tVar4));
                                            remoteViews2 = remoteViews7;
                                        } else {
                                            remoteViews2 = remoteViews7;
                                        }
                                        if (((List) dVar5.f899f).isEmpty()) {
                                            zH2 = false;
                                        } else {
                                            com.moengage.richnotification.internal.models.a aVar5 = (com.moengage.richnotification.internal.models.a) ((List) dVar5.f899f).get(0);
                                            zH2 = false;
                                            for (com.moengage.richnotification.internal.models.n nVar2 : aVar5.b) {
                                                if (nVar2.b == 0 && Intrinsics.e(nVar2.f24842a, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE)) {
                                                    zH2 = k.h((k) f2Var2.f1071f, (Context) f2Var2.f1067a, (com.moengage.pushbase.internal.model.b) f2Var2.f1068c, (com.moengage.richnotification.internal.models.m) f2Var2.b, remoteViews2, (com.moengage.richnotification.internal.models.h) nVar2, aVar5, null, 0, 192);
                                                } else {
                                                    com.moengage.richnotification.internal.models.a aVar6 = aVar5;
                                                    RemoteViews remoteViews8 = remoteViews2;
                                                    int i8 = nVar2.b;
                                                    if (i8 == 1 && (nVar2 instanceof com.moengage.richnotification.internal.models.d)) {
                                                        f2Var2.C(remoteViews8, (com.moengage.richnotification.internal.models.d) nVar2);
                                                    } else if (i8 == 2 && (nVar2 instanceof com.moengage.richnotification.internal.models.l)) {
                                                        f2Var2.D(remoteViews8);
                                                    }
                                                    remoteViews2 = remoteViews8;
                                                    aVar5 = aVar6;
                                                }
                                            }
                                        }
                                        RemoteViews remoteViews9 = remoteViews2;
                                        f2.g0(remoteViews9, z3, zH2);
                                        Context context7 = (Context) f2Var2.f1067a;
                                        int i9 = com.moengage.richnotification.b.expandedRootView;
                                        com.moengage.richnotification.internal.models.m mVar4 = (com.moengage.richnotification.internal.models.m) f2Var2.b;
                                        com.moengage.pushbase.internal.model.b bVar6 = (com.moengage.pushbase.internal.model.b) f2Var2.f1068c;
                                        kVar4.getClass();
                                        k.f(context7, remoteViews9, i9, mVar4, bVar6);
                                        bVar5.b.y = remoteViews9;
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    i2 = 1;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                    return false;
                case 1369170907:
                    tVar = tVar2;
                    if (str.equals("imageCarousel")) {
                        d dVar7 = new d(context2, aVar2, bVar2, tVar);
                        k kVar5 = (k) dVar7.f24784e;
                        try {
                            androidx.browser.customtabs.d dVar8 = (androidx.browser.customtabs.d) aVar2.f11314g;
                            com.moengage.pushbase.model.e eVar4 = (com.moengage.pushbase.model.e) aVar2.f11311d;
                            if (dVar8 != null) {
                                tVar.a().getClass();
                                if (StringsKt.T(eVar4.b) || StringsKt.T(eVar4.f24767c)) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new com.moengage.richnotification.internal.i(dVar7, 9), 6);
                                    return false;
                                }
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(dVar7, 13), 7);
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.google.accompanist.drawablepainter.a(dVar7, i5), 7);
                                boolean z4 = dVar8.b;
                                com.moengage.pushbase.model.d dVar9 = bVar2.f24696a;
                                Bundle bundle = (Bundle) dVar9.f24754c;
                                RemoteViews remoteViewsE = dVar7.e(z4, d0.A(dVar9, tVar));
                                if (!((List) dVar8.f899f).isEmpty()) {
                                    com.moengage.richnotification.internal.models.i iVar = (com.moengage.richnotification.internal.models.i) dVar8.f897d;
                                    int i10 = com.moengage.richnotification.b.expandedRootView;
                                    kVar5.getClass();
                                    k.j(iVar, remoteViewsE, i10);
                                    k.n(remoteViewsE, eVar4, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.p(context2), (com.moengage.richnotification.internal.models.g) aVar2.f11316i);
                                    if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                        kVar5.e(remoteViewsE, com.moengage.richnotification.b.expandedRootView, aVar2, bVar2);
                                        if (d0.A(dVar9, tVar)) {
                                            k.o(kVar5, remoteViewsE, (androidx.camera.camera2.internal.compat.workaround.b) aVar2.f11317j);
                                        }
                                    } else {
                                        kVar5.p(context2, remoteViewsE, aVar2, bVar2);
                                    }
                                    kVar5.i(remoteViewsE, aVar2, dVar9);
                                    if (d0.A(dVar9, tVar)) {
                                        k.c(remoteViewsE, context2, bVar2);
                                    }
                                    List listD = dVar7.d();
                                    if (!listD.isEmpty()) {
                                        bundle.getClass();
                                        if (bundle.getBoolean("moe_re_notify", false)) {
                                            iC = 0;
                                        } else {
                                            iC = dVar7.c(listD);
                                            if (iC != 0) {
                                                if (iC != listD.size()) {
                                                    dVar7.h();
                                                }
                                                bundle.putInt("image_count", iC);
                                            }
                                        }
                                        boolean z5 = dVar8.b;
                                        List list6 = (List) dVar8.f899f;
                                        if (z5) {
                                            dVar7.a(remoteViewsE, iC, list6);
                                        } else {
                                            dVar7.b(remoteViewsE, list6);
                                        }
                                        int i11 = com.moengage.richnotification.b.collapsedRootView;
                                        kVar5.getClass();
                                        k.f(context2, remoteViewsE, i11, aVar2, bVar2);
                                        bVar2.b.y = remoteViewsE;
                                        return true;
                                    }
                                }
                            }
                            return false;
                        } catch (Throwable th5) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th5, null, new com.moengage.richnotification.internal.i(dVar7, 14), 4);
                            return false;
                        }
                    }
                    i2 = 1;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                    return false;
                case 1670997095:
                    if (!str.equals("imageBanner")) {
                        tVar = tVar2;
                        i2 = 1;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                    }
                    final h hVar2 = new h(context2, aVar2, bVar2, tVar2, 0);
                    com.moengage.pushbase.model.d dVar10 = bVar2.f24696a;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.i(hVar2, 22), 7);
                        final androidx.browser.customtabs.d dVar11 = (androidx.browser.customtabs.d) aVar2.f11314g;
                        if (dVar11 != null && (dVar11 instanceof com.moengage.richnotification.internal.models.f)) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0(hVar2, dVar11, i6) { // from class: com.moengage.richnotification.internal.builder.g

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f24797a;
                                public final /* synthetic */ androidx.browser.customtabs.d b;

                                {
                                    this.f24797a = i6;
                                    this.b = dVar11;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i12 = this.f24797a;
                                    androidx.browser.customtabs.d dVar12 = this.b;
                                    switch (i12) {
                                        case 0:
                                            return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBannerText() : Template payload: " + dVar12;
                                        default:
                                            return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBanner() : Template: " + dVar12;
                                    }
                                }
                            }, 7);
                            if (!((List) ((com.moengage.richnotification.internal.models.f) dVar11).f899f).isEmpty()) {
                                z zVar = bVar2.b;
                                RemoteViews remoteViewsG = hVar2.g(d0.A(dVar10, tVar2));
                                k kVar6 = new k(tVar2);
                                k.j((com.moengage.richnotification.internal.models.i) ((com.moengage.richnotification.internal.models.f) dVar11).f897d, remoteViewsG, com.moengage.richnotification.b.expandedRootView);
                                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                    zVar.f9700m = z.d("");
                                    if (d0.A(dVar10, tVar2)) {
                                        k.o(kVar6, remoteViewsG, (androidx.camera.camera2.internal.compat.workaround.b) aVar2.f11317j);
                                        k.c(remoteViewsG, context2, bVar2);
                                    }
                                } else {
                                    hVar2.b(kVar6, remoteViewsG, ((com.moengage.richnotification.internal.models.f) dVar11).f24826g);
                                }
                                com.moengage.richnotification.internal.models.a aVar7 = (com.moengage.richnotification.internal.models.a) ((List) ((com.moengage.richnotification.internal.models.f) dVar11).f899f).get(0);
                                if (!aVar7.b.isEmpty()) {
                                    com.moengage.richnotification.internal.models.n nVar3 = (com.moengage.richnotification.internal.models.n) aVar7.b.get(0);
                                    if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar3.f24842a) && k.h(kVar6, context2, bVar2, aVar2, remoteViewsG, (com.moengage.richnotification.internal.models.h) nVar3, aVar7, null, hVar2.j(false), 64)) {
                                        k.f(context2, remoteViewsG, com.moengage.richnotification.b.expandedRootView, aVar2, bVar2);
                                        zVar.y = remoteViewsG;
                                        return true;
                                    }
                                }
                            }
                        }
                        return false;
                    } catch (Throwable th6) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th6, null, new com.moengage.richnotification.internal.i(hVar2, 23), 4);
                        return false;
                    }
                case 1981452852:
                    if (!str.equals("imageBannerText")) {
                        tVar = tVar2;
                        i2 = 1;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                    }
                    final h hVar3 = new h(context3, aVar2, bVar2, tVar2, 0);
                    com.moengage.pushbase.model.d dVar12 = bVar2.f24696a;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.i(hVar3, 19), 7);
                        if (dVar != null && (dVar instanceof com.moengage.richnotification.internal.models.f)) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0(hVar3, dVar, i4) { // from class: com.moengage.richnotification.internal.builder.g

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f24797a;
                                public final /* synthetic */ androidx.browser.customtabs.d b;

                                {
                                    this.f24797a = i4;
                                    this.b = dVar;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i12 = this.f24797a;
                                    androidx.browser.customtabs.d dVar13 = this.b;
                                    switch (i12) {
                                        case 0:
                                            return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBannerText() : Template payload: " + dVar13;
                                        default:
                                            return "RichPush_6.4.1_ImageBannerBuilder buildExpandedImageBanner() : Template: " + dVar13;
                                    }
                                }
                            }, 7);
                            if (!((List) ((com.moengage.richnotification.internal.models.f) dVar).f899f).isEmpty()) {
                                com.moengage.richnotification.internal.models.a aVar8 = (com.moengage.richnotification.internal.models.a) ((List) ((com.moengage.richnotification.internal.models.f) dVar).f899f).get(0);
                                tVar2.a().getClass();
                                aVar8.getClass();
                                ArrayList<com.moengage.richnotification.internal.models.n> arrayList = aVar8.b;
                                for (com.moengage.richnotification.internal.models.n nVar4 : arrayList) {
                                    if (nVar4.b == 0 && CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar4.f24842a)) {
                                        z zVar2 = bVar2.b;
                                        RemoteViews remoteViewsH = hVar3.h(d0.A(dVar12, tVar2));
                                        k kVar7 = new k(tVar2);
                                        k.j((com.moengage.richnotification.internal.models.i) ((com.moengage.richnotification.internal.models.f) dVar).f897d, remoteViewsH, com.moengage.richnotification.b.expandedRootView);
                                        boolean zL2 = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l();
                                        Context context8 = hVar3.f24798a;
                                        if (zL2) {
                                            zVar2.f9700m = z.d("");
                                            if (d0.A(dVar12, tVar2)) {
                                                k.o(kVar7, remoteViewsH, (androidx.camera.camera2.internal.compat.workaround.b) aVar2.f11317j);
                                                k.c(remoteViewsH, context8, bVar2);
                                            }
                                        } else {
                                            hVar3.b(kVar7, remoteViewsH, ((com.moengage.richnotification.internal.models.f) dVar).f24826g);
                                        }
                                        Iterator it = arrayList.iterator();
                                        while (true) {
                                            boolean zHasNext = it.hasNext();
                                            androidx.profileinstaller.a aVar9 = hVar3.b;
                                            if (!zHasNext) {
                                                RemoteViews remoteViews10 = remoteViewsH;
                                                k.f(context8, remoteViews10, com.moengage.richnotification.b.expandedRootView, aVar9, hVar3.f24799c);
                                                zVar2.y = remoteViews10;
                                                return true;
                                            }
                                            com.moengage.richnotification.internal.models.n nVar5 = (com.moengage.richnotification.internal.models.n) it.next();
                                            int i12 = nVar5.b;
                                            String str2 = nVar5.f24842a;
                                            String str3 = nVar5.f24843c;
                                            if (i12 == 0 && CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(str2)) {
                                                aVar = aVar8;
                                                RemoteViews remoteViews11 = remoteViewsH;
                                                kVar = kVar7;
                                                boolean zC = hVar3.c(hVar3.f24798a, hVar3.f24799c, aVar9, kVar, remoteViews11, (com.moengage.richnotification.internal.models.h) nVar5, aVar);
                                                remoteViews3 = remoteViews11;
                                                if (!zC) {
                                                    return false;
                                                }
                                            } else {
                                                aVar = aVar8;
                                                remoteViews3 = remoteViewsH;
                                                kVar = kVar7;
                                                if (i12 == 1 && ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT.equals(str2)) {
                                                    if (!StringsKt.T(str3)) {
                                                        int i13 = com.moengage.richnotification.b.headerText;
                                                        Spanned spannedFromHtml = Html.fromHtml(str3, 63);
                                                        spannedFromHtml.getClass();
                                                        remoteViews3.setTextViewText(i13, spannedFromHtml);
                                                        remoteViews3.setViewVisibility(com.moengage.richnotification.b.headerText, 0);
                                                    }
                                                } else if (i12 != 2 || !ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT.equals(str2)) {
                                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.richnotification.internal.i(hVar3, 20), 6);
                                                } else if (!StringsKt.T(str3)) {
                                                    int i14 = com.moengage.richnotification.b.messageText;
                                                    Spanned spannedFromHtml2 = Html.fromHtml(str3, 63);
                                                    spannedFromHtml2.getClass();
                                                    remoteViews3.setTextViewText(i14, spannedFromHtml2);
                                                    remoteViews3.setViewVisibility(com.moengage.richnotification.b.messageText, 0);
                                                }
                                            }
                                            remoteViewsH = remoteViews3;
                                            kVar7 = kVar;
                                            aVar8 = aVar;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Throwable th7) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th7, null, new com.moengage.richnotification.internal.i(hVar3, 21), 4);
                        return false;
                    }
                    break;
                    break;
                default:
                    tVar = tVar2;
                    i2 = 1;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                    return false;
            }
        }
        return false;
    }

    public final boolean a() {
        t tVar;
        boolean z;
        switch (this.f24792a) {
            case 0:
                androidx.profileinstaller.a aVar = this.f24793c;
                io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) aVar.f11313f;
                int i2 = 0;
                if (cVar == null) {
                    return false;
                }
                String str = (String) cVar.b;
                int iHashCode = str.hashCode();
                int i3 = 2;
                com.moengage.richnotification.internal.models.j jVar = this.f24796f;
                com.moengage.pushbase.internal.model.b bVar = this.f24794d;
                Context context = this.b;
                t tVar2 = this.f24795e;
                switch (iHashCode) {
                    case -283517494:
                        tVar = tVar2;
                        z = true;
                        if (str.equals("stylizedBasic")) {
                            com.moengage.pushbase.model.e eVar = (com.moengage.pushbase.model.e) aVar.f11311d;
                            h hVar = new h(context, aVar, bVar, tVar, 1);
                            com.moengage.pushbase.model.d dVar = bVar.f24696a;
                            try {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.richnotification.internal.i(hVar, 24), 7);
                                tVar.a().getClass();
                                io.ktor.client.plugins.api.c cVar2 = (io.ktor.client.plugins.api.c) aVar.f11313f;
                                if (StringsKt.T(eVar.b) || StringsKt.T(eVar.f24767c)) {
                                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, null, null, new com.moengage.richnotification.internal.i(hVar, 25), 6);
                                    return false;
                                }
                                if (cVar2 == null) {
                                    return false;
                                }
                                RemoteViews remoteViewsF = hVar.f();
                                k kVar = new k(tVar);
                                k.j((com.moengage.richnotification.internal.models.i) cVar2.f85983c, remoteViewsF, com.moengage.richnotification.b.collapsedRootView);
                                k.n(remoteViewsF, eVar, in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.p(context), (com.moengage.richnotification.internal.models.g) aVar.f11316i);
                                if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                    kVar.e(remoteViewsF, com.moengage.richnotification.b.collapsedRootView, aVar, bVar);
                                } else {
                                    kVar.p(context, remoteViewsF, aVar, bVar);
                                    if (d0.A(dVar, tVar)) {
                                        k.c(remoteViewsF, context, bVar);
                                    }
                                }
                                kVar.i(remoteViewsF, aVar, dVar);
                                k.f(context, remoteViewsF, com.moengage.richnotification.b.collapsedRootView, aVar, bVar);
                                bVar.b.x = remoteViewsF;
                                return z;
                            } catch (Throwable th) {
                                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.richnotification.internal.i(hVar, 26), 4);
                                return false;
                            }
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                    case 110364485:
                        tVar = tVar2;
                        z = true;
                        if (str.equals("timer")) {
                            if (!(aVar instanceof com.moengage.richnotification.internal.models.m)) {
                                return false;
                            }
                            com.moengage.richnotification.internal.models.m mVar = (com.moengage.richnotification.internal.models.m) aVar;
                            Context context2 = this.b;
                            com.moengage.pushbase.internal.model.b bVar2 = this.f24794d;
                            t tVar3 = this.f24795e;
                            f2 f2Var = new f2(context2, mVar, bVar2, tVar3, jVar);
                            com.moengage.pushbase.internal.model.b bVar3 = (com.moengage.pushbase.internal.model.b) f2Var.f1068c;
                            k kVar2 = (k) f2Var.f1071f;
                            io.ktor.client.plugins.api.c cVar3 = (io.ktor.client.plugins.api.c) mVar.f11313f;
                            com.moengage.pushbase.model.e eVar2 = (com.moengage.pushbase.model.e) mVar.f11311d;
                            if (cVar3 == null) {
                                return false;
                            }
                            tVar3.a().getClass();
                            if (StringsKt.T(eVar2.b) || StringsKt.T(eVar2.f24767c)) {
                                com.moengage.core.internal.logger.g.a(tVar3.a(), 2, null, null, new i(f2Var, 8), 6);
                                return false;
                            }
                            com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new l(f2Var, i2), 7);
                            ArrayList arrayList = (ArrayList) cVar3.f85984d;
                            ArrayList arrayList2 = (ArrayList) cVar3.f85984d;
                            if (arrayList.isEmpty()) {
                                return false;
                            }
                            RemoteViews remoteViews = new RemoteViews(context2.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l() ? in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.r(com.moengage.richnotification.c.moe_rich_push_timer_collapsed_small_layout_decorated_style, com.moengage.richnotification.c.moe_rich_push_timer_collapsed_layout_decorated_style, tVar3) : com.moengage.richnotification.c.moe_rich_push_timer_collapsed_layout);
                            kVar2.getClass();
                            k.m(remoteViews, eVar2);
                            if (!arrayList2.isEmpty()) {
                                for (com.moengage.richnotification.internal.models.n nVar : ((com.moengage.richnotification.internal.models.a) arrayList2.get(0)).b) {
                                    if (nVar.b == 1 && (nVar instanceof com.moengage.richnotification.internal.models.d)) {
                                        f2Var.C(remoteViews, (com.moengage.richnotification.internal.models.d) nVar);
                                    }
                                }
                            }
                            Context context3 = (Context) f2Var.f1067a;
                            int i4 = com.moengage.richnotification.b.collapsedRootView;
                            com.moengage.richnotification.internal.models.m mVar2 = (com.moengage.richnotification.internal.models.m) f2Var.b;
                            kVar2.getClass();
                            k.f(context3, remoteViews, i4, mVar2, bVar3);
                            bVar3.b.x = remoteViews;
                            return z;
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                    case 1346137115:
                        tVar = tVar2;
                        if (str.equals("timerWithProgressbar")) {
                            if (!(aVar instanceof com.moengage.richnotification.internal.models.m)) {
                                return false;
                            }
                            com.moengage.richnotification.internal.models.m mVar3 = (com.moengage.richnotification.internal.models.m) aVar;
                            Context context4 = this.b;
                            com.moengage.pushbase.internal.model.b bVar4 = this.f24794d;
                            t tVar4 = this.f24795e;
                            z = true;
                            f2 f2Var2 = new f2(context4, mVar3, bVar4, tVar4, jVar);
                            com.moengage.pushbase.internal.model.b bVar5 = (com.moengage.pushbase.internal.model.b) f2Var2.f1068c;
                            k kVar3 = (k) f2Var2.f1071f;
                            io.ktor.client.plugins.api.c cVar4 = (io.ktor.client.plugins.api.c) mVar3.f11313f;
                            com.moengage.pushbase.model.e eVar3 = (com.moengage.pushbase.model.e) mVar3.f11311d;
                            if (cVar4 == null) {
                                return false;
                            }
                            if (StringsKt.T(eVar3.b)) {
                                com.moengage.core.internal.logger.g.a(tVar4.a(), 2, null, null, new i(f2Var2, 12), 6);
                                return false;
                            }
                            com.moengage.core.internal.logger.g.a(tVar4.a(), 0, null, null, new l(f2Var2, 3), 7);
                            ArrayList arrayList3 = (ArrayList) cVar4.f85984d;
                            ArrayList arrayList4 = (ArrayList) cVar4.f85984d;
                            if (arrayList3.isEmpty()) {
                                return false;
                            }
                            PermissionMissingError permissionMissingError = new PermissionMissingError("Timer with Progress bar push template received but doesn't have the permission to Schedule Exact Alarm");
                            if (com.google.android.play.core.appupdate.b.f22620c && !v0.l(context4)) {
                                com.moengage.core.internal.global.b.a().execute(new com.moengage.core.internal.debugger.a(permissionMissingError, 0));
                            }
                            RemoteViews remoteViews2 = new RemoteViews(context4.getPackageName(), in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l() ? v0.l(context4) ? in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.r(com.moengage.richnotification.c.moe_rich_push_progressbar_collapsed_small_layout_decroated_style, com.moengage.richnotification.c.moe_rich_push_progressbar_collapsed_layout_decroated_style, tVar4) : in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.r(com.moengage.richnotification.c.moe_rich_push_timer_with_title_collapsed_small_layout_decroated_style, com.moengage.richnotification.c.moe_rich_push_timer_with_title_collapsed_layout_decroated_style, tVar4) : com.moengage.richnotification.c.moe_rich_push_progressbar_collapsed_layout);
                            kVar3.getClass();
                            k.m(remoteViews2, eVar3);
                            if (!arrayList4.isEmpty()) {
                                for (com.moengage.richnotification.internal.models.n nVar2 : ((com.moengage.richnotification.internal.models.a) arrayList4.get(0)).b) {
                                    int i5 = nVar2.b;
                                    if (i5 == 1 && (nVar2 instanceof com.moengage.richnotification.internal.models.d)) {
                                        f2Var2.C(remoteViews2, (com.moengage.richnotification.internal.models.d) nVar2);
                                    } else if (i5 == 2 && (nVar2 instanceof com.moengage.richnotification.internal.models.l)) {
                                        f2Var2.D(remoteViews2);
                                    }
                                }
                            }
                            Context context5 = (Context) f2Var2.f1067a;
                            int i6 = com.moengage.richnotification.b.collapsedRootView;
                            com.moengage.richnotification.internal.models.m mVar4 = (com.moengage.richnotification.internal.models.m) f2Var2.b;
                            kVar3.getClass();
                            k.f(context5, remoteViews2, i6, mVar4, bVar5);
                            bVar5.b.x = remoteViews2;
                            return z;
                        }
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                    case 1670997095:
                        if (str.equals("imageBanner")) {
                            h hVar2 = new h(context, aVar, bVar, tVar2, 0);
                            z zVar = bVar.b;
                            try {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.richnotification.internal.i(hVar2, 17), 7);
                                io.ktor.client.plugins.api.c cVar5 = (io.ktor.client.plugins.api.c) aVar.f11313f;
                                if (cVar5 != null && (cVar5 instanceof com.moengage.richnotification.internal.models.e)) {
                                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new e(i3, hVar2, cVar5), 7);
                                    RemoteViews remoteViewsE = hVar2.e();
                                    if (((ArrayList) ((com.moengage.richnotification.internal.models.e) cVar5).f85984d).isEmpty()) {
                                        return false;
                                    }
                                    k kVar4 = new k(tVar2);
                                    k.j((com.moengage.richnotification.internal.models.i) ((com.moengage.richnotification.internal.models.e) cVar5).f85983c, remoteViewsE, com.moengage.richnotification.b.collapsedRootView);
                                    if (in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.l()) {
                                        zVar.f9700m = z.d("");
                                    } else {
                                        hVar2.b(kVar4, remoteViewsE, ((com.moengage.richnotification.internal.models.e) cVar5).f24825e);
                                    }
                                    com.moengage.richnotification.internal.models.a aVar2 = (com.moengage.richnotification.internal.models.a) ((ArrayList) ((com.moengage.richnotification.internal.models.e) cVar5).f85984d).get(0);
                                    if (aVar2.b.isEmpty()) {
                                        return false;
                                    }
                                    com.moengage.richnotification.internal.models.n nVar3 = (com.moengage.richnotification.internal.models.n) aVar2.b.get(0);
                                    if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(nVar3.f24842a) && k.h(kVar4, context, bVar, aVar, remoteViewsE, (com.moengage.richnotification.internal.models.h) nVar3, aVar2, null, hVar2.j(true), 64)) {
                                        k.f(context, remoteViewsE, com.moengage.richnotification.b.collapsedRootView, aVar, bVar);
                                        zVar.x = remoteViewsE;
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            } catch (Throwable th2) {
                                com.moengage.core.internal.logger.g.a(tVar2.a(), 1, th2, null, new com.moengage.richnotification.internal.i(hVar2, 18), 4);
                                return false;
                            }
                        }
                    default:
                        tVar = tVar2;
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new e(this, i2), 7);
                        return false;
                }
                break;
            default:
                return b();
        }
    }
}

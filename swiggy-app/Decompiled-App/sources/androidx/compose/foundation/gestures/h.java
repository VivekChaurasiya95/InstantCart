package androidx.compose.foundation.gestures;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.DropUnlessLifecycleKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.genai.common.GenAiException;
import com.moengage.core.internal.data.reports.ReportSyncTriggerPoint;
import com.moengage.core.internal.data.reports.work.DataSyncWorker;
import com.moengage.pushbase.push.PushMessageListener;
import com.swiggy.android.dw.schema.properties.p7;
import com.swiggy.android.dw.schema.properties.u7;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.android.addresskit.models.SearchedLocationUiDataConfiguration;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3356a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f3358d;

    public /* synthetic */ h(int i2, Object obj, Object obj2, Object obj3) {
        this.f3356a = i2;
        this.b = obj;
        this.f3357c = obj2;
        this.f3358d = obj3;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        View viewG;
        int width;
        int i2;
        int height;
        int i3 = this.f3356a;
        int i4 = 1;
        Object obj = this.f3358d;
        Object obj2 = this.f3357c;
        Object obj3 = this.b;
        switch (i3) {
            case 0:
                i iVar = (i) obj3;
                r1 r1Var = (r1) obj2;
                c cVar = (c) obj;
                androidx.appcompat.app.w wVar = iVar.t;
                while (true) {
                    androidx.compose.runtime.collection.c cVar2 = (androidx.compose.runtime.collection.c) wVar.f330a;
                    int i5 = cVar2.f6311c;
                    if (i5 != 0) {
                        if (i5 == 0) {
                            com.google.gson.internal.c.u("MutableVector is empty.");
                            return null;
                        }
                        androidx.compose.ui.geometry.c cVar3 = (androidx.compose.ui.geometry.c) ((f) cVar2.f6310a[i5 - 1]).f3350a.invoke();
                        if (cVar3 == null ? true : i.c1(iVar, cVar3, 0L, 0L, 3)) {
                            androidx.compose.runtime.collection.c cVar4 = (androidx.compose.runtime.collection.c) wVar.f330a;
                            kotlinx.coroutines.m mVar = ((f) cVar4.k(cVar4.f6311c - 1)).b;
                            Unit unit = Unit.f87273a;
                            kotlin.k kVar = Result.b;
                            mVar.resumeWith(unit);
                        }
                    }
                }
                if (iVar.u) {
                    androidx.compose.ui.geometry.c cVar5 = (androidx.compose.ui.geometry.c) iVar.s.invoke();
                    if (((cVar5 == null || !i.c1(iVar, cVar5, 0L, 0L, 3)) ? 0 : 1) != 0) {
                        iVar.u = false;
                    }
                }
                r1Var.f3425e = i.a1(iVar, cVar, 0L);
                return Unit.f87273a;
            case 1:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) obj2;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) ((androidx.compose.runtime.a0) obj3).getValue();
                return new androidx.compose.foundation.lazy.n(d0Var, lVar, (androidx.compose.foundation.lazy.d) obj, new androidx.compose.foundation.lazy.layout.o1((IntRange) d0Var.f3759e.f4291f.getValue(), lVar));
            case 2:
                return new androidx.compose.foundation.pager.v((kotlin.jvm.functions.d) ((androidx.compose.runtime.h1) obj3).getValue(), (Function1) ((androidx.compose.runtime.h1) obj2).getValue(), ((Number) ((Function0) obj).invoke()).intValue());
            case 3:
                androidx.compose.runtime.composer.gapbuffer.b bVar = (androidx.compose.runtime.composer.gapbuffer.b) obj3;
                androidx.compose.runtime.composer.gapbuffer.k kVar2 = (androidx.compose.runtime.composer.gapbuffer.k) obj2;
                androidx.compose.runtime.composer.gapbuffer.changelist.l0 l0Var = (androidx.compose.runtime.composer.gapbuffer.changelist.l0) obj;
                if (bVar != null) {
                    kVar2.a(kVar2.c(bVar) - kVar2.t);
                }
                List listL = coil3.svg.internal.a.l(kVar2, null, kVar2.t, null);
                androidx.compose.runtime.tooling.b bVar2 = (androidx.compose.runtime.tooling.b) CollectionsKt.d0(listL);
                Integer num = bVar2 != null ? bVar2.b : null;
                List listF = l0Var.f(num);
                if (num != null && !listF.isEmpty()) {
                    listF = CollectionsKt.j0(CollectionsKt.P(listF, 1), kotlin.collections.z.c(new androidx.compose.runtime.tooling.b(((androidx.compose.runtime.tooling.b) CollectionsKt.U(listF)).f6804a, null, num)));
                }
                return new androidx.compose.runtime.tooling.a(CollectionsKt.j0(listF, listL), l0Var.g());
            case 4:
                return DropUnlessLifecycleKt.dropUnlessStateIsAtLeast$lambda$1$0((LifecycleOwner) obj3, (Lifecycle.State) obj2, (Function0) obj);
            case 5:
                Function0 function0 = (Function0) obj;
                int size = ((ArrayList) obj3).size() - ((androidx.navigation3.scene.b) obj2).i().size();
                for (int i6 = 0; i6 < size; i6++) {
                    function0.invoke();
                }
                return Unit.f87273a;
            case 6:
                UUID uuid = (UUID) obj2;
                androidx.work.g gVar = (androidx.work.g) obj;
                String string = uuid.toString();
                androidx.work.r rVarE = androidx.work.r.e();
                String str = androidx.work.impl.utils.t.f12773c;
                rVarE.a(str, "Updating progress for " + uuid + " (" + gVar + ")");
                WorkDatabase workDatabase = ((androidx.work.impl.utils.t) obj3).f12774a;
                workDatabase.c();
                try {
                    androidx.work.impl.model.s sVarJ = workDatabase.D().j(string);
                    if (sVarJ == null) {
                        throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    if (sVarJ.b == WorkInfo$State.RUNNING) {
                        androidx.work.impl.model.n nVar = new androidx.work.impl.model.n(string, gVar);
                        androidx.work.impl.model.o oVarC = workDatabase.C();
                        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) oVarC.b;
                        workDatabase_Impl.b();
                        workDatabase_Impl.c();
                        try {
                            ((androidx.work.impl.model.b) oVarC.f12637c).s(nVar);
                            workDatabase_Impl.v();
                            workDatabase_Impl.r();
                        } catch (Throwable th) {
                            workDatabase_Impl.r();
                            throw th;
                        }
                    } else {
                        androidx.work.r.e().h(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
                    }
                    workDatabase.v();
                    workDatabase.r();
                    return null;
                } catch (Throwable th2) {
                    try {
                        androidx.work.r.e().d(str, "Error updating Worker progress", th2);
                        throw th2;
                    } catch (Throwable th3) {
                        workDatabase.r();
                        throw th3;
                    }
                }
            case 7:
                StringBuilder sb = new StringBuilder();
                androidx.compose.ui.unit.a.z(sb, ((DataSyncWorker) obj3).f24051g, " doWork() : Sync Type: ", (String) obj2, ", Trigger Point: ");
                sb.append((ReportSyncTriggerPoint) obj);
                return sb.toString();
            case 8:
                return ((String) obj3) + " [ " + ((String) obj2) + " = " + obj + " ]";
            case 9:
                Bitmap bitmap = (Bitmap) obj;
                StringBuilder sb2 = new StringBuilder("PushBase_9.5.0_MemoryCache getBitmapFromUrl(): Cache for image ");
                ((com.moengage.pushbase.internal.e) obj3).getClass();
                sb2.append((String) obj2);
                sb2.append(" exists - ");
                sb2.append(bitmap != null);
                return sb2.toString();
            case 10:
                ((com.moengage.pushbase.internal.k) obj3).f24691d.c((Context) obj2, (Bundle) ((com.moengage.pushbase.model.f) obj).f24754c);
                return Unit.f87273a;
            case 11:
                PushMessageListener pushMessageListener = ((com.moengage.pushbase.internal.k) obj3).f24691d;
                pushMessageListener.getClass();
                ((Context) obj2).getClass();
                ((Bundle) obj).getClass();
                com.moengage.core.internal.logger.g.a(pushMessageListener.f24769a.a(), 0, null, null, new com.moengage.pushbase.push.a(pushMessageListener, 3), 7);
                return Unit.f87273a;
            case 12:
                PushMessageListener pushMessageListener2 = ((com.moengage.pushbase.internal.k) obj3).f24691d;
                Bundle bundle = (Bundle) ((com.moengage.pushbase.model.d) obj).f24754c;
                pushMessageListener2.getClass();
                ((Context) obj2).getClass();
                bundle.getClass();
                com.moengage.core.internal.logger.g.a(pushMessageListener2.f24769a.a(), 0, null, null, new com.moengage.pushbase.push.a(pushMessageListener2, 1), 7);
                return Unit.f87273a;
            case 13:
                com.swiggy.android.dw.renderer.compose.h hVar = (com.swiggy.android.dw.renderer.compose.h) obj3;
                com.swiggy.android.dw.schema.properties.v0 v0Var = (com.swiggy.android.dw.schema.properties.v0) obj2;
                Map map = (Map) obj;
                hVar.getClass();
                v0Var.getClass();
                if (v0Var instanceof com.swiggy.android.dw.schema.properties.u0) {
                    hVar.f25506d.invoke(((com.swiggy.android.dw.schema.properties.u0) v0Var).b);
                } else {
                    if (!(v0Var instanceof com.swiggy.android.dw.schema.properties.q0)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    com.swiggy.android.dw.schema.properties.q0 q0Var = (com.swiggy.android.dw.schema.properties.q0) v0Var;
                    in.swiggy.android.widget.item.meals.g gVar2 = (in.swiggy.android.widget.item.meals.g) hVar.f25511i.get(q0Var.b);
                    if (gVar2 != null) {
                        gVar2.a(q0Var.f26243c);
                    }
                }
                if (map != null) {
                    for (u7 u7Var : map.values()) {
                        if (u7Var instanceof p7) {
                            ((in.swiggy.android.widget.dynamic.widget.compose.factory.i) hVar.f25508f.b).f71222d.b(u7Var);
                        }
                    }
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar6 = (in.swiggy.address.formV2.statemanagers.buildingPhoto.c) obj3;
                Function0 function1 = (Function0) obj2;
                Function0 function2 = (Function0) obj;
                if ((cVar6 instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b) && ((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar6).b == LoadState.FAILED) {
                    function1.invoke();
                } else {
                    function2.invoke();
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, Haptic.Weak);
                ((Function1) obj2).invoke((in.swiggy.address.searchLocation.sources.data.k) obj);
                return Unit.f87273a;
            case 16:
                in.swiggy.address.v5.ui.errorDialog.c cVar7 = ((in.swiggy.address.v5.e) obj3).v;
                cVar7.getClass();
                kotlinx.coroutines.flow.q0 q0Var2 = cVar7.b;
                in.swiggy.address.v5.ui.errorDialog.data.i iVar2 = new in.swiggy.address.v5.ui.errorDialog.data.i("Oops, we are unable to identify current location", "Search Manually", "Retry", true, in.swiggy.address.v5.ui.errorDialog.data.g.f29040a, new in.swiggy.address.v5.ui.errorDialog.data.e((String) obj2, (SearchedLocationUiDataConfiguration) obj));
                q0Var2.getClass();
                q0Var2.l(null, iVar2);
                return Unit.f87273a;
            case 17:
                Integer num2 = (Integer) obj2;
                String str2 = (String) obj;
                androidx.recyclerview.widget.d1 layoutManager = ((RecyclerView) obj3).getLayoutManager();
                if (layoutManager != null && (viewG = layoutManager.G(num2.intValue())) != null) {
                    Rect rect = new Rect();
                    boolean localVisibleRect = viewG.getLocalVisibleRect(rect);
                    double dHeight = (((double) rect.height()) / ((double) viewG.getMeasuredHeight())) * 100.0d;
                    if (!localVisibleRect) {
                        dHeight = 0.0d;
                    }
                    if (dHeight > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                        androidx.databinding.z zVarD = androidx.databinding.h.d(LayoutInflater.from(viewG.getContext()), in.swiggy.android.filters.g.menu_rating_tooltip, null, false, null);
                        zVarD.getClass();
                        in.swiggy.android.filters.databinding.i iVar3 = (in.swiggy.android.filters.databinding.i) zVarD;
                        View view = iVar3.f10142e;
                        PopupWindow popupWindow = in.swiggy.android.g.b;
                        if (popupWindow == null) {
                            Context context = viewG.getContext();
                            context.getClass();
                            view.getClass();
                            int dimensionPixelOffset = viewG.getContext().getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_230dp);
                            int i7 = in.swiggy.android.filters.i.DlsCkFadeInFadeOutToolTipAnimation;
                            ColorDrawable colorDrawable = new ColorDrawable(0);
                            PopupWindow popupWindow2 = new PopupWindow(context);
                            popupWindow2.setContentView(view);
                            popupWindow2.setOutsideTouchable(true);
                            popupWindow2.setWidth(dimensionPixelOffset);
                            popupWindow2.setHeight(-2);
                            popupWindow2.setAnimationStyle(i7);
                            popupWindow2.setBackgroundDrawable(colorDrawable);
                            in.swiggy.android.g.b = popupWindow2;
                        } else if (popupWindow.isShowing()) {
                            PopupWindow popupWindow3 = in.swiggy.android.g.b;
                            if (popupWindow3 != null) {
                                popupWindow3.dismiss();
                            }
                            in.swiggy.android.g.b = null;
                            Context context2 = viewG.getContext();
                            context2.getClass();
                            view.getClass();
                            int dimensionPixelOffset2 = viewG.getContext().getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_230dp);
                            int i8 = in.swiggy.android.filters.i.DlsCkFadeInFadeOutToolTipAnimation;
                            ColorDrawable colorDrawable2 = new ColorDrawable(0);
                            PopupWindow popupWindow4 = new PopupWindow(context2);
                            popupWindow4.setContentView(view);
                            popupWindow4.setOutsideTouchable(true);
                            popupWindow4.setWidth(dimensionPixelOffset2);
                            popupWindow4.setHeight(-2);
                            popupWindow4.setAnimationStyle(i8);
                            popupWindow4.setBackgroundDrawable(colorDrawable2);
                            in.swiggy.android.g.b = popupWindow4;
                        }
                        DlsTextView dlsTextView = iVar3.w;
                        View view2 = iVar3.y;
                        dlsTextView.setText(str2);
                        view.getClass();
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.filters.b.tool_tip_popup_show);
                        animationLoadAnimation.getClass();
                        view.startAnimation(animationLoadAnimation);
                        view.animate();
                        iVar3.x.setOnClickListener(new com.google.android.exoplayer2.ui.a0(i4));
                        int[] iArr = new int[2];
                        viewG.getLocationOnScreen(iArr);
                        androidx.appcompat.view.menu.d dVar = new androidx.appcompat.view.menu.d(viewG, 4);
                        if (num2.intValue() >= 2) {
                            view2.setTranslationX(viewG.getContext().getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_210dp) - view2.getTranslationX());
                            width = viewG.getWidth() + (iArr[0] - viewG.getContext().getResources().getDimensionPixelOffset(in.swiggy.android.commonsui.ui.g.dimen_230dp));
                            i2 = iArr[1];
                            height = viewG.getHeight();
                        } else {
                            width = iArr[0];
                            i2 = iArr[1];
                            height = viewG.getHeight();
                        }
                        int i9 = height + i2;
                        PopupWindow popupWindow5 = in.swiggy.android.g.b;
                        if (popupWindow5 != null && !popupWindow5.isShowing()) {
                            try {
                                PopupWindow popupWindow6 = in.swiggy.android.g.b;
                                if (popupWindow6 != null) {
                                    in.swiggy.android.nux.fragments.b.f0(popupWindow6, viewG, width, i9);
                                }
                                viewG.postDelayed(new com.moengage.campaigns.core.internal.ulink.d(23, viewG, dVar), 1000L);
                                break;
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.footer.d) obj).f29285a.invoke();
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.a) obj).f29301h.invoke();
                return Unit.f87273a;
            case 20:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.f) obj).f29318c.invoke();
                return Unit.f87273a;
            case 21:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.g) obj).b.invoke();
                return Unit.f87273a;
            case 22:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.j) obj).f29342c.invoke();
                return Unit.f87273a;
            case 23:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.i) obj).f29338c.invoke();
                return Unit.f87273a;
            case 24:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.l) obj).b.invoke();
                return Unit.f87273a;
            case 25:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.m) obj).f29359f.invoke();
                return Unit.f87273a;
            case 26:
                in.swiggy.android.accounts.components.data.header.k kVar3 = (in.swiggy.android.accounts.components.data.header.k) obj;
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                kVar3.f29351c.invoke();
                kVar3.f29353e.invoke(kVar3);
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.n) obj).f29362c.invoke();
                return Unit.f87273a;
            case 28:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.q) obj).f29375e.invoke();
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.grid.meals.view.di.a.C((View) obj3, (Haptic) obj2);
                ((in.swiggy.android.accounts.components.data.header.p) obj).f29369c.invoke();
                return Unit.f87273a;
        }
    }
}

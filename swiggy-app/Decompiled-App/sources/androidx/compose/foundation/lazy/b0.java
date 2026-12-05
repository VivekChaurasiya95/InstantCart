package androidx.compose.foundation.lazy;

import android.app.Activity;
import android.content.Context;
import android.content.IntentSender;
import android.widget.FrameLayout;
import androidx.compose.foundation.lazy.layout.a1;
import androidx.compose.runtime.y2;
import androidx.compose.ui.graphics.w0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import in.swiggy.android.bottombar.DynamicBottomBar;
import in.swiggy.android.mxn.feature.dineout.entityTile.ui.EntityMastHeadWidgetItem;
import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3741a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3742c;

    public /* synthetic */ b0(in.swiggy.android.apputils.appUpdate.e eVar, Activity activity, int i2) {
        this.f3741a = 4;
        this.f3742c = activity;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02b8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float fIntValue;
        List alternatives;
        String str;
        String str2;
        Function1 function1;
        androidx.compose.foundation.pager.i iVar;
        int i2 = this.f3741a;
        int iQ = 0;
        Object obj2 = null;
        dashItem = null;
        DashItem dashItem = null;
        int i3 = this.b;
        Object obj3 = this.f3742c;
        switch (i2) {
            case 0:
                a1 a1Var = (a1) obj;
                x xVar = ((d0) obj3).f3756a;
                androidx.compose.runtime.snapshots.f fVarD = androidx.compose.runtime.snapshots.q.d();
                androidx.compose.runtime.snapshots.q.j(fVarD, androidx.compose.runtime.snapshots.q.g(fVarD), fVarD != null ? fVarD.e() : null);
                xVar.a(a1Var, i3);
                return Unit.f87273a;
            case 1:
                a1 a1Var2 = (a1) obj;
                androidx.compose.foundation.lazy.grid.t tVar = ((androidx.compose.foundation.lazy.grid.y) obj3).f3880a;
                androidx.compose.runtime.snapshots.f fVarD2 = androidx.compose.runtime.snapshots.q.d();
                androidx.compose.runtime.snapshots.q.j(fVarD2, androidx.compose.runtime.snapshots.q.g(fVarD2), fVarD2 != null ? fVarD2.e() : null);
                tVar.a(a1Var2, i3);
                return Unit.f87273a;
            case 2:
                return Boolean.valueOf(((List) obj).addAll(i3, (Collection) obj3));
            case 3:
                Context context = (Context) obj;
                context.getClass();
                StyledPlayerView styledPlayerView = new StyledPlayerView(context);
                styledPlayerView.setPlayer((com.google.android.exoplayer2.r) obj3);
                styledPlayerView.setUseController(false);
                styledPlayerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                styledPlayerView.setResizeMode(i3);
                return styledPlayerView;
            case 4:
                Activity activity = (Activity) obj3;
                int i4 = this.b;
                com.google.android.play.core.appupdate.a aVar = (com.google.android.play.core.appupdate.a) obj;
                aVar.getClass();
                try {
                    com.google.android.play.core.appupdate.m mVarA = com.google.android.play.core.appupdate.m.a(0);
                    if (activity != null) {
                        if ((aVar.c(mVarA) != null ? 1 : 0) != 0 && !aVar.f22618f) {
                            aVar.f22618f = true;
                            activity.startIntentSenderForResult(aVar.c(mVarA).getIntentSender(), i4, null, 0, 0, 0, null);
                        }
                        break;
                    }
                } catch (IntentSender.SendIntentException e2) {
                    in.swiggy.android.commons.utils.w.e("SwiggyAppUpdateManagerV2", "Sending pending intent failed: " + e2.getMessage());
                }
                return Unit.f87273a;
            case 5:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i5 = DynamicBottomBar.f30774h;
                ((DynamicBottomBar) obj3).d(i3, !zBooleanValue);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.cappingsdk.periodic.data.models.a aVar2 = (in.swiggy.android.cappingsdk.periodic.data.models.a) obj;
                aVar2.getClass();
                return in.swiggy.android.cappingsdk.periodic.data.models.a.a(aVar2, ((in.swiggy.android.cappingsdk.periodic.data.models.d) obj3).f30978c, null, false, this.b, System.currentTimeMillis(), 5);
            case 7:
                androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj;
                h0Var.getClass();
                androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (bVar.h() & 4294967295L));
                float fFloatValue = ((Number) ((y2) obj3).getValue()).floatValue();
                if (fIntBitsToFloat < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat = 0.0f;
                }
                Integer numValueOf = i3 > 0 ? Integer.valueOf(i3) : null;
                if (numValueOf != null) {
                    fIntValue = numValueOf.intValue();
                    if (fIntValue > fIntBitsToFloat) {
                        fIntValue = fIntBitsToFloat;
                    }
                } else {
                    fIntValue = fIntBitsToFloat;
                }
                if (fFloatValue < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fFloatValue = 0.0f;
                }
                float f2 = fIntValue + fFloatValue;
                float f3 = f2 > fIntBitsToFloat ? fIntBitsToFloat : f2;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (bVar.h() >> 32));
                androidx.work.impl.model.z zVar = bVar.b;
                long jY = zVar.y();
                zVar.k().save();
                try {
                    ((androidx.appcompat.app.v) zVar.b).g(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, fIntBitsToFloat2, f3, 1);
                    h0Var.a();
                    return Unit.f87273a;
                } finally {
                    defpackage.w.C(zVar, jY);
                }
            case 8:
                in.swiggy.android.dash.alternativeselection.f fVar = (in.swiggy.android.dash.alternativeselection.f) obj3;
                ((in.swiggy.android.dash.alternativeselection.list.a) obj).getClass();
                in.swiggy.android.dash.alternativeselection.c cVar = fVar.I;
                DashItem dashItem2 = fVar.b;
                if (dashItem2 != null && (alternatives = dashItem2.getAlternatives()) != null) {
                    dashItem = (DashItem) alternatives.get(i3);
                }
                cVar.invoke(dashItem);
                return Unit.f87273a;
            case 9:
                in.swiggy.android.discovery.category.c cVar2 = (in.swiggy.android.discovery.category.c) obj3;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                ObservableInt observableInt = cVar2.w;
                dagger.a aVar3 = cVar2.f41663e;
                ObservableArrayList observableArrayList = cVar2.v;
                if (i3 >= 0 && i3 < observableArrayList.size() && i3 != observableInt.b) {
                    cVar2.f41669k.invoke();
                    in.swiggy.android.bottombar.j jVar = (in.swiggy.android.bottombar.j) CollectionsKt.W(i3, observableArrayList);
                    if (jVar != null && (function1 = jVar.o) != null) {
                        function1.invoke(Integer.valueOf(observableInt.b));
                    }
                    in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) aVar3.get();
                    String strU3 = in.swiggy.android.discovery.category.c.U3(cVar2.E);
                    int i6 = i3 + 1;
                    in.swiggy.android.bottombar.j jVar2 = (in.swiggy.android.bottombar.j) CollectionsKt.W(i3, observableArrayList);
                    String strU4 = in.swiggy.android.discovery.category.c.U3(jVar2 != null ? jVar2.f30804a : null);
                    if (strU4 == null) {
                        strU4 = "";
                    }
                    in.swiggy.android.analytics.gtm.c cVarS = aVar4.s(strU3, "click-bottom-bar", "category_bar", i6, strU4, cVar2.V3(i3));
                    cVarS.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) aVar3.get()).d(cVarS);
                    in.swiggy.android.bottombar.j jVar3 = (in.swiggy.android.bottombar.j) CollectionsKt.W(i3, observableArrayList);
                    if (jVar3 != null && (str2 = jVar3.z) != null && !StringsKt.T(str2)) {
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) obj4;
                        String str3 = jVar3.f30804a;
                        str3.getClass();
                        in.swiggy.android.analytics.gtm.c cVarG = aVar5.g(str3, "bu-visited", str2, "-");
                        cVarG.getClass();
                        aVar5.a(cVarG);
                    }
                    if (zBooleanValue2) {
                        cVar2.x.f(i3);
                        observableInt.f(i3);
                        cVar2.W3(i3);
                        in.swiggy.android.bottombar.j jVar4 = (in.swiggy.android.bottombar.j) CollectionsKt.W(i3, observableArrayList);
                        if (jVar4 != null && (str = jVar4.f30804a) != null) {
                            cVar2.E = str;
                        }
                    }
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) obj3;
                String str4 = (String) obj;
                str4.getClass();
                if (in.swiggy.android.dlsutils.e.i(str4)) {
                    iQ = dVar.g().t(in.swiggy.android.dlsutils.e.f(str4, "button_background_primary"), i3);
                } else if (!StringsKt.T(str4)) {
                    iQ = com.facebook.appevents.internal.e.Q(str4, 0);
                }
                return Integer.valueOf(iQ);
            case 11:
                ((Boolean) obj).getClass();
                in.swiggy.android.mndutils.interfaces.p pVar = ((in.swiggy.android.dorestaurantdetail.factories.a) obj3).v;
                if (pVar != null) {
                    pVar.a(i3);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionNavigationService");
                throw null;
            case 12:
                in.swiggy.android.mvvm.viewmodels.k kVar = (in.swiggy.android.mvvm.viewmodels.k) obj3;
                ObservableField observableField = kVar.g2;
                ObservableInt observableInt2 = kVar.f2;
                ((String) obj).getClass();
                if (i3 == 2) {
                    observableField.f(kVar.f4().f(in.swiggy.dls.componentkit.f.icon_one_lite_horizontal_logo));
                    observableInt2.f(kVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_13dp));
                } else if (i3 != 4) {
                    observableField.f(kVar.f4().f(in.swiggy.android.commonsui.ui.h.one_logo_white));
                    observableInt2.f(kVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_12_5dp));
                } else {
                    observableField.f(kVar.f4().f(in.swiggy.dls.componentkit.f.dls_ck_one_blck_badge_green));
                    observableInt2.f(kVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                }
                return Unit.f87273a;
            case 13:
                EntityMastHeadWidgetItem entityMastHeadWidgetItem = (EntityMastHeadWidgetItem) obj3;
                entityMastHeadWidgetItem.v.B.setText(entityMastHeadWidgetItem.getResources().getString(in.swiggy.dls.componentkit.l.dls_ck_image_counter, String.valueOf(((Integer) obj).intValue()), String.valueOf(i3)));
                return Unit.f87273a;
            case 14:
                return Integer.valueOf(((in.swiggy.android.mxn.grid.basevm.d) obj3).f59352c.t(((Integer) obj).intValue(), i3));
            case 15:
                ((androidx.compose.runtime.snapshots.s) obj3).put(Integer.valueOf(i3), Integer.valueOf((int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32)));
                return Unit.f87273a;
            case 16:
                w0 w0Var = (w0) obj;
                w0Var.getClass();
                androidx.compose.foundation.pager.z zVarM = ((androidx.compose.foundation.pager.c) obj3).m();
                int i7 = zVarM.b;
                List list = zVarM.f4439a;
                if (i7 <= 0) {
                    return Unit.f87273a;
                }
                for (Object obj5 : list) {
                    if (((androidx.compose.foundation.pager.i) obj5).f4384a == i3) {
                        obj2 = obj5;
                        iVar = (androidx.compose.foundation.pager.i) obj2;
                        if (iVar != null && (iVar = (androidx.compose.foundation.pager.i) CollectionsKt.firstOrNull(list)) == null) {
                            return Unit.f87273a;
                        }
                        w0Var.F((-(((i7 / 2.0f) + (((zVarM.f4440c + i7) * (i3 - iVar.f4384a)) + iVar.f4392j)) - (Float.intBitsToFloat((int) (w0Var.r >> 32)) / 2.0f))) * 0.25f);
                        return Unit.f87273a;
                    }
                }
                iVar = (androidx.compose.foundation.pager.i) obj2;
                if (iVar != null) {
                }
                w0Var.F((-(((i7 / 2.0f) + (((zVarM.f4440c + i7) * (i3 - iVar.f4384a)) + iVar.f4392j)) - (Float.intBitsToFloat((int) (w0Var.r >> 32)) / 2.0f))) * 0.25f);
                return Unit.f87273a;
            default:
                in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.d dVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.d) obj3;
                in.swiggy.dls.componentkit.util.f fVar2 = (in.swiggy.dls.componentkit.util.f) obj;
                fVar2.getClass();
                int i8 = in.swiggy.dls.componentkit.combinedinventory.paymodal.adapter.c.f80258a[fVar2.f82241a.ordinal()];
                if (i8 == 1) {
                    dVar2.Q(fVar2, i3, true);
                } else {
                    if (i8 != 2) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    dVar2.Q(fVar2, i3, false);
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b0(int i2, Object obj, int i3) {
        this.f3741a = i3;
        this.b = i2;
        this.f3742c = obj;
    }

    public /* synthetic */ b0(Object obj, int i2, int i3) {
        this.f3741a = i3;
        this.f3742c = obj;
        this.b = i2;
    }
}

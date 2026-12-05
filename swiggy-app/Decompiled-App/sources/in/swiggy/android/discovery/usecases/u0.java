package in.swiggy.android.discovery.usecases;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.discovery.overlay.OverlayState;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mndutils.navigation.k4;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayBackgroundScrollMasthead;
import in.swiggy.android.tejas.feature.instamart.pathways.model.PathwayItemColor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends androidx.recyclerview.widget.i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f42978a;

    public u0(v0 v0Var) {
        this.f42978a = v0Var;
    }

    @Override // androidx.recyclerview.widget.i1
    public final void c(RecyclerView recyclerView, int i2) {
        Object next;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        v0 v0Var = this.f42978a;
        o0 o0Var = v0Var.f42989h;
        m1 m1VarT4 = o0Var.t4();
        if (m1VarT4.f42893g && i2 == 0 && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) m1VarT4.f42889c.b) != null) {
            aVar.A = false;
        }
        if (v0Var.f42986e.o() == LayoutType.INSTAMART) {
            in.swiggy.android.mxn.feature.habitforming.j jVar = v0Var.f42992k;
            if (jVar != null) {
                jVar.c(i2);
            }
            if (i2 == 1) {
                ObservableArrayList observableArrayList = o0Var.f42916l;
                ArrayList arrayList = new ArrayList();
                for (Object obj : observableArrayList) {
                    if (obj instanceof in.swiggy.android.widget.clustercard.i) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((in.swiggy.android.widget.clustercard.i) next).h1());
                in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) next;
                if (iVar != null) {
                    iVar.x1(true);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:176:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:213:0x032a  */
    /* JADX WARN: Code duplicated, block: B:249:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:275:0x040d  */
    /* JADX WARN: Code duplicated, block: B:352:0x053b  */
    /* JADX WARN: Code duplicated, block: B:416:0x065a  */
    /* JADX WARN: Code duplicated, block: B:417:0x065e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0662  */
    /* JADX WARN: Code duplicated, block: B:421:0x066c  */
    /* JADX WARN: Code duplicated, block: B:422:0x066f  */
    /* JADX WARN: Code duplicated, block: B:425:0x0687  */
    /* JADX WARN: Code duplicated, block: B:429:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:430:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:464:0x069f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:466:0x0681 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x0658 A[EDGE_INSN: B:471:0x0658->B:415:0x0658 BREAK  A[LOOP:3: B:400:0x062a->B:474:0x062a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:476:0x062a A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.i1
    public final void d(RecyclerView recyclerView, int i2, int i3) {
        boolean z;
        ObservableBoolean observableBoolean;
        in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar;
        Integer numValueOf;
        int i4;
        int i5;
        Iterator it;
        Integer numValueOf2;
        Integer numValueOf3;
        boolean z2;
        View viewC;
        y0 y0Var;
        boolean z3;
        in.swiggy.android.clusterwidget.masthead.i iVar;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        y0 y0Var2;
        ObservableArrayList observableArrayList;
        String selectedTitleColor;
        String str;
        String str2;
        String textColor;
        String scrolledSelectedPathwayColor;
        String textColor2;
        boolean z4;
        in.swiggy.android.discovery.overlay.a aVar2;
        View viewC2;
        double dIntValue;
        boolean z5;
        y0 y0Var3;
        in.swiggy.android.discovery.utils.s sVar;
        y0 y0Var4;
        in.swiggy.android.discovery.viewmodels.n nVarU3;
        LifecycleCoroutineScope lifecycleScope;
        v0 v0Var = this.f42978a;
        in.swiggy.android.discovery.pageviewmodels.f0 f0Var = v0Var.f42991j;
        o0 o0Var = v0Var.f42989h;
        q qVar = v0Var.f42986e;
        Throwable th = null;
        int i6 = 0;
        if (qVar.c() == BusinessLine.Instamart) {
            in.swiggy.android.discovery.backToTop.c cVar = v0Var.f42987f;
            int i7 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) v0Var.f42988g).u().f12685c).heightPixels;
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            ObservableBoolean observableBoolean2 = cVar.n;
            if (cVar.p != null) {
                if (iComputeVerticalScrollOffset < i7) {
                    observableBoolean2.f(false);
                } else if (i3 < -30) {
                    observableBoolean2.f(true);
                } else if (i3 > 20) {
                    observableBoolean2.f(false);
                }
            }
            LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(recyclerView);
            if (lifecycleOwner != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                kotlinx.coroutines.n.w(lifecycleScope, null, null, new DiscoveryRVScrollUseCase$handleOnScrolled$1(v0Var, null), 3);
            }
        }
        int iComputeVerticalScrollOffset2 = recyclerView.computeVerticalScrollOffset();
        if (qVar.k() == DiscoveryType.LANDING) {
            int i8 = s0.f42962a[qVar.o().ordinal()];
            if ((i8 == 1 || i8 == 2 || i8 == 3 || i8 == 4) && (y0Var4 = o0Var.f42909e) != null) {
                in.swiggy.android.discovery.pageviewmodels.k kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var4;
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) kVar.l4()).u().z();
                dagger.a aVar3 = kVar.t2;
                if (aVar3 == null) {
                    Intrinsics.l("lazyAppBarLayoutConfig");
                    throw null;
                }
                int iB = ((in.swiggy.android.clusterwidget.masthead.b) aVar3.get()).b();
                y yVar = kVar.L3;
                if (yVar != null && (nVarU3 = yVar.U3()) != null) {
                    numZ.getClass();
                    nVarU3.a4(iComputeVerticalScrollOffset2, numZ.intValue(), iB);
                }
            }
        }
        y0 y0Var5 = o0Var.f42909e;
        if (!(y0Var5 != null ? ((in.swiggy.android.discovery.pageviewmodels.k) y0Var5).e5() : false) || i3 == 0) {
            y0 y0Var6 = o0Var.f42909e;
            if ((y0Var6 != null ? ((in.swiggy.android.discovery.pageviewmodels.k) y0Var6).e5() : false) && iComputeVerticalScrollOffset2 == 0 && !o0Var.x2) {
                v0Var.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                com.bumptech.glide.f.n(300L, new r0(v0Var, i6));
            }
        } else {
            float f2 = v0Var.p + i3;
            v0Var.p = f2;
            if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                v0Var.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            float f3 = 300.0f - v0Var.p;
            float f4 = f3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? 1.0f - (f3 / 300.0f) : 1.0f;
            if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || iComputeVerticalScrollOffset2 == 0) {
                v0Var.p = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                o0Var.O4();
            } else {
                y0 y0Var7 = o0Var.f42909e;
                if (y0Var7 != null) {
                    in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var7;
                    ThemeType themeTypeO4 = kVar2.O4();
                    o oVar = kVar2.O3;
                    if (oVar != null) {
                        themeTypeO4.getClass();
                        oVar.H.f(8);
                        oVar.I.f(true);
                        q qVar2 = oVar.f42898d;
                        if (qVar2.o() == LayoutType.INSTAMART && qVar2.j().equals("im_category")) {
                            f4 = 1.0f;
                        }
                        oVar.G.f(f4);
                        if (f4 == 1.0f) {
                            oVar.y4(!oVar.r4(themeTypeO4));
                        }
                    }
                }
            }
        }
        androidx.recyclerview.widget.d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        int iD1 = linearLayoutManager != null ? linearLayoutManager.d1() : -1;
        int iB1 = linearLayoutManager != null ? linearLayoutManager.b1() : -1;
        if (iD1 != -1) {
            View viewC3 = linearLayoutManager != null ? linearLayoutManager.C(iD1) : null;
            if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                if (viewC3 == null || (y0Var3 = o0Var.f42909e) == null) {
                    z5 = false;
                } else {
                    try {
                        y yVar2 = ((in.swiggy.android.discovery.pageviewmodels.k) y0Var3).L3;
                        if (yVar2 == null || (sVar = (in.swiggy.android.discovery.utils.s) yVar2.e4().get()) == null || !sVar.f43225d.b || in.swiggy.android.nux.loginlimit.h.F(viewC3) <= 2.0d) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                    } catch (Exception unused) {
                    }
                }
                dIntValue = ((Number) v0Var.f42994m.getF87262a()).intValue();
            } else {
                dIntValue = 70.0d;
                z5 = false;
            }
            if (viewC3 != null && (in.swiggy.android.nux.loginlimit.h.F(viewC3) > dIntValue || z5)) {
                o0Var.p4.f(iD1, false);
            }
        } else {
            th = null;
        }
        int top = (linearLayoutManager == null || (viewC2 = linearLayoutManager.C(o0Var.Q3)) == null) ? -1 : viewC2.getTop();
        int iN = o0Var.y4().n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        int i9 = o0Var.Q3;
        if (i3 != 0) {
            i9++;
        }
        boolean z6 = (linearLayoutManager != null ? linearLayoutManager.Y0() : -1) == 0 && iComputeVerticalScrollOffset2 == 0;
        if (iB1 != -1 && i9 <= iB1 && o0Var.Q3 != -1 && (top == -1 || top <= (-iN))) {
            Integer num = (Integer) o0Var.o4().C.f43033m.b;
            if (!(num != null && num.intValue() == 0)) {
                o0Var.B.getValue();
                v0Var.n.setValue(new in.swiggy.android.commons.utils.l(new k4(false)));
            }
        }
        o0Var.o4().C.b(linearLayoutManager);
        o0Var.P4(iComputeVerticalScrollOffset2);
        y0 y0Var8 = o0Var.f42909e;
        if (y0Var8 != null) {
            y yVarS4 = ((in.swiggy.android.discovery.pageviewmodels.k) y0Var8).s4();
            ObservableBoolean observableBoolean3 = yVarS4.g1;
            in.swiggy.android.commons.utils.a aVar4 = yVarS4.n;
            in.swiggy.android.discovery.overlay.a aVar5 = yVarS4.f43016h;
            o0 o0Var2 = yVarS4.f43015g;
            if (o0Var2.w4().B.b) {
                t1 t1VarW4 = o0Var2.w4();
                if (t1VarW4.x != null) {
                    if (i3 < 0) {
                        in.swiggy.android.discovery.overlay.a aVar6 = t1VarW4.L;
                        if ((aVar6 != null ? aVar6.b : th) == OverlayState.HIDDEN) {
                            t1VarW4.J = true;
                            if (aVar6 != null) {
                                aVar6.a(true);
                            }
                        }
                    } else if (i3 > 0 && iComputeVerticalScrollOffset2 > 30) {
                        if (t1VarW4.J) {
                            t1VarW4.J = false;
                            aVar2 = t1VarW4.L;
                            if (aVar2 != null) {
                                aVar2.a(false);
                            }
                        } else {
                            in.swiggy.android.discovery.overlay.a aVar7 = t1VarW4.L;
                            if ((aVar7 != null ? aVar7.b : th) == OverlayState.VISIBLE) {
                                t1VarW4.J = false;
                                aVar2 = t1VarW4.L;
                                if (aVar2 != null) {
                                    aVar2.a(false);
                                }
                            }
                        }
                    }
                }
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                in.swiggy.android.instamart_tooltip_kit.u.q();
            } else if (in.swiggy.android.dish.dishviewmodels.s.O(yVarS4.f43012d)) {
                boolean z7 = o0Var2.b4().f42822h.b;
                if (i3 >= 0) {
                    if (i3 > 0 && iComputeVerticalScrollOffset2 > 30 && (yVarS4.U1 || aVar5.f42024c == OverlayState.VISIBLE)) {
                        z4 = false;
                        yVarS4.U1 = false;
                        in.swiggy.android.discovery.utils.k kVar3 = yVarS4.S;
                        if (kVar3 == null) {
                            Intrinsics.l("hideOverlayV2Utils");
                            throw th;
                        }
                        kVar3.a();
                        aVar5.a(false);
                        if (!z7 && !com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar4).a())) {
                            aVar5.c(false);
                        }
                    }
                    if (iComputeVerticalScrollOffset2 < 10) {
                        observableBoolean3.f(z4);
                        observableBoolean3.b();
                    }
                } else if (!yVarS4.U1) {
                    yVarS4.U1 = true;
                    in.swiggy.android.discovery.utils.k kVar4 = yVarS4.S;
                    if (kVar4 == null) {
                        Intrinsics.l("hideOverlayV2Utils");
                        throw th;
                    }
                    kVar4.a();
                    aVar5.a(true);
                    if (!z7 && !com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) aVar4).a())) {
                        aVar5.c(true);
                    }
                }
                z4 = false;
                if (iComputeVerticalScrollOffset2 < 10) {
                    observableBoolean3.f(z4);
                    observableBoolean3.b();
                }
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            t1 t1VarW5 = o0Var.w4();
            Integer numValueOf4 = linearLayoutManager != null ? Integer.valueOf(linearLayoutManager.b1()) : th;
            t1VarW5.getClass();
            if (numValueOf4 != 0) {
                t1VarW5.P = numValueOf4.intValue() > 1;
            }
            in.swiggy.android.mxn.instamart.pathways.g gVar = t1VarW5.x;
            if (gVar != null) {
                boolean z8 = t1VarW5.P;
                ObservableInt observableInt = gVar.B;
                ObservableBoolean observableBoolean4 = gVar.C;
                ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2 = gVar.f59918k;
                if (z8 != gVar.F || (gVar.G && numValueOf4 != 0 && numValueOf4.intValue() == 0)) {
                    gVar.F = z8;
                    in.swiggy.android.mxn.instamart.pathways.d dVarS3 = gVar.S3();
                    PathwayBackgroundScrollMasthead backgroundScrollMasthead = dVarS3.f59898d.a().getBackgroundScrollMasthead();
                    PathwayItemColor pathwayItemColorT3 = dVarS3.T3();
                    gVar.D.f(true);
                    if (z8) {
                        gVar.u = true;
                        gVar.a4(gVar.S3(), false);
                        if (backgroundScrollMasthead == null || (textColor2 = backgroundScrollMasthead.getTextColor()) == null) {
                            selectedTitleColor = pathwayItemColorT3.getSelectedTitleColor();
                        } else {
                            boolean zT = StringsKt.T(textColor2);
                            selectedTitleColor = textColor2;
                            if (zT) {
                                selectedTitleColor = th;
                            }
                            if (selectedTitleColor == 0) {
                                selectedTitleColor = pathwayItemColorT3.getSelectedTitleColor();
                            }
                        }
                        for (in.swiggy.android.mvvm.base.a aVar8 : observableArrayList2) {
                            aVar8.getClass();
                            ((in.swiggy.android.mxn.instamart.pathways.d) aVar8).V3(selectedTitleColor, com.facebook.appevents.codeless.i.n(72, selectedTitleColor));
                        }
                        observableBoolean4.f(true);
                        if (backgroundScrollMasthead == null || (scrolledSelectedPathwayColor = backgroundScrollMasthead.getScrolledSelectedPathwayColor()) == null) {
                            str = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                        } else {
                            boolean zT2 = StringsKt.T(scrolledSelectedPathwayColor);
                            str = scrolledSelectedPathwayColor;
                            if (zT2) {
                                str = th;
                            }
                            if (str == 0) {
                                str = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_SELECTED_COLOR;
                            }
                        }
                        observableInt.f(in.swiggy.android.foodcartcommons.services.c.N(str, 0));
                        if (backgroundScrollMasthead == null || (textColor = backgroundScrollMasthead.getTextColor()) == null) {
                            str2 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR;
                        } else {
                            boolean zT3 = StringsKt.T(textColor);
                            str2 = textColor;
                            if (zT3) {
                                str2 = th;
                            }
                            if (str2 == 0) {
                                str2 = in.swiggy.android.tejas.feature.instamart.pathways.transformer.b.PATHWAY_SCROLL_MASTHEAD_TEXT_COLOR;
                            }
                        }
                        gVar.X3(str2);
                    } else {
                        boolean z9 = z6 && gVar.G;
                        gVar.u = false;
                        gVar.a4(gVar.S3(), z9);
                        gVar.X3(pathwayItemColorT3.getSelectedTitleColor());
                        for (in.swiggy.android.mvvm.base.a aVar9 : observableArrayList2) {
                            aVar9.getClass();
                            ((in.swiggy.android.mxn.instamart.pathways.d) aVar9).V3(pathwayItemColorT3.getSelectedTitleColor(), com.facebook.appevents.codeless.i.n(90, pathwayItemColorT3.getUnselectedTitleColor()));
                        }
                        String selectedPathwayColor = gVar.S3().f59898d.a().getSelectedPathwayColor();
                        observableBoolean4.f(!(selectedPathwayColor == null || StringsKt.T(selectedPathwayColor)));
                        observableInt.f(selectedPathwayColor != null ? in.swiggy.android.foodcartcommons.services.c.N(selectedPathwayColor, 0) : 0);
                        gVar.X3(pathwayItemColorT3.getSelectedTitleColor());
                    }
                }
            }
            boolean z10 = t1VarW5.P;
            if (z10 != t1VarW5.Q) {
                t1VarW5.Q = z10;
                if (((Boolean) t1VarW5.U.getF87262a()).booleanValue()) {
                    int iX3 = t1VarW5.X3();
                    in.swiggy.android.mxn.instamart.pathways.g gVar2 = t1VarW5.x;
                    Object obj = (gVar2 == null || (observableArrayList = gVar2.f59918k) == null) ? th : (in.swiggy.android.mvvm.base.a) CollectionsKt.W(iX3, observableArrayList);
                    in.swiggy.android.mxn.instamart.pathways.d dVar = obj instanceof in.swiggy.android.mxn.instamart.pathways.d ? (in.swiggy.android.mxn.instamart.pathways.d) obj : th;
                    if (z10) {
                        if ((dVar != 0 ? dVar.U3() : th) != null && (y0Var = t1VarW5.r) != null) {
                            in.swiggy.android.discovery.pageviewmodels.k kVar5 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                            y yVar3 = kVar5.L3;
                            if (yVar3 == null || (cVarF4 = yVar3.f4()) == null) {
                                z3 = false;
                            } else {
                                z3 = false;
                                cVarF4.b(false);
                            }
                            y yVar4 = kVar5.L3;
                            if (yVar4 != null && (iVar = yVar4.f43020l) != null) {
                                iVar.d(z3);
                            }
                        }
                    } else if ((dVar != 0 ? dVar.U3() : th) != null && (y0Var2 = t1VarW5.r) != null) {
                        ((in.swiggy.android.discovery.pageviewmodels.k) y0Var2).S3(dVar.U3());
                    }
                }
                in.swiggy.android.clusterwidget.k kVar6 = (in.swiggy.android.clusterwidget.k) t1VarW5.z.b;
                if (kVar6 != null) {
                    kVar6.u1(t1VarW5.P);
                }
            }
            if (linearLayoutManager == null || (viewC = linearLayoutManager.C(1)) == null) {
                z2 = false;
            } else {
                int paddingTop = recyclerView.getPaddingTop();
                int height = recyclerView.getHeight() - recyclerView.getPaddingBottom();
                if (viewC.getBottom() <= paddingTop || viewC.getTop() >= height) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            }
            o0Var.b4().f42823i.f(z2);
            f fVarB4 = o0Var.b4();
            if (fVarB4.f42822h.b) {
                if (z2) {
                    fVarB4.c(fVarB4.f42820f);
                } else {
                    b2 b2Var = fVarB4.b;
                    if (b2Var != null) {
                        b2Var.R3();
                    }
                }
            }
        }
        if (linearLayoutManager != null) {
            m1 m1VarT4 = o0Var.t4();
            ObservableBoolean observableBoolean5 = m1VarT4.f42890d;
            if (m1VarT4.f42893g && (aVar = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) m1VarT4.f42889c.b) != null) {
                ArrayList arrayList = aVar.w;
                if (arrayList.isEmpty()) {
                    observableBoolean5.f(false);
                    z = false;
                } else {
                    int iQ = com.google.android.play.core.appupdate.b.Q(60.0f, ((in.swiggy.android.commons.utils.contextservice.b) m1VarT4.f42888a).f31949a) + ((Number) m1VarT4.b.invoke()).intValue();
                    Iterator it2 = arrayList.iterator();
                    if (it2.hasNext()) {
                        numValueOf = Integer.valueOf(((Number) ((Pair) it2.next()).f87263a).intValue());
                        while (it2.hasNext()) {
                            Integer numValueOf5 = Integer.valueOf(((Number) ((Pair) it2.next()).f87263a).intValue());
                            if (numValueOf.compareTo(numValueOf5) > 0) {
                                numValueOf = numValueOf5;
                            }
                        }
                    } else {
                        numValueOf = th;
                    }
                    if (numValueOf != 0) {
                        int iIntValue = numValueOf.intValue();
                        int iB2 = linearLayoutManager.b1();
                        if (iB2 == -1) {
                            z = false;
                            observableBoolean5.f(false);
                        } else {
                            View viewC4 = linearLayoutManager.C(iIntValue);
                            observableBoolean5.f(iIntValue <= iB2 || (viewC4 != null && viewC4.getTop() <= iQ));
                            z = false;
                        }
                    } else {
                        z = false;
                        observableBoolean5.f(false);
                    }
                    int iB3 = linearLayoutManager.b1();
                    if (iB3 != -1) {
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(29), arrayList).iterator();
                            i5 = -1;
                            while (true) {
                                if (!it3.hasNext()) {
                                    i4 = -1;
                                    break;
                                }
                                int iIntValue2 = ((Number) ((Pair) it3.next()).f87263a).intValue();
                                View viewC5 = linearLayoutManager.C(iIntValue2);
                                if (viewC5 == null) {
                                    if (iIntValue2 > iB3) {
                                        i4 = -1;
                                        if (i5 != -1) {
                                            break;
                                            break;
                                        }
                                    } else {
                                        i5 = iIntValue2;
                                    }
                                } else if (viewC5.getTop() > iQ) {
                                    i4 = -1;
                                    if (i5 != -1) {
                                        break;
                                    }
                                } else {
                                    i5 = iIntValue2;
                                }
                            }
                        } else {
                            i4 = -1;
                        }
                        if (i5 != i4) {
                            aVar.U0(i5);
                        } else if (observableBoolean5.b) {
                            it = arrayList.iterator();
                            if (it.hasNext()) {
                                numValueOf2 = Integer.valueOf(((Number) ((Pair) it.next()).f87263a).intValue());
                                while (it.hasNext()) {
                                    numValueOf3 = Integer.valueOf(((Number) ((Pair) it.next()).f87263a).intValue());
                                    if (numValueOf2.compareTo(numValueOf3) > 0) {
                                        numValueOf2 = numValueOf3;
                                    }
                                }
                            } else {
                                numValueOf2 = th;
                            }
                            if (numValueOf2 != 0) {
                                aVar.U0(numValueOf2.intValue());
                            }
                        }
                    } else {
                        i4 = -1;
                    }
                    i5 = i4;
                    if (i5 != i4) {
                        aVar.U0(i5);
                    } else if (observableBoolean5.b) {
                        it = arrayList.iterator();
                        if (it.hasNext()) {
                            numValueOf2 = th;
                        } else {
                            numValueOf2 = Integer.valueOf(((Number) ((Pair) it.next()).f87263a).intValue());
                            while (it.hasNext()) {
                                numValueOf3 = Integer.valueOf(((Number) ((Pair) it.next()).f87263a).intValue());
                                if (numValueOf2.compareTo(numValueOf3) > 0) {
                                    numValueOf2 = numValueOf3;
                                }
                            }
                        }
                        if (numValueOf2 != 0) {
                            aVar.U0(numValueOf2.intValue());
                        }
                    }
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        v0Var.f42993l.l(recyclerView, 0, null, 0);
        qVar.getClass();
        if (((in.swiggy.android.dish.dishviewmodels.s.O(qVar) || in.swiggy.android.dish.dishviewmodels.s.H(qVar) || (in.swiggy.android.dish.dishviewmodels.s.J(qVar) && !qVar.E()) || in.swiggy.android.dish.dishviewmodels.s.K(qVar)) ? true : z) && f0Var.c() && qVar.f42945l) {
            f0Var.i(recyclerView.computeVerticalScrollOffset(), i3, new k(v0Var, 1));
        }
        in.swiggy.android.discovery.viewmodels.y yVar5 = (in.swiggy.android.discovery.viewmodels.y) o0Var.C2.b;
        if (yVar5 == null || (observableBoolean = yVar5.h3) == null) {
            return;
        }
        in.swiggy.android.discovery.b.x(observableBoolean, true);
    }
}

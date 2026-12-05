package in.swiggy.android.feature.search;

import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.android.tejas.commons.listing.navigation.model.Tab;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchFragmentViewModel$init$4 extends FunctionReferenceImpl implements Function1<in.swiggy.android.searchcommons.o, Unit> {
    /* JADX WARN: Code duplicated, block: B:100:0x025c  */
    /* JADX WARN: Code duplicated, block: B:101:0x025f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0265  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:26:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:38:0x0101  */
    /* JADX WARN: Code duplicated, block: B:39:0x0103  */
    /* JADX WARN: Code duplicated, block: B:42:0x0112  */
    /* JADX WARN: Code duplicated, block: B:45:0x0122  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125  */
    /* JADX WARN: Code duplicated, block: B:48:0x0128  */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:0x0159  */
    /* JADX WARN: Code duplicated, block: B:64:0x0165 A[LOOP:0: B:62:0x015f->B:64:0x0165, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0183  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:73:0x01da  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:82:0x020a  */
    /* JADX WARN: Code duplicated, block: B:85:0x021a  */
    /* JADX WARN: Code duplicated, block: B:86:0x021d  */
    /* JADX WARN: Code duplicated, block: B:88:0x0220  */
    /* JADX WARN: Code duplicated, block: B:96:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:0x0258  */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0471, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [androidx.databinding.ObservableInt, androidx.databinding.a] */
    /* JADX WARN: Type inference failed for: r9v1, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(in.swiggy.android.searchcommons.o oVar) {
        boolean z;
        Object next;
        boolean z2;
        boolean zA;
        in.swiggy.android.searchpagecommons.o oVar2;
        ObservableField observableField;
        u1 u1Var;
        Object objE;
        in.swiggy.android.commonsui.ui.view.e eVar;
        int i2;
        FilterUiType filterUiType;
        ValueAnimator valueAnimator;
        in.swiggy.android.searchresults.c cVarU;
        in.swiggy.android.searchcommons.tabs.k kVar;
        in.swiggy.android.searchcommons.tabs.g gVar;
        ThemeType themeMode;
        boolean z3;
        u1 u1Var2;
        Object objE2;
        in.swiggy.android.commonsui.ui.view.e eVar2;
        List<String> colorGradient;
        ObservableField observableFieldT4;
        int iQ4;
        ArrayList arrayList;
        int i3;
        Iterator it;
        Tab tab;
        ValueAnimator valueAnimator2;
        Tab tab2;
        oVar.getClass();
        v vVar = (v) this.receiver;
        ?? r2 = vVar.L2;
        ObservableBoolean observableBoolean = vVar.S2;
        ObservableArrayList observableArrayList = vVar.P2;
        List list = oVar.f63500a;
        in.swiggy.android.feature.search.instamart.f fVar = vVar.V;
        if (fVar != null) {
            fVar.n = androidx.transition.h.J(list, vVar.a4());
        }
        io.ktor.client.plugins.api.c cVar = vVar.J2;
        dagger.a aVar = vVar.I;
        ObservableInt observableInt = vVar.B3;
        int i4 = oVar.b;
        boolean z4 = oVar.f63505g;
        boolean z5 = oVar.f63504f;
        int i5 = oVar.f63501c;
        int iQ5 = vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary);
        if (vVar.E4() == SearchEntryPoint.INSTAMART) {
            List list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                zA = vVar.c5().u().a();
                oVar2 = vVar.R;
                if (zA) {
                    if (oVar2 != null) {
                        vVar.d5().S = true;
                        vVar.d5().R.f(in.swiggy.android.commonapp.g.default_bg_white);
                    }
                    if (!vVar.c5().u().a()) {
                        cVarU = vVar.c5().u();
                        kVar = cVarU.f63956a.F;
                        if (kVar instanceof in.swiggy.android.searchcommons.tabs.g) {
                            gVar = (in.swiggy.android.searchcommons.tabs.g) kVar;
                        } else {
                            gVar = null;
                        }
                        ((ObservableField) cVar.b).f("#00FFFFFF");
                        if (gVar != null) {
                            themeMode = null;
                        } else {
                            themeMode = null;
                        }
                        if (themeMode == ThemeType.THEME_TYPE_DARK) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        ((ObservableBoolean) cVar.f85984d).f(z3);
                        cVar.Z();
                        u1Var2 = vVar.O2;
                        if (u1Var2 != null) {
                            u1Var2.e(null);
                        }
                        objE2 = vVar.t4().e();
                        if (objE2 instanceof in.swiggy.android.commonsui.ui.view.e) {
                            eVar2 = (in.swiggy.android.commonsui.ui.view.e) objE2;
                        } else {
                            eVar2 = null;
                        }
                        if (eVar2 != null) {
                            valueAnimator2 = eVar2.b;
                            if (valueAnimator2 != null) {
                                valueAnimator2.cancel();
                            }
                            eVar2.setAlpha(0);
                        }
                        if (gVar != null) {
                            colorGradient = null;
                        } else {
                            colorGradient = null;
                        }
                        observableFieldT4 = vVar.t4();
                        iQ4 = vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary);
                        observableFieldT4.getClass();
                        arrayList = new ArrayList();
                        if (colorGradient != null) {
                            for (it = colorGradient.iterator(); it.hasNext(); it = it) {
                                arrayList.add(Integer.valueOf(com.facebook.appevents.internal.e.Q((String) it.next(), 0)));
                            }
                        }
                        i3 = 0;
                        if (arrayList.isEmpty()) {
                            if (arrayList.size() == 1) {
                                arrayList.add(arrayList.get(0));
                            }
                            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt.D0(arrayList));
                            gradientDrawable.setShape(0);
                            observableFieldT4.f(new LayerDrawable(new Drawable[]{new ColorDrawable(iQ4), gradientDrawable}));
                            cVarU.f63956a.L.f(new ColorDrawable(((Number) CollectionsKt.c0(arrayList)).intValue()));
                            i3 = 0;
                        }
                        observableInt.f(i3);
                    } else {
                        z4 = z4;
                        z5 = z5;
                    }
                } else {
                    z4 = z4;
                    z5 = z5;
                    if (oVar2 != null) {
                        vVar.d5().S = false;
                    }
                    observableField = (ObservableField) cVar.b;
                    if (!Intrinsics.e(observableField.b, "#000000")) {
                        observableField.f("#ffffffff");
                        ((ObservableBoolean) cVar.f85984d).f(true);
                        cVar.Z();
                    }
                    u1Var = vVar.O2;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    objE = vVar.t4().e();
                    if (objE instanceof in.swiggy.android.commonsui.ui.view.e) {
                        eVar = (in.swiggy.android.commonsui.ui.view.e) objE;
                    } else {
                        eVar = null;
                    }
                    if (eVar != null) {
                        valueAnimator = eVar.b;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        eVar.setAlpha(0);
                    }
                    vVar.t4().f(new ColorDrawable(iQ5));
                    vVar.a5().f(iQ5);
                    in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) aVar.get();
                    if (vVar.f5().f50488a instanceof in.swiggy.android.searchkit.k) {
                        filterUiType = vVar.A0;
                        if (filterUiType != null) {
                            Intrinsics.l("filterUiType");
                            throw null;
                        }
                        if (filterUiType == FilterUiType.New) {
                            i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                        } else {
                            i2 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                        }
                    } else {
                        i2 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                    }
                    observableInt.f(kVar2.n(i2));
                }
            } else {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        zA = vVar.c5().u().a();
                        oVar2 = vVar.R;
                        if (zA) {
                            if (oVar2 != null) {
                                vVar.d5().S = true;
                                vVar.d5().R.f(in.swiggy.android.commonapp.g.default_bg_white);
                            }
                            if (!vVar.c5().u().a()) {
                                cVarU = vVar.c5().u();
                                kVar = cVarU.f63956a.F;
                                if (kVar instanceof in.swiggy.android.searchcommons.tabs.g) {
                                    gVar = (in.swiggy.android.searchcommons.tabs.g) kVar;
                                } else {
                                    gVar = null;
                                }
                                ((ObservableField) cVar.b).f("#00FFFFFF");
                                if (gVar != null || (tab2 = gVar.w) == null) {
                                    themeMode = null;
                                } else {
                                    themeMode = tab2.getThemeMode();
                                }
                                if (themeMode == ThemeType.THEME_TYPE_DARK) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                ((ObservableBoolean) cVar.f85984d).f(z3);
                                cVar.Z();
                                u1Var2 = vVar.O2;
                                if (u1Var2 != null) {
                                    u1Var2.e(null);
                                }
                                objE2 = vVar.t4().e();
                                if (objE2 instanceof in.swiggy.android.commonsui.ui.view.e) {
                                    eVar2 = (in.swiggy.android.commonsui.ui.view.e) objE2;
                                } else {
                                    eVar2 = null;
                                }
                                if (eVar2 != null) {
                                    valueAnimator2 = eVar2.b;
                                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                                        valueAnimator2.cancel();
                                    }
                                    eVar2.setAlpha(0);
                                }
                                if (gVar != null || (tab = gVar.w) == null) {
                                    colorGradient = null;
                                } else {
                                    colorGradient = tab.getColorGradient();
                                }
                                observableFieldT4 = vVar.t4();
                                iQ4 = vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary);
                                observableFieldT4.getClass();
                                arrayList = new ArrayList();
                                if (colorGradient != null) {
                                    while (it.hasNext()) {
                                        arrayList.add(Integer.valueOf(com.facebook.appevents.internal.e.Q((String) it.next(), 0)));
                                    }
                                }
                                i3 = 0;
                                if (arrayList.isEmpty()) {
                                    if (arrayList.size() == 1) {
                                        arrayList.add(arrayList.get(0));
                                    }
                                    GradientDrawable gradientDrawable2 = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, CollectionsKt.D0(arrayList));
                                    gradientDrawable2.setShape(0);
                                    observableFieldT4.f(new LayerDrawable(new Drawable[]{new ColorDrawable(iQ4), gradientDrawable2}));
                                    cVarU.f63956a.L.f(new ColorDrawable(((Number) CollectionsKt.c0(arrayList)).intValue()));
                                    i3 = 0;
                                }
                                observableInt.f(i3);
                            }
                        } else {
                            z4 = z4;
                            z5 = z5;
                            if (oVar2 != null) {
                                vVar.d5().S = false;
                            }
                            observableField = (ObservableField) cVar.b;
                            if (!Intrinsics.e(observableField.b, "#000000")) {
                                observableField.f("#ffffffff");
                                ((ObservableBoolean) cVar.f85984d).f(true);
                                cVar.Z();
                            }
                            u1Var = vVar.O2;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            objE = vVar.t4().e();
                            if (objE instanceof in.swiggy.android.commonsui.ui.view.e) {
                                eVar = (in.swiggy.android.commonsui.ui.view.e) objE;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                valueAnimator = eVar.b;
                                if (valueAnimator != null && valueAnimator.isRunning()) {
                                    valueAnimator.cancel();
                                }
                                eVar.setAlpha(0);
                            }
                            vVar.t4().f(new ColorDrawable(iQ5));
                            vVar.a5().f(iQ5);
                            in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) aVar.get();
                            if (vVar.f5().f50488a instanceof in.swiggy.android.searchkit.k) {
                                i2 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                            } else {
                                filterUiType = vVar.A0;
                                if (filterUiType != null) {
                                    Intrinsics.l("filterUiType");
                                    throw null;
                                }
                                if (filterUiType == FilterUiType.New) {
                                    i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                                } else {
                                    i2 = in.swiggy.android.commonsui.ui.g.dimen_4dp;
                                }
                            }
                            observableInt.f(kVar3.n(i2));
                        }
                    } else if (((in.swiggy.android.mvvm.base.a) it2.next()) instanceof in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.a) {
                        ((ObservableField) cVar.b).f("#00FFFFFF");
                        vVar.t4().f(new in.swiggy.android.commonsui.ui.view.e(((in.swiggy.android.mvvm.services.k) aVar.get()).f(in.swiggy.android.commonapp.g.ai_search_gradient)));
                        vVar.O2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), null, null, new SearchFragmentViewModel$updateAppBarLayoutBackground$2(vVar, null), 3);
                        observableInt.f(0);
                    }
                    z4 = z4;
                    z5 = z5;
                }
            }
        } else {
            z4 = z4;
            z5 = z5;
            if (vVar.E4() == SearchEntryPoint.EVENTS && in.swiggy.android.menu.header.s.w(vVar.k5())) {
                vVar.t4().f(new ColorDrawable(iQ5));
                vVar.a5().f(iQ5);
            } else if (Intrinsics.e(vVar.f5().f50488a, in.swiggy.android.searchkit.j.f63590c) && vVar.E4().getIsPreSearchRemoval()) {
                in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(list);
                boolean z6 = list.isEmpty() && ((ObservableBoolean) vVar.o3.getF87262a()).b;
                if ((aVar2 instanceof in.swiggy.android.feature.search.presearchquery.f) && ((in.swiggy.android.feature.search.presearchquery.f) aVar2).G.isEmpty()) {
                    List list3 = list;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) it3.next();
                                if ((aVar3 instanceof in.swiggy.android.mxn.coloredChips.e) || (aVar3 instanceof in.swiggy.android.searchlanding.b)) {
                                    z = false;
                                }
                            }
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
                vVar.t4().f(vVar.o5() ? new ColorDrawable(vVar.q4(in.swiggy.android.dls.f.colorBackgroundPrimary)) : (z6 || (z && !vVar.p5())) ? ((in.swiggy.android.mvvm.services.k) aVar.get()).f(in.swiggy.android.commonapp.g.bg_search_presearch_removal_app_bar) : new ColorDrawable(iQ5));
                if (z || z6) {
                    vVar.a5().f(0);
                    observableInt.f(((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
                } else {
                    vVar.a5().f(iQ5);
                    observableInt.f(0);
                }
            } else if (vVar.a5().b == 0) {
                vVar.t4().f(new ColorDrawable(iQ5));
                vVar.a5().f(iQ5);
                observableInt.f(0);
            } else if (vVar.c5().w2.b != null) {
                observableInt.f(((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            }
        }
        boolean z7 = vVar.s5() && (CollectionsKt.firstOrNull(list) instanceof in.swiggy.android.instamart_widgets_kit.searchresults.shimmer.b);
        vVar.m3 = z7;
        if (z7) {
            vVar.c5().E0(0);
        } else {
            vVar.B5();
        }
        Iterator it4 = list.iterator();
        do {
            if (!it4.hasNext()) {
                next = null;
                break;
            }
            next = it4.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.discovery.viewmodels.e));
        in.swiggy.android.discovery.viewmodels.e eVar3 = next instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) next : null;
        if (vVar.s5() && eVar3 != null) {
            in.swiggy.android.mvvm.services.k kVarF4 = vVar.f4();
            FilterUiType filterUiType2 = vVar.A0;
            if (filterUiType2 == null) {
                Intrinsics.l("filterUiType");
                throw null;
            }
            eVar3.E.f(kVarF4.m(filterUiType2 == FilterUiType.New ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_4dp));
        }
        in.swiggy.android.feature.search.instamart.f fVar2 = vVar.V;
        Boolean boolValueOf = fVar2 != null ? Boolean.valueOf(fVar2.e(observableArrayList)) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            in.swiggy.android.feature.search.instamart.f fVar3 = vVar.V;
            if (fVar3 != null) {
                in.swiggy.android.feature.search.instamart.f.g(fVar3, null, 3);
            }
        } else {
            vVar.B2.setValue(new in.swiggy.android.commons.utils.l(bool));
            m mVar = vVar.i3;
            if (mVar != null) {
                j jVar = mVar.f50441c;
                ObservableInt observableInt2 = mVar.p;
                int iIntValue = mVar.f50440a;
                mVar.f50451m.f(false);
                e0 e0Var = mVar.b;
                in.swiggy.android.feature.search.facets.f fVarK = e0Var.k();
                ObservableInt observableInt3 = e0Var.k3;
                boolean z8 = fVarK.x.b;
                Integer num = oVar.f63502d;
                if (z8) {
                    observableInt2.f((num != null ? num.intValue() : iIntValue) - iIntValue);
                    mVar.o = i5;
                    if (jVar != null) {
                        boolean z9 = mVar.f50448j ? false : false;
                        jVar.i(z9);
                    }
                } else {
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    boolean z10 = oVar.f63503e;
                    int i6 = iIntValue - (z10 ? observableInt3.b : 0);
                    mVar.o = i5 - (z10 ? observableInt3.b : 0);
                    observableInt2.f(i6);
                    if (jVar != null) {
                        jVar.i(true);
                    }
                }
            }
            if (!z5) {
                z2 = false;
            } else if (z4) {
                z2 = false;
                vVar.x5(0, observableArrayList.size());
                observableArrayList.clear();
            } else {
                z2 = false;
                Iterator it5 = observableArrayList.iterator();
                int i7 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        i7 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it5.next()) instanceof in.swiggy.android.interfaces.c) {
                        break;
                    } else {
                        i7++;
                    }
                }
                int i8 = i7 + 1;
                if (CollectionsKt.W(i8, observableArrayList) instanceof in.swiggy.android.pagination.viewmodels.a) {
                    int i9 = i7 + 2;
                    vVar.x5(i9, observableArrayList.size());
                    observableArrayList.subList(i9, observableArrayList.size()).clear();
                } else {
                    vVar.x5(i8, observableArrayList.size());
                    observableArrayList.subList(i8, observableArrayList.size()).clear();
                }
            }
            observableArrayList.addAll(list);
            observableBoolean.f(true);
            observableBoolean.b();
            if (z5 && z4) {
                ?? r9 = i4;
                if (i4 >= list.size()) {
                    r9 = z2;
                }
                r2.f(r9);
                r2.b();
            }
            in.swiggy.android.feature.search.instamart.f fVar4 = vVar.V;
            if (fVar4 != null) {
                in.swiggy.android.feature.search.instamart.f.g(fVar4, null, 3);
            }
            ObservableBoolean observableBoolean2 = vVar.K2;
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(list);
            if ((aVar4 instanceof in.swiggy.android.searchcommons.error.c) || (aVar4 instanceof in.swiggy.android.doutils.viewmodels.b)) {
                z2 = true;
            }
            observableBoolean2.f(z2);
        }
        Pair pair = new Pair("searchEntryPoint", vVar.E4().name());
        Boolean bool2 = (Boolean) vVar.I3.getF87262a();
        bool2.getClass();
        LinkedHashMap linkedHashMapI = p0.i(pair, new Pair("isDineoutEntryPoint", bool2));
        if (vVar.s5()) {
            Boolean bool3 = (Boolean) vVar.L3.getF87262a();
            bool3.getClass();
            linkedHashMapI.put("im_gd_enabled", bool3);
        }
        String strW4 = v.W4(vVar.E4());
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, strW4, linkedHashMapI));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        e((in.swiggy.android.searchcommons.o) obj);
        return Unit.f87273a;
    }
}

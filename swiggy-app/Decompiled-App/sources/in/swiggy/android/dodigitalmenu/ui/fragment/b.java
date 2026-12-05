package in.swiggy.android.dodigitalmenu.ui.fragment;

import android.net.Uri;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.n;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.q;
import androidx.compose.ui.semantics.r;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.logging.MessageValidator;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.dodigitalmenu.viewmodel.h0;
import in.swiggy.android.dodigitalmenu.viewmodel.k0;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46191a;
    public final /* synthetic */ DoDigitalMenuFragment b;

    public /* synthetic */ b(DoDigitalMenuFragment doDigitalMenuFragment, int i2) {
        this.f46191a = i2;
        this.b = doDigitalMenuFragment;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:201:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:229:0x056c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:41:0x0102  */
    /* JADX WARN: Code duplicated, block: B:43:0x0119  */
    /* JADX WARN: Code duplicated, block: B:44:0x011c  */
    /* JADX WARN: Code duplicated, block: B:46:0x011f  */
    /* JADX WARN: Code duplicated, block: B:47:0x012a  */
    /* JADX WARN: Code duplicated, block: B:49:0x013d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0146  */
    /* JADX WARN: Code duplicated, block: B:53:0x0150  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:56:0x0156  */
    /* JADX WARN: Code duplicated, block: B:57:0x0161  */
    /* JADX WARN: Code duplicated, block: B:59:0x0174  */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0184  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01af  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:87:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x0216  */
    /* JADX WARN: Code duplicated, block: B:94:0x022e  */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeColorMode themeColorMode;
        ThemeColorMode themeColorMode2;
        ArrayList arrayList;
        String strA;
        long jG;
        long jD0;
        long jX1;
        long jX2;
        h1 h1VarN;
        k0 k0Var;
        MutableLiveData mutableLiveData;
        h1 h1VarO;
        in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a aVar;
        h0 h0Var;
        MutableLiveData mutableLiveData2;
        h1 h1VarO2;
        in.swiggy.android.dodigitalmenu.ui.state.a aVar2;
        String str;
        boolean z;
        boolean zG;
        Object obj3;
        boolean zI;
        Object obj4;
        boolean zG2;
        Object obj5;
        boolean zG3;
        Object obj6;
        String str2;
        int i2 = this.f46191a;
        in.swiggy.android.dodigitalmenu.model.h hVar = in.swiggy.android.dodigitalmenu.model.h.f45978a;
        Object obj7 = androidx.compose.runtime.l.f6605a;
        String str3 = "";
        boolean z2 = false;
        DoDigitalMenuFragment doDigitalMenuFragment = this.b;
        final int i3 = 2;
        final int i4 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                j jVar = DoDigitalMenuFragment.Companion;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str4 = ((e0) doDigitalMenuFragment.u1()).i3;
                    str4.getClass();
                    String upperCase = str4.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    switch (upperCase) {
                        case "THEME_DIGITAL_MENU_BRAND_BLACK":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandBlack;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_GREEN":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandGreen;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_BLUE":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandBlue;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_ORANGE":
                            themeColorMode = ThemeColorMode.DigitalMenuBrandOrange;
                            break;
                        default:
                            themeColorMode = ThemeColorMode.Light;
                            break;
                    }
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1155756800, new b(doDigitalMenuFragment, 3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                j jVar2 = DoDigitalMenuFragment.Companion;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str5 = ((e0) doDigitalMenuFragment.u1()).i3;
                    str5.getClass();
                    String upperCase2 = str5.toUpperCase(Locale.ROOT);
                    upperCase2.getClass();
                    switch (upperCase2) {
                        case "THEME_DIGITAL_MENU_BRAND_BLACK":
                            themeColorMode2 = ThemeColorMode.DigitalMenuBrandBlack;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_GREEN":
                            themeColorMode2 = ThemeColorMode.DigitalMenuBrandGreen;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_BLUE":
                            themeColorMode2 = ThemeColorMode.DigitalMenuBrandBlue;
                            break;
                        case "THEME_DIGITAL_MENU_BRAND_ORANGE":
                            themeColorMode2 = ThemeColorMode.DigitalMenuBrandOrange;
                            break;
                        default:
                            themeColorMode2 = ThemeColorMode.Light;
                            break;
                    }
                    com.facebook.appevents.internal.e.e(themeColorMode2, androidx.compose.runtime.internal.g.d(1470434239, new b(doDigitalMenuFragment, i3), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                j jVar3 = DoDigitalMenuFragment.Companion;
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    h1 h1VarN2 = coil3.network.g.N(((e0) doDigitalMenuFragment.u1()).C2, i0Var3);
                    if (!((in.swiggy.android.dodigitalmenu.model.l) coil3.network.g.O(((e0) doDigitalMenuFragment.u1()).R2, hVar, i0Var3, 48).getValue()).a() || ((h0) h1VarN2.getValue()) == null) {
                        i0Var3.j0(1318374915);
                    } else {
                        i0Var3.j0(43075279);
                        h0 h0Var2 = (h0) h1VarN2.getValue();
                        if (h0Var2 == null) {
                            i0Var3.j0(1335333650);
                        } else {
                            i0Var3.j0(1335333651);
                            in.swiggy.android.dodigitalmenu.ui.state.a aVar3 = (in.swiggy.android.dodigitalmenu.ui.state.a) coil3.network.g.N(h0Var2.f46411h, i0Var3).getValue();
                            if (aVar3 == null) {
                                i0Var3.j0(1733683355);
                            } else {
                                List list = aVar3.b;
                                in.swiggy.android.dodigitalmenu.ui.state.b bVar = aVar3.f46205f;
                                i0Var3.j0(1733683356);
                                boolean zG4 = i0Var3.g(list);
                                Object objU = i0Var3.U();
                                Object obj8 = objU;
                                if (zG4 || objU == obj7) {
                                    if (list == null) {
                                        arrayList = EmptyList.f87280a;
                                    } else {
                                        List list2 = list;
                                        arrayList = new ArrayList(b0.q(list2, 10));
                                        int i5 = 0;
                                        for (Object obj9 : list2) {
                                            int i6 = i5 + 1;
                                            if (i5 < 0) {
                                                a0.p();
                                                throw null;
                                            }
                                            in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) obj9;
                                            int size = list.size();
                                            float f2 = size <= i4 ? 0.5f : i5 / (size - 1);
                                            int i7 = i4;
                                            float fCos = ((float) (Math.cos(Math.toRadians((((double) f2) * 130.0d) + 115.0d)) * 35.0d)) - 25.0f;
                                            float f3 = 8.0f - (f2 * 16.0f);
                                            in.swiggy.android.tejas.feature.scenefloatingwidget.model.e eVarF = dVar.f();
                                            if (eVarF == null || (strA = eVarF.a()) == null) {
                                                strA = "";
                                            }
                                            arrayList.add(new in.swiggy.dls.do_component_kit.categoryChipsWidget.model.a(strA, fCos, f3));
                                            i4 = i7;
                                            i5 = i6;
                                        }
                                    }
                                    i0Var3.t0(arrayList);
                                    obj8 = arrayList;
                                }
                                List list3 = (List) obj8;
                                if (!aVar3.f46201a || list.isEmpty()) {
                                    i0Var3.j0(1169567077);
                                } else {
                                    i0Var3.j0(1186923140);
                                    Object objU2 = i0Var3.U();
                                    Object obj10 = objU2;
                                    if (objU2 == obj7) {
                                        Object uVar = new u(18);
                                        i0Var3.t0(uVar);
                                        obj10 = uVar;
                                    }
                                    q qVarG = h2.g(r.b(n.b, false, (Function1) obj10), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var3, in.swiggy.dls.dodigitalmenu.f.category_chips_column));
                                    String str6 = aVar3.f46202c;
                                    boolean zI2 = i0Var3.i(h0Var2);
                                    Object objU3 = i0Var3.U();
                                    Object obj11 = objU3;
                                    if (zI2 || objU3 == obj7) {
                                        Object dVar2 = new d(h0Var2, 13);
                                        i0Var3.t0(dVar2);
                                        obj11 = dVar2;
                                    }
                                    Function1 function1 = (Function1) obj11;
                                    androidx.compose.ui.graphics.a0 a0Var = bVar.f46206a;
                                    if (a0Var == null) {
                                        i0Var3.j0(-1208609420);
                                        i0Var3.j0(468356887);
                                        w wVar = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        jG = wVar.g();
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(-1208612706);
                                        i0Var3.s(false);
                                        jG = a0Var.f7017a;
                                    }
                                    long j2 = jG;
                                    androidx.compose.ui.graphics.a0 a0Var2 = bVar.b;
                                    if (a0Var2 == null) {
                                        i0Var3.j0(-1208603125);
                                        i0Var3.j0(468356887);
                                        w wVar2 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        jD0 = wVar2.d0();
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(-1208606473);
                                        i0Var3.s(false);
                                        jD0 = a0Var2.f7017a;
                                    }
                                    long j3 = jD0;
                                    TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                                    androidx.compose.ui.graphics.a0 a0Var3 = bVar.f46207c;
                                    if (a0Var3 == null) {
                                        i0Var3.j0(-1208590837);
                                        i0Var3.j0(468356887);
                                        w wVar3 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        jX1 = wVar3.x1();
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(-1208593999);
                                        i0Var3.s(false);
                                        jX1 = a0Var3.f7017a;
                                    }
                                    long j4 = jX1;
                                    androidx.compose.ui.graphics.a0 a0Var4 = bVar.f46208d;
                                    if (a0Var4 == null) {
                                        i0Var3.j0(-1208585077);
                                        i0Var3.j0(468356887);
                                        w wVar4 = (w) i0Var3.k(in.swiggy.android.dls.compose.theme.i0.b);
                                        i0Var3.s(false);
                                        jX2 = wVar4.x1();
                                        i0Var3.s(false);
                                    } else {
                                        i0Var3.j0(-1208588301);
                                        i0Var3.s(false);
                                        jX2 = a0Var4.f7017a;
                                    }
                                    in.swiggy.dls.do_component_kit.categoryChipsWidget.d.b(qVarG, list3, str6, function1, j2, j3, textColor, textColor, j4, jX2, 0, 0, i0Var3, 14155776);
                                }
                                i0Var3.s(false);
                            }
                            i0Var3.s(false);
                        }
                        i0Var3.s(false);
                    }
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                j jVar4 = DoDigitalMenuFragment.Companion;
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    final h1 h1VarN3 = coil3.network.g.N(((e0) doDigitalMenuFragment.u1()).A2, i0Var4);
                    final h1 h1VarN4 = coil3.network.g.N(((e0) doDigitalMenuFragment.u1()).C2, i0Var4);
                    h1 h1VarO3 = coil3.network.g.O(((e0) doDigitalMenuFragment.u1()).R2, hVar, i0Var4, 48);
                    h1 h1VarN5 = coil3.network.g.N(((e0) doDigitalMenuFragment.u1()).P2, i0Var4);
                    if (!((in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue()).a()) {
                        in.swiggy.android.dodigitalmenu.model.l lVar = (in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue();
                        lVar.getClass();
                        if (!(lVar instanceof in.swiggy.android.dodigitalmenu.model.j)) {
                            in.swiggy.android.dodigitalmenu.model.l lVar2 = (in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue();
                            lVar2.getClass();
                            if (lVar2 instanceof in.swiggy.android.dodigitalmenu.model.k) {
                                if (((in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue()) != null) {
                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue();
                                    cVar.getClass();
                                    h1VarN = coil3.network.g.N(cVar.o, i0Var4);
                                    k0Var = (k0) h1VarN5.getValue();
                                    if (k0Var != null) {
                                        mutableLiveData = k0Var.f46431g;
                                    } else {
                                        mutableLiveData = null;
                                    }
                                    if (mutableLiveData == null) {
                                        i0Var4.j0(-1601102831);
                                        i0Var4.s(false);
                                        h1VarO = null;
                                    } else {
                                        i0Var4.j0(-1714216464);
                                        h1VarO = coil3.network.g.O(mutableLiveData, mutableLiveData.getValue(), i0Var4, 0);
                                        i0Var4.s(false);
                                    }
                                    if (h1VarO != null) {
                                        aVar = (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) h1VarO.getValue();
                                    } else {
                                        aVar = null;
                                    }
                                    h0Var = (h0) h1VarN4.getValue();
                                    if (h0Var != null) {
                                        mutableLiveData2 = h0Var.f46411h;
                                    } else {
                                        mutableLiveData2 = null;
                                    }
                                    if (mutableLiveData2 == null) {
                                        i0Var4.j0(-1601024463);
                                        i0Var4.s(false);
                                        h1VarO2 = null;
                                    } else {
                                        i0Var4.j0(-1714213936);
                                        h1VarO2 = coil3.network.g.O(mutableLiveData2, mutableLiveData2.getValue(), i0Var4, 0);
                                        i0Var4.s(false);
                                    }
                                    if (h1VarO2 != null) {
                                        aVar2 = (in.swiggy.android.dodigitalmenu.ui.state.a) h1VarO2.getValue();
                                    } else {
                                        aVar2 = null;
                                    }
                                    if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue()) != null) {
                                        i0Var4.j0(-1600922658);
                                        in.swiggy.android.dodigitalmenu.ui.compose.g gVar = in.swiggy.android.dodigitalmenu.ui.compose.g.f46166a;
                                        in.swiggy.android.dodigitalmenu.model.l lVar3 = (in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue();
                                        in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar4 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue();
                                        aVar4.getClass();
                                        if (aVar2 != null) {
                                            str = aVar2.f46202c;
                                        } else {
                                            str = "";
                                        }
                                        String str7 = aVar2 != null ? aVar2.f46204e : "";
                                        androidx.compose.ui.graphics.a0 a0Var5 = aVar2 != null ? aVar2.f46205f.f46209e : null;
                                        if (((h0) h1VarN4.getValue()) != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        zG = i0Var4.g(h1VarN4);
                                        Object objU4 = i0Var4.U();
                                        obj3 = objU4;
                                        if (zG || objU4 == obj7) {
                                            final int i8 = z2 ? 1 : 0;
                                            Object obj12 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    int i9 = i8;
                                                    h1 h1Var = h1VarN4;
                                                    switch (i9) {
                                                        case 0:
                                                            j jVar5 = DoDigitalMenuFragment.Companion;
                                                            h0 h0Var3 = (h0) h1Var.getValue();
                                                            if (h0Var3 != null) {
                                                                h0Var3.f46414k.invoke();
                                                            }
                                                            break;
                                                        case 1:
                                                            j jVar6 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar2 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar2 != null) {
                                                                cVar2.V3();
                                                            }
                                                            break;
                                                        default:
                                                            j jVar7 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar3 != null) {
                                                                cVar3.T3();
                                                            }
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var4.t0(obj12);
                                            obj3 = obj12;
                                        }
                                        Function0 function0 = (Function0) obj3;
                                        zI = i0Var4.i(doDigitalMenuFragment);
                                        Object objU5 = i0Var4.U();
                                        obj4 = objU5;
                                        if (zI || objU5 == obj7) {
                                            Object gVar2 = new g(doDigitalMenuFragment, i4);
                                            i0Var4.t0(gVar2);
                                            obj4 = gVar2;
                                        }
                                        Function0 function2 = (Function0) obj4;
                                        zG2 = i0Var4.g(h1VarN3);
                                        Object objU6 = i0Var4.U();
                                        obj5 = objU6;
                                        if (zG2 || objU6 == obj7) {
                                            Object obj13 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    int i9 = i4;
                                                    h1 h1Var = h1VarN3;
                                                    switch (i9) {
                                                        case 0:
                                                            j jVar5 = DoDigitalMenuFragment.Companion;
                                                            h0 h0Var3 = (h0) h1Var.getValue();
                                                            if (h0Var3 != null) {
                                                                h0Var3.f46414k.invoke();
                                                            }
                                                            break;
                                                        case 1:
                                                            j jVar6 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar2 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar2 != null) {
                                                                cVar2.V3();
                                                            }
                                                            break;
                                                        default:
                                                            j jVar7 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar3 != null) {
                                                                cVar3.T3();
                                                            }
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var4.t0(obj13);
                                            obj5 = obj13;
                                        }
                                        Function0 function3 = (Function0) obj5;
                                        zG3 = i0Var4.g(h1VarN3);
                                        Object objU7 = i0Var4.U();
                                        obj6 = objU7;
                                        if (zG3 || objU7 == obj7) {
                                            Object obj14 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    int i9 = i3;
                                                    h1 h1Var = h1VarN3;
                                                    switch (i9) {
                                                        case 0:
                                                            j jVar5 = DoDigitalMenuFragment.Companion;
                                                            h0 h0Var3 = (h0) h1Var.getValue();
                                                            if (h0Var3 != null) {
                                                                h0Var3.f46414k.invoke();
                                                            }
                                                            break;
                                                        case 1:
                                                            j jVar6 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar2 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar2 != null) {
                                                                cVar2.V3();
                                                            }
                                                            break;
                                                        default:
                                                            j jVar7 = DoDigitalMenuFragment.Companion;
                                                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                            if (cVar3 != null) {
                                                                cVar3.T3();
                                                            }
                                                            break;
                                                    }
                                                    return Unit.f87273a;
                                                }
                                            };
                                            i0Var4.t0(obj14);
                                            obj6 = obj14;
                                        }
                                        gVar.b(lVar3, aVar4, str, str7, aVar, a0Var5, z, function0, function2, function3, (Function0) obj6, i0Var4, MessageValidator.MAX_MESSAGE_LEN);
                                    } else {
                                        i0Var4.j0(-1621316318);
                                    }
                                    i0Var4.s(false);
                                }
                            }
                        } else if (((in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue()) != null) {
                            in.swiggy.android.dodigitalmenu.viewmodel.c cVar2 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue();
                            cVar2.getClass();
                            h1VarN = coil3.network.g.N(cVar2.o, i0Var4);
                            k0Var = (k0) h1VarN5.getValue();
                            if (k0Var != null) {
                                mutableLiveData = k0Var.f46431g;
                            } else {
                                mutableLiveData = null;
                            }
                            if (mutableLiveData == null) {
                                i0Var4.j0(-1601102831);
                                i0Var4.s(false);
                                h1VarO = null;
                            } else {
                                i0Var4.j0(-1714216464);
                                h1VarO = coil3.network.g.O(mutableLiveData, mutableLiveData.getValue(), i0Var4, 0);
                                i0Var4.s(false);
                            }
                            if (h1VarO != null) {
                                aVar = (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) h1VarO.getValue();
                            } else {
                                aVar = null;
                            }
                            h0Var = (h0) h1VarN4.getValue();
                            if (h0Var != null) {
                                mutableLiveData2 = h0Var.f46411h;
                            } else {
                                mutableLiveData2 = null;
                            }
                            if (mutableLiveData2 == null) {
                                i0Var4.j0(-1601024463);
                                i0Var4.s(false);
                                h1VarO2 = null;
                            } else {
                                i0Var4.j0(-1714213936);
                                h1VarO2 = coil3.network.g.O(mutableLiveData2, mutableLiveData2.getValue(), i0Var4, 0);
                                i0Var4.s(false);
                            }
                            if (h1VarO2 != null) {
                                aVar2 = (in.swiggy.android.dodigitalmenu.ui.state.a) h1VarO2.getValue();
                            } else {
                                aVar2 = null;
                            }
                            if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue()) != null) {
                                i0Var4.j0(-1600922658);
                                in.swiggy.android.dodigitalmenu.ui.compose.g gVar3 = in.swiggy.android.dodigitalmenu.ui.compose.g.f46166a;
                                in.swiggy.android.dodigitalmenu.model.l lVar4 = (in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue();
                                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar5 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue();
                                aVar5.getClass();
                                if (aVar2 != null) {
                                    str = aVar2.f46202c;
                                } else {
                                    str = "";
                                }
                                String str8 = aVar2 != null ? aVar2.f46204e : "";
                                androidx.compose.ui.graphics.a0 a0Var6 = aVar2 != null ? aVar2.f46205f.f46209e : null;
                                if (((h0) h1VarN4.getValue()) != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                zG = i0Var4.g(h1VarN4);
                                Object objU8 = i0Var4.U();
                                obj3 = objU8;
                                if (zG) {
                                    final int i9 = z2 ? 1 : 0;
                                    Object obj15 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i10 = i9;
                                            h1 h1Var = h1VarN4;
                                            switch (i10) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj15);
                                    obj3 = obj15;
                                } else {
                                    final int i10 = z2 ? 1 : 0;
                                    Object obj16 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i10;
                                            h1 h1Var = h1VarN4;
                                            switch (i11) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj16);
                                    obj3 = obj16;
                                }
                                Function0 function4 = (Function0) obj3;
                                zI = i0Var4.i(doDigitalMenuFragment);
                                Object objU9 = i0Var4.U();
                                obj4 = objU9;
                                if (zI) {
                                    Object gVar4 = new g(doDigitalMenuFragment, i4);
                                    i0Var4.t0(gVar4);
                                    obj4 = gVar4;
                                } else {
                                    Object gVar5 = new g(doDigitalMenuFragment, i4);
                                    i0Var4.t0(gVar5);
                                    obj4 = gVar5;
                                }
                                Function0 function5 = (Function0) obj4;
                                zG2 = i0Var4.g(h1VarN3);
                                Object objU10 = i0Var4.U();
                                obj5 = objU10;
                                if (zG2) {
                                    Object obj17 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i4;
                                            h1 h1Var = h1VarN3;
                                            switch (i11) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj17);
                                    obj5 = obj17;
                                } else {
                                    Object obj18 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i4;
                                            h1 h1Var = h1VarN3;
                                            switch (i11) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj18);
                                    obj5 = obj18;
                                }
                                Function0 function6 = (Function0) obj5;
                                zG3 = i0Var4.g(h1VarN3);
                                Object objU11 = i0Var4.U();
                                obj6 = objU11;
                                if (zG3) {
                                    Object obj19 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i3;
                                            h1 h1Var = h1VarN3;
                                            switch (i11) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj19);
                                    obj6 = obj19;
                                } else {
                                    Object obj110 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i11 = i3;
                                            h1 h1Var = h1VarN3;
                                            switch (i11) {
                                                case 0:
                                                    j jVar5 = DoDigitalMenuFragment.Companion;
                                                    h0 h0Var3 = (h0) h1Var.getValue();
                                                    if (h0Var3 != null) {
                                                        h0Var3.f46414k.invoke();
                                                    }
                                                    break;
                                                case 1:
                                                    j jVar6 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar3 != null) {
                                                        cVar3.V3();
                                                    }
                                                    break;
                                                default:
                                                    j jVar7 = DoDigitalMenuFragment.Companion;
                                                    in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                    if (cVar4 != null) {
                                                        cVar4.T3();
                                                    }
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var4.t0(obj110);
                                    obj6 = obj110;
                                }
                                gVar3.b(lVar4, aVar5, str, str8, aVar, a0Var6, z, function4, function5, function6, (Function0) obj6, i0Var4, MessageValidator.MAX_MESSAGE_LEN);
                            } else {
                                i0Var4.j0(-1621316318);
                            }
                            i0Var4.s(false);
                        }
                    } else if (((in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue()) != null) {
                        in.swiggy.android.dodigitalmenu.viewmodel.c cVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1VarN3.getValue();
                        cVar3.getClass();
                        h1VarN = coil3.network.g.N(cVar3.o, i0Var4);
                        k0Var = (k0) h1VarN5.getValue();
                        if (k0Var != null) {
                            mutableLiveData = k0Var.f46431g;
                        } else {
                            mutableLiveData = null;
                        }
                        if (mutableLiveData == null) {
                            i0Var4.j0(-1601102831);
                            i0Var4.s(false);
                            h1VarO = null;
                        } else {
                            i0Var4.j0(-1714216464);
                            h1VarO = coil3.network.g.O(mutableLiveData, mutableLiveData.getValue(), i0Var4, 0);
                            i0Var4.s(false);
                        }
                        if (h1VarO != null) {
                            aVar = (in.swiggy.dls.do_component_kit.floatingProgressWidget.model.a) h1VarO.getValue();
                        } else {
                            aVar = null;
                        }
                        h0Var = (h0) h1VarN4.getValue();
                        if (h0Var != null) {
                            mutableLiveData2 = h0Var.f46411h;
                        } else {
                            mutableLiveData2 = null;
                        }
                        if (mutableLiveData2 == null) {
                            i0Var4.j0(-1601024463);
                            i0Var4.s(false);
                            h1VarO2 = null;
                        } else {
                            i0Var4.j0(-1714213936);
                            h1VarO2 = coil3.network.g.O(mutableLiveData2, mutableLiveData2.getValue(), i0Var4, 0);
                            i0Var4.s(false);
                        }
                        if (h1VarO2 != null) {
                            aVar2 = (in.swiggy.android.dodigitalmenu.ui.state.a) h1VarO2.getValue();
                        } else {
                            aVar2 = null;
                        }
                        if (((in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue()) != null) {
                            i0Var4.j0(-1600922658);
                            in.swiggy.android.dodigitalmenu.ui.compose.g gVar6 = in.swiggy.android.dodigitalmenu.ui.compose.g.f46166a;
                            in.swiggy.android.dodigitalmenu.model.l lVar5 = (in.swiggy.android.dodigitalmenu.model.l) h1VarO3.getValue();
                            in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar6 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) h1VarN.getValue();
                            aVar6.getClass();
                            if (aVar2 != null) {
                                str = aVar2.f46202c;
                            } else {
                                str = "";
                            }
                            String str9 = aVar2 != null ? aVar2.f46204e : "";
                            androidx.compose.ui.graphics.a0 a0Var7 = aVar2 != null ? aVar2.f46205f.f46209e : null;
                            if (((h0) h1VarN4.getValue()) != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            zG = i0Var4.g(h1VarN4);
                            Object objU12 = i0Var4.U();
                            obj3 = objU12;
                            if (zG) {
                                final int i11 = z2 ? 1 : 0;
                                Object obj111 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i12 = i11;
                                        h1 h1Var = h1VarN4;
                                        switch (i12) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj111);
                                obj3 = obj111;
                            } else {
                                final int i12 = z2 ? 1 : 0;
                                Object obj112 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i13 = i12;
                                        h1 h1Var = h1VarN4;
                                        switch (i13) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj112);
                                obj3 = obj112;
                            }
                            Function0 function7 = (Function0) obj3;
                            zI = i0Var4.i(doDigitalMenuFragment);
                            Object objU13 = i0Var4.U();
                            obj4 = objU13;
                            if (zI) {
                                Object gVar7 = new g(doDigitalMenuFragment, i4);
                                i0Var4.t0(gVar7);
                                obj4 = gVar7;
                            } else {
                                Object gVar8 = new g(doDigitalMenuFragment, i4);
                                i0Var4.t0(gVar8);
                                obj4 = gVar8;
                            }
                            Function0 function8 = (Function0) obj4;
                            zG2 = i0Var4.g(h1VarN3);
                            Object objU14 = i0Var4.U();
                            obj5 = objU14;
                            if (zG2) {
                                Object obj113 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i13 = i4;
                                        h1 h1Var = h1VarN3;
                                        switch (i13) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj113);
                                obj5 = obj113;
                            } else {
                                Object obj114 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i13 = i4;
                                        h1 h1Var = h1VarN3;
                                        switch (i13) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj114);
                                obj5 = obj114;
                            }
                            Function0 function9 = (Function0) obj5;
                            zG3 = i0Var4.g(h1VarN3);
                            Object objU15 = i0Var4.U();
                            obj6 = objU15;
                            if (zG3) {
                                Object obj115 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i13 = i3;
                                        h1 h1Var = h1VarN3;
                                        switch (i13) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj115);
                                obj6 = obj115;
                            } else {
                                Object obj116 = new Function0() { // from class: in.swiggy.android.dodigitalmenu.ui.fragment.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        int i13 = i3;
                                        h1 h1Var = h1VarN3;
                                        switch (i13) {
                                            case 0:
                                                j jVar5 = DoDigitalMenuFragment.Companion;
                                                h0 h0Var3 = (h0) h1Var.getValue();
                                                if (h0Var3 != null) {
                                                    h0Var3.f46414k.invoke();
                                                }
                                                break;
                                            case 1:
                                                j jVar6 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar4 != null) {
                                                    cVar4.V3();
                                                }
                                                break;
                                            default:
                                                j jVar7 = DoDigitalMenuFragment.Companion;
                                                in.swiggy.android.dodigitalmenu.viewmodel.c cVar5 = (in.swiggy.android.dodigitalmenu.viewmodel.c) h1Var.getValue();
                                                if (cVar5 != null) {
                                                    cVar5.T3();
                                                }
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var4.t0(obj116);
                                obj6 = obj116;
                            }
                            gVar6.b(lVar5, aVar6, str, str9, aVar, a0Var7, z, function7, function8, function9, (Function0) obj6, i0Var4, MessageValidator.MAX_MESSAGE_LEN);
                        } else {
                            i0Var4.j0(-1621316318);
                        }
                        i0Var4.s(false);
                    }
                    return Unit.f87273a;
                }
                i0Var4.c0();
                return Unit.f87273a;
            default:
                String str10 = (String) obj;
                String str11 = (String) obj2;
                j jVar5 = DoDigitalMenuFragment.Companion;
                str10.getClass();
                str11.getClass();
                e0 e0Var = (e0) doDigitalMenuFragment.u1();
                e0Var.getClass();
                e0Var.W = true;
                e0Var.X = true;
                e0Var.l5(str10);
                if (StringsKt.T(str11)) {
                    in.swiggy.android.dodigitalmenu.model.response.d dVar3 = (in.swiggy.android.dodigitalmenu.model.response.d) e0Var.d3.getValue();
                    if (dVar3 != null && (str2 = dVar3.f46026g) != null) {
                        str3 = str2;
                    }
                    str11 = str3;
                }
                if (!StringsKt.T(str11)) {
                    e0Var.p2 = str11;
                }
                String str12 = doDigitalMenuFragment.e1;
                if (str12 != null) {
                    doDigitalMenuFragment.e1 = null;
                    doDigitalMenuFragment.F1(str12);
                }
                Pair pair = doDigitalMenuFragment.c1;
                if (pair != null) {
                    doDigitalMenuFragment.c1 = null;
                    doDigitalMenuFragment.g1.removeCallbacks(doDigitalMenuFragment.p1);
                    doDigitalMenuFragment.E1((Uri) pair.b, (String) pair.f87263a);
                }
                return Unit.f87273a;
        }
    }
}

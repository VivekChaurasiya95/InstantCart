package in.swiggy.android.floatingcta;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ScrollAnchorBehaviourType;
import in.swiggy.android.tejas.feature.home.model.FloatingCtaAlignment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public static final Set I = x0.b(ScrollAnchorBehaviourType.MEAL);
    public boolean A;
    public Function2 B;
    public Function0 C;
    public Function0 D;
    public final LinkedHashMap E;
    public int F;
    public final e G;
    public final e H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f50730a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final k f50731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f50732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f50733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f50734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f50735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f50736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f50737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f50738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f50739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f50740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f50741m;
    public final q0 n;
    public final q0 o;
    public final q0 p;
    public final q0 q;
    public final q0 r;
    public final q0 s;
    public final q0 t;
    public final q0 u;
    public final q0 v;
    public final q0 w;
    public final q0 x;
    public in.swiggy.android.tejas.feature.home.model.g y;
    public boolean z;

    public g(in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, final d dVar, Optional optional) {
        aVar.getClass();
        cVar.getClass();
        kVar.getClass();
        optional.getClass();
        this.f50730a = aVar;
        this.b = cVar;
        this.f50731c = kVar;
        this.f50732d = dVar;
        Boolean bool = Boolean.FALSE;
        this.f50733e = kotlinx.coroutines.flow.i.a(bool);
        this.f50734f = kotlinx.coroutines.flow.i.a(bool);
        this.f50735g = kotlinx.coroutines.flow.i.a(null);
        this.f50736h = kotlinx.coroutines.flow.i.a("");
        this.f50737i = kotlinx.coroutines.flow.i.a(null);
        this.f50738j = kotlinx.coroutines.flow.i.a(null);
        this.f50739k = kotlinx.coroutines.flow.i.a(null);
        this.f50740l = kotlinx.coroutines.flow.i.a(bool);
        this.f50741m = kotlinx.coroutines.flow.i.a(bool);
        this.n = kotlinx.coroutines.flow.i.a(bool);
        final int i2 = 0;
        this.o = kotlinx.coroutines.flow.i.a(0);
        this.p = kotlinx.coroutines.flow.i.a(0);
        this.q = kotlinx.coroutines.flow.i.a(0);
        this.r = kotlinx.coroutines.flow.i.a(null);
        this.s = kotlinx.coroutines.flow.i.a(0);
        this.t = kotlinx.coroutines.flow.i.a(0);
        this.u = kotlinx.coroutines.flow.i.a(0);
        this.v = kotlinx.coroutines.flow.i.a(0);
        this.w = kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
        this.x = kotlinx.coroutines.flow.i.a(bool);
        final int i3 = 1;
        this.z = true;
        this.E = new LinkedHashMap();
        if (optional.isPresent()) {
            Object obj = optional.get();
            obj.getClass();
            final in.swiggy.android.floatingcta.kit.c cVar2 = (in.swiggy.android.floatingcta.kit.c) obj;
            dVar.a();
            dVar.c(cVar2.c(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i2;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i4) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            dVar.c(cVar2.g(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i4 = i3;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i4) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            final int i4 = 2;
            dVar.c(cVar2.h(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i5) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            final int i5 = 3;
            dVar.c(cVar2.e(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i6 = i5;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i6) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            final int i6 = 4;
            dVar.c(cVar2.d(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i7 = i6;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i7) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            final int i7 = 5;
            dVar.c(cVar2.f(), new Function0() { // from class: in.swiggy.android.floatingcta.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i8 = i7;
                    in.swiggy.android.floatingcta.kit.c cVar3 = cVar2;
                    d dVar2 = dVar;
                    switch (i8) {
                        case 0:
                            dVar2.b(cVar3);
                            break;
                        case 1:
                            dVar2.b(cVar3);
                            break;
                        case 2:
                            dVar2.b(cVar3);
                            break;
                        case 3:
                            dVar2.b(cVar3);
                            break;
                        case 4:
                            dVar2.b(cVar3);
                            break;
                        default:
                            dVar2.b(cVar3);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            dVar.b(cVar2);
        }
        this.G = new e(this, i2);
        this.H = new e(this, i3);
    }

    public final void a(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.floatingcta.kit.a aVar = (in.swiggy.android.floatingcta.kit.a) it.next();
            linkedHashMap.put(Integer.valueOf(aVar.f50743a), new f(aVar.f50744c, aVar.b, aVar.f50745d));
        }
        LinkedHashMap linkedHashMap2 = this.E;
        if (linkedHashMap.equals(linkedHashMap2)) {
            return;
        }
        linkedHashMap2.clear();
        linkedHashMap2.putAll(linkedHashMap);
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            f fVar = (f) entry.getValue();
            arrayList2.add(new a(fVar.b, fVar.f50729c, iIntValue, new FloatingCtaUseCase$buildSectionIndexFromAnchors$2$1(1, this, g.class, "onSectionClick", "onSectionClick(Lin/swiggy/android/floatingcta/FloatingCtaItemViewModel;)V", 0)));
        }
        q0 q0Var = this.w;
        q0Var.getClass();
        q0Var.l(null, arrayList2);
        e();
    }

    public final void b() {
        Boolean bool = Boolean.FALSE;
        q0 q0Var = this.f50734f;
        q0Var.getClass();
        q0Var.l(null, bool);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0271  */
    /* JADX WARN: Code duplicated, block: B:122:0x0278  */
    /* JADX WARN: Code duplicated, block: B:124:0x027b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0286  */
    /* JADX WARN: Code duplicated, block: B:25:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01db  */
    public final void c(in.swiggy.android.tejas.feature.home.model.g gVar) {
        int iQ;
        int iQ2;
        String color;
        BackgroundDetailsV2 background;
        Integer numValueOf;
        String strL;
        String strJ;
        boolean z;
        String strA;
        BackgroundDetailsV2 background2;
        CornerRadius cornerRadius;
        Padding padding;
        Padding padding2;
        this.y = gVar;
        FloatingCtaAlignment floatingCtaAlignmentB = gVar.b();
        FloatingCtaAlignment floatingCtaAlignment = FloatingCtaAlignment.FAB_WIDGET_ALIGNMENT_INVALID;
        q0 q0Var = this.f50732d.f50723i;
        if (floatingCtaAlignmentB == floatingCtaAlignment) {
            Boolean bool = Boolean.FALSE;
            q0Var.getClass();
            q0Var.l(null, bool);
            q0 q0Var2 = this.f50733e;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            return;
        }
        boolean z2 = false;
        Boolean boolValueOf = Boolean.valueOf(gVar.b() == FloatingCtaAlignment.FAB_WIDGET_ALIGNMENT_RIGHT);
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        String strE = gVar.e();
        if (strE == null) {
            strE = "";
        }
        q0 q0Var3 = this.f50736h;
        q0Var3.getClass();
        q0Var3.l(null, strE);
        AccessibilityData accessibility = gVar.getAccessibility();
        this.f50735g.k(accessibility != null ? accessibility.getAltText() : null);
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_74dp;
        k kVar = this.f50731c;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_36dp);
        int iN3 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        Integer numValueOf2 = Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_19dp));
        q0 q0Var4 = this.s;
        q0Var4.getClass();
        q0Var4.l(null, numValueOf2);
        Integer numValueOf3 = Integer.valueOf(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_5dp));
        q0 q0Var5 = this.t;
        q0Var5.getClass();
        q0Var5.l(null, numValueOf3);
        ContainerStyleV2 containerStyleV2C = gVar.c();
        in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
        if (containerStyleV2C != null) {
            int width = containerStyleV2C.getWidth();
            Integer numValueOf4 = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf4 = null;
            }
            if (numValueOf4 != null) {
                iQ = com.google.android.play.core.appupdate.b.Q(numValueOf4.intValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            } else {
                iQ = iN;
            }
        } else {
            iQ = iN;
        }
        Integer numValueOf5 = Integer.valueOf(iQ);
        q0 q0Var6 = this.o;
        q0Var6.getClass();
        q0Var6.l(null, numValueOf5);
        if (containerStyleV2C != null) {
            int height = containerStyleV2C.getHeight();
            Integer numValueOf6 = Integer.valueOf(height);
            if (height <= 0) {
                numValueOf6 = null;
            }
            if (numValueOf6 != null) {
                iN = com.google.android.play.core.appupdate.b.Q(numValueOf6.intValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            }
        }
        Integer numValueOf7 = Integer.valueOf(iN);
        q0 q0Var7 = this.p;
        q0Var7.getClass();
        q0Var7.l(null, numValueOf7);
        if (containerStyleV2C == null || (padding2 = containerStyleV2C.getPadding()) == null) {
            iQ2 = iN3;
        } else {
            float right = padding2.getRight();
            Float fValueOf = Float.valueOf(right);
            if (right <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                iQ2 = com.google.android.play.core.appupdate.b.Q(fValueOf.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            } else {
                iQ2 = iN3;
            }
        }
        Integer numValueOf8 = Integer.valueOf(iQ2);
        q0 q0Var8 = this.u;
        q0Var8.getClass();
        q0Var8.l(null, numValueOf8);
        if (containerStyleV2C != null && (padding = containerStyleV2C.getPadding()) != null) {
            float bottom = padding.getBottom();
            Float fValueOf2 = Float.valueOf(bottom);
            if (bottom <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf2 = null;
            }
            if (fValueOf2 != null) {
                iN3 = com.google.android.play.core.appupdate.b.Q(fValueOf2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
            }
        }
        Integer numValueOf9 = Integer.valueOf(iN3);
        q0 q0Var9 = this.v;
        q0Var9.getClass();
        q0Var9.l(null, numValueOf9);
        if (containerStyleV2C != null && (cornerRadius = containerStyleV2C.getCornerRadius()) != null) {
            float fC = kotlin.comparisons.b.c(new float[]{cornerRadius.getTopRight(), cornerRadius.getBottomLeft(), cornerRadius.getBottomRight()}, cornerRadius.getTopLeft());
            Float fValueOf3 = Float.valueOf(fC);
            if (fC <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fValueOf3 = null;
            }
            Integer numValueOf10 = fValueOf3 != null ? Integer.valueOf(com.google.android.play.core.appupdate.b.Q(fValueOf3.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a)) : null;
            if (numValueOf10 != null) {
                iN2 = numValueOf10.intValue();
            }
        }
        Integer numValueOf11 = Integer.valueOf(iN2);
        q0 q0Var10 = this.q;
        q0Var10.getClass();
        q0Var10.l(null, numValueOf11);
        if (containerStyleV2C != null && (background2 = containerStyleV2C.getBackground()) != null && (color = background2.getBackgroundColor()) != null) {
            if (color.length() <= 0) {
                color = null;
            }
            if (color == null) {
                if (containerStyleV2C != null) {
                    color = null;
                } else {
                    color = null;
                }
            }
        } else if (containerStyleV2C != null || (background = containerStyleV2C.getBackground()) == null || (color = background.getColor()) == null || color.length() <= 0) {
            color = null;
        }
        this.r.k(color);
        q0 q0Var11 = this.f50737i;
        String str = (String) q0Var11.getValue();
        q0 q0Var12 = this.f50738j;
        String str2 = (String) q0Var12.getValue();
        in.swiggy.android.tejas.feature.home.model.h hVarD = gVar.d();
        if (hVarD != null) {
            Object value = q0Var4.getValue();
            if (((Number) value).intValue() <= 0) {
                value = null;
            }
            Integer num = (Integer) value;
            int iIntValue = num != null ? num.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_19dp);
            String strD = hVarD.d();
            if (strD == null || strD.length() == 0) {
                if (hVarD.b().length() > 0) {
                    strL = in.swiggy.android.commons.utils.contextservice.c.l(this.b, iIntValue, iIntValue, hVarD.b(), null, 56);
                } else {
                    String strC = hVarD.c();
                    if (strC == null || strC.length() == 0) {
                        strL = null;
                        strJ = null;
                        z = false;
                    } else {
                        strL = in.swiggy.android.commons.utils.contextservice.c.l(this.b, iIntValue, iIntValue, hVarD.c(), null, 56);
                    }
                    strA = hVarD.a();
                    if (strA == null) {
                        numValueOf = null;
                    } else {
                        if (strA.length() <= 0) {
                            strA = null;
                        }
                        if (strA != null) {
                            numValueOf = Integer.valueOf(in.swiggy.android.dlsutils.e.f(strA, "button_background_primary"));
                        } else {
                            numValueOf = null;
                        }
                    }
                }
                strJ = null;
            } else {
                strJ = in.swiggy.android.commons.utils.contextservice.c.j(cVar, hVarD.d());
                strL = null;
            }
            z = true;
            strA = hVarD.a();
            if (strA == null) {
                numValueOf = null;
            } else {
                if (strA.length() <= 0) {
                    strA = null;
                }
                if (strA != null) {
                    numValueOf = Integer.valueOf(in.swiggy.android.dlsutils.e.f(strA, "button_background_primary"));
                } else {
                    numValueOf = null;
                }
            }
        } else {
            numValueOf = null;
            strL = null;
            strJ = null;
            z = false;
        }
        boolean z3 = (Intrinsics.e(strL, str) && Intrinsics.e(strJ, str2)) ? false : true;
        q0Var11.k(strL);
        q0Var12.k(strJ);
        this.f50739k.k(numValueOf);
        Boolean boolValueOf2 = Boolean.valueOf(z);
        q0 q0Var13 = this.f50740l;
        q0Var13.getClass();
        q0Var13.l(null, boolValueOf2);
        q0 q0Var14 = this.x;
        if (!z) {
            Boolean bool2 = Boolean.TRUE;
            q0Var14.getClass();
            q0Var14.l(null, bool2);
        } else if (z3) {
            Boolean bool3 = Boolean.FALSE;
            q0Var14.getClass();
            q0Var14.l(null, bool3);
        }
        boolean z4 = ((CharSequence) q0Var3.getValue()).length() > 0;
        com.airbnb.lottie.compose.a.B(z4, this.f50741m, null);
        if (z4 && !((Boolean) q0Var13.getValue()).booleanValue()) {
            z2 = true;
        }
        Boolean boolValueOf3 = Boolean.valueOf(z2);
        q0 q0Var15 = this.n;
        q0Var15.getClass();
        q0Var15.l(null, boolValueOf3);
        e();
    }

    public final void d(int i2) {
        int iIntValue;
        LinkedHashMap linkedHashMap = this.E;
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Set setKeySet = linkedHashMap.keySet();
        setKeySet.getClass();
        Object obj = null;
        Object obj2 = null;
        for (Object obj3 : setKeySet) {
            if (((Integer) obj3).intValue() <= i2) {
                obj2 = obj3;
            }
        }
        Integer num = (Integer) obj2;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            Set setKeySet2 = linkedHashMap.keySet();
            setKeySet2.getClass();
            Object objT = CollectionsKt.T(setKeySet2);
            objT.getClass();
            iIntValue = ((Number) objT).intValue();
        }
        for (Object obj4 : (Iterable) this.w.getValue()) {
            if (((a) obj4).b == iIntValue) {
                obj = obj4;
                break;
            }
        }
        a aVar = (a) obj;
        if (aVar != null) {
            f(aVar);
        }
    }

    public final void e() {
        String str;
        boolean z = ((Boolean) this.f50740l.getValue()).booleanValue() || ((CharSequence) this.f50736h.getValue()).length() > 0;
        in.swiggy.android.tejas.feature.home.model.g gVar = this.y;
        boolean z2 = this.z && this.y != null && !this.E.isEmpty() && z && ((gVar != null ? gVar.b() : null) != FloatingCtaAlignment.FAB_WIDGET_ALIGNMENT_INVALID);
        com.airbnb.lottie.compose.a.B(z2, this.f50733e, null);
        if (!z2) {
            Boolean bool = Boolean.FALSE;
            q0 q0Var = this.f50734f;
            q0Var.getClass();
            q0Var.l(null, bool);
            this.A = false;
            return;
        }
        if (this.A) {
            return;
        }
        this.A = true;
        Function0 function0 = this.D;
        if (function0 == null || (str = (String) function0.invoke()) == null) {
            str = "";
        }
        this.f50730a.a(this.f50730a.f(9999, str, "impression-explore-fab", "-", "-"));
    }

    public final void f(a aVar) {
        for (a aVar2 : (Iterable) this.w.getValue()) {
            boolean zE = Intrinsics.e(aVar2, aVar);
            com.airbnb.lottie.compose.a.B(zE, aVar2.f50710f, null);
            aVar2.f50711g.k(zE ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        }
    }
}

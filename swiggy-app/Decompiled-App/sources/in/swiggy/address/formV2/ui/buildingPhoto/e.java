package in.swiggy.address.formV2.ui.buildingPhoto;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.layout.v2;
import androidx.compose.foundation.layout.z;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.h2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.b1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.AnimationConfig;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.search.result.overlays.x;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.h0;
import in.swiggy.android.dls.compose.theme.g0;
import in.swiggy.android.dls.compose.theme.l0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dodineoutwidgets.models.TagDisplayType;
import in.swiggy.android.mxn.instamart.grid.viewModel.marker.GridMarkerCollection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BrandLogo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonCtaType;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonInfo;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonType;
import in.swiggy.android.widget.instamart.item.kit.actionHandling.InstamartCtaType;
import in.swiggy.dls.componentkit.checkbox.DlsCheckBoxSize;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.u0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28150a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f28150a = i2;
        this.b = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.instamart_widgets.oos.c cVar = (in.swiggy.android.instamart_widgets.oos.c) this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        HashMap map = (HashMap) obj3;
        ArrayList arrayList = (ArrayList) obj4;
        str.getClass();
        Function0 function0 = cVar.f54734h;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        if (arrayList2 != null) {
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            arrayList = arrayList2;
        }
        in.swiggy.android.instamart_widgets_kit.pdp.a.G3(cVar, cVar.M, str, map, true, cVar.f54737k.n(in.swiggy.android.mvvm.i.dimen_16dp), cVar.G, cVar.u, null, false, 384);
        in.swiggy.android.listingkit.interfaces.k kVar = cVar.n;
        if (kVar != null) {
            kVar.h(str, str2, arrayList, map);
            return Unit.f87273a;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    private final Object b(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.mxn.feature.home.swiggyonenba.d dVar = (in.swiggy.android.mxn.feature.home.swiggyonenba.d) this.b;
        Drawable drawable = (Drawable) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Integer) obj3).intValue();
        String str = (String) obj4;
        drawable.getClass();
        str.getClass();
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        kotlin.text.n nVarB = new Regex("(.*?)\\s*<<(.*?)>>\\s*(.*)").b(str);
        if (nVarB != null) {
            String str2 = (String) ((u0) nVarB.a()).get(1);
            String str3 = (String) ((u0) nVarB.a()).get(2);
            String str4 = (String) ((u0) nVarB.a()).get(3);
            if (!StringsKt.T(str2)) {
                in.swiggy.android.mxn.feature.home.swiggyonenba.d.M0(str2, eVar, zBooleanValue);
            }
            if (!StringsKt.T(str3)) {
                if (!StringsKt.T(str2)) {
                    eVar.i(" ");
                }
                float minimumWidth = drawable.getMinimumWidth() / drawable.getMinimumHeight();
                in.swiggy.android.mvvm.services.k kVar = dVar.p;
                drawable.setBounds(0, 0, (int) (minimumWidth * kVar.n(iIntValue)), kVar.n(iIntValue));
                com.payu.otpparser.d.O(eVar, new in.swiggy.android.commonsui.ui.view.f(drawable, 0), null, 2);
            }
            if (!StringsKt.T(str4)) {
                eVar.i(" ");
                in.swiggy.android.mxn.feature.home.swiggyonenba.d.M0(str4, eVar, zBooleanValue);
            }
            if (zBooleanValue) {
                dVar.w.f(eVar);
            } else {
                dVar.x.f(eVar);
            }
        }
        return Unit.f87273a;
    }

    private final Object c(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.mxn.grid.basevm.d dVar = (in.swiggy.android.mxn.grid.basevm.d) this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        HashMap map = (HashMap) obj3;
        ArrayList arrayList = (ArrayList) obj4;
        str.getClass();
        Function0 function0 = dVar.u;
        ArrayList arrayList2 = function0 != null ? (ArrayList) function0.invoke() : null;
        if (arrayList2 != null) {
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            arrayList = arrayList2;
        }
        dVar.X0(str, str2, arrayList, map);
        return Unit.f87273a;
    }

    private final Object e(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.mxn.instamart.grid.viewModel.section.a aVar = (in.swiggy.android.mxn.instamart.grid.viewModel.section.a) this.b;
        String str = (String) obj;
        String str2 = (String) obj2;
        HashMap map = (HashMap) obj3;
        ArrayList arrayList = (ArrayList) obj4;
        str.getClass();
        if (map != null) {
            map.putAll(p0.e(new Pair("grid_marker_data", new GridMarkerCollection(aVar.b, aVar.f59866a.getItems()))));
        }
        aVar.f59867c.invoke(str, str2, map, arrayList);
        return Unit.f87273a;
    }

    private final Object f(Object obj, Object obj2, Object obj3, Object obj4) {
        InstamartCtaType instamartCtaType;
        in.swiggy.android.widget.instamart.grid.viewModel.section.o oVar = (in.swiggy.android.widget.instamart.grid.viewModel.section.o) this.b;
        IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
        ArrayList arrayList = (ArrayList) obj2;
        List list = (List) obj3;
        Integer num = (Integer) obj4;
        num.getClass();
        iMProductWithAnalytics.getClass();
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        if (((Boolean) oVar.v.getF87262a()).booleanValue()) {
            arrayList2.addAll(list);
            instamartCtaType = InstamartCtaType.IM_PDP_V2;
        } else {
            instamartCtaType = InstamartCtaType.OPEN_PDP;
        }
        kotlin.jvm.functions.d dVar = oVar.f73727c;
        String strName = instamartCtaType.name();
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        Pair pair2 = new Pair("INSTAMART_PRODUCT_POSITION", num);
        Map mapC = oVar.f73731g;
        if (mapC == null) {
            mapC = p0.c();
        }
        dVar.invoke(strName, null, p0.e(pair, pair2, new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", mapC), new Pair("QUICK_OVERLAY_SHARED_VIEWS", arrayList2), new Pair("INSTAMART_PRODUCT_ID", iMProductWithAnalytics.getItem().getProductId())), arrayList);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:219:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:260:0x064c  */
    /* JADX WARN: Code duplicated, block: B:372:0x0988  */
    /* JADX WARN: Code duplicated, block: B:374:0x098e  */
    /* JADX WARN: Code duplicated, block: B:375:0x0996  */
    /* JADX WARN: Code duplicated, block: B:377:0x099e  */
    /* JADX WARN: Code duplicated, block: B:378:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:382:0x09c4  */
    /* JADX WARN: Code duplicated, block: B:385:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:389:0x0a90  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a94  */
    /* JADX WARN: Code duplicated, block: B:393:0x0aa9  */
    /* JADX WARN: Code duplicated, block: B:395:0x0aaf  */
    /* JADX WARN: Code duplicated, block: B:396:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:398:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:399:0x0af5  */
    /* JADX WARN: Code duplicated, block: B:402:0x0b12 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:403:0x0b14  */
    /* JADX WARN: Code duplicated, block: B:406:0x0b2f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:407:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:410:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:413:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:414:0x0b73  */
    /* JADX WARN: Code duplicated, block: B:417:0x0bd8  */
    /* JADX WARN: Code duplicated, block: B:421:0x0bec  */
    /* JADX WARN: Code duplicated, block: B:423:0x0bf2  */
    /* JADX WARN: Code duplicated, block: B:424:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:426:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:427:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:430:0x0c48  */
    /* JADX WARN: Code duplicated, block: B:432:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:435:0x0c6a  */
    /* JADX WARN: Code duplicated, block: B:437:0x0c72  */
    /* JADX WARN: Code duplicated, block: B:439:0x0c82  */
    /* JADX WARN: Code duplicated, block: B:441:0x0c85  */
    /* JADX WARN: Code duplicated, block: B:443:0x0c90  */
    /* JADX WARN: Code duplicated, block: B:445:0x0c96 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x0c98  */
    /* JADX WARN: Code duplicated, block: B:449:0x0c9e  */
    /* JADX WARN: Code duplicated, block: B:450:0x0ca1  */
    /* JADX WARN: Code duplicated, block: B:451:0x0caa  */
    /* JADX WARN: Code duplicated, block: B:452:0x0cac  */
    /* JADX WARN: Code duplicated, block: B:455:0x0cba  */
    /* JADX WARN: Code duplicated, block: B:456:0x0cbd  */
    /* JADX WARN: Code duplicated, block: B:459:0x0cce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:460:0x0cd0  */
    /* JADX WARN: Code duplicated, block: B:463:0x0d01  */
    /* JADX WARN: Code duplicated, block: B:466:0x0d1a  */
    /* JADX WARN: Code duplicated, block: B:467:0x0d1d  */
    /* JADX WARN: Code duplicated, block: B:470:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:472:0x0d4f  */
    /* JADX WARN: Code duplicated, block: B:478:0x0d69  */
    /* JADX WARN: Code duplicated, block: B:483:0x0d7c  */
    /* JADX WARN: Code duplicated, block: B:486:0x0d9a  */
    /* JADX WARN: Code duplicated, block: B:489:0x0dcd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:490:0x0dcf  */
    /* JADX WARN: Code duplicated, block: B:549:0x0d5c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v139 */
    /* JADX WARN: Type inference failed for: r0v140 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v86, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v97 */
    /* JADX WARN: Type inference failed for: r0v98, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v29 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r70v3 */
    /* JADX WARN: Type inference failed for: r70v4 */
    /* JADX WARN: Type inference failed for: r70v5 */
    /* JADX WARN: Type inference failed for: r70v6 */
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
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ?? r15;
        Object obj5;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        z2 z2Var;
        final in.swiggy.android.composer.feature.egregiouscart.data.a aVar;
        androidx.compose.ui.f fVar;
        androidx.compose.ui.n nVar;
        boolean z3;
        int i4;
        List list;
        boolean z4;
        boolean z5;
        int i5;
        in.swiggy.android.dls.icon.compose.b bVar;
        Object objU;
        Object obj6;
        boolean zI;
        Object obj7;
        int i6;
        int i7;
        ButtonInfo buttonInfo;
        ButtonType buttonType;
        int i8;
        in.swiggy.android.foodcartcommons.services.c mVar;
        String text;
        String str;
        boolean zI2;
        Object obj8;
        Object objU2;
        Object obj9;
        int i9;
        boolean z6;
        boolean zI3;
        Object obj10;
        boolean zI4;
        Object obj11;
        Object objU3;
        Object obj12;
        String str2;
        String str3;
        boolean zI5;
        Object obj13;
        int iIntValue;
        int i10;
        in.swiggy.android.dls.imageloading.e eVar;
        String imageId;
        Iterator it;
        io.reactivex.disposables.a aVar2;
        ObservableBoolean observableBoolean;
        in.swiggy.android.dls.imageloading.e eVar2;
        long jIntValue;
        Iterator it2;
        in.swiggy.android.dls.imageloading.e eVar3;
        ?? r70;
        ?? r0;
        View viewC;
        View viewC2;
        ArrayList arrayList;
        HashMap map;
        ArrayList arrayList2;
        int i11 = this.f28150a;
        androidx.compose.ui.graphics.u0 u0Var = i0.b;
        w0 w0Var = androidx.compose.runtime.l.f6605a;
        LabelFont labelFont = null;
        ArrayList arrayList3 = null;
        boolean z7 = false;
        boolean z8 = true;
        Object obj14 = this.b;
        switch (i11) {
            case 0:
                Function0 function0 = (Function0) obj14;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((coil.compose.r) obj).getClass();
                ((coil.compose.d) obj2).getClass();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar2;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                    k0 k0Var = n2.f3607c;
                    i0Var.j0(468356887);
                    w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var.s(false);
                    androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(k0Var, wVar.r0(), u0Var);
                    z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function1 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function1);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
                    com.payu.otpparser.d.t("Reload", function0, i0Var, 6);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                final in.swiggy.android.composer.feature.egregiouscart.data.a aVar3 = (in.swiggy.android.composer.feature.egregiouscart.data.a) obj14;
                String str4 = aVar3.f37888c;
                String str5 = aVar3.f37887a;
                Integer num = aVar3.f37890e;
                String str6 = aVar3.f37889d;
                List list2 = aVar3.b;
                v vVar = (v) obj;
                ((Boolean) obj2).getClass();
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                androidx.compose.ui.f fVar2 = androidx.compose.ui.b.f6888k;
                vVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((androidx.compose.runtime.i0) mVar3).g(vVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar3;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar2, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 28.0f, 3);
                    boolean zI6 = i0Var2.i(aVar3);
                    Object objU4 = i0Var2.U();
                    if (zI6 || objU4 == w0Var) {
                        r15 = 0;
                        final boolean z9 = false ? 1 : 0;
                        Function1 function2 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj15) {
                                int i12 = z9;
                                in.swiggy.android.composer.feature.egregiouscart.data.a aVar4 = aVar3;
                                switch (i12) {
                                    case 0:
                                        b0 b0Var = (b0) obj15;
                                        b0Var.getClass();
                                        String str7 = aVar4.f37887a;
                                        y.h(b0Var, str7 != null ? str7 : "");
                                        break;
                                    case 1:
                                        b0 b0Var2 = (b0) obj15;
                                        b0Var2.getClass();
                                        String str8 = aVar4.f37887a;
                                        y.h(b0Var2, str8 != null ? str8 : "");
                                        break;
                                    case 2:
                                        Boolean bool = (Boolean) obj15;
                                        bool.getClass();
                                        Function1 function3 = aVar4.f37892g;
                                        if (function3 != null) {
                                            function3.invoke(bool);
                                        }
                                        break;
                                    default:
                                        b0 b0Var3 = (b0) obj15;
                                        b0Var3.getClass();
                                        String str9 = aVar4.f37888c;
                                        y.h(b0Var3, str9 != null ? str9 : "");
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var2.t0(function2);
                        obj5 = function2;
                    } else {
                        r15 = 0;
                        obj5 = objU4;
                    }
                    androidx.compose.ui.q qVarB = androidx.compose.ui.semantics.r.b(qVarO, r15, (Function1) obj5);
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var2, r15);
                    int iHashCode2 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
                    androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var2, qVarB);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function3);
                    } else {
                        i0Var2.w0();
                    }
                    Function2 function4 = androidx.compose.ui.node.f.f7797g;
                    androidx.compose.runtime.j.r(i0Var2, a0VarA, function4);
                    Function2 function5 = androidx.compose.ui.node.f.f7796f;
                    androidx.compose.runtime.j.r(i0Var2, kVarM2, function5);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    Function2 function6 = androidx.compose.ui.node.f.f7800j;
                    androidx.compose.runtime.j.r(i0Var2, numValueOf, function6);
                    Function1 function7 = androidx.compose.ui.node.f.f7801k;
                    androidx.compose.runtime.j.q(i0Var2, function7);
                    Function2 function8 = androidx.compose.ui.node.f.f7794d;
                    androidx.compose.runtime.j.r(i0Var2, qVarD3, function8);
                    float f2 = 12.0f;
                    androidx.compose.ui.q qVarE = n2.e(androidx.compose.foundation.layout.k.o(nVar2, 16.0f, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 4), 1.0f);
                    androidx.compose.ui.f fVar3 = androidx.compose.ui.b.f6887j;
                    androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.k.f3586a;
                    i2 i2VarA = g2.a(fVar4, fVar3, i0Var2, 0);
                    int iHashCode3 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM3 = i0Var2.m();
                    androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var2, qVarE);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function3);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA, function4);
                    androidx.compose.runtime.j.r(i0Var2, kVarM3, function5);
                    androidx.activity.a.u(iHashCode3, i0Var2, function6, i0Var2, function7);
                    androidx.compose.runtime.j.r(i0Var2, qVarD4, function8);
                    if (str6 != null) {
                        if (StringsKt.T(str6)) {
                            i2 = -1601141283;
                            z = false;
                        } else {
                            i0Var2.j0(-1596367686);
                            String str7 = str6 == null ? "" : str6;
                            in.swiggy.android.commons.utils.imageutil.g gVar = in.swiggy.android.commons.utils.imageutil.g.f31990a;
                            com.airbnb.lottie.compose.l lVarG = com.airbnb.lottie.compose.c.g(new com.airbnb.lottie.compose.r(in.swiggy.android.commons.utils.imageutil.g.l(BusinessLine.Food, str7)), null, i0Var2, 0, 62);
                            androidx.compose.ui.q qVarH = n1.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, -4.0f, 1, n2.p(new v2(fVar2), 68.0f, 68.0f));
                            z0 z0VarD2 = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
                            int iHashCode4 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM4 = i0Var2.m();
                            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var2, qVarH);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function3);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, z0VarD2, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM4, function5);
                            androidx.activity.a.u(iHashCode4, i0Var2, function6, i0Var2, function7);
                            androidx.compose.runtime.j.r(i0Var2, qVarD5, function8);
                            if (lVarG.f()) {
                                i0Var2.j0(-387873130);
                                com.airbnb.lottie.j value = lVarG.getValue();
                                if (num != null && num.intValue() == -1) {
                                    iIntValue = Integer.MAX_VALUE;
                                } else {
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        i10 = 0;
                                    }
                                    com.airbnb.lottie.compose.c.b(value, null, false, null, i10, false, null, false, i0Var2, 0, 0, 4194238);
                                    z = false;
                                    i0Var2.s(false);
                                }
                                i10 = iIntValue;
                                com.airbnb.lottie.compose.c.b(value, null, false, null, i10, false, null, false, i0Var2, 0, 0, 4194238);
                                z = false;
                                i0Var2.s(false);
                            } else {
                                z = false;
                                i0Var2.j0(-387509407);
                                androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.android.composer.c.egregious_cart_lottie_placeholder, i0Var2, 0), null, null, null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 24632, PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE);
                                i0Var2.s(false);
                            }
                            i0Var2.s(true);
                        }
                        i0Var2.s(z);
                        if (str5 != null) {
                            if (StringsKt.T(str5)) {
                                i3 = -1601141283;
                                z2 = false;
                            } else {
                                i0Var2.j0(-1594887932);
                                if (str5 == null) {
                                    str3 = "";
                                } else {
                                    str3 = str5;
                                }
                                androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(new v2(fVar2), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                                f2 = 12.0f;
                                zI5 = i0Var2.i(aVar3);
                                Object objU5 = i0Var2.U();
                                obj13 = objU5;
                                if (zI5 || objU5 == w0Var) {
                                    final int i12 = 1;
                                    Function1 function9 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj15) {
                                            int i13 = i12;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar4 = aVar3;
                                            switch (i13) {
                                                case 0:
                                                    b0 b0Var = (b0) obj15;
                                                    b0Var.getClass();
                                                    String str8 = aVar4.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj15;
                                                    b0Var2.getClass();
                                                    String str9 = aVar4.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj15;
                                                    bool.getClass();
                                                    Function1 function10 = aVar4.f37892g;
                                                    if (function10 != null) {
                                                        function10.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj15;
                                                    b0Var3.getClass();
                                                    String str10 = aVar4.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function9);
                                    obj13 = function9;
                                }
                                androidx.compose.ui.q qVarB2 = androidx.compose.ui.semantics.r.b(qVarO2, false, (Function1) obj13);
                                i0Var2.j0(1076531830);
                                g0 g0Var = (g0) i0Var2.k(l0.f44793a);
                                i0Var2.s(false);
                                b1 b1Var = g0Var.f44737f;
                                i0Var2.j0(468356887);
                                w wVar2 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                                i0Var2.s(false);
                                com.facebook.appevents.codeless.i.a(str3, qVarB2, b1.b(b1Var, wVar2.B(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                                z2 = false;
                            }
                            i0Var2.s(z2);
                            i0Var2.s(true);
                            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(n2.g(nVar2, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                            i0Var2.j0(468356887);
                            z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                            w wVar3 = (w) i0Var2.k(z2Var);
                            i0Var2.s(false);
                            aVar = aVar3;
                            androidx.compose.ui.q qVarE2 = n2.e(androidx.compose.foundation.p.d(qVarO3, wVar3.m1(), u0Var), 1.0f);
                            fVar = fVar3;
                            i2 i2VarA2 = g2.a(fVar4, fVar, i0Var2, 0);
                            nVar = nVar2;
                            int iHashCode5 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM5 = i0Var2.m();
                            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var2, qVarE2);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function3);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, i2VarA2, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM5, function5);
                            androidx.activity.a.u(iHashCode5, i0Var2, function6, i0Var2, function7);
                            androidx.compose.runtime.j.r(i0Var2, qVarD6, function8);
                            i0Var2.s(true);
                            if (str4 != null) {
                                if (StringsKt.T(str4)) {
                                    i4 = -740766375;
                                    z3 = false;
                                } else {
                                    i0Var2.j0(-733434162);
                                    nVar = nVar;
                                    androidx.compose.ui.q qVarE3 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 6.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                    i2 i2VarA3 = g2.a(fVar4, fVar, i0Var2, 0);
                                    fVar = fVar;
                                    int iHashCode6 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM6 = i0Var2.m();
                                    androidx.compose.ui.q qVarD7 = androidx.compose.ui.j.d(i0Var2, qVarE3);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function3);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, i2VarA3, function4);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM6, function5);
                                    androidx.activity.a.u(iHashCode6, i0Var2, function6, i0Var2, function7);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD7, function8);
                                    DlsCheckBoxSize dlsCheckBoxSize = DlsCheckBoxSize.SIZE20;
                                    aVar = aVar;
                                    zI3 = i0Var2.i(aVar);
                                    Object objU6 = i0Var2.U();
                                    obj10 = objU6;
                                    if (zI3 || objU6 == w0Var) {
                                        final int i13 = 2;
                                        Function1 function10 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj15) {
                                                int i14 = i13;
                                                in.swiggy.android.composer.feature.egregiouscart.data.a aVar4 = aVar;
                                                switch (i14) {
                                                    case 0:
                                                        b0 b0Var = (b0) obj15;
                                                        b0Var.getClass();
                                                        String str8 = aVar4.f37887a;
                                                        y.h(b0Var, str8 != null ? str8 : "");
                                                        break;
                                                    case 1:
                                                        b0 b0Var2 = (b0) obj15;
                                                        b0Var2.getClass();
                                                        String str9 = aVar4.f37887a;
                                                        y.h(b0Var2, str9 != null ? str9 : "");
                                                        break;
                                                    case 2:
                                                        Boolean bool = (Boolean) obj15;
                                                        bool.getClass();
                                                        Function1 function11 = aVar4.f37892g;
                                                        if (function11 != null) {
                                                            function11.invoke(bool);
                                                        }
                                                        break;
                                                    default:
                                                        b0 b0Var3 = (b0) obj15;
                                                        b0Var3.getClass();
                                                        String str10 = aVar4.f37888c;
                                                        y.h(b0Var3, str10 != null ? str10 : "");
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var2.t0(function10);
                                        obj10 = function10;
                                    }
                                    in.swiggy.dls.componentkit.checkbox.a aVar4 = new in.swiggy.dls.componentkit.checkbox.a(false, dlsCheckBoxSize, (Function1) obj10);
                                    zI4 = i0Var2.i(aVar);
                                    Object objU7 = i0Var2.U();
                                    obj11 = objU7;
                                    if (zI4 || objU7 == w0Var) {
                                        final int i14 = 3;
                                        Function1 function11 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj15) {
                                                int i15 = i14;
                                                in.swiggy.android.composer.feature.egregiouscart.data.a aVar5 = aVar;
                                                switch (i15) {
                                                    case 0:
                                                        b0 b0Var = (b0) obj15;
                                                        b0Var.getClass();
                                                        String str8 = aVar5.f37887a;
                                                        y.h(b0Var, str8 != null ? str8 : "");
                                                        break;
                                                    case 1:
                                                        b0 b0Var2 = (b0) obj15;
                                                        b0Var2.getClass();
                                                        String str9 = aVar5.f37887a;
                                                        y.h(b0Var2, str9 != null ? str9 : "");
                                                        break;
                                                    case 2:
                                                        Boolean bool = (Boolean) obj15;
                                                        bool.getClass();
                                                        Function1 function12 = aVar5.f37892g;
                                                        if (function12 != null) {
                                                            function12.invoke(bool);
                                                        }
                                                        break;
                                                    default:
                                                        b0 b0Var3 = (b0) obj15;
                                                        b0Var3.getClass();
                                                        String str10 = aVar5.f37888c;
                                                        y.h(b0Var3, str10 != null ? str10 : "");
                                                        break;
                                                }
                                                return Unit.f87273a;
                                            }
                                        };
                                        i0Var2.t0(function11);
                                        obj11 = function11;
                                    }
                                    androidx.compose.ui.q qVarB3 = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) obj11);
                                    objU3 = i0Var2.U();
                                    obj12 = objU3;
                                    if (objU3 == w0Var) {
                                        x xVar = new x(17);
                                        i0Var2.t0(xVar);
                                        obj12 = xVar;
                                    }
                                    in.swiggy.android.widget.griddishfirst.view.di.a.a(aVar4, h2.g(androidx.compose.ui.semantics.r.b(qVarB3, false, (Function1) obj12), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_checkbox)), false, i0Var2, 0, 4);
                                    if (str4 == null) {
                                        str2 = "";
                                    } else {
                                        str2 = str4;
                                    }
                                    v2 v2Var = new v2(fVar2);
                                    i0Var2.j0(1076531830);
                                    g0 g0Var2 = (g0) i0Var2.k(l0.f44793a);
                                    i0Var2.s(false);
                                    b1 b1Var2 = g0Var2.o;
                                    i0Var2.j0(468356887);
                                    w wVar4 = (w) i0Var2.k(z2Var);
                                    i0Var2.s(false);
                                    com.facebook.appevents.codeless.i.a(str2, v2Var, b1.b(b1Var2, wVar4.f(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                                    i0Var2.s(true);
                                    z3 = false;
                                }
                                i0Var2.s(z3);
                                list = list2;
                                if (list != null) {
                                    if (list.isEmpty()) {
                                        i5 = -740766375;
                                        z4 = true;
                                        z5 = false;
                                    } else {
                                        i0Var2.j0(-731799904);
                                        androidx.compose.ui.q qVarE4 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                        i2 i2VarA4 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                        int iHashCode7 = Long.hashCode(i0Var2.T);
                                        androidx.compose.runtime.internal.k kVarM7 = i0Var2.m();
                                        androidx.compose.ui.q qVarD8 = androidx.compose.ui.j.d(i0Var2, qVarE4);
                                        i0Var2.n0();
                                        if (i0Var2.S) {
                                            i0Var2.l(function3);
                                        } else {
                                            i0Var2.w0();
                                        }
                                        androidx.compose.runtime.j.r(i0Var2, i2VarA4, function4);
                                        androidx.compose.runtime.j.r(i0Var2, kVarM7, function5);
                                        androidx.activity.a.u(iHashCode7, i0Var2, function6, i0Var2, function7);
                                        androidx.compose.runtime.j.r(i0Var2, qVarD8, function8);
                                        if (list2 == null) {
                                            i0Var2.j0(1803857703);
                                        } else {
                                            i0Var2.j0(1803857704);
                                            i6 = 0;
                                            for (Object obj15 : list2) {
                                                i7 = i6 + 1;
                                                if (i6 >= 0) {
                                                    kotlin.collections.a0.p();
                                                    throw null;
                                                }
                                                buttonInfo = (ButtonInfo) obj15;
                                                in.swiggy.android.dls.compose.superbutton.p pVar = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                                buttonType = buttonInfo.getButtonType();
                                                if (buttonType == null) {
                                                    i8 = -1;
                                                } else {
                                                    i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                                }
                                                if (i8 != 1) {
                                                    mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                                    if (i8 == 2) {
                                                        if (i8 != 3) {
                                                            mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                        } else if (i8 == 4) {
                                                            mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                        }
                                                    }
                                                } else {
                                                    mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                                }
                                                in.swiggy.android.foodcartcommons.services.c cVar = mVar;
                                                ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
                                                text = buttonInfo.getText();
                                                if (text == null) {
                                                    str = "";
                                                } else {
                                                    str = text;
                                                }
                                                zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                                Object objU8 = i0Var2.U();
                                                obj8 = objU8;
                                                if (zI2 || objU8 == w0Var) {
                                                    in.swiggy.android.commonapp.search.compose.result.r rVar = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                    i0Var2.t0(rVar);
                                                    obj8 = rVar;
                                                }
                                                in.swiggy.android.dls.compose.superbutton.y yVar = new in.swiggy.android.dls.compose.superbutton.y(pVar, cVar, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                                androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
                                                objU2 = i0Var2.U();
                                                obj9 = objU2;
                                                if (objU2 == w0Var) {
                                                    x xVar2 = new x(18);
                                                    i0Var2.t0(xVar2);
                                                    obj9 = xVar2;
                                                }
                                                androidx.compose.ui.q qVarB4 = androidx.compose.ui.semantics.r.b(qVarA, false, (Function1) obj9);
                                                if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                                    i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                                } else {
                                                    i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                                }
                                                in.swiggy.android.instamart_widgets.di.b.i(yVar, h2.g(qVarB4, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                                if (i6 != list2.size() - 1) {
                                                    x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                                    z6 = false;
                                                } else {
                                                    z6 = false;
                                                    i0Var2.j0(1904507239);
                                                }
                                                i0Var2.s(z6);
                                                i6 = i7;
                                            }
                                        }
                                        z5 = false;
                                        i0Var2.s(false);
                                        z4 = true;
                                        i0Var2.s(true);
                                    }
                                    i0Var2.s(z5);
                                    i0Var2.s(z4);
                                    bVar = in.swiggy.android.network.interceptors.v.b;
                                    if (bVar == null) {
                                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                        in.swiggy.android.network.interceptors.v.b = bVar;
                                    }
                                    in.swiggy.android.dls.icon.compose.b bVar2 = bVar;
                                    String strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                                    androidx.compose.ui.q qVarA2 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                                    objU = i0Var2.U();
                                    obj6 = objU;
                                    if (objU == w0Var) {
                                        x xVar3 = new x(19);
                                        i0Var2.t0(xVar3);
                                        obj6 = xVar3;
                                    }
                                    androidx.compose.ui.q qVarO4 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA2, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                                    zI = i0Var2.i(aVar);
                                    Object objU9 = i0Var2.U();
                                    obj7 = objU9;
                                    if (zI || objU9 == w0Var) {
                                        in.swiggy.android.compose.cartcrouton.f fVar5 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                        i0Var2.t0(fVar5);
                                        obj7 = fVar5;
                                    }
                                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar2, strA, androidx.compose.foundation.p.k(qVarO4, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                                } else {
                                    z4 = true;
                                    z5 = false;
                                    i5 = -740766375;
                                }
                                i0Var2.j0(i5);
                                i0Var2.s(z5);
                                i0Var2.s(z4);
                                bVar = in.swiggy.android.network.interceptors.v.b;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                    in.swiggy.android.network.interceptors.v.b = bVar;
                                }
                                in.swiggy.android.dls.icon.compose.b bVar3 = bVar;
                                String strA2 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                                androidx.compose.ui.q qVarA3 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                                objU = i0Var2.U();
                                obj6 = objU;
                                if (objU == w0Var) {
                                    x xVar4 = new x(19);
                                    i0Var2.t0(xVar4);
                                    obj6 = xVar4;
                                }
                                androidx.compose.ui.q qVarO5 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA3, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                                zI = i0Var2.i(aVar);
                                Object objU10 = i0Var2.U();
                                obj7 = objU10;
                                if (zI) {
                                    in.swiggy.android.compose.cartcrouton.f fVar6 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar6);
                                    obj7 = fVar6;
                                } else {
                                    in.swiggy.android.compose.cartcrouton.f fVar7 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar7);
                                    obj7 = fVar7;
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar3, strA2, androidx.compose.foundation.p.k(qVarO5, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                            } else {
                                z3 = false;
                                i4 = -740766375;
                            }
                            i0Var2.j0(i4);
                            i0Var2.s(z3);
                            list = list2;
                            if (list != null) {
                                if (list.isEmpty()) {
                                    i5 = -740766375;
                                    z4 = true;
                                    z5 = false;
                                } else {
                                    i0Var2.j0(-731799904);
                                    androidx.compose.ui.q qVarE5 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                    i2 i2VarA5 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                    int iHashCode8 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM8 = i0Var2.m();
                                    androidx.compose.ui.q qVarD9 = androidx.compose.ui.j.d(i0Var2, qVarE5);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function3);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, i2VarA5, function4);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM8, function5);
                                    androidx.activity.a.u(iHashCode8, i0Var2, function6, i0Var2, function7);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD9, function8);
                                    if (list2 == null) {
                                        i0Var2.j0(1803857703);
                                    } else {
                                        i0Var2.j0(1803857704);
                                        i6 = 0;
                                        while (r0.hasNext()) {
                                            i7 = i6 + 1;
                                            if (i6 >= 0) {
                                                kotlin.collections.a0.p();
                                                throw null;
                                            }
                                            buttonInfo = (ButtonInfo) obj15;
                                            in.swiggy.android.dls.compose.superbutton.p pVar2 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                            buttonType = buttonInfo.getButtonType();
                                            if (buttonType == null) {
                                                i8 = -1;
                                            } else {
                                                i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                            }
                                            if (i8 != 1) {
                                                mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                                if (i8 == 2) {
                                                    if (i8 != 3) {
                                                        mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                    } else if (i8 == 4) {
                                                        mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                    }
                                                }
                                            } else {
                                                mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                            }
                                            in.swiggy.android.foodcartcommons.services.c cVar2 = mVar;
                                            ButtonElevationConfig buttonElevationConfig2 = ButtonElevationConfig.OFF;
                                            text = buttonInfo.getText();
                                            if (text == null) {
                                                str = "";
                                            } else {
                                                str = text;
                                            }
                                            zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                            Object objU11 = i0Var2.U();
                                            obj8 = objU11;
                                            if (zI2) {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar2 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar2);
                                                obj8 = rVar2;
                                            } else {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar3 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar3);
                                                obj8 = rVar3;
                                            }
                                            in.swiggy.android.dls.compose.superbutton.y yVar2 = new in.swiggy.android.dls.compose.superbutton.y(pVar2, cVar2, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig2, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                            androidx.compose.ui.q qVarA4 = j2.a(nVar, 1.0f);
                                            objU2 = i0Var2.U();
                                            obj9 = objU2;
                                            if (objU2 == w0Var) {
                                                x xVar5 = new x(18);
                                                i0Var2.t0(xVar5);
                                                obj9 = xVar5;
                                            }
                                            androidx.compose.ui.q qVarB5 = androidx.compose.ui.semantics.r.b(qVarA4, false, (Function1) obj9);
                                            if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                                i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                            } else {
                                                i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.i(yVar2, h2.g(qVarB5, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                            if (i6 != list2.size() - 1) {
                                                x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                                i0Var2.j0(1904507239);
                                            }
                                            i0Var2.s(z6);
                                            i6 = i7;
                                        }
                                    }
                                    z5 = false;
                                    i0Var2.s(false);
                                    z4 = true;
                                    i0Var2.s(true);
                                }
                                i0Var2.s(z5);
                                i0Var2.s(z4);
                                bVar = in.swiggy.android.network.interceptors.v.b;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                    in.swiggy.android.network.interceptors.v.b = bVar;
                                }
                                in.swiggy.android.dls.icon.compose.b bVar4 = bVar;
                                String strA3 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                                androidx.compose.ui.q qVarA5 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                                objU = i0Var2.U();
                                obj6 = objU;
                                if (objU == w0Var) {
                                    x xVar6 = new x(19);
                                    i0Var2.t0(xVar6);
                                    obj6 = xVar6;
                                }
                                androidx.compose.ui.q qVarO6 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA5, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                                zI = i0Var2.i(aVar);
                                Object objU12 = i0Var2.U();
                                obj7 = objU12;
                                if (zI) {
                                    in.swiggy.android.compose.cartcrouton.f fVar8 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar8);
                                    obj7 = fVar8;
                                } else {
                                    in.swiggy.android.compose.cartcrouton.f fVar9 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar9);
                                    obj7 = fVar9;
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar4, strA3, androidx.compose.foundation.p.k(qVarO6, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                            } else {
                                z4 = true;
                                z5 = false;
                                i5 = -740766375;
                            }
                            i0Var2.j0(i5);
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar5 = bVar;
                            String strA4 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA6 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar7 = new x(19);
                                i0Var2.t0(xVar7);
                                obj6 = xVar7;
                            }
                            androidx.compose.ui.q qVarO7 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA6, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU13 = i0Var2.U();
                            obj7 = objU13;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar10 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar10);
                                obj7 = fVar10;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar11 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar11);
                                obj7 = fVar11;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar5, strA4, androidx.compose.foundation.p.k(qVarO7, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z2 = false;
                            i3 = -1601141283;
                        }
                        i0Var2.j0(i3);
                        i0Var2.s(z2);
                        i0Var2.s(true);
                        androidx.compose.ui.q qVarO8 = androidx.compose.foundation.layout.k.o(n2.g(nVar2, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        i0Var2.j0(468356887);
                        z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                        w wVar5 = (w) i0Var2.k(z2Var);
                        i0Var2.s(false);
                        aVar = aVar3;
                        androidx.compose.ui.q qVarE6 = n2.e(androidx.compose.foundation.p.d(qVarO8, wVar5.m1(), u0Var), 1.0f);
                        fVar = fVar3;
                        i2 i2VarA6 = g2.a(fVar4, fVar, i0Var2, 0);
                        nVar = nVar2;
                        int iHashCode9 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM9 = i0Var2.m();
                        androidx.compose.ui.q qVarD10 = androidx.compose.ui.j.d(i0Var2, qVarE6);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function3);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA6, function4);
                        androidx.compose.runtime.j.r(i0Var2, kVarM9, function5);
                        androidx.activity.a.u(iHashCode9, i0Var2, function6, i0Var2, function7);
                        androidx.compose.runtime.j.r(i0Var2, qVarD10, function8);
                        i0Var2.s(true);
                        if (str4 != null) {
                            if (StringsKt.T(str4)) {
                                i4 = -740766375;
                                z3 = false;
                            } else {
                                i0Var2.j0(-733434162);
                                nVar = nVar;
                                androidx.compose.ui.q qVarE7 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 6.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                i2 i2VarA7 = g2.a(fVar4, fVar, i0Var2, 0);
                                fVar = fVar;
                                int iHashCode10 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM10 = i0Var2.m();
                                androidx.compose.ui.q qVarD11 = androidx.compose.ui.j.d(i0Var2, qVarE7);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function3);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA7, function4);
                                androidx.compose.runtime.j.r(i0Var2, kVarM10, function5);
                                androidx.activity.a.u(iHashCode10, i0Var2, function6, i0Var2, function7);
                                androidx.compose.runtime.j.r(i0Var2, qVarD11, function8);
                                DlsCheckBoxSize dlsCheckBoxSize2 = DlsCheckBoxSize.SIZE20;
                                aVar = aVar;
                                zI3 = i0Var2.i(aVar);
                                Object objU14 = i0Var2.U();
                                obj10 = objU14;
                                if (zI3) {
                                    final int i15 = 2;
                                    Function1 function12 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i16 = i15;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar5 = aVar;
                                            switch (i16) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar5.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar5.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function13 = aVar5.f37892g;
                                                    if (function13 != null) {
                                                        function13.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar5.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function12);
                                    obj10 = function12;
                                } else {
                                    final int i16 = 2;
                                    Function1 function13 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i17 = i16;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar5 = aVar;
                                            switch (i17) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar5.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar5.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function14 = aVar5.f37892g;
                                                    if (function14 != null) {
                                                        function14.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar5.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function13);
                                    obj10 = function13;
                                }
                                in.swiggy.dls.componentkit.checkbox.a aVar5 = new in.swiggy.dls.componentkit.checkbox.a(false, dlsCheckBoxSize2, (Function1) obj10);
                                zI4 = i0Var2.i(aVar);
                                Object objU15 = i0Var2.U();
                                obj11 = objU15;
                                if (zI4) {
                                    final int i17 = 3;
                                    Function1 function14 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i18 = i17;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar;
                                            switch (i18) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar6.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar6.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function15 = aVar6.f37892g;
                                                    if (function15 != null) {
                                                        function15.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar6.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function14);
                                    obj11 = function14;
                                } else {
                                    final int i18 = 3;
                                    Function1 function15 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i19 = i18;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar;
                                            switch (i19) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar6.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar6.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function16 = aVar6.f37892g;
                                                    if (function16 != null) {
                                                        function16.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar6.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function15);
                                    obj11 = function15;
                                }
                                androidx.compose.ui.q qVarB6 = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) obj11);
                                objU3 = i0Var2.U();
                                obj12 = objU3;
                                if (objU3 == w0Var) {
                                    x xVar8 = new x(17);
                                    i0Var2.t0(xVar8);
                                    obj12 = xVar8;
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a.a(aVar5, h2.g(androidx.compose.ui.semantics.r.b(qVarB6, false, (Function1) obj12), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_checkbox)), false, i0Var2, 0, 4);
                                if (str4 == null) {
                                    str2 = "";
                                } else {
                                    str2 = str4;
                                }
                                v2 v2Var2 = new v2(fVar2);
                                i0Var2.j0(1076531830);
                                g0 g0Var3 = (g0) i0Var2.k(l0.f44793a);
                                i0Var2.s(false);
                                b1 b1Var3 = g0Var3.o;
                                i0Var2.j0(468356887);
                                w wVar6 = (w) i0Var2.k(z2Var);
                                i0Var2.s(false);
                                com.facebook.appevents.codeless.i.a(str2, v2Var2, b1.b(b1Var3, wVar6.f(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                                i0Var2.s(true);
                                z3 = false;
                            }
                            i0Var2.s(z3);
                            list = list2;
                            if (list != null) {
                                if (list.isEmpty()) {
                                    i5 = -740766375;
                                    z4 = true;
                                    z5 = false;
                                } else {
                                    i0Var2.j0(-731799904);
                                    androidx.compose.ui.q qVarE8 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                    i2 i2VarA8 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                    int iHashCode11 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM11 = i0Var2.m();
                                    androidx.compose.ui.q qVarD12 = androidx.compose.ui.j.d(i0Var2, qVarE8);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function3);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, i2VarA8, function4);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM11, function5);
                                    androidx.activity.a.u(iHashCode11, i0Var2, function6, i0Var2, function7);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD12, function8);
                                    if (list2 == null) {
                                        i0Var2.j0(1803857703);
                                    } else {
                                        i0Var2.j0(1803857704);
                                        i6 = 0;
                                        while (r0.hasNext()) {
                                            i7 = i6 + 1;
                                            if (i6 >= 0) {
                                                kotlin.collections.a0.p();
                                                throw null;
                                            }
                                            buttonInfo = (ButtonInfo) obj15;
                                            in.swiggy.android.dls.compose.superbutton.p pVar3 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                            buttonType = buttonInfo.getButtonType();
                                            if (buttonType == null) {
                                                i8 = -1;
                                            } else {
                                                i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                            }
                                            if (i8 != 1) {
                                                mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                                if (i8 == 2) {
                                                    if (i8 != 3) {
                                                        mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                    } else if (i8 == 4) {
                                                        mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                    }
                                                }
                                            } else {
                                                mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                            }
                                            in.swiggy.android.foodcartcommons.services.c cVar3 = mVar;
                                            ButtonElevationConfig buttonElevationConfig3 = ButtonElevationConfig.OFF;
                                            text = buttonInfo.getText();
                                            if (text == null) {
                                                str = "";
                                            } else {
                                                str = text;
                                            }
                                            zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                            Object objU16 = i0Var2.U();
                                            obj8 = objU16;
                                            if (zI2) {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar4 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar4);
                                                obj8 = rVar4;
                                            } else {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar5 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar5);
                                                obj8 = rVar5;
                                            }
                                            in.swiggy.android.dls.compose.superbutton.y yVar3 = new in.swiggy.android.dls.compose.superbutton.y(pVar3, cVar3, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig3, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                            androidx.compose.ui.q qVarA7 = j2.a(nVar, 1.0f);
                                            objU2 = i0Var2.U();
                                            obj9 = objU2;
                                            if (objU2 == w0Var) {
                                                x xVar9 = new x(18);
                                                i0Var2.t0(xVar9);
                                                obj9 = xVar9;
                                            }
                                            androidx.compose.ui.q qVarB7 = androidx.compose.ui.semantics.r.b(qVarA7, false, (Function1) obj9);
                                            if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                                i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                            } else {
                                                i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.i(yVar3, h2.g(qVarB7, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                            if (i6 != list2.size() - 1) {
                                                x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                                i0Var2.j0(1904507239);
                                            }
                                            i0Var2.s(z6);
                                            i6 = i7;
                                        }
                                    }
                                    z5 = false;
                                    i0Var2.s(false);
                                    z4 = true;
                                    i0Var2.s(true);
                                }
                                i0Var2.s(z5);
                                i0Var2.s(z4);
                                bVar = in.swiggy.android.network.interceptors.v.b;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                    in.swiggy.android.network.interceptors.v.b = bVar;
                                }
                                in.swiggy.android.dls.icon.compose.b bVar6 = bVar;
                                String strA5 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                                androidx.compose.ui.q qVarA8 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                                objU = i0Var2.U();
                                obj6 = objU;
                                if (objU == w0Var) {
                                    x xVar10 = new x(19);
                                    i0Var2.t0(xVar10);
                                    obj6 = xVar10;
                                }
                                androidx.compose.ui.q qVarO9 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA8, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                                zI = i0Var2.i(aVar);
                                Object objU17 = i0Var2.U();
                                obj7 = objU17;
                                if (zI) {
                                    in.swiggy.android.compose.cartcrouton.f fVar12 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar12);
                                    obj7 = fVar12;
                                } else {
                                    in.swiggy.android.compose.cartcrouton.f fVar13 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar13);
                                    obj7 = fVar13;
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar6, strA5, androidx.compose.foundation.p.k(qVarO9, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                            } else {
                                z4 = true;
                                z5 = false;
                                i5 = -740766375;
                            }
                            i0Var2.j0(i5);
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar7 = bVar;
                            String strA6 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA9 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar11 = new x(19);
                                i0Var2.t0(xVar11);
                                obj6 = xVar11;
                            }
                            androidx.compose.ui.q qVarO10 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA9, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU18 = i0Var2.U();
                            obj7 = objU18;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar14 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar14);
                                obj7 = fVar14;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar15 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar15);
                                obj7 = fVar15;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar7, strA6, androidx.compose.foundation.p.k(qVarO10, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z3 = false;
                            i4 = -740766375;
                        }
                        i0Var2.j0(i4);
                        i0Var2.s(z3);
                        list = list2;
                        if (list != null) {
                            if (list.isEmpty()) {
                                i5 = -740766375;
                                z4 = true;
                                z5 = false;
                            } else {
                                i0Var2.j0(-731799904);
                                androidx.compose.ui.q qVarE9 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                i2 i2VarA9 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                int iHashCode12 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM12 = i0Var2.m();
                                androidx.compose.ui.q qVarD13 = androidx.compose.ui.j.d(i0Var2, qVarE9);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function3);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA9, function4);
                                androidx.compose.runtime.j.r(i0Var2, kVarM12, function5);
                                androidx.activity.a.u(iHashCode12, i0Var2, function6, i0Var2, function7);
                                androidx.compose.runtime.j.r(i0Var2, qVarD13, function8);
                                if (list2 == null) {
                                    i0Var2.j0(1803857703);
                                } else {
                                    i0Var2.j0(1803857704);
                                    i6 = 0;
                                    while (r0.hasNext()) {
                                        i7 = i6 + 1;
                                        if (i6 >= 0) {
                                            kotlin.collections.a0.p();
                                            throw null;
                                        }
                                        buttonInfo = (ButtonInfo) obj15;
                                        in.swiggy.android.dls.compose.superbutton.p pVar4 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                        buttonType = buttonInfo.getButtonType();
                                        if (buttonType == null) {
                                            i8 = -1;
                                        } else {
                                            i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                        }
                                        if (i8 != 1) {
                                            mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                            if (i8 == 2) {
                                                if (i8 != 3) {
                                                    mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                } else if (i8 == 4) {
                                                    mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                }
                                            }
                                        } else {
                                            mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                        }
                                        in.swiggy.android.foodcartcommons.services.c cVar4 = mVar;
                                        ButtonElevationConfig buttonElevationConfig4 = ButtonElevationConfig.OFF;
                                        text = buttonInfo.getText();
                                        if (text == null) {
                                            str = "";
                                        } else {
                                            str = text;
                                        }
                                        zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                        Object objU19 = i0Var2.U();
                                        obj8 = objU19;
                                        if (zI2) {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar6 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar6);
                                            obj8 = rVar6;
                                        } else {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar7 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar7);
                                            obj8 = rVar7;
                                        }
                                        in.swiggy.android.dls.compose.superbutton.y yVar4 = new in.swiggy.android.dls.compose.superbutton.y(pVar4, cVar4, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig4, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                        androidx.compose.ui.q qVarA10 = j2.a(nVar, 1.0f);
                                        objU2 = i0Var2.U();
                                        obj9 = objU2;
                                        if (objU2 == w0Var) {
                                            x xVar12 = new x(18);
                                            i0Var2.t0(xVar12);
                                            obj9 = xVar12;
                                        }
                                        androidx.compose.ui.q qVarB8 = androidx.compose.ui.semantics.r.b(qVarA10, false, (Function1) obj9);
                                        if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                            i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                        } else {
                                            i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                        }
                                        in.swiggy.android.instamart_widgets.di.b.i(yVar4, h2.g(qVarB8, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                        if (i6 != list2.size() - 1) {
                                            x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                            i0Var2.j0(1904507239);
                                        }
                                        i0Var2.s(z6);
                                        i6 = i7;
                                    }
                                }
                                z5 = false;
                                i0Var2.s(false);
                                z4 = true;
                                i0Var2.s(true);
                            }
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar8 = bVar;
                            String strA7 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA11 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar13 = new x(19);
                                i0Var2.t0(xVar13);
                                obj6 = xVar13;
                            }
                            androidx.compose.ui.q qVarO11 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA11, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU110 = i0Var2.U();
                            obj7 = objU110;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar16 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar16);
                                obj7 = fVar16;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar17 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar17);
                                obj7 = fVar17;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar8, strA7, androidx.compose.foundation.p.k(qVarO11, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z4 = true;
                            z5 = false;
                            i5 = -740766375;
                        }
                        i0Var2.j0(i5);
                        i0Var2.s(z5);
                        i0Var2.s(z4);
                        bVar = in.swiggy.android.network.interceptors.v.b;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                            in.swiggy.android.network.interceptors.v.b = bVar;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar9 = bVar;
                        String strA8 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                        androidx.compose.ui.q qVarA12 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                        objU = i0Var2.U();
                        obj6 = objU;
                        if (objU == w0Var) {
                            x xVar14 = new x(19);
                            i0Var2.t0(xVar14);
                            obj6 = xVar14;
                        }
                        androidx.compose.ui.q qVarO12 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA12, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        zI = i0Var2.i(aVar);
                        Object objU111 = i0Var2.U();
                        obj7 = objU111;
                        if (zI) {
                            in.swiggy.android.compose.cartcrouton.f fVar18 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar18);
                            obj7 = fVar18;
                        } else {
                            in.swiggy.android.compose.cartcrouton.f fVar19 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar19);
                            obj7 = fVar19;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar9, strA8, androidx.compose.foundation.p.k(qVarO12, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                    } else {
                        z = false;
                        i2 = -1601141283;
                    }
                    i0Var2.j0(i2);
                    i0Var2.s(z);
                    if (str5 != null) {
                        if (StringsKt.T(str5)) {
                            i3 = -1601141283;
                            z2 = false;
                        } else {
                            i0Var2.j0(-1594887932);
                            if (str5 == null) {
                                str3 = "";
                            } else {
                                str3 = str5;
                            }
                            androidx.compose.ui.q qVarO13 = androidx.compose.foundation.layout.k.o(new v2(fVar2), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
                            f2 = 12.0f;
                            zI5 = i0Var2.i(aVar3);
                            Object objU20 = i0Var2.U();
                            obj13 = objU20;
                            if (zI5) {
                                final int i19 = 1;
                                Function1 function16 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i110 = i19;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar3;
                                        switch (i110) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar6.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar6.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function17 = aVar6.f37892g;
                                                if (function17 != null) {
                                                    function17.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar6.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function16);
                                obj13 = function16;
                            } else {
                                final int i110 = 1;
                                Function1 function17 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i111 = i110;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar3;
                                        switch (i111) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar6.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar6.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function18 = aVar6.f37892g;
                                                if (function18 != null) {
                                                    function18.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar6.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function17);
                                obj13 = function17;
                            }
                            androidx.compose.ui.q qVarB9 = androidx.compose.ui.semantics.r.b(qVarO13, false, (Function1) obj13);
                            i0Var2.j0(1076531830);
                            g0 g0Var4 = (g0) i0Var2.k(l0.f44793a);
                            i0Var2.s(false);
                            b1 b1Var4 = g0Var4.f44737f;
                            i0Var2.j0(468356887);
                            w wVar7 = (w) i0Var2.k(in.swiggy.android.dls.compose.theme.i0.b);
                            i0Var2.s(false);
                            com.facebook.appevents.codeless.i.a(str3, qVarB9, b1.b(b1Var4, wVar7.B(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                            z2 = false;
                        }
                        i0Var2.s(z2);
                        i0Var2.s(true);
                        androidx.compose.ui.q qVarO14 = androidx.compose.foundation.layout.k.o(n2.g(nVar2, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                        i0Var2.j0(468356887);
                        z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                        w wVar8 = (w) i0Var2.k(z2Var);
                        i0Var2.s(false);
                        aVar = aVar3;
                        androidx.compose.ui.q qVarE10 = n2.e(androidx.compose.foundation.p.d(qVarO14, wVar8.m1(), u0Var), 1.0f);
                        fVar = fVar3;
                        i2 i2VarA10 = g2.a(fVar4, fVar, i0Var2, 0);
                        nVar = nVar2;
                        int iHashCode13 = Long.hashCode(i0Var2.T);
                        androidx.compose.runtime.internal.k kVarM13 = i0Var2.m();
                        androidx.compose.ui.q qVarD14 = androidx.compose.ui.j.d(i0Var2, qVarE10);
                        i0Var2.n0();
                        if (i0Var2.S) {
                            i0Var2.l(function3);
                        } else {
                            i0Var2.w0();
                        }
                        androidx.compose.runtime.j.r(i0Var2, i2VarA10, function4);
                        androidx.compose.runtime.j.r(i0Var2, kVarM13, function5);
                        androidx.activity.a.u(iHashCode13, i0Var2, function6, i0Var2, function7);
                        androidx.compose.runtime.j.r(i0Var2, qVarD14, function8);
                        i0Var2.s(true);
                        if (str4 != null) {
                            if (StringsKt.T(str4)) {
                                i4 = -740766375;
                                z3 = false;
                            } else {
                                i0Var2.j0(-733434162);
                                nVar = nVar;
                                androidx.compose.ui.q qVarE11 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 6.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                i2 i2VarA11 = g2.a(fVar4, fVar, i0Var2, 0);
                                fVar = fVar;
                                int iHashCode14 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM14 = i0Var2.m();
                                androidx.compose.ui.q qVarD15 = androidx.compose.ui.j.d(i0Var2, qVarE11);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function3);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA11, function4);
                                androidx.compose.runtime.j.r(i0Var2, kVarM14, function5);
                                androidx.activity.a.u(iHashCode14, i0Var2, function6, i0Var2, function7);
                                androidx.compose.runtime.j.r(i0Var2, qVarD15, function8);
                                DlsCheckBoxSize dlsCheckBoxSize3 = DlsCheckBoxSize.SIZE20;
                                aVar = aVar;
                                zI3 = i0Var2.i(aVar);
                                Object objU112 = i0Var2.U();
                                obj10 = objU112;
                                if (zI3) {
                                    final int i111 = 2;
                                    Function1 function18 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i112 = i111;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar;
                                            switch (i112) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar6.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar6.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function19 = aVar6.f37892g;
                                                    if (function19 != null) {
                                                        function19.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar6.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function18);
                                    obj10 = function18;
                                } else {
                                    final int i112 = 2;
                                    Function1 function19 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i113 = i112;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar6 = aVar;
                                            switch (i113) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar6.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar6.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function110 = aVar6.f37892g;
                                                    if (function110 != null) {
                                                        function110.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar6.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function19);
                                    obj10 = function19;
                                }
                                in.swiggy.dls.componentkit.checkbox.a aVar6 = new in.swiggy.dls.componentkit.checkbox.a(false, dlsCheckBoxSize3, (Function1) obj10);
                                zI4 = i0Var2.i(aVar);
                                Object objU113 = i0Var2.U();
                                obj11 = objU113;
                                if (zI4) {
                                    final int i113 = 3;
                                    Function1 function110 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i114 = i113;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar7 = aVar;
                                            switch (i114) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar7.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar7.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function111 = aVar7.f37892g;
                                                    if (function111 != null) {
                                                        function111.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar7.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function110);
                                    obj11 = function110;
                                } else {
                                    final int i114 = 3;
                                    Function1 function111 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj16) {
                                            int i115 = i114;
                                            in.swiggy.android.composer.feature.egregiouscart.data.a aVar7 = aVar;
                                            switch (i115) {
                                                case 0:
                                                    b0 b0Var = (b0) obj16;
                                                    b0Var.getClass();
                                                    String str8 = aVar7.f37887a;
                                                    y.h(b0Var, str8 != null ? str8 : "");
                                                    break;
                                                case 1:
                                                    b0 b0Var2 = (b0) obj16;
                                                    b0Var2.getClass();
                                                    String str9 = aVar7.f37887a;
                                                    y.h(b0Var2, str9 != null ? str9 : "");
                                                    break;
                                                case 2:
                                                    Boolean bool = (Boolean) obj16;
                                                    bool.getClass();
                                                    Function1 function112 = aVar7.f37892g;
                                                    if (function112 != null) {
                                                        function112.invoke(bool);
                                                    }
                                                    break;
                                                default:
                                                    b0 b0Var3 = (b0) obj16;
                                                    b0Var3.getClass();
                                                    String str10 = aVar7.f37888c;
                                                    y.h(b0Var3, str10 != null ? str10 : "");
                                                    break;
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var2.t0(function111);
                                    obj11 = function111;
                                }
                                androidx.compose.ui.q qVarB10 = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) obj11);
                                objU3 = i0Var2.U();
                                obj12 = objU3;
                                if (objU3 == w0Var) {
                                    x xVar15 = new x(17);
                                    i0Var2.t0(xVar15);
                                    obj12 = xVar15;
                                }
                                in.swiggy.android.widget.griddishfirst.view.di.a.a(aVar6, h2.g(androidx.compose.ui.semantics.r.b(qVarB10, false, (Function1) obj12), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_checkbox)), false, i0Var2, 0, 4);
                                if (str4 == null) {
                                    str2 = "";
                                } else {
                                    str2 = str4;
                                }
                                v2 v2Var3 = new v2(fVar2);
                                i0Var2.j0(1076531830);
                                g0 g0Var5 = (g0) i0Var2.k(l0.f44793a);
                                i0Var2.s(false);
                                b1 b1Var5 = g0Var5.o;
                                i0Var2.j0(468356887);
                                w wVar9 = (w) i0Var2.k(z2Var);
                                i0Var2.s(false);
                                com.facebook.appevents.codeless.i.a(str2, v2Var3, b1.b(b1Var5, wVar9.f(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                                i0Var2.s(true);
                                z3 = false;
                            }
                            i0Var2.s(z3);
                            list = list2;
                            if (list != null) {
                                if (list.isEmpty()) {
                                    i5 = -740766375;
                                    z4 = true;
                                    z5 = false;
                                } else {
                                    i0Var2.j0(-731799904);
                                    androidx.compose.ui.q qVarE12 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                    i2 i2VarA12 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                    int iHashCode15 = Long.hashCode(i0Var2.T);
                                    androidx.compose.runtime.internal.k kVarM15 = i0Var2.m();
                                    androidx.compose.ui.q qVarD16 = androidx.compose.ui.j.d(i0Var2, qVarE12);
                                    i0Var2.n0();
                                    if (i0Var2.S) {
                                        i0Var2.l(function3);
                                    } else {
                                        i0Var2.w0();
                                    }
                                    androidx.compose.runtime.j.r(i0Var2, i2VarA12, function4);
                                    androidx.compose.runtime.j.r(i0Var2, kVarM15, function5);
                                    androidx.activity.a.u(iHashCode15, i0Var2, function6, i0Var2, function7);
                                    androidx.compose.runtime.j.r(i0Var2, qVarD16, function8);
                                    if (list2 == null) {
                                        i0Var2.j0(1803857703);
                                    } else {
                                        i0Var2.j0(1803857704);
                                        i6 = 0;
                                        while (r0.hasNext()) {
                                            i7 = i6 + 1;
                                            if (i6 >= 0) {
                                                kotlin.collections.a0.p();
                                                throw null;
                                            }
                                            buttonInfo = (ButtonInfo) obj15;
                                            in.swiggy.android.dls.compose.superbutton.p pVar5 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                            buttonType = buttonInfo.getButtonType();
                                            if (buttonType == null) {
                                                i8 = -1;
                                            } else {
                                                i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                            }
                                            if (i8 != 1) {
                                                mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                                if (i8 == 2) {
                                                    if (i8 != 3) {
                                                        mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                    } else if (i8 == 4) {
                                                        mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                    }
                                                }
                                            } else {
                                                mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                            }
                                            in.swiggy.android.foodcartcommons.services.c cVar5 = mVar;
                                            ButtonElevationConfig buttonElevationConfig5 = ButtonElevationConfig.OFF;
                                            text = buttonInfo.getText();
                                            if (text == null) {
                                                str = "";
                                            } else {
                                                str = text;
                                            }
                                            zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                            Object objU114 = i0Var2.U();
                                            obj8 = objU114;
                                            if (zI2) {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar8 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar8);
                                                obj8 = rVar8;
                                            } else {
                                                in.swiggy.android.commonapp.search.compose.result.r rVar9 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                                i0Var2.t0(rVar9);
                                                obj8 = rVar9;
                                            }
                                            in.swiggy.android.dls.compose.superbutton.y yVar5 = new in.swiggy.android.dls.compose.superbutton.y(pVar5, cVar5, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig5, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                            androidx.compose.ui.q qVarA13 = j2.a(nVar, 1.0f);
                                            objU2 = i0Var2.U();
                                            obj9 = objU2;
                                            if (objU2 == w0Var) {
                                                x xVar16 = new x(18);
                                                i0Var2.t0(xVar16);
                                                obj9 = xVar16;
                                            }
                                            androidx.compose.ui.q qVarB11 = androidx.compose.ui.semantics.r.b(qVarA13, false, (Function1) obj9);
                                            if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                                i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                            } else {
                                                i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                            }
                                            in.swiggy.android.instamart_widgets.di.b.i(yVar5, h2.g(qVarB11, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                            if (i6 != list2.size() - 1) {
                                                x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                                i0Var2.j0(1904507239);
                                            }
                                            i0Var2.s(z6);
                                            i6 = i7;
                                        }
                                    }
                                    z5 = false;
                                    i0Var2.s(false);
                                    z4 = true;
                                    i0Var2.s(true);
                                }
                                i0Var2.s(z5);
                                i0Var2.s(z4);
                                bVar = in.swiggy.android.network.interceptors.v.b;
                                if (bVar == null) {
                                    bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                    in.swiggy.android.network.interceptors.v.b = bVar;
                                }
                                in.swiggy.android.dls.icon.compose.b bVar10 = bVar;
                                String strA9 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                                androidx.compose.ui.q qVarA14 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                                objU = i0Var2.U();
                                obj6 = objU;
                                if (objU == w0Var) {
                                    x xVar17 = new x(19);
                                    i0Var2.t0(xVar17);
                                    obj6 = xVar17;
                                }
                                androidx.compose.ui.q qVarO15 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA14, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                                zI = i0Var2.i(aVar);
                                Object objU115 = i0Var2.U();
                                obj7 = objU115;
                                if (zI) {
                                    in.swiggy.android.compose.cartcrouton.f fVar110 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar110);
                                    obj7 = fVar110;
                                } else {
                                    in.swiggy.android.compose.cartcrouton.f fVar111 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                    i0Var2.t0(fVar111);
                                    obj7 = fVar111;
                                }
                                in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar10, strA9, androidx.compose.foundation.p.k(qVarO15, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                            } else {
                                z4 = true;
                                z5 = false;
                                i5 = -740766375;
                            }
                            i0Var2.j0(i5);
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar11 = bVar;
                            String strA10 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA15 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar18 = new x(19);
                                i0Var2.t0(xVar18);
                                obj6 = xVar18;
                            }
                            androidx.compose.ui.q qVarO16 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA15, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU116 = i0Var2.U();
                            obj7 = objU116;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar112 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar112);
                                obj7 = fVar112;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar113 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar113);
                                obj7 = fVar113;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar11, strA10, androidx.compose.foundation.p.k(qVarO16, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z3 = false;
                            i4 = -740766375;
                        }
                        i0Var2.j0(i4);
                        i0Var2.s(z3);
                        list = list2;
                        if (list != null) {
                            if (list.isEmpty()) {
                                i5 = -740766375;
                                z4 = true;
                                z5 = false;
                            } else {
                                i0Var2.j0(-731799904);
                                androidx.compose.ui.q qVarE13 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                i2 i2VarA13 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                int iHashCode16 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM16 = i0Var2.m();
                                androidx.compose.ui.q qVarD17 = androidx.compose.ui.j.d(i0Var2, qVarE13);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function3);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA13, function4);
                                androidx.compose.runtime.j.r(i0Var2, kVarM16, function5);
                                androidx.activity.a.u(iHashCode16, i0Var2, function6, i0Var2, function7);
                                androidx.compose.runtime.j.r(i0Var2, qVarD17, function8);
                                if (list2 == null) {
                                    i0Var2.j0(1803857703);
                                } else {
                                    i0Var2.j0(1803857704);
                                    i6 = 0;
                                    while (r0.hasNext()) {
                                        i7 = i6 + 1;
                                        if (i6 >= 0) {
                                            kotlin.collections.a0.p();
                                            throw null;
                                        }
                                        buttonInfo = (ButtonInfo) obj15;
                                        in.swiggy.android.dls.compose.superbutton.p pVar6 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                        buttonType = buttonInfo.getButtonType();
                                        if (buttonType == null) {
                                            i8 = -1;
                                        } else {
                                            i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                        }
                                        if (i8 != 1) {
                                            mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                            if (i8 == 2) {
                                                if (i8 != 3) {
                                                    mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                } else if (i8 == 4) {
                                                    mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                }
                                            }
                                        } else {
                                            mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                        }
                                        in.swiggy.android.foodcartcommons.services.c cVar6 = mVar;
                                        ButtonElevationConfig buttonElevationConfig6 = ButtonElevationConfig.OFF;
                                        text = buttonInfo.getText();
                                        if (text == null) {
                                            str = "";
                                        } else {
                                            str = text;
                                        }
                                        zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                        Object objU117 = i0Var2.U();
                                        obj8 = objU117;
                                        if (zI2) {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar10 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar10);
                                            obj8 = rVar10;
                                        } else {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar11 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar11);
                                            obj8 = rVar11;
                                        }
                                        in.swiggy.android.dls.compose.superbutton.y yVar6 = new in.swiggy.android.dls.compose.superbutton.y(pVar6, cVar6, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig6, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                        androidx.compose.ui.q qVarA16 = j2.a(nVar, 1.0f);
                                        objU2 = i0Var2.U();
                                        obj9 = objU2;
                                        if (objU2 == w0Var) {
                                            x xVar19 = new x(18);
                                            i0Var2.t0(xVar19);
                                            obj9 = xVar19;
                                        }
                                        androidx.compose.ui.q qVarB12 = androidx.compose.ui.semantics.r.b(qVarA16, false, (Function1) obj9);
                                        if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                            i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                        } else {
                                            i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                        }
                                        in.swiggy.android.instamart_widgets.di.b.i(yVar6, h2.g(qVarB12, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                        if (i6 != list2.size() - 1) {
                                            x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                            i0Var2.j0(1904507239);
                                        }
                                        i0Var2.s(z6);
                                        i6 = i7;
                                    }
                                }
                                z5 = false;
                                i0Var2.s(false);
                                z4 = true;
                                i0Var2.s(true);
                            }
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar12 = bVar;
                            String strA11 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA17 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar110 = new x(19);
                                i0Var2.t0(xVar110);
                                obj6 = xVar110;
                            }
                            androidx.compose.ui.q qVarO17 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA17, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU118 = i0Var2.U();
                            obj7 = objU118;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar114 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar114);
                                obj7 = fVar114;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar115 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar115);
                                obj7 = fVar115;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar12, strA11, androidx.compose.foundation.p.k(qVarO17, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z4 = true;
                            z5 = false;
                            i5 = -740766375;
                        }
                        i0Var2.j0(i5);
                        i0Var2.s(z5);
                        i0Var2.s(z4);
                        bVar = in.swiggy.android.network.interceptors.v.b;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                            in.swiggy.android.network.interceptors.v.b = bVar;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar13 = bVar;
                        String strA12 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                        androidx.compose.ui.q qVarA18 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                        objU = i0Var2.U();
                        obj6 = objU;
                        if (objU == w0Var) {
                            x xVar111 = new x(19);
                            i0Var2.t0(xVar111);
                            obj6 = xVar111;
                        }
                        androidx.compose.ui.q qVarO18 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA18, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        zI = i0Var2.i(aVar);
                        Object objU119 = i0Var2.U();
                        obj7 = objU119;
                        if (zI) {
                            in.swiggy.android.compose.cartcrouton.f fVar116 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar116);
                            obj7 = fVar116;
                        } else {
                            in.swiggy.android.compose.cartcrouton.f fVar117 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar117);
                            obj7 = fVar117;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar13, strA12, androidx.compose.foundation.p.k(qVarO18, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                    } else {
                        z2 = false;
                        i3 = -1601141283;
                    }
                    i0Var2.j0(i3);
                    i0Var2.s(z2);
                    i0Var2.s(true);
                    androidx.compose.ui.q qVarO19 = androidx.compose.foundation.layout.k.o(n2.g(nVar2, 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                    i0Var2.j0(468356887);
                    z2Var = in.swiggy.android.dls.compose.theme.i0.b;
                    w wVar10 = (w) i0Var2.k(z2Var);
                    i0Var2.s(false);
                    aVar = aVar3;
                    androidx.compose.ui.q qVarE14 = n2.e(androidx.compose.foundation.p.d(qVarO19, wVar10.m1(), u0Var), 1.0f);
                    fVar = fVar3;
                    i2 i2VarA14 = g2.a(fVar4, fVar, i0Var2, 0);
                    nVar = nVar2;
                    int iHashCode17 = Long.hashCode(i0Var2.T);
                    androidx.compose.runtime.internal.k kVarM17 = i0Var2.m();
                    androidx.compose.ui.q qVarD18 = androidx.compose.ui.j.d(i0Var2, qVarE14);
                    i0Var2.n0();
                    if (i0Var2.S) {
                        i0Var2.l(function3);
                    } else {
                        i0Var2.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var2, i2VarA14, function4);
                    androidx.compose.runtime.j.r(i0Var2, kVarM17, function5);
                    androidx.activity.a.u(iHashCode17, i0Var2, function6, i0Var2, function7);
                    androidx.compose.runtime.j.r(i0Var2, qVarD18, function8);
                    i0Var2.s(true);
                    if (str4 != null) {
                        if (StringsKt.T(str4)) {
                            i4 = -740766375;
                            z3 = false;
                        } else {
                            i0Var2.j0(-733434162);
                            nVar = nVar;
                            androidx.compose.ui.q qVarE15 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 6.0f, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                            i2 i2VarA15 = g2.a(fVar4, fVar, i0Var2, 0);
                            fVar = fVar;
                            int iHashCode18 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM18 = i0Var2.m();
                            androidx.compose.ui.q qVarD19 = androidx.compose.ui.j.d(i0Var2, qVarE15);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function3);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, i2VarA15, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM18, function5);
                            androidx.activity.a.u(iHashCode18, i0Var2, function6, i0Var2, function7);
                            androidx.compose.runtime.j.r(i0Var2, qVarD19, function8);
                            DlsCheckBoxSize dlsCheckBoxSize4 = DlsCheckBoxSize.SIZE20;
                            aVar = aVar;
                            zI3 = i0Var2.i(aVar);
                            Object objU1110 = i0Var2.U();
                            obj10 = objU1110;
                            if (zI3) {
                                final int i115 = 2;
                                Function1 function112 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i116 = i115;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar7 = aVar;
                                        switch (i116) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar7.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar7.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function113 = aVar7.f37892g;
                                                if (function113 != null) {
                                                    function113.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar7.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function112);
                                obj10 = function112;
                            } else {
                                final int i116 = 2;
                                Function1 function113 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i117 = i116;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar7 = aVar;
                                        switch (i117) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar7.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar7.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function114 = aVar7.f37892g;
                                                if (function114 != null) {
                                                    function114.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar7.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function113);
                                obj10 = function113;
                            }
                            in.swiggy.dls.componentkit.checkbox.a aVar7 = new in.swiggy.dls.componentkit.checkbox.a(false, dlsCheckBoxSize4, (Function1) obj10);
                            zI4 = i0Var2.i(aVar);
                            Object objU1111 = i0Var2.U();
                            obj11 = objU1111;
                            if (zI4) {
                                final int i117 = 3;
                                Function1 function114 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i118 = i117;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar8 = aVar;
                                        switch (i118) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar8.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar8.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function115 = aVar8.f37892g;
                                                if (function115 != null) {
                                                    function115.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar8.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function114);
                                obj11 = function114;
                            } else {
                                final int i118 = 3;
                                Function1 function115 = new Function1() { // from class: in.swiggy.android.composer.feature.egregiouscart.ui.a
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj16) {
                                        int i119 = i118;
                                        in.swiggy.android.composer.feature.egregiouscart.data.a aVar8 = aVar;
                                        switch (i119) {
                                            case 0:
                                                b0 b0Var = (b0) obj16;
                                                b0Var.getClass();
                                                String str8 = aVar8.f37887a;
                                                y.h(b0Var, str8 != null ? str8 : "");
                                                break;
                                            case 1:
                                                b0 b0Var2 = (b0) obj16;
                                                b0Var2.getClass();
                                                String str9 = aVar8.f37887a;
                                                y.h(b0Var2, str9 != null ? str9 : "");
                                                break;
                                            case 2:
                                                Boolean bool = (Boolean) obj16;
                                                bool.getClass();
                                                Function1 function116 = aVar8.f37892g;
                                                if (function116 != null) {
                                                    function116.invoke(bool);
                                                }
                                                break;
                                            default:
                                                b0 b0Var3 = (b0) obj16;
                                                b0Var3.getClass();
                                                String str10 = aVar8.f37888c;
                                                y.h(b0Var3, str10 != null ? str10 : "");
                                                break;
                                        }
                                        return Unit.f87273a;
                                    }
                                };
                                i0Var2.t0(function115);
                                obj11 = function115;
                            }
                            androidx.compose.ui.q qVarB13 = androidx.compose.ui.semantics.r.b(nVar, false, (Function1) obj11);
                            objU3 = i0Var2.U();
                            obj12 = objU3;
                            if (objU3 == w0Var) {
                                x xVar112 = new x(17);
                                i0Var2.t0(xVar112);
                                obj12 = xVar112;
                            }
                            in.swiggy.android.widget.griddishfirst.view.di.a.a(aVar7, h2.g(androidx.compose.ui.semantics.r.b(qVarB13, false, (Function1) obj12), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_checkbox)), false, i0Var2, 0, 4);
                            if (str4 == null) {
                                str2 = "";
                            } else {
                                str2 = str4;
                            }
                            v2 v2Var4 = new v2(fVar2);
                            i0Var2.j0(1076531830);
                            g0 g0Var6 = (g0) i0Var2.k(l0.f44793a);
                            i0Var2.s(false);
                            b1 b1Var6 = g0Var6.o;
                            i0Var2.j0(468356887);
                            w wVar11 = (w) i0Var2.k(z2Var);
                            i0Var2.s(false);
                            com.facebook.appevents.codeless.i.a(str2, v2Var4, b1.b(b1Var6, wVar11.f(), 0L, null, null, 0L, 5, 0L, null, null, 16744446), 0, null, 0, false, i0Var2, 0, 248);
                            i0Var2.s(true);
                            z3 = false;
                        }
                        i0Var2.s(z3);
                        list = list2;
                        if (list != null) {
                            if (list.isEmpty()) {
                                i5 = -740766375;
                                z4 = true;
                                z5 = false;
                            } else {
                                i0Var2.j0(-731799904);
                                androidx.compose.ui.q qVarE16 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                                i2 i2VarA16 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                                int iHashCode19 = Long.hashCode(i0Var2.T);
                                androidx.compose.runtime.internal.k kVarM19 = i0Var2.m();
                                androidx.compose.ui.q qVarD110 = androidx.compose.ui.j.d(i0Var2, qVarE16);
                                i0Var2.n0();
                                if (i0Var2.S) {
                                    i0Var2.l(function3);
                                } else {
                                    i0Var2.w0();
                                }
                                androidx.compose.runtime.j.r(i0Var2, i2VarA16, function4);
                                androidx.compose.runtime.j.r(i0Var2, kVarM19, function5);
                                androidx.activity.a.u(iHashCode19, i0Var2, function6, i0Var2, function7);
                                androidx.compose.runtime.j.r(i0Var2, qVarD110, function8);
                                if (list2 == null) {
                                    i0Var2.j0(1803857703);
                                } else {
                                    i0Var2.j0(1803857704);
                                    i6 = 0;
                                    while (r0.hasNext()) {
                                        i7 = i6 + 1;
                                        if (i6 >= 0) {
                                            kotlin.collections.a0.p();
                                            throw null;
                                        }
                                        buttonInfo = (ButtonInfo) obj15;
                                        in.swiggy.android.dls.compose.superbutton.p pVar7 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                        buttonType = buttonInfo.getButtonType();
                                        if (buttonType == null) {
                                            i8 = -1;
                                        } else {
                                            i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                        }
                                        if (i8 != 1) {
                                            mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                            if (i8 == 2) {
                                                if (i8 != 3) {
                                                    mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                                } else if (i8 == 4) {
                                                    mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                                }
                                            }
                                        } else {
                                            mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                        }
                                        in.swiggy.android.foodcartcommons.services.c cVar7 = mVar;
                                        ButtonElevationConfig buttonElevationConfig7 = ButtonElevationConfig.OFF;
                                        text = buttonInfo.getText();
                                        if (text == null) {
                                            str = "";
                                        } else {
                                            str = text;
                                        }
                                        zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                        Object objU1112 = i0Var2.U();
                                        obj8 = objU1112;
                                        if (zI2) {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar12 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar12);
                                            obj8 = rVar12;
                                        } else {
                                            in.swiggy.android.commonapp.search.compose.result.r rVar13 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                            i0Var2.t0(rVar13);
                                            obj8 = rVar13;
                                        }
                                        in.swiggy.android.dls.compose.superbutton.y yVar7 = new in.swiggy.android.dls.compose.superbutton.y(pVar7, cVar7, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig7, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                        androidx.compose.ui.q qVarA19 = j2.a(nVar, 1.0f);
                                        objU2 = i0Var2.U();
                                        obj9 = objU2;
                                        if (objU2 == w0Var) {
                                            x xVar113 = new x(18);
                                            i0Var2.t0(xVar113);
                                            obj9 = xVar113;
                                        }
                                        androidx.compose.ui.q qVarB14 = androidx.compose.ui.semantics.r.b(qVarA19, false, (Function1) obj9);
                                        if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                            i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                        } else {
                                            i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                        }
                                        in.swiggy.android.instamart_widgets.di.b.i(yVar7, h2.g(qVarB14, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                        if (i6 != list2.size() - 1) {
                                            x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                            i0Var2.j0(1904507239);
                                        }
                                        i0Var2.s(z6);
                                        i6 = i7;
                                    }
                                }
                                z5 = false;
                                i0Var2.s(false);
                                z4 = true;
                                i0Var2.s(true);
                            }
                            i0Var2.s(z5);
                            i0Var2.s(z4);
                            bVar = in.swiggy.android.network.interceptors.v.b;
                            if (bVar == null) {
                                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                                in.swiggy.android.network.interceptors.v.b = bVar;
                            }
                            in.swiggy.android.dls.icon.compose.b bVar14 = bVar;
                            String strA13 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                            androidx.compose.ui.q qVarA110 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                            objU = i0Var2.U();
                            obj6 = objU;
                            if (objU == w0Var) {
                                x xVar114 = new x(19);
                                i0Var2.t0(xVar114);
                                obj6 = xVar114;
                            }
                            androidx.compose.ui.q qVarO110 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA110, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                            zI = i0Var2.i(aVar);
                            Object objU1113 = i0Var2.U();
                            obj7 = objU1113;
                            if (zI) {
                                in.swiggy.android.compose.cartcrouton.f fVar118 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar118);
                                obj7 = fVar118;
                            } else {
                                in.swiggy.android.compose.cartcrouton.f fVar119 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                                i0Var2.t0(fVar119);
                                obj7 = fVar119;
                            }
                            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar14, strA13, androidx.compose.foundation.p.k(qVarO110, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                        } else {
                            z4 = true;
                            z5 = false;
                            i5 = -740766375;
                        }
                        i0Var2.j0(i5);
                        i0Var2.s(z5);
                        i0Var2.s(z4);
                        bVar = in.swiggy.android.network.interceptors.v.b;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                            in.swiggy.android.network.interceptors.v.b = bVar;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar15 = bVar;
                        String strA14 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                        androidx.compose.ui.q qVarA111 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                        objU = i0Var2.U();
                        obj6 = objU;
                        if (objU == w0Var) {
                            x xVar115 = new x(19);
                            i0Var2.t0(xVar115);
                            obj6 = xVar115;
                        }
                        androidx.compose.ui.q qVarO111 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA111, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        zI = i0Var2.i(aVar);
                        Object objU1114 = i0Var2.U();
                        obj7 = objU1114;
                        if (zI) {
                            in.swiggy.android.compose.cartcrouton.f fVar1110 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar1110);
                            obj7 = fVar1110;
                        } else {
                            in.swiggy.android.compose.cartcrouton.f fVar1111 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar1111);
                            obj7 = fVar1111;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar15, strA14, androidx.compose.foundation.p.k(qVarO111, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                    } else {
                        z3 = false;
                        i4 = -740766375;
                    }
                    i0Var2.j0(i4);
                    i0Var2.s(z3);
                    list = list2;
                    if (list != null) {
                        if (list.isEmpty()) {
                            i5 = -740766375;
                            z4 = true;
                            z5 = false;
                        } else {
                            i0Var2.j0(-731799904);
                            androidx.compose.ui.q qVarE17 = n2.e(androidx.compose.foundation.layout.k.o(nVar, 16.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12), 1.0f);
                            i2 i2VarA17 = g2.a(androidx.compose.foundation.layout.k.f3590f, fVar, i0Var2, 6);
                            int iHashCode110 = Long.hashCode(i0Var2.T);
                            androidx.compose.runtime.internal.k kVarM110 = i0Var2.m();
                            androidx.compose.ui.q qVarD111 = androidx.compose.ui.j.d(i0Var2, qVarE17);
                            i0Var2.n0();
                            if (i0Var2.S) {
                                i0Var2.l(function3);
                            } else {
                                i0Var2.w0();
                            }
                            androidx.compose.runtime.j.r(i0Var2, i2VarA17, function4);
                            androidx.compose.runtime.j.r(i0Var2, kVarM110, function5);
                            androidx.activity.a.u(iHashCode110, i0Var2, function6, i0Var2, function7);
                            androidx.compose.runtime.j.r(i0Var2, qVarD111, function8);
                            if (list2 == null) {
                                i0Var2.j0(1803857703);
                            } else {
                                i0Var2.j0(1803857704);
                                i6 = 0;
                                while (r0.hasNext()) {
                                    i7 = i6 + 1;
                                    if (i6 >= 0) {
                                        kotlin.collections.a0.p();
                                        throw null;
                                    }
                                    buttonInfo = (ButtonInfo) obj15;
                                    in.swiggy.android.dls.compose.superbutton.p pVar8 = new in.swiggy.android.dls.compose.superbutton.p(1.0f, null);
                                    buttonType = buttonInfo.getButtonType();
                                    if (buttonType == null) {
                                        i8 = -1;
                                    } else {
                                        i8 = in.swiggy.android.composer.feature.egregiouscart.ui.b.f37898a[buttonType.ordinal()];
                                    }
                                    if (i8 != 1) {
                                        mVar = in.swiggy.android.dls.compose.superbutton.l.b;
                                        if (i8 == 2) {
                                            if (i8 != 3) {
                                                mVar = new in.swiggy.android.dls.compose.superbutton.m(h0.f44508c);
                                            } else if (i8 == 4) {
                                                mVar = in.swiggy.android.dls.compose.superbutton.j.b;
                                            }
                                        }
                                    } else {
                                        mVar = in.swiggy.android.dls.compose.superbutton.k.b;
                                    }
                                    in.swiggy.android.foodcartcommons.services.c cVar8 = mVar;
                                    ButtonElevationConfig buttonElevationConfig8 = ButtonElevationConfig.OFF;
                                    text = buttonInfo.getText();
                                    if (text == null) {
                                        str = "";
                                    } else {
                                        str = text;
                                    }
                                    zI2 = i0Var2.i(buttonInfo) | i0Var2.i(aVar);
                                    Object objU1115 = i0Var2.U();
                                    obj8 = objU1115;
                                    if (zI2) {
                                        in.swiggy.android.commonapp.search.compose.result.r rVar14 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                        i0Var2.t0(rVar14);
                                        obj8 = rVar14;
                                    } else {
                                        in.swiggy.android.commonapp.search.compose.result.r rVar15 = new in.swiggy.android.commonapp.search.compose.result.r(26, buttonInfo, aVar);
                                        i0Var2.t0(rVar15);
                                        obj8 = rVar15;
                                    }
                                    in.swiggy.android.dls.compose.superbutton.y yVar8 = new in.swiggy.android.dls.compose.superbutton.y(pVar8, cVar8, in.swiggy.android.dls.compose.superbutton.b.f44479c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig8, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, (Function0) obj8, 1792);
                                    androidx.compose.ui.q qVarA112 = j2.a(nVar, 1.0f);
                                    objU2 = i0Var2.U();
                                    obj9 = objU2;
                                    if (objU2 == w0Var) {
                                        x xVar116 = new x(18);
                                        i0Var2.t0(xVar116);
                                        obj9 = xVar116;
                                    }
                                    androidx.compose.ui.q qVarB15 = androidx.compose.ui.semantics.r.b(qVarA112, false, (Function1) obj9);
                                    if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                                        i9 = in.swiggy.android.composer.d.test_tag_add_more_button;
                                    } else {
                                        i9 = in.swiggy.android.composer.d.test_tag_view_cart_button;
                                    }
                                    in.swiggy.android.instamart_widgets.di.b.i(yVar8, h2.g(qVarB15, in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, i9)), null, null, null, null, i0Var2, 0, 60);
                                    if (i6 != list2.size() - 1) {
                                        x0.t(i0Var2, 1915658311, nVar, 12.0f, i0Var2);
                                        z6 = false;
                                    } else {
                                        z6 = false;
                                        i0Var2.j0(1904507239);
                                    }
                                    i0Var2.s(z6);
                                    i6 = i7;
                                }
                            }
                            z5 = false;
                            i0Var2.s(false);
                            z4 = true;
                            i0Var2.s(true);
                        }
                        i0Var2.s(z5);
                        i0Var2.s(z4);
                        bVar = in.swiggy.android.network.interceptors.v.b;
                        if (bVar == null) {
                            bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                            in.swiggy.android.network.interceptors.v.b = bVar;
                        }
                        in.swiggy.android.dls.icon.compose.b bVar16 = bVar;
                        String strA15 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                        androidx.compose.ui.q qVarA113 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                        objU = i0Var2.U();
                        obj6 = objU;
                        if (objU == w0Var) {
                            x xVar117 = new x(19);
                            i0Var2.t0(xVar117);
                            obj6 = xVar117;
                        }
                        androidx.compose.ui.q qVarO112 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA113, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                        zI = i0Var2.i(aVar);
                        Object objU1116 = i0Var2.U();
                        obj7 = objU1116;
                        if (zI) {
                            in.swiggy.android.compose.cartcrouton.f fVar1112 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar1112);
                            obj7 = fVar1112;
                        } else {
                            in.swiggy.android.compose.cartcrouton.f fVar1113 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                            i0Var2.t0(fVar1113);
                            obj7 = fVar1113;
                        }
                        in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar16, strA15, androidx.compose.foundation.p.k(qVarO112, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                    } else {
                        z4 = true;
                        z5 = false;
                        i5 = -740766375;
                    }
                    i0Var2.j0(i5);
                    i0Var2.s(z5);
                    i0Var2.s(z4);
                    bVar = in.swiggy.android.network.interceptors.v.b;
                    if (bVar == null) {
                        bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_light_20dp);
                        in.swiggy.android.network.interceptors.v.b = bVar;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar17 = bVar;
                    String strA16 = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.close_button_content_description);
                    androidx.compose.ui.q qVarA114 = vVar.a(nVar, androidx.compose.ui.b.f6880c);
                    objU = i0Var2.U();
                    obj6 = objU;
                    if (objU == w0Var) {
                        x xVar118 = new x(19);
                        i0Var2.t0(xVar118);
                        obj6 = xVar118;
                    }
                    androidx.compose.ui.q qVarO113 = androidx.compose.foundation.layout.k.o(h2.g(androidx.compose.ui.semantics.r.b(qVarA114, false, (Function1) obj6), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.composer.d.test_tag_close_button)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11);
                    zI = i0Var2.i(aVar);
                    Object objU1117 = i0Var2.U();
                    obj7 = objU1117;
                    if (zI) {
                        in.swiggy.android.compose.cartcrouton.f fVar1114 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                        i0Var2.t0(fVar1114);
                        obj7 = fVar1114;
                    } else {
                        in.swiggy.android.compose.cartcrouton.f fVar1115 = new in.swiggy.android.compose.cartcrouton.f(aVar, 12);
                        i0Var2.t0(fVar1115);
                        obj7 = fVar1115;
                    }
                    in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar17, strA16, androidx.compose.foundation.p.k(qVarO113, false, null, null, null, (Function0) obj7, 15), null, false, i0Var2, 3072, 16);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.composer.feature.pockethero.a aVar8 = (in.swiggy.android.composer.feature.pockethero.a) obj14;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((androidx.compose.foundation.lazy.d) obj).getClass();
                if ((iIntValue5 & 48) == 0) {
                    iIntValue5 |= ((androidx.compose.runtime.i0) mVar4).e(iIntValue4) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar4;
                if (i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 145) != 144)) {
                    List list3 = aVar8.b;
                    in.swiggy.android.feature.egregiouscart.d.d(list3 != null ? (in.swiggy.android.composer.feature.pockethero.b) list3.get(iIntValue4) : null, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                y2 y2Var = (y2) obj14;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((v) obj).getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= ((androidx.compose.runtime.i0) mVar5).h(zBooleanValue) ? 32 : 16;
                }
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar5;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.c cVar9 = (in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.c) y2Var.getValue();
                    if (cVar9 instanceof in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b) {
                        i0Var4.j0(1222727152);
                        in.swiggy.android.widget.list.label.di.a.h((in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.b) cVar9, zBooleanValue, i0Var4, iIntValue6 & 112);
                        i0Var4.s(false);
                    } else {
                        if (!(cVar9 instanceof in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a)) {
                            throw defpackage.w.y(-1346033178, i0Var4, false);
                        }
                        i0Var4.j0(1222999580);
                        in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.c.a((in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a) cVar9, zBooleanValue, i0Var4, iIntValue6 & 112);
                        i0Var4.s(false);
                    }
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 4:
                in.swiggy.android.dodineoutwidgets.factories.l lVar = (in.swiggy.android.dodineoutwidgets.factories.l) obj14;
                Lazy lazy = lVar.f46592l;
                DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity = (DineoutRestaurantLuxeTileEntity) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                int iIntValue8 = ((Integer) obj3).intValue();
                int iIntValue9 = ((Integer) obj4).intValue();
                dineoutRestaurantLuxeTileEntity.getClass();
                DineoutRestaurantLuxeTileData data = dineoutRestaurantLuxeTileEntity.getData();
                io.reactivex.disposables.a aVar9 = new io.reactivex.disposables.a();
                ObservableBoolean observableBoolean2 = new ObservableBoolean(((in.swiggy.android.repositories.saveablecontexts.f) lVar.f46585e).T() && data.isFavourite());
                List<Tag> tags = data.getTags();
                int i20 = 10;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(tags, 10));
                for (Tag tag : tags) {
                    List<Tag.TagItem> items = tag.getItems();
                    ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(items, i20));
                    Iterator it3 = items.iterator();
                    while (it3.hasNext()) {
                        Tag.TagItem tagItem = (Tag.TagItem) it3.next();
                        TextInfo title = tagItem.getTitle();
                        Object info = title != null ? title.getInfo() : labelFont;
                        Lazy lazy2 = lazy;
                        ?? r1 = info == null ? "" : info;
                        TextInfo title2 = tagItem.getTitle();
                        ObservableBoolean observableBoolean3 = observableBoolean2;
                        TextInfoV2 textInfoV2 = new TextInfoV2(r1, title2 != null ? title2.getColor() : labelFont, labelFont, 28);
                        String logo = tagItem.getLogo();
                        boolean zT = StringsKt.T(logo);
                        ?? r2 = logo;
                        if (zT) {
                            r2 = labelFont;
                        }
                        if (r2 != 0) {
                            try {
                                if (StringsKt.K(r2, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                    r70 = r2;
                                    try {
                                        it2 = it3;
                                        try {
                                            r0 = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(r2, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                        } catch (Exception unused) {
                                            r0 = r70;
                                        }
                                    } catch (Exception unused2) {
                                        it2 = it3;
                                    }
                                    eVar3 = new in.swiggy.android.dls.imageloading.e(r0, lVar.b(), (in.swiggy.android.dls.imageloading.g) lazy2.getF87262a());
                                } else {
                                    r70 = r2;
                                }
                                break;
                            } catch (Exception unused3) {
                            }
                            it2 = it3;
                            r0 = r70;
                            eVar3 = new in.swiggy.android.dls.imageloading.e(r0, lVar.b(), (in.swiggy.android.dls.imageloading.g) lazy2.getF87262a());
                        } else {
                            it2 = it3;
                            eVar3 = null;
                        }
                        String background_color = tagItem.getBackground_color();
                        CornerRadius corner_radius = tagItem.getCorner_radius();
                        in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius cornerRadius = corner_radius != null ? new in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius(corner_radius.getTop_left(), corner_radius.getTop_right(), corner_radius.getBottom_left(), corner_radius.getBottom_right()) : null;
                        BorderStyle border = tagItem.getBorder();
                        String color = border != null ? border.getColor() : null;
                        String str8 = color == null ? "" : color;
                        BorderStyle border2 = tagItem.getBorder();
                        arrayList5.add(new in.swiggy.android.dodineoutwidgets.models.c(textInfoV2, eVar3, background_color, cornerRadius, str8, border2 != null ? border2.getHeight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                        data = data;
                        it3 = it2;
                        observableBoolean2 = observableBoolean3;
                        lazy = lazy2;
                        labelFont = null;
                    }
                    Lazy lazy3 = lazy;
                    DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData = data;
                    ObservableBoolean observableBoolean4 = observableBoolean2;
                    AnimationConfig animation_config = tag.getAnimation_config();
                    TagDisplayType tagDisplayTypeA = in.swiggy.android.dodineoutwidgets.models.d.a(tag, arrayList5.size());
                    if (animation_config != null) {
                        int duration = animation_config.getDuration();
                        Integer numValueOf2 = Integer.valueOf(duration);
                        if (duration <= 0) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            jIntValue = numValueOf2.intValue();
                        } else {
                            jIntValue = 80;
                        }
                    } else {
                        jIntValue = 80;
                    }
                    arrayList4.add(new in.swiggy.android.dodineoutwidgets.models.b(arrayList5, tagDisplayTypeA, jIntValue));
                    data = dineoutRestaurantLuxeTileData;
                    observableBoolean2 = observableBoolean4;
                    lazy = lazy3;
                    i20 = 10;
                    labelFont = null;
                }
                Lazy lazy4 = lazy;
                DineoutRestaurantLuxeTileData dineoutRestaurantLuxeTileData2 = data;
                ObservableBoolean observableBoolean5 = observableBoolean2;
                final ObservableField observableField = new ObservableField("");
                final ObservableField observableField2 = new ObservableField("");
                in.swiggy.android.widget_item_dinersone_restaurant_kit.d dVar = new in.swiggy.android.widget_item_dinersone_restaurant_kit.d(observableBoolean5, dineoutRestaurantLuxeTileData2.getId(), lVar.f46588h, lVar.f46585e, lVar.f46587g, lVar.b, aVar9, new r1(observableField, observableField2, lVar.f46586f));
                ObservableBoolean observableBoolean6 = observableBoolean5;
                io.reactivex.disposables.a aVar10 = aVar9;
                in.swiggy.android.dls.c cVar10 = new in.swiggy.android.dls.c(observableBoolean6.b, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(dVar, 2), new Function0() { // from class: in.swiggy.android.dodineoutwidgets.factories.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        String str9 = (String) observableField.b;
                        if (str9 == null) {
                            str9 = "";
                        }
                        String str10 = (String) observableField2.b;
                        return new in.swiggy.android.dls.a(str9, str10 != null ? str10 : "");
                    }
                }, new in.swiggy.android.dodigitalmenu.ui.bottomsheet.b(observableField, 1));
                List<DineoutRestaurantLuxeTileData.DescriptionBlock> description = dineoutRestaurantLuxeTileEntity.getData().getDescription();
                ArrayList arrayList6 = new ArrayList(kotlin.collections.b0.q(description, 10));
                Iterator it4 = description.iterator();
                while (it4.hasNext()) {
                    DineoutRestaurantLuxeTileData.DescriptionBlock descriptionBlock = (DineoutRestaurantLuxeTileData.DescriptionBlock) it4.next();
                    String iconId = descriptionBlock.getIconId();
                    if (StringsKt.T(iconId)) {
                        iconId = null;
                    }
                    if (iconId != null) {
                        try {
                            if (StringsKt.K(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                it = it4;
                                try {
                                    aVar2 = aVar10;
                                    try {
                                        observableBoolean = observableBoolean6;
                                        try {
                                            iconId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(iconId, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                                        } catch (Exception unused4) {
                                        }
                                    } catch (Exception unused5) {
                                        observableBoolean = observableBoolean6;
                                    }
                                } catch (Exception unused6) {
                                    aVar2 = aVar10;
                                }
                                eVar2 = new in.swiggy.android.dls.imageloading.e(iconId, lVar.b(), (in.swiggy.android.dls.imageloading.g) lazy4.getF87262a());
                            } else {
                                it = it4;
                            }
                        } catch (Exception unused7) {
                        }
                        aVar2 = aVar10;
                        observableBoolean = observableBoolean6;
                        eVar2 = new in.swiggy.android.dls.imageloading.e(iconId, lVar.b(), (in.swiggy.android.dls.imageloading.g) lazy4.getF87262a());
                    } else {
                        it = it4;
                        aVar2 = aVar10;
                        observableBoolean = observableBoolean6;
                        eVar2 = null;
                    }
                    arrayList6.add(new in.swiggy.android.dodineoutwidgets.models.luxe.a(eVar2, descriptionBlock.getIconWidthDp(), descriptionBlock.getIconHeightDp(), descriptionBlock.getIconColor(), in.swiggy.android.apputils.g0.c(descriptionBlock.getText()), in.swiggy.android.apputils.g0.c(descriptionBlock.getSubText())));
                    it4 = it;
                    aVar10 = aVar2;
                    observableBoolean6 = observableBoolean;
                }
                io.reactivex.disposables.a aVar11 = aVar10;
                ObservableBoolean observableBoolean7 = observableBoolean6;
                DineoutRestaurantLuxeTileData data2 = dineoutRestaurantLuxeTileEntity.getData();
                in.swiggy.android.dodineoutwidgets.factories.f fVar20 = new in.swiggy.android.dodineoutwidgets.factories.f(lVar, dineoutRestaurantLuxeTileEntity, iIntValue7, 0);
                BrandLogo brandLogo = data2.getBrandLogo();
                if (brandLogo == null || (imageId = brandLogo.getImageId()) == null) {
                    eVar = null;
                } else {
                    if (StringsKt.T(imageId)) {
                        imageId = null;
                    }
                    if (imageId != null) {
                        try {
                            if (StringsKt.K(imageId, "https://media-assets.swiggy.com/swiggy/image/upload/", false)) {
                                imageId = (String) CollectionsKt.U(StringsKt__StringsKt.split$default(kotlin.text.x.t(imageId, "https://media-assets.swiggy.com/swiggy/image/upload/", "", false), new String[]{CLConstants.DOT_SALT_DELIMETER}, false, 0, 6, null));
                            }
                        } catch (Exception unused8) {
                        }
                        eVar = new in.swiggy.android.dls.imageloading.e(imageId, lVar.b(), (in.swiggy.android.dls.imageloading.g) lVar.o.getF87262a());
                    } else {
                        eVar = null;
                    }
                }
                int i21 = 1;
                return new in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.o(dineoutRestaurantLuxeTileEntity, new in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.n(data2, lVar.f46582a, lVar.f46583c, lVar.f46584d, eVar, new in.swiggy.android.dodineoutwidgets.factories.g(lVar, i21), cVar10, arrayList4, fVar20, iIntValue8, iIntValue9), arrayList6, observableBoolean7, dVar, aVar11, new in.swiggy.android.dodineoutwidgets.factories.f(lVar, dineoutRestaurantLuxeTileEntity, iIntValue7, i21));
            case 5:
                in.swiggy.android.doeventdetail.viewmodels.b bVar18 = (in.swiggy.android.doeventdetail.viewmodels.b) obj14;
                ObservableField observableField3 = bVar18.Y;
                int iIntValue10 = ((Integer) obj).intValue();
                int iIntValue11 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) obj4;
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar12 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) bVar18.W.b;
                if (aVar12 != null) {
                    aVar12.R0(iIntValue11, zBooleanValue2);
                }
                Float f3 = (Float) bVar18.p.b;
                if ((f3 != null ? f3.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 1.0f || bVar18.X == -1) {
                    observableField3.f(Boolean.FALSE);
                } else {
                    int iN = bVar18.V3().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + ((in.swiggy.android.commons.utils.contextservice.b) bVar18.T3()).u().z().intValue();
                    int top = (linearLayoutManager == null || (viewC = linearLayoutManager.C(bVar18.X)) == null) ? -1 : viewC.getTop();
                    if (bVar18.X <= iIntValue10) {
                        observableField3.f(Boolean.TRUE);
                    } else if (top > iN || top == -1) {
                        observableField3.f(Boolean.FALSE);
                    } else {
                        observableField3.f(Boolean.TRUE);
                    }
                }
                return Unit.f87273a;
            case 6:
                in.swiggy.android.dorestaurantdetail.viewmodels.c cVar11 = (in.swiggy.android.dorestaurantdetail.viewmodels.c) obj14;
                ObservableField observableField4 = cVar11.x1;
                int iIntValue12 = ((Integer) obj).intValue();
                int iIntValue13 = ((Integer) obj2).intValue();
                boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) obj4;
                in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a aVar13 = (in.swiggy.android.dodineoutwidgets.viewmodels.rdp.a) cVar11.A1.b;
                if (aVar13 != null) {
                    aVar13.R0(iIntValue13, zBooleanValue3);
                }
                Float f4 = (Float) cVar11.p.b;
                if ((f4 != null ? f4.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) <= 1.0f || cVar11.C1 == -1) {
                    observableField4.f(Boolean.FALSE);
                } else {
                    int iN2 = cVar11.V3().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) + ((in.swiggy.android.commons.utils.contextservice.b) cVar11.T3()).u().z().intValue();
                    int top2 = (linearLayoutManager2 == null || (viewC2 = linearLayoutManager2.C(cVar11.C1)) == null) ? -1 : viewC2.getTop();
                    if (cVar11.C1 <= iIntValue12) {
                        observableField4.f(Boolean.TRUE);
                    } else if (top2 > iN2 || top2 == -1) {
                        observableField4.f(Boolean.FALSE);
                    } else {
                        observableField4.f(Boolean.TRUE);
                    }
                }
                return Unit.f87273a;
            case 7:
                String str9 = (String) obj2;
                int iIntValue14 = ((Integer) obj4).intValue();
                ((androidx.compose.animation.h) obj).getClass();
                str9.getClass();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) ((androidx.compose.runtime.m) obj3);
                Context context = (Context) i0Var5.k(AndroidCompositionLocals_androidKt.b);
                boolean z10 = ((in.swiggy.android.commonsFeature.floatingbubble.b) obj14).f32071m;
                if ((((iIntValue14 & 112) ^ 48) <= 32 || !i0Var5.g(str9)) && (iIntValue14 & 48) != 32) {
                    z8 = false;
                }
                boolean zH = i0Var5.h(z10) | z8;
                Object objU21 = i0Var5.U();
                if (zH || objU21 == w0Var) {
                    coil.request.i iVar = new coil.request.i(context);
                    iVar.f13340c = str9;
                    iVar.n = Boolean.valueOf(z10);
                    objU21 = iVar.b();
                    i0Var5.t0(objU21);
                }
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(androidx.compose.foundation.layout.c.a(1.0f, n2.c(androidx.compose.ui.n.b, 1.0f), false), 2.0f);
                androidx.compose.foundation.shape.f fVar21 = androidx.compose.foundation.shape.g.f4514a;
                coil.compose.l.a((coil.request.k) objU21, "Chat Avatar Image", androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(qVarK, fVar21), androidx.compose.ui.graphics.a0.b, fVar21), null, null, null, null, i0Var5, 48, 1016);
                return Unit.f87273a;
            case 8:
                String str10 = (String) obj;
                str10.getClass();
                ((in.swiggy.address.v5.ui.common.b) obj14).invoke(str10, (String) obj2, (HashMap) obj3, (ArrayList) obj4);
                return Unit.f87273a;
            case 9:
                in.swiggy.android.instamart_widgets.inlinebanner.d dVar2 = (in.swiggy.android.instamart_widgets.inlinebanner.d) obj14;
                String str11 = (String) obj;
                String str12 = (String) obj2;
                HashMap map2 = (HashMap) obj3;
                ArrayList arrayList7 = (ArrayList) obj4;
                str11.getClass();
                Function0 function20 = dVar2.f54643i;
                ArrayList arrayList8 = function20 != null ? (ArrayList) function20.invoke() : null;
                if (arrayList8 != null) {
                    if (arrayList7 != null) {
                        arrayList8.addAll(arrayList7);
                    }
                    arrayList = arrayList8;
                } else {
                    arrayList = arrayList7;
                }
                if (dVar2.C && str11.equals("IM_PDP_V2")) {
                    z7 = true;
                }
                if (z7) {
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put("OPEN_IN_FULL_SCREEN", Boolean.TRUE);
                }
                HashMap map3 = map2;
                int iN3 = dVar2.f54641g.n(in.swiggy.android.mvvm.i.dimen_16dp);
                if (!z7) {
                    ArrayList arrayList9 = dVar2.Z;
                    Object obj16 = map3 != null ? map3.get("INSTAMART_PRODUCT_POSITION") : null;
                    Integer num2 = obj16 instanceof Integer ? (Integer) obj16 : null;
                    if (!dVar2.B || ((Boolean) dVar2.E.getF87262a()).booleanValue() || num2 == null) {
                        map = map3;
                    } else {
                        HashMap map4 = new HashMap(map3);
                        map4.put("INSTAMART_PRODUCT_POSITION", Integer.valueOf(num2.intValue() - 1));
                        map = map4;
                    }
                    in.swiggy.android.instamart_widgets_kit.pdp.a.G3(dVar2, arrayList9, str11, map, true, iN3, dVar2.A, dVar2.v, null, dVar2.B, 128);
                }
                dagger.a aVar14 = dVar2.q;
                if (aVar14 != null) {
                    ((in.swiggy.android.listingkit.interfaces.k) aVar14.get()).h(str11, str12, arrayList, map3);
                    return Unit.f87273a;
                }
                Intrinsics.l("clickActionDelegate");
                throw null;
            case 10:
                return a(obj, obj2, obj3, obj4);
            case 11:
                return b(obj, obj2, obj3, obj4);
            case 12:
                return c(obj, obj2, obj3, obj4);
            case 13:
                return e(obj, obj2, obj3, obj4);
            case 14:
                return f(obj, obj2, obj3, obj4);
            case 15:
                String str13 = (String) obj;
                str13.getClass();
                ((kotlin.jvm.functions.d) obj14).invoke(str13, (String) obj2, (HashMap) obj3, (ArrayList) obj4);
                return Unit.f87273a;
            default:
                in.swiggy.android.widget.stackedDiscovery.viewmodels.l lVar2 = (in.swiggy.android.widget.stackedDiscovery.viewmodels.l) obj14;
                String str14 = (String) obj;
                String str15 = (String) obj2;
                HashMap map5 = (HashMap) obj3;
                ArrayList arrayList10 = (ArrayList) obj4;
                str14.getClass();
                Function0 function21 = lVar2.f78663i;
                if (arrayList10 != null) {
                    arrayList3 = new ArrayList();
                    if (function21 != null && (arrayList2 = (ArrayList) function21.invoke()) != null) {
                        arrayList3.addAll(arrayList2);
                    }
                    arrayList3.addAll(arrayList10);
                } else if (function21 != null) {
                    arrayList3 = (ArrayList) function21.invoke();
                }
                int iN4 = lVar2.f78659e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
                in.swiggy.android.listingkit.handlers.c cVar12 = lVar2.C;
                if (cVar12 != null) {
                    ObservableArrayList observableArrayList = lVar2.Y;
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj17 : observableArrayList) {
                        if (((in.swiggy.android.mvvm.base.a) obj17) instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a) {
                            arrayList11.add(obj17);
                        }
                    }
                    in.swiggy.android.instamart_widgets_kit.pdp.a.G3(lVar2, arrayList11, str14, map5, true, iN4, lVar2.A0, cVar12, null, false, 384);
                }
                lVar2.f78662h.h(str14, str15, arrayList3, map5);
                return Unit.f87273a;
        }
    }
}

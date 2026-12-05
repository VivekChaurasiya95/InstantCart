package in.swiggy.android.discovery.viewmodels;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.IBinder;
import android.text.Html;
import android.util.Range;
import android.view.Surface;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.j2;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r1;
import androidx.compose.foundation.lazy.layout.y0;
import androidx.compose.foundation.text.t0;
import androidx.compose.material.v1;
import androidx.compose.material.w2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.m0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.unit.LayoutDirection;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.r3;
import in.swiggy.android.compose.search.screen.f0;
import in.swiggy.android.dinersone.ui.scenes.DineoutScenesFragment;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.icon.compose.b;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstBadgeSlotPosition;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Float f43267a;
    public static in.swiggy.matchhours.utils.f b;

    public static boolean A(Location location, Location location2) {
        if (location == null && location2 == null) {
            return true;
        }
        if (location == null || location2 == null) {
            return false;
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(location.getLatitude());
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return Double.compare(bigDecimalValueOf.setScale(4, roundingMode).doubleValue(), BigDecimal.valueOf(location2.getLatitude()).setScale(4, roundingMode).doubleValue()) == 0 && Double.compare(BigDecimal.valueOf(location.getLongitude()).setScale(4, roundingMode).doubleValue(), BigDecimal.valueOf(location2.getLongitude()).setScale(4, roundingMode).doubleValue()) == 0;
    }

    public static String B(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e2);
                    StringBuilder sbV = defpackage.w.v("<", str2, " threw ");
                    sbV.append(e2.getClass().getName());
                    sbV.append(">");
                    string = sbV.toString();
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = str.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static final z0 E(androidx.compose.runtime.m mVar) {
        i0 i0Var = (i0) mVar;
        androidx.compose.ui.text.font.h hVar = (androidx.compose.ui.text.font.h) i0Var.k(i1.f8069k);
        androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
        LayoutDirection layoutDirection = (LayoutDirection) i0Var.k(i1.n);
        boolean zG = i0Var.g(hVar) | i0Var.g(dVar) | i0Var.e(layoutDirection.ordinal()) | i0Var.e(8);
        Object objU = i0Var.U();
        if (zG || objU == androidx.compose.runtime.l.f6605a) {
            objU = new z0(hVar, dVar, layoutDirection);
            i0Var.t0(objU);
        }
        return (z0) objU;
    }

    public static void F() {
        b = null;
    }

    public static final Object G(Function0 function0) {
        try {
            kotlin.k kVar = Result.b;
            com.fingerprintjs.android.fingerprint.tools.threading.a.f16465a.submit(new androidx.compose.foundation.text.contextmenu.internal.c(5, function0));
            return Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            return new Result.Failure(th);
        }
    }

    public static void H(TextView textView, String str) {
        if (com.bumptech.glide.d.e0(str)) {
            CharSequence charSequenceFromHtml = Html.fromHtml(str);
            while (charSequenceFromHtml.charAt(charSequenceFromHtml.length() - 1) == '\n') {
                charSequenceFromHtml = charSequenceFromHtml.subSequence(0, charSequenceFromHtml.length() - 1);
            }
            textView.setText(charSequenceFromHtml);
        }
    }

    public static void I(int i2, View view, Function0 function0) {
        if (i2 > 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getTranslationX(), i2);
            valueAnimatorOfFloat.setStartDelay(800L);
            valueAnimatorOfFloat.setDuration((long) (((double) i2) * 1.2d));
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addListener(new in.swiggy.android.apputils.animation.a(view, 8));
            valueAnimatorOfFloat.addListener(new in.swiggy.android.clusterwidget.b(16, function0, view));
            valueAnimatorOfFloat.addUpdateListener(new com.swiggy.android.dw.renderer.view.utils.video.b(view, 26));
            valueAnimatorOfFloat.start();
        }
    }

    public static final long J(String str) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            failure = new a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        int i2 = a0.f7016l;
        Object a0Var = new a0(a0.f7014j);
        if (failure instanceof Result.Failure) {
            failure = a0Var;
        }
        return ((a0) failure).f7017a;
    }

    public static final in.swiggy.android.instamart_base.store.m K(in.swiggy.android.instamart_base.store.l lVar) {
        return new in.swiggy.android.instamart_base.store.m(kotlin.collections.z.c(lVar));
    }

    public static final in.swiggy.android.instamart_base.store.m L(List list) {
        list.getClass();
        return new in.swiggy.android.instamart_base.store.m(list);
    }

    public static final void a(GridDishFirstBadgeSlotPosition gridDishFirstBadgeSlotPosition, Map map, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        gridDishFirstBadgeSlotPosition.getClass();
        map.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(799096493);
        int i4 = (i0Var.i(map) ? 32 : 16) | i2;
        int i5 = i3 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i2 & 384) == 0) {
            i4 |= i0Var.g(qVar) ? 256 : 128;
        }
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            if (i5 != 0) {
                qVar = androidx.compose.ui.n.b;
            }
            androidx.compose.ui.q qVar3 = qVar;
            in.swiggy.android.widget.dynamic.widget.compose.e.c((in.swiggy.android.widget.dynamic.widget.compose.kit.c) map.get(gridDishFirstBadgeSlotPosition), qVar3, androidx.compose.foundation.layout.k.f3586a, i0Var, ((i4 >> 3) & 112) | 384, 0);
            qVar2 = qVar3;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new y0(gridDishFirstBadgeSlotPosition, map, qVar2, i2, i3, 15);
        }
    }

    public static final void b(in.swiggy.android.widget.presearchquery.compose.b bVar, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.ui.q qVar2;
        i0 i0Var = (i0) mVar;
        i0Var.l0(281949156);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = i3 | 48;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.unit.d dVar = (androidx.compose.ui.unit.d) i0Var.k(i1.f8066h);
            b1 b1Var = com.google.android.gms.dynamite.f.r0(i0Var).s;
            List list = bVar.b.f76140a;
            String str = (String) CollectionsKt.W(0, list);
            if (str == null) {
                str = "#FFFFFFFF";
            }
            String str2 = (String) CollectionsKt.W(1, list);
            if (str2 == null) {
                str2 = str;
            }
            String str3 = (String) CollectionsKt.W(2, list);
            if (str3 == null) {
                str3 = str;
            }
            List listJ = kotlin.collections.a0.j(str, str2, str3);
            ArrayList arrayList = new ArrayList(b0.q(listJ, 10));
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                arrayList.add(new a0(J((String) it.next())));
            }
            b1 b1VarA = b1.a(b1Var, com.moengage.pushbase.a.z(arrayList, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), dVar.p(13.0f), androidx.compose.ui.text.font.t.f8453g, com.google.android.gms.dynamite.f.F0(8589934592L, (-0.32f) / dVar.v0(13.0f)), dVar.p(18.0f), null, 33292018);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, nVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1551947547);
            i0Var.s(false);
            t0.b(bVar.f76145a, androidx.compose.foundation.layout.k.o(nVar, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), b1VarA, null, 2, false, 1, 0, null, i0Var, 1597488, 936);
            i0Var.j0(-1551345465);
            i0Var.s(false);
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.menu.cross.sell.compose.d(bVar, qVar2, i2, 7);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(in.swiggy.android.widget.presearchquery.compose.b bVar, Function0 function0, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        m0 m0VarZ;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1326984988);
        int i3 = i2 | (i0Var.g(bVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | 384;
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            List list = bVar.b.b;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new a0(J((String) it.next())));
            }
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(8.0f);
            boolean zG = i0Var.g(bVar.f76145a);
            Object objU = i0Var.U();
            if (zG || objU == androidx.compose.runtime.l.f6605a) {
                objU = androidx.camera.camera2.internal.l.e(i0Var);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            qVar2 = nVar;
            androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(n2.g(nVar, 32.0f), (androidx.compose.foundation.interaction.l) objU, null, false, null, null, function0, 28);
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarI);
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
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            boolean zIsEmpty = arrayList.isEmpty();
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3660a;
            if (zIsEmpty) {
                i0Var.j0(-860491059);
                androidx.compose.ui.q qVarB = wVar.b(qVar2);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarB, wVar2.Q1(), fVarB), i0Var, 0);
                if (arrayList.isEmpty()) {
                    i0Var.j0(-867758792);
                } else {
                    i0Var.j0(-860115618);
                    androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.f(wVar.b(qVar2), 1.0f, ((a0) CollectionsKt.U(arrayList)).f7017a, fVarB), i0Var, 0);
                }
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(-861553119);
                int size = arrayList.size();
                if (size != 1) {
                    m0VarZ = size != 2 ? com.moengage.pushbase.a.z(CollectionsKt.w0(arrayList, 3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14) : com.moengage.pushbase.a.z(arrayList, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                } else {
                    m0VarZ = com.moengage.pushbase.a.z(kotlin.collections.a0.j(arrayList.get(0), arrayList.get(0)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14);
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.c(wVar.b(qVar2), m0VarZ, fVarB, 4), i0Var, 0);
                androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(wVar.b(qVar2), 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarK, wVar3.Q1(), androidx.compose.foundation.shape.g.b(7.0f)), i0Var, 0);
                i0Var.s(false);
            }
            i0Var.j0(-859858752);
            d(1.0f, 7, 0, i0Var, wVar.b(qVar2));
            i0Var.s(false);
            b(bVar, null, i0Var, i3 & 14);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.page.section.navigator.compose.c(bVar, function0, qVar2, i2, 1);
        }
    }

    public static final void d(float f2, int i2, int i3, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar) {
        i0 i0Var = (i0) mVar;
        i0Var.l0(1078177538);
        int i4 = (i0Var.e(i2) ? 4 : 2) | i3 | (i0Var.d(f2) ? 32 : 16) | (i0Var.g(qVar) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 147) != 146)) {
            float fV0 = ((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).v0(i2 < 0 ? 0 : i2);
            androidx.compose.ui.q qVarK = androidx.compose.foundation.layout.k.k(qVar, f2);
            boolean zD = i0Var.d(fV0);
            Object objU = i0Var.U();
            if (zD || objU == androidx.compose.runtime.l.f6605a) {
                objU = new com.swiggy.android.dw.renderer.compose.view.u(fV0, 12);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.draw.h.c(qVarK, (Function1) objU), i0Var, 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.referral.ui.toing.w(i2, f2, qVar, i3);
        }
    }

    public static final void e(String str, int i2, androidx.compose.runtime.m mVar, int i3) {
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(808114828);
        int i4 = i3 | (i0Var.g(str) ? 4 : 2) | (i0Var.e(i2) ? 32 : 16);
        boolean z = false;
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jD1 = wVar.d1();
            androidx.compose.foundation.shape.f fVarB = androidx.compose.foundation.shape.g.b(16.0f);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarL = androidx.compose.foundation.layout.k.l(androidx.compose.foundation.p.d(nVar, jD1, fVarB), 20.0f, 12.0f);
            i2 i2VarA = g2.a(new androidx.compose.foundation.layout.h(8.0f, true, new c0(z)), androidx.compose.ui.b.f6888k, i0Var, 54);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(i2, i0Var, (i4 >> 3) & 14), null, n2.o(nVar, 20.0f), null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 440, 120);
            com.facebook.internal.x.g(str, TextStyleV2.BODY3_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, null, 0, null, 0, false, null, false, null, null, null, i0Var, (i4 & 14) | 432, 0, 8184);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.b(str, i2, i3, 3);
        }
    }

    public static final void f(int i2, androidx.compose.runtime.m mVar, androidx.compose.ui.q qVar, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1938724486);
        int i3 = 2;
        int i4 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.g(str3) ? 256 : 128);
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            kotlin.jvm.internal.u.b(androidx.compose.foundation.layout.k.o(androidx.compose.foundation.p.d(n2.e(qVar, 1.0f), (str2.length() != 0 && in.swiggy.android.composer.common.e.a(str2)) ? androidx.compose.ui.graphics.i0.b(Color.parseColor(str2)) : in.swiggy.android.composer.feature.applycouponv2.a.f37816a, androidx.compose.foundation.shape.g.d(12.0f, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), 20.0f, 15.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), null, a0.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, a0.b, 14), 0L, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.compose.runtime.internal.g.d(1561840574, new androidx.compose.ui.tooling.a(str, str3, i3), i0Var), i0Var, 1573248, 58);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.landing.plan.a(str, str2, str3, qVar, i2, 0);
        }
    }

    public static final void g(final String str, final String str2, final boolean z, final in.swiggy.android.dls.icon.compose.b bVar, final boolean z2, final float f2, final float f3, final Function0 function0, androidx.compose.runtime.m mVar, final int i2) {
        boolean z3;
        str.getClass();
        str2.getClass();
        bVar.getClass();
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-736472436);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.h(z) ? 256 : 128) | (i0Var.g(bVar) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.h(z2) ? 16384 : 8192) | (i0Var.d(f2) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.d(f3) ? 1048576 : 524288) | (i0Var.i(function0) ? 8388608 : 4194304);
        if (i0Var.Z(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean z4 = (29360128 & i3) == 8388608;
            Object objU = i0Var.U();
            if (z4 || objU == androidx.compose.runtime.l.f6605a) {
                objU = new v1(5, function0);
                i0Var.t0(objU);
            }
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.o(in.swiggy.android.network.interceptors.v.v(nVar, (Function0) objU), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            h(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, 7), str, str2, z, bVar, function0, i0Var, ((i3 << 3) & 65520) | ((i3 >> 6) & 458752));
            i0Var = i0Var;
            if (z2) {
                i0Var.j0(-1663331847);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                z3 = false;
                i0Var.s(false);
                androidx.compose.material.l.d(null, wVar.K(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, i0Var, 0, 13);
            } else {
                z3 = false;
                i0Var.j0(-1665952308);
            }
            i0Var.s(z3);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(str, str2, z, bVar, z2, f2, f3, function0, i2) { // from class: in.swiggy.address.requestAddress.ui.addressComponent.a

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f28406a;
                public final /* synthetic */ String b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f28407c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ b f28408d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ boolean f28409e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f28410f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f28411g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f28412h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = j.t(1);
                    l.g(this.f28406a, this.b, this.f28407c, this.f28408d, this.f28409e, this.f28410f, this.f28411g, this.f28412h, (m) obj, iT);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void h(androidx.compose.ui.q qVar, String str, String str2, boolean z, in.swiggy.android.dls.icon.compose.b bVar, Function0 function0, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1152934450);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(qVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.h(z) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? i0Var.g(bVar) : i0Var.i(bVar) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.i(function0) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 74899) != 74898)) {
            androidx.compose.ui.f fVar = androidx.compose.ui.b.f6887j;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.k.f3586a;
            i2 i2VarA = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function1 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function5 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function5);
            Function2 function6 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function6);
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarA = j2.a(nVar, 1.0f);
            i2 i2VarA2 = g2.a(fVar2, fVar, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA2, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function6);
            androidx.compose.ui.q qVarP = n2.p(nVar, 48.0f, 42.0f);
            i0Var.j0(468356887);
            z2 z2Var = in.swiggy.android.dls.compose.theme.i0.b;
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            androidx.compose.ui.q qVarD3 = androidx.compose.foundation.p.d(qVarP, wVar.S(), androidx.compose.foundation.shape.g.b(10.0f));
            androidx.compose.ui.g gVar = androidx.compose.ui.b.f6882e;
            androidx.compose.ui.layout.z0 z0VarD = androidx.compose.foundation.layout.r.d(gVar, false);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarD3);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function3);
            androidx.activity.a.u(iHashCode3, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function6);
            int i5 = i4 >> 12;
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Address Icon", androidx.compose.foundation.layout.w.f3660a.a(nVar, gVar), null, false, i0Var, 48 | (i5 & 14), 24);
            i0Var.s(true);
            androidx.compose.ui.q qVarH = com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.foundation.layout.k.o(j2.a(nVar, 1.0f), 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10)));
            androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD5 = androidx.compose.ui.j.d(i0Var, qVarH);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function3);
            androidx.activity.a.u(iHashCode4, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD5, function6);
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA3 = g2.a(fVar2, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode5 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM5 = i0Var.m();
            androidx.compose.ui.q qVarD6 = androidx.compose.ui.j.d(i0Var, qVarE);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function1);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA3, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM5, function3);
            androidx.activity.a.u(iHashCode5, i0Var, function4, i0Var, function5);
            androidx.compose.runtime.j.r(i0Var, qVarD6, function6);
            if (1.0f <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                androidx.compose.foundation.layout.internal.a.a("invalid weight; must be greater than zero");
            }
            i0Var = i0Var;
            com.facebook.internal.x.g(str, TextStyleV2.BODY2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(new r1(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, false), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, 7), 1, null, 2, false, null, false, null, null, null, i0Var, ((i4 >> 3) & 14) | 1597872, 0, 8096);
            i0Var.s(true);
            com.facebook.internal.x.g(str2, TextStyleV2.BODY3_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, n2.e(nVar, 1.0f), 2, null, 2, false, null, false, null, null, null, i0Var, ((i4 >> 6) & 14) | 1600944, 0, 8096);
            i0Var.s(true);
            i0Var.s(true);
            androidx.compose.ui.q qVarO = n2.o(nVar, 20.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            long jI = wVar2.I();
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar3 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(z2Var);
            i0Var.s(false);
            w2.a(z, function0, qVarO, false, androidx.compose.material.l.n(jI, wVar3.s1(), i0Var, 0, 4), i0Var, ((i4 >> 9) & 14) | 384 | (i5 & 112), 24);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.contextmenu.k(qVar, str, str2, z, bVar, function0, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x0138  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f A[LOOP:0: B:61:0x0159->B:63:0x015f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void i(List list, in.swiggy.android.widget.compose.factory.a aVar, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        int i4;
        androidx.compose.ui.q qVar2;
        boolean z;
        Function0 function2;
        Function0 function3;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVar4;
        Function0 function4;
        int i5;
        androidx.compose.ui.n nVar2;
        Iterator it;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objU;
        list.getClass();
        aVar.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-507508280);
        if ((i2 & 6) == 0) {
            i4 = (i0Var.i(list) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= i0Var.i(aVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= i0Var.i(function0) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i6 = i3 & 16;
        if (i6 == 0) {
            if ((i2 & 24576) == 0) {
                qVar2 = qVar;
                i4 |= i0Var.g(qVar2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i4 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i6 != 0) {
                    qVar4 = nVar;
                } else {
                    qVar4 = qVar2;
                }
                androidx.compose.ui.q qVarL = in.swiggy.android.widget.compose.kit.e.l(qVar4.then(n2.f3607c));
                androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
                androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
                androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarL);
                androidx.compose.ui.node.g.N0.getClass();
                function4 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                Function2 function5 = androidx.compose.ui.node.f.f7797g;
                androidx.compose.runtime.j.r(i0Var, a0VarA, function5);
                Function2 function6 = androidx.compose.ui.node.f.f7796f;
                androidx.compose.runtime.j.r(i0Var, kVarM, function6);
                Integer numValueOf = Integer.valueOf(iHashCode);
                Function2 function7 = androidx.compose.ui.node.f.f7800j;
                androidx.compose.runtime.j.r(i0Var, numValueOf, function7);
                Function1 function8 = androidx.compose.ui.node.f.f7801k;
                androidx.compose.runtime.j.q(i0Var, function8);
                Function2 function9 = androidx.compose.ui.node.f.f7794d;
                androidx.compose.runtime.j.r(i0Var, qVarD, function9);
                androidx.compose.ui.q qVar5 = qVar4;
                androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
                i0Var.j0(468356887);
                in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                i5 = i4;
                nVar2 = nVar;
                androidx.compose.ui.q qVarA = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarE, wVar.Q1(), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3)), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3));
                androidx.compose.foundation.layout.a0 a0VarA2 = androidx.compose.foundation.layout.z.a(dVar, eVar, i0Var, 0);
                int iHashCode2 = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
                androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarA);
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function4);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA2, function5);
                androidx.compose.runtime.j.r(i0Var, kVarM2, function6);
                androidx.activity.a.u(iHashCode2, i0Var, function7, i0Var, function8);
                androidx.compose.runtime.j.r(i0Var, qVarD2, function9);
                i0Var.j0(-1064323334);
                it = list.iterator();
                while (it.hasNext()) {
                    androidx.compose.ui.n nVar3 = nVar2;
                    in.swiggy.android.widget.slot.list.compose.b.a((h0) it.next(), aVar, in.swiggy.android.compose.search.screen.a.j(n2.e(nVar3, 1.0f), function0), null, i0Var, i5 & 112, 8);
                    nVar2 = nVar3;
                }
                function3 = function0;
                i0Var.s(false);
                i0Var.s(true);
                androidx.compose.ui.q qVarH = a1.h(1.0f, n2.e(nVar2, 1.0f), true);
                if ((i5 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i5 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | z2;
                objU = i0Var.U();
                if (!z4 || objU == androidx.compose.runtime.l.f6605a) {
                    function2 = function1;
                    objU = new f0(function3, function2);
                    i0Var.t0(objU);
                } else {
                    function2 = function1;
                }
                androidx.compose.foundation.layout.r.a(androidx.compose.ui.input.pointer.f0.b(qVarH, function3, function2, (PointerInputEventHandler) objU), i0Var, 0);
                i0Var.s(true);
                qVar3 = qVar5;
            } else {
                function2 = function1;
                function3 = function0;
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new r3(list, aVar, function3, function2, qVar3, i2, i3, 1);
            }
        }
        i4 |= 24576;
        qVar2 = qVar;
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i4 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i6 != 0) {
                qVar4 = nVar;
            } else {
                qVar4 = qVar2;
            }
            androidx.compose.ui.q qVarL2 = in.swiggy.android.widget.compose.kit.e.l(qVar4.then(n2.f3607c));
            androidx.compose.ui.e eVar2 = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar2 = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA3 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var, 0);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarL2);
            androidx.compose.ui.node.g.N0.getClass();
            function4 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            Function2 function10 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA3, function10);
            Function2 function11 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM3, function11);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            Function2 function12 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf2, function12);
            Function1 function13 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function13);
            Function2 function14 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD3, function14);
            androidx.compose.ui.q qVar6 = qVar4;
            androidx.compose.ui.q qVarE2 = n2.e(nVar, 1.0f);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar2 = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            i5 = i4;
            nVar2 = nVar;
            androidx.compose.ui.q qVarA2 = androidx.compose.ui.draw.n.a(androidx.compose.foundation.p.d(qVarE2, wVar2.Q1(), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3)), androidx.compose.foundation.shape.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, 24.0f, 3));
            androidx.compose.foundation.layout.a0 a0VarA4 = androidx.compose.foundation.layout.z.a(dVar2, eVar2, i0Var, 0);
            int iHashCode4 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM4 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarA2);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function4);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA4, function10);
            androidx.compose.runtime.j.r(i0Var, kVarM4, function11);
            androidx.activity.a.u(iHashCode4, i0Var, function12, i0Var, function13);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function14);
            i0Var.j0(-1064323334);
            it = list.iterator();
            while (it.hasNext()) {
                androidx.compose.ui.n nVar4 = nVar2;
                in.swiggy.android.widget.slot.list.compose.b.a((h0) it.next(), aVar, in.swiggy.android.compose.search.screen.a.j(n2.e(nVar4, 1.0f), function0), null, i0Var, i5 & 112, 8);
                nVar2 = nVar4;
            }
            function3 = function0;
            i0Var.s(false);
            i0Var.s(true);
            androidx.compose.ui.q qVarH2 = a1.h(1.0f, n2.e(nVar2, 1.0f), true);
            if ((i5 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i5 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | z2;
            objU = i0Var.U();
            if (z4) {
                function2 = function1;
                objU = new f0(function3, function2);
                i0Var.t0(objU);
            } else {
                function2 = function1;
                objU = new f0(function3, function2);
                i0Var.t0(objU);
            }
            androidx.compose.foundation.layout.r.a(androidx.compose.ui.input.pointer.f0.b(qVarH2, function3, function2, (PointerInputEventHandler) objU), i0Var, 0);
            i0Var.s(true);
            qVar3 = qVar6;
        } else {
            function2 = function1;
            function3 = function0;
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new r3(list, aVar, function3, function2, qVar3, i2, i3, 1);
        }
    }

    public static void j(Activity activity) {
        Object systemService = activity.getSystemService("input_method");
        if (systemService == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        View currentFocus = activity.getCurrentFocus();
        if (currentFocus == null) {
            currentFocus = new View(activity);
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
    }

    public static boolean k(Context context) {
        NetworkCapabilities networkCapabilities;
        context.getClass();
        Object systemService = context.getSystemService("connectivity");
        if (systemService == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.net.ConnectivityManager");
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
    }

    public static void l(CaptureRequest.Builder builder, androidx.camera.core.impl.a1 a1Var) {
        com.google.android.gms.auth.api.signin.internal.h hVarC = androidx.camera.camera2.impl.a.d(a1Var).c();
        for (androidx.camera.core.impl.c cVar : hVarC.a()) {
            CaptureRequest.Key key = (CaptureRequest.Key) cVar.f1426c;
            try {
                builder.set(key, hVarC.e(cVar));
            } catch (IllegalArgumentException unused) {
                in.swiggy.android.instamart_widgets.di.b.u("Camera2CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static void m(CaptureRequest.Builder builder, int i2, androidx.camera.camera2.internal.compat.workaround.a aVar) {
        Map mapUnmodifiableMap;
        if (i2 == 3 && aVar.f1032a) {
            HashMap map = new HashMap();
            map.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 1);
            mapUnmodifiableMap = Collections.unmodifiableMap(map);
        } else {
            if (i2 != 4) {
                aVar.getClass();
            } else if (aVar.b) {
                HashMap map2 = new HashMap();
                map2.put(CaptureRequest.CONTROL_CAPTURE_INTENT, 2);
                mapUnmodifiableMap = Collections.unmodifiableMap(map2);
            }
            mapUnmodifiableMap = Collections.EMPTY_MAP;
        }
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            builder.set((CaptureRequest.Key) entry.getKey(), entry.getValue());
        }
    }

    public static CaptureRequest n(androidx.camera.core.impl.c0 c0Var, CameraDevice cameraDevice, HashMap map, boolean z, androidx.camera.camera2.internal.compat.workaround.a aVar) throws CameraAccessException {
        CaptureRequest.Builder builderCreateCaptureRequest;
        if (cameraDevice != null) {
            ArrayList arrayList = c0Var.f1430a;
            androidx.camera.core.impl.a1 a1Var = c0Var.b;
            int i2 = c0Var.f1431c;
            TreeMap treeMap = a1Var.f1421a;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                Surface surface = (Surface) map.get((androidx.camera.core.impl.h0) it.next());
                if (surface == null) {
                    com.google.gson.internal.c.t("DeferrableSurface not in configuredSurfaceMap");
                    return null;
                }
                arrayList2.add(surface);
            }
            if (!arrayList2.isEmpty()) {
                androidx.camera.core.impl.m mVar = c0Var.f1436h;
                if (i2 == 5 && mVar != null && (mVar.n() instanceof TotalCaptureResult)) {
                    in.swiggy.android.instamart_widgets.di.b.s("Camera2CaptureRequestBuilder", "createReprocessCaptureRequest");
                    builderCreateCaptureRequest = cameraDevice.createReprocessCaptureRequest((TotalCaptureResult) mVar.n());
                } else {
                    in.swiggy.android.instamart_widgets.di.b.s("Camera2CaptureRequestBuilder", "createCaptureRequest");
                    if (i2 == 5) {
                        builderCreateCaptureRequest = cameraDevice.createCaptureRequest(z ? 1 : 2);
                    } else {
                        builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
                    }
                }
                m(builderCreateCaptureRequest, i2, aVar);
                androidx.camera.core.impl.c cVar = androidx.camera.core.impl.c0.f1429k;
                Object objE = androidx.camera.core.impl.g.f1451f;
                try {
                    objE = a1Var.e(cVar);
                } catch (IllegalArgumentException unused) {
                }
                Range range = (Range) objE;
                Objects.requireNonNull(range);
                Object objE2 = androidx.camera.core.impl.g.f1451f;
                if (!range.equals(objE2)) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE;
                    try {
                        objE2 = a1Var.e(androidx.camera.core.impl.c0.f1429k);
                    } catch (IllegalArgumentException unused2) {
                    }
                    Range range2 = (Range) objE2;
                    Objects.requireNonNull(range2);
                    builderCreateCaptureRequest.set(key, range2);
                }
                if (c0Var.b() == 1 || c0Var.c() == 1) {
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                } else if (c0Var.b() == 2) {
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
                } else if (c0Var.c() == 2) {
                    builderCreateCaptureRequest.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
                }
                androidx.camera.core.impl.c cVar2 = androidx.camera.core.impl.c0.f1427i;
                if (treeMap.containsKey(cVar2)) {
                    builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) a1Var.e(cVar2));
                }
                androidx.camera.core.impl.c cVar3 = androidx.camera.core.impl.c0.f1428j;
                if (treeMap.containsKey(cVar3)) {
                    builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) a1Var.e(cVar3)).byteValue()));
                }
                l(builderCreateCaptureRequest, a1Var);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    builderCreateCaptureRequest.addTarget((Surface) it2.next());
                }
                builderCreateCaptureRequest.setTag(c0Var.f1435g);
                return builderCreateCaptureRequest.build();
            }
        }
        return null;
    }

    public static CaptureRequest o(androidx.camera.core.impl.c0 c0Var, CameraDevice cameraDevice, androidx.camera.camera2.internal.compat.workaround.a aVar) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("template type = ");
        int i2 = c0Var.f1431c;
        sb.append(i2);
        in.swiggy.android.instamart_widgets.di.b.s("Camera2CaptureRequestBuilder", sb.toString());
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(i2);
        m(builderCreateCaptureRequest, i2, aVar);
        l(builderCreateCaptureRequest, c0Var.b);
        return builderCreateCaptureRequest.build();
    }

    public static float p(LatLng latLng, LatLng latLng2) {
        Location location = new Location("someLoc");
        location.setLatitude(latLng.f21233a);
        location.setLongitude(latLng.b);
        Location location2 = new Location("someLoc");
        location2.setLatitude(latLng2.f21233a);
        location2.setLongitude(latLng2.b);
        return location.distanceTo(location2);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:32:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00da  */
    /* JADX WARN: Code duplicated, block: B:36:0x0113  */
    /* JADX WARN: Code duplicated, block: B:38:0x0117  */
    /* JADX WARN: Code duplicated, block: B:39:0x0119  */
    public static androidx.core.util.b q(LatLng latLng, List list) {
        double d2;
        double dM;
        double dM2;
        LatLng latLng2;
        double d3;
        double d4;
        double d5;
        int i2 = -1;
        if (latLng != null) {
            double d6 = latLng.b;
            double d7 = latLng.f21233a;
            if (list != null) {
                int i3 = 0;
                LatLng latLng3 = latLng;
                double d8 = -1.0d;
                while (i3 < list.size()) {
                    LatLng latLng4 = (LatLng) list.get(i3);
                    int i4 = i3 + 1;
                    if (i4 >= list.size()) {
                        break;
                    }
                    LatLng latLng5 = (LatLng) list.get(i4);
                    boolean zEquals = latLng4.equals(latLng5);
                    double d9 = latLng4.f21233a;
                    double d10 = d6;
                    int i5 = i2;
                    double d11 = latLng4.b;
                    if (zEquals) {
                        dM2 = _COROUTINE.a.m(latLng5, latLng);
                        d2 = d11;
                    } else {
                        double radians = Math.toRadians(d7);
                        double radians2 = Math.toRadians(d10);
                        double radians3 = Math.toRadians(d9);
                        double radians4 = Math.toRadians(d11);
                        d2 = d11;
                        double d12 = latLng5.f21233a;
                        double d13 = latLng5.b;
                        double radians5 = Math.toRadians(d12) - radians3;
                        double radians6 = Math.toRadians(d13) - radians4;
                        double d14 = (((radians2 - radians4) * radians6) + ((radians - radians3) * radians5)) / ((radians6 * radians6) + (radians5 * radians5));
                        if (d14 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                            dM2 = _COROUTINE.a.m(latLng, latLng4);
                        } else {
                            if (d14 >= 1.0d) {
                                dM2 = _COROUTINE.a.m(latLng, latLng5);
                            } else {
                                dM = _COROUTINE.a.m(new LatLng(d7 - d9, d10 - d2), new LatLng((latLng5.f21233a - d9) * d14, (d13 - d2) * d14));
                            }
                            if (d8 != -1.0d || dM < d8) {
                                latLng2 = (LatLng) list.get(i4);
                                if (latLng4.equals(latLng2)) {
                                    d3 = dM;
                                } else {
                                    double radians7 = Math.toRadians(d7);
                                    double radians8 = Math.toRadians(d10);
                                    double radians9 = Math.toRadians(d9);
                                    double radians10 = Math.toRadians(d2);
                                    d3 = dM;
                                    double d15 = latLng2.f21233a;
                                    d4 = latLng2.b;
                                    double radians11 = Math.toRadians(d15) - radians9;
                                    double radians12 = Math.toRadians(d4) - radians10;
                                    d5 = (((radians8 - radians10) * radians12) + ((radians7 - radians9) * radians11)) / ((radians12 * radians12) + (radians11 * radians11));
                                    if (d5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                        if (d5 >= 1.0d) {
                                            latLng3 = latLng2;
                                        } else {
                                            latLng3 = new LatLng(((latLng2.f21233a - d9) * d5) + d9, ((d4 - d2) * d5) + d2);
                                        }
                                    }
                                    i2 = i3;
                                    d8 = d3;
                                }
                                latLng3 = latLng4;
                                i2 = i3;
                                d8 = d3;
                            } else {
                                i2 = i5;
                            }
                            i3 = i4;
                            d6 = d10;
                            d7 = d7;
                        }
                    }
                    dM = dM2;
                    if (d8 != -1.0d) {
                        latLng2 = (LatLng) list.get(i4);
                        if (latLng4.equals(latLng2)) {
                            d3 = dM;
                        } else {
                            double radians13 = Math.toRadians(d7);
                            double radians14 = Math.toRadians(d10);
                            double radians15 = Math.toRadians(d9);
                            double radians16 = Math.toRadians(d2);
                            d3 = dM;
                            double d16 = latLng2.f21233a;
                            d4 = latLng2.b;
                            double radians17 = Math.toRadians(d16) - radians15;
                            double radians18 = Math.toRadians(d4) - radians16;
                            d5 = (((radians14 - radians16) * radians18) + ((radians13 - radians15) * radians17)) / ((radians18 * radians18) + (radians17 * radians17));
                            if (d5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                if (d5 >= 1.0d) {
                                    latLng3 = latLng2;
                                } else {
                                    latLng3 = new LatLng(((latLng2.f21233a - d9) * d5) + d9, ((d4 - d2) * d5) + d2);
                                }
                            }
                            i2 = i3;
                            d8 = d3;
                        }
                        latLng3 = latLng4;
                        i2 = i3;
                        d8 = d3;
                    } else {
                        latLng2 = (LatLng) list.get(i4);
                        if (latLng4.equals(latLng2)) {
                            d3 = dM;
                        } else {
                            double radians19 = Math.toRadians(d7);
                            double radians110 = Math.toRadians(d10);
                            double radians111 = Math.toRadians(d9);
                            double radians112 = Math.toRadians(d2);
                            d3 = dM;
                            double d17 = latLng2.f21233a;
                            d4 = latLng2.b;
                            double radians113 = Math.toRadians(d17) - radians111;
                            double radians114 = Math.toRadians(d4) - radians112;
                            d5 = (((radians110 - radians112) * radians114) + ((radians19 - radians111) * radians113)) / ((radians114 * radians114) + (radians113 * radians113));
                            if (d5 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                                if (d5 >= 1.0d) {
                                    latLng3 = latLng2;
                                } else {
                                    latLng3 = new LatLng(((latLng2.f21233a - d9) * d5) + d9, ((d4 - d2) * d5) + d2);
                                }
                            }
                            i2 = i3;
                            d8 = d3;
                        }
                        latLng3 = latLng4;
                        i2 = i3;
                        d8 = d3;
                    }
                    i3 = i4;
                    d6 = d10;
                    d7 = d7;
                }
                int i6 = i2;
                if (i6 >= 0) {
                    double d18 = -1.0d;
                    for (int i7 = i6; i7 < list.size(); i7++) {
                        double dP = p((LatLng) list.get(i7), latLng3);
                        if (d18 == -1.0d || dP < d18) {
                            i6 = i7;
                            d18 = dP;
                        }
                    }
                }
                return new androidx.core.util.b(latLng3, Integer.valueOf(i6));
            }
        }
        return new androidx.core.util.b(latLng, -1);
    }

    public static final Boolean r(PerformanceLevel performanceLevel, PerformanceLevel performanceLevel2) {
        performanceLevel.getClass();
        performanceLevel2.getClass();
        PerformanceLevel performanceLevel3 = PerformanceLevel.UNKNOWN;
        if (performanceLevel == performanceLevel3 || performanceLevel2 == performanceLevel3) {
            return null;
        }
        PerformanceLevel performanceLevel4 = PerformanceLevel.LOW;
        return Boolean.valueOf(performanceLevel == performanceLevel4 && (performanceLevel2 == performanceLevel4 || performanceLevel2 == PerformanceLevel.AVERAGE));
    }

    public static int s(ArrayList arrayList, Address address) {
        if (arrayList.isEmpty()) {
            return -1;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Address address2 = (Address) arrayList.get(i2);
            if (address != null && address2 != null && address.getId().equals(address2.getId())) {
                return i2 + 1;
            }
        }
        return -1;
    }

    public static final int t(Context context) {
        context.getClass();
        return com.google.android.play.core.appupdate.b.Q(640.0f, context);
    }

    public static DineoutScenesFragment u() {
        return new DineoutScenesFragment();
    }

    public static Map v(String str) {
        str.getClass();
        return androidx.compose.ui.unit.a.q("category", in.swiggy.android.tejas.commons.utils.a.a().c(o0.b(new Pair("PH", str))));
    }

    public static final List w(in.swiggy.android.instamart_base.store.m mVar) {
        ArrayList arrayList;
        if (mVar == null || (arrayList = mVar.f54253c) == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((in.swiggy.android.instamart_base.store.l) it.next()).f54244a);
        }
        return arrayList2;
    }

    public static void x(Context context, View view) {
        IBinder windowToken;
        if (context == null || view == null || view.getWindowToken() == null || (windowToken = view.getWindowToken()) == null) {
            return;
        }
        Object systemService = context.getSystemService("input_method");
        systemService.getClass();
        ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
    }

    public static void y(Application application) {
        application.getClass();
    }

    public static final boolean z(int i2) {
        return i2 >= 600;
    }

    public abstract void C(Throwable th);

    public abstract void D(androidx.appcompat.view.f fVar);
}

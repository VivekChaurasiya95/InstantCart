package in.swiggy.android.restaurantlistingpage.repeatitems;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.a1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.foundation.p;
import androidx.compose.foundation.text.r0;
import androidx.compose.foundation.text.t0;
import androidx.compose.material.v1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.y;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import androidx.compose.ui.text.b1;
import coil3.request.NullRequestDataException;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.android.dw.schema.properties.Icon;
import in.swiggy.android.blpathways.datamodel.h;
import in.swiggy.android.blpathways.datamodel.i;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.utils.b0;
import in.swiggy.android.composer.common.s;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.home.e1;
import in.swiggy.android.overlays.dialog.AppRatingDialog;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.openboxdelivery.models.StylizedText;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;
import kotlin.k;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.Ed448PrivateKeyParameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f62869a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.koordinates.core.e f62870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f62871d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f62872e;

    public static AppRatingDialog A(String str, String str2, String str3, String str4, in.swiggy.android.discovery.fragment.g gVar, in.swiggy.android.discovery.fragment.g gVar2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        AppRatingDialog appRatingDialog = new AppRatingDialog();
        appRatingDialog.N = gVar;
        appRatingDialog.O = gVar2;
        Bundle bundleG = a1.g("arg_title", str, "arg_subtitle", str2);
        bundleG.putString("arg_yes_text", str3);
        bundleG.putString("arg_no_text", str4);
        appRatingDialog.setArguments(bundleG);
        return appRatingDialog;
    }

    public static h B(IFeatureFlags iFeatureFlags) {
        Object failure;
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("food_pathways_config");
        if (value == null) {
            value = "\n{\n  \"lastSelectedTabCacheTTLInDays\": 7,\n  \"tooltipInfo\": {\n    \"text\": \"Based on your preferences.\",\n    \"autoDismissalTimeInMS\": 4000,\n    \"enabled\": true,\n    \"userViewCapping\": 3\n  }\n}\n";
        }
        try {
            k kVar = Result.b;
            failure = (h) m.t().a(value, h.class);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        h hVar = (h) failure;
        int i2 = 0;
        if (hVar == null) {
            hVar = new h(i2);
        }
        h hVar2 = new h(i2);
        i iVarB = hVar2.getTooltipInfo();
        int iA = hVar.getLastSelectedTabCacheTtlInDays();
        Integer numValueOf = Integer.valueOf(iA);
        if (iA < 0) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : hVar2.getLastSelectedTabCacheTtlInDays();
        String strC = hVar.getTooltipInfo().getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
        if (StringsKt.T(strC)) {
            strC = null;
        }
        if (strC == null) {
            strC = iVarB.getCom.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT java.lang.String();
        }
        String str = strC;
        long jA = hVar.getTooltipInfo().getAutoDismissalTimeInMs();
        Long lValueOf = jA > 0 ? Long.valueOf(jA) : null;
        long jLongValue = lValueOf != null ? lValueOf.longValue() : iVarB.getAutoDismissalTimeInMs();
        boolean zB = hVar.getTooltipInfo().getEnabled();
        int iD = hVar.getTooltipInfo().getUserViewCapping();
        return new h(iIntValue, new i(iD < 0 ? 0 : iD, jLongValue, str, zB));
    }

    public static final void C(float[] fArr, float[] fArr2, int i2, float[] fArr3) {
        if (i2 == 0) {
            androidx.compose.ui.internal.a.a("At least one point must be provided");
        }
        int i3 = 2 >= i2 ? i2 - 1 : 2;
        int i4 = i3 + 1;
        float[][] fArr4 = new float[i4][];
        for (int i5 = 0; i5 < i4; i5++) {
            fArr4[i5] = new float[i2];
        }
        for (int i6 = 0; i6 < i2; i6++) {
            fArr4[0][i6] = 1.0f;
            for (int i7 = 1; i7 < i4; i7++) {
                fArr4[i7][i6] = fArr4[i7 - 1][i6] * fArr[i6];
            }
        }
        float[][] fArr5 = new float[i4][];
        for (int i8 = 0; i8 < i4; i8++) {
            fArr5[i8] = new float[i2];
        }
        float[][] fArr6 = new float[i4][];
        for (int i9 = 0; i9 < i4; i9++) {
            fArr6[i9] = new float[i4];
        }
        int i10 = 0;
        while (i10 < i4) {
            float[] fArr7 = fArr5[i10];
            float[] fArr8 = fArr4[i10];
            fArr8.getClass();
            fArr7.getClass();
            System.arraycopy(fArr8, 0, fArr7, 0, i2);
            for (int i11 = 0; i11 < i10; i11++) {
                float[] fArr9 = fArr5[i11];
                float fL = l(fArr7, fArr9);
                for (int i12 = 0; i12 < i2; i12++) {
                    fArr7[i12] = fArr7[i12] - (fArr9[i12] * fL);
                }
            }
            float fSqrt = (float) Math.sqrt(l(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f2 = 1.0f / fSqrt;
            for (int i13 = 0; i13 < i2; i13++) {
                fArr7[i13] = fArr7[i13] * f2;
            }
            float[] fArr10 = fArr6[i10];
            int i14 = 0;
            while (i14 < i4) {
                fArr10[i14] = i14 < i10 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : l(fArr7, fArr4[i14]);
                i14++;
            }
            i10++;
        }
        for (int i15 = i3; -1 < i15; i15--) {
            float fL2 = l(fArr5[i15], fArr2);
            float[] fArr11 = fArr6[i15];
            int i16 = i15 + 1;
            if (i16 <= i3) {
                int i17 = i3;
                while (true) {
                    fL2 -= fArr11[i17] * fArr3[i17];
                    if (i17 != i16) {
                        i17--;
                    }
                }
            }
            fArr3[i15] = fL2 / fArr11[i15];
        }
    }

    public static final x D(c2 c2Var, Function1 function1, androidx.compose.runtime.m mVar, int i2) {
        h1 h1VarW = t.w(function1, mVar);
        i0 i0Var = (i0) mVar;
        boolean zG = i0Var.g(c2Var);
        Object objU = i0Var.U();
        if (zG || objU == l.f6605a) {
            objU = new x(new in.swiggy.android.dls.compose.filterchip.dropdown.k(12, h1VarW));
            i0Var.t0(objU);
        }
        return (x) objU;
    }

    public static int E(int i2, boolean z) {
        if (i2 <= 0) {
            return 0;
        }
        return z ? kotlin.math.c.b(i2 * 0.6f) : i2;
    }

    public static final int F(in.swiggy.android.mvvm.services.k kVar, String str, int i2, int i3) {
        if (!in.swiggy.android.dlsutils.e.i(str)) {
            return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
        }
        try {
            return kVar.t(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), i3);
        } catch (Exception unused) {
            return com.facebook.appevents.internal.e.Q(str, i2);
        }
    }

    public static final String G(in.swiggy.android.mvvm.services.k kVar, String str, int i2) {
        kVar.getClass();
        return in.swiggy.android.dlsutils.a.c(str, i2, new in.swiggy.android.dls.compose.filterchip.c(kVar, 29));
    }

    public static final void H(DlsTextView dlsTextView, in.swiggy.android.dls.span.e eVar) {
        dlsTextView.getClass();
        eVar.getClass();
        Context context = dlsTextView.getContext();
        context.getClass();
        dlsTextView.setText(eVar.a(context));
    }

    public static boolean I(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, Double d2, MovComputationType movComputationType) {
        movComputationType.getClass();
        if (aVar == null) {
            return false;
        }
        return d2 != null && d2.doubleValue() > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && (movComputationType == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL ? aVar.l() : aVar.i0()) >= d2.doubleValue() && !f62872e;
    }

    public static final void J(EditText editText, boolean z, int i2) {
        editText.getClass();
        editText.post(new in.swiggy.android.instamart_widgets_kit.bindingadapters.g(editText, z, i2, 1));
    }

    public static int K(int i2) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        for (int i3 = 0; i3 < 6; i3++) {
            int i4 = iArr[i3];
            int i5 = i4 - 1;
            if (i4 == 0) {
                throw null;
            }
            if (i5 == i2) {
                return i4;
            }
        }
        return 1;
    }

    public static final void a(int i2, androidx.compose.runtime.m mVar, q qVar, Function0 function0) {
        q qVar2;
        long jS;
        long jI0;
        function0.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1349400908);
        int i3 = i2 | 6 | (i0Var.i(function0) ? 32 : 16);
        int i4 = 1;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            boolean zF = in.swiggy.android.foodcartcommons.services.c.F((ThemeType) i0Var.k(s.f37745a));
            qVar2 = n.b;
            q qVarO = n2.o(qVar2, 36.0f);
            if (zF) {
                i0Var.j0(305860935);
                i0Var.j0(468356887);
                w wVar = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jS = wVar.s();
                i0Var.s(false);
            } else {
                i0Var.j0(305861913);
                i0Var.s(false);
                jS = a0.f7009e;
            }
            androidx.compose.foundation.shape.f fVar = androidx.compose.foundation.shape.g.f4514a;
            q qVarD = p.d(qVarO, jS, fVar);
            if (zF) {
                i0Var.j0(305867430);
                i0Var.j0(468356887);
                w wVar2 = (w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
                i0Var.s(false);
                jI0 = wVar2.z0();
                i0Var.s(false);
            } else {
                i0Var.j0(305869925);
                jI0 = u.i0(CardThemeColor.COLOR_BORDER_SECONDARY, i0Var);
                i0Var.s(false);
            }
            q qVarA = androidx.compose.ui.draw.n.a(p.f(qVarD, 1.0f, jI0, fVar), fVar);
            boolean z = (i3 & 112) == 32;
            Object objU = i0Var.U();
            if (z || objU == l.f6605a) {
                objU = new v1(24, function0);
                i0Var.t0(objU);
            }
            q qVarK = p.k(qVarA, false, null, null, null, (Function0) objU, 15);
            z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            q qVarD2 = j.d(i0Var, qVarK);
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
            q qVarA2 = androidx.compose.foundation.layout.w.f3660a.a(qVar2, androidx.compose.ui.b.f6882e);
            in.swiggy.android.dls.icon.compose.b bVar = in.swiggy.android.feature.egregiouscart.d.f48649c;
            if (bVar == null) {
                bVar = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp);
                in.swiggy.android.feature.egregiouscart.d.f48649c = bVar;
            }
            in.swiggy.android.widget.grid.rxcards.view.di.b.a(bVar, "Back button", qVarA2, zF ? IconColor.TEXT_COLOR_HIGH_EMPHASIS : null, false, i0Var, 48, 16);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.address.formV2.ui.buildingPhoto.g(qVar2, function0, i2, i4);
        }
    }

    public static final void b(final androidx.compose.ui.text.h hVar, q qVar, final b1 b1Var, boolean z, int i2, int i3, Function1 function1, final Function1 function2, androidx.compose.runtime.m mVar, final int i4, final int i5) {
        q qVar2;
        int i6;
        i0 i0Var;
        final boolean z2;
        final int i7;
        final int i8;
        final Function1 function3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-246609449);
        int i9 = i4 | (i0Var2.g(hVar) ? 4 : 2);
        int i10 = i5 & 2;
        if (i10 != 0) {
            i6 = i9 | 48;
            qVar2 = qVar;
        } else {
            qVar2 = qVar;
            i6 = i9 | (i0Var2.g(qVar2) ? 32 : 16);
        }
        int i11 = i6 | (i0Var2.g(b1Var) ? 256 : 128) | 1797120 | (i0Var2.i(function2) ? 8388608 : 4194304);
        int i12 = 0;
        int i13 = 1;
        if (i0Var2.Z(i11 & 1, (4793491 & i11) != 4793490)) {
            n nVar = n.b;
            if (i10 != 0) {
                qVar2 = nVar;
            }
            Object objU = i0Var2.U();
            w0 w0Var = l.f6605a;
            if (objU == w0Var) {
                objU = new o(10);
                i0Var2.t0(objU);
            }
            Function1 function4 = (Function1) objU;
            Object objU2 = i0Var2.U();
            if (objU2 == w0Var) {
                objU2 = t.p(null);
                i0Var2.t0(objU2);
            }
            h1 h1Var = (h1) objU2;
            boolean z3 = (29360128 & i11) == 8388608;
            Object objU3 = i0Var2.U();
            if (z3 || objU3 == w0Var) {
                objU3 = new r0(i13, h1Var, function2);
                i0Var2.t0(objU3);
            }
            q qVarThen = qVar2.then(f0.a(nVar, function2, (PointerInputEventHandler) objU3));
            Object objU4 = i0Var2.U();
            if (objU4 == w0Var) {
                objU4 = new androidx.compose.foundation.text.t(h1Var, function4, i12);
                i0Var2.t0(objU4);
            }
            i0Var = i0Var2;
            t0.a(hVar, qVarThen, b1Var, (Function1) objU4, 1, true, Integer.MAX_VALUE, 0, null, null, i0Var, (i11 & 58254) | 1769472, 0, 1920);
            function3 = function4;
            i7 = 1;
            z2 = true;
            i8 = Integer.MAX_VALUE;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            z2 = z;
            i7 = i2;
            i8 = i3;
            function3 = function1;
        }
        final q qVar3 = qVar2;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2(qVar3, b1Var, z2, i7, i8, function3, function2, i4, i5) { // from class: androidx.compose.foundation.text.u
                public final /* synthetic */ androidx.compose.ui.q b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ androidx.compose.ui.text.b1 f5244c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f5245d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ int f5246e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f5247f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ Function1 f5248g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function1 f5249h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ int f5250i;

                {
                    this.f5250i = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iT = androidx.compose.runtime.j.t(1);
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.b(this.f5243a, this.b, this.f5244c, this.f5245d, this.f5246e, this.f5247f, this.f5248g, this.f5249h, (androidx.compose.runtime.m) obj, iT, this.f5250i);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final coil3.request.b c(coil3.request.f fVar, Throwable th) {
        coil3.j jVar;
        if (th instanceof NullRequestDataException) {
            Function1 function1 = fVar.o;
            coil3.request.d dVar = fVar.u;
            jVar = (coil3.j) function1.invoke(fVar);
            if (jVar == null) {
                jVar = (coil3.j) dVar.f13795j.invoke(fVar);
            }
            if (jVar == null && (jVar = (coil3.j) fVar.n.invoke(fVar)) == null) {
                jVar = (coil3.j) dVar.f13794i.invoke(fVar);
            }
        } else {
            jVar = (coil3.j) fVar.n.invoke(fVar);
            if (jVar == null) {
                jVar = (coil3.j) fVar.u.f13794i.invoke(fVar);
            }
        }
        return new coil3.request.b(jVar, fVar, th);
    }

    public static final void d(e1 e1Var, androidx.compose.ui.input.pointer.q qVar) {
        e(e1Var, qVar, 0L);
    }

    public static final void e(e1 e1Var, androidx.compose.ui.input.pointer.q qVar, long j2) {
        androidx.camera.core.streamsharing.h hVar = (androidx.camera.core.streamsharing.h) e1Var.f57568a;
        hVar.getClass();
        androidx.compose.ui.input.pointer.util.d dVar = (androidx.compose.ui.input.pointer.util.d) hVar.f1918c;
        androidx.compose.ui.input.pointer.util.d dVar2 = (androidx.compose.ui.input.pointer.util.d) hVar.b;
        boolean zB = y.b(qVar);
        long j3 = qVar.b;
        if (zB) {
            androidx.compose.ui.input.pointer.util.a[] aVarArr = (androidx.compose.ui.input.pointer.util.a[]) dVar2.f7587e;
            kotlin.collections.u.l(0, aVarArr.length, null, aVarArr);
            dVar2.b = 0;
            androidx.compose.ui.input.pointer.util.a[] aVarArr2 = (androidx.compose.ui.input.pointer.util.a[]) dVar.f7587e;
            kotlin.collections.u.l(0, aVarArr2.length, null, aVarArr2);
            dVar.b = 0;
            hVar.f1917a = 0L;
        }
        if (!y.d(qVar)) {
            List listC = qVar.c();
            int i2 = 0;
            for (int size = listC.size(); i2 < size; size = size) {
                androidx.compose.ui.input.pointer.b bVar = (androidx.compose.ui.input.pointer.b) listC.get(i2);
                hVar.d(bVar.f7505a, androidx.compose.ui.geometry.b.g(bVar.f7508e, j2));
                i2++;
            }
            hVar.d(j3, androidx.compose.ui.geometry.b.g(qVar.n, j2));
        }
        if (y.d(qVar) && j3 - hVar.f1917a > 40) {
            androidx.compose.ui.input.pointer.util.a[] aVarArr3 = (androidx.compose.ui.input.pointer.util.a[]) dVar2.f7587e;
            kotlin.collections.u.l(0, aVarArr3.length, null, aVarArr3);
            dVar2.b = 0;
            androidx.compose.ui.input.pointer.util.a[] aVarArr4 = (androidx.compose.ui.input.pointer.util.a[]) dVar.f7587e;
            kotlin.collections.u.l(0, aVarArr4.length, null, aVarArr4);
            dVar.b = 0;
            hVar.f1917a = 0L;
        }
        hVar.f1917a = j3;
    }

    public static void f(in.swiggy.android.dls.span.e eVar, StylizedText stylizedText) {
        if (stylizedText.getBody().length() == 0) {
            return;
        }
        if (stylizedText.getHighlightPreString().length() <= 0 || stylizedText.getHighlightPostString().length() <= 0) {
            eVar.i(stylizedText.getBody());
            String strF = in.swiggy.android.commons.utils.p.f(stylizedText.getNormalTextColour());
            eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF != null ? strF : "text_color_med_emphasis", "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            return;
        }
        char[] cArr = in.swiggy.android.commonsui.utils.k.f32650a;
        for (in.swiggy.android.commonsui.utils.n nVar : in.swiggy.android.commonsui.utils.k.b(stylizedText.getBody(), stylizedText.getHighlightPreString(), stylizedText.getHighlightPostString())) {
            if (nVar instanceof in.swiggy.android.commonsui.utils.m) {
                eVar.i(nVar.f32651a);
                String strF2 = in.swiggy.android.commons.utils.p.f(stylizedText.getNormalTextColour());
                if (strF2 == null) {
                    strF2 = "text_color_med_emphasis";
                }
                eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            } else if (nVar instanceof in.swiggy.android.commonsui.utils.l) {
                eVar.i(nVar.f32651a);
                String strF3 = in.swiggy.android.commons.utils.p.f(stylizedText.getHighlightedTextColour());
                if (strF3 == null) {
                    strF3 = "text_color_high_emphasis";
                }
                eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:29:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    public static boolean g(int i2, Rect rect, Rect rect2, Rect rect3) {
        int iX;
        int i3;
        int i4;
        boolean zH = h(i2, rect, rect2);
        if (!h(i2, rect, rect3) && zH) {
            if (i2 != 17) {
                if (i2 != 33) {
                    if (i2 != 66) {
                        if (i2 != 130) {
                            com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        if (rect.bottom <= rect3.top) {
                            if (i2 != 17 && i2 != 66) {
                                iX = x(i2, rect, rect2);
                                if (i2 != 17) {
                                    i3 = rect.left;
                                    i4 = rect3.left;
                                } else if (i2 != 33) {
                                    i3 = rect.top;
                                    i4 = rect3.top;
                                } else if (i2 != 66) {
                                    i3 = rect3.right;
                                    i4 = rect.right;
                                } else {
                                    if (i2 == 130) {
                                        com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                        return false;
                                    }
                                    i3 = rect3.bottom;
                                    i4 = rect.bottom;
                                }
                                if (iX < Math.max(1, i3 - i4)) {
                                }
                            }
                        }
                    } else if (rect.right <= rect3.left) {
                        if (i2 != 17) {
                            iX = x(i2, rect, rect2);
                            if (i2 != 17) {
                                i3 = rect.left;
                                i4 = rect3.left;
                            } else if (i2 != 33) {
                                i3 = rect.top;
                                i4 = rect3.top;
                            } else if (i2 != 66) {
                                i3 = rect3.right;
                                i4 = rect.right;
                            } else {
                                if (i2 == 130) {
                                    com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                    return false;
                                }
                                i3 = rect3.bottom;
                                i4 = rect.bottom;
                            }
                            if (iX < Math.max(1, i3 - i4)) {
                            }
                        }
                    }
                } else if (rect.top >= rect3.bottom) {
                    if (i2 != 17) {
                        iX = x(i2, rect, rect2);
                        if (i2 != 17) {
                            i3 = rect.left;
                            i4 = rect3.left;
                        } else if (i2 != 33) {
                            i3 = rect.top;
                            i4 = rect3.top;
                        } else if (i2 != 66) {
                            i3 = rect3.right;
                            i4 = rect.right;
                        } else {
                            if (i2 == 130) {
                                com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                                return false;
                            }
                            i3 = rect3.bottom;
                            i4 = rect.bottom;
                        }
                        if (iX < Math.max(1, i3 - i4)) {
                        }
                    }
                }
            } else if (rect.left >= rect3.right) {
                if (i2 != 17) {
                    iX = x(i2, rect, rect2);
                    if (i2 != 17) {
                        i3 = rect.left;
                        i4 = rect3.left;
                    } else if (i2 != 33) {
                        i3 = rect.top;
                        i4 = rect3.top;
                    } else if (i2 != 66) {
                        i3 = rect3.right;
                        i4 = rect.right;
                    } else {
                        if (i2 == 130) {
                            com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                            return false;
                        }
                        i3 = rect3.bottom;
                        i4 = rect.bottom;
                    }
                    if (iX < Math.max(1, i3 - i4)) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0025  */
    public static boolean h(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return false;
                    }
                } else if (rect2.bottom < rect.top) {
                }
            }
            if (rect2.right >= rect.left && rect2.left <= rect.right) {
                return true;
            }
        } else if (rect2.bottom < rect.top && rect2.top <= rect.bottom) {
            return true;
        }
        return false;
    }

    public static in.swiggy.dls.componentkit.restaurantlist.usecase.a i(List list, Function1 function1, Function2 function2) {
        Object next;
        list.getClass();
        List list2 = list;
        Iterator it = list2.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) function1.invoke(next);
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) function1.invoke(next2);
                    if (comparable.compareTo(comparable2) < 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        if (next == null) {
            com.google.gson.internal.c.u("Unable to build char tree from an empty list");
            return null;
        }
        ((Number) function1.invoke(next)).intValue();
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                if (((Number) function1.invoke(it2.next())).intValue() == 0) {
                    com.google.gson.internal.c.t("There should be no empty entries");
                    return null;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        j(arrayList, list, 0, function1, function2);
        arrayList.trimToSize();
        new io.ktor.http.cio.internals.a((char) 0, EmptyList.f87280a, arrayList);
        return new in.swiggy.dls.componentkit.restaurantlist.usecase.a(13);
    }

    public static void j(ArrayList arrayList, List list, int i2, Function1 function1, Function2 function2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Character ch = (Character) function2.invoke(obj, Integer.valueOf(i2));
            ch.getClass();
            Object arrayList2 = linkedHashMap.get(ch);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(ch, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            char cCharValue = ((Character) entry.getKey()).charValue();
            List list2 = (List) entry.getValue();
            int i3 = i2 + 1;
            ArrayList arrayList3 = new ArrayList();
            List list3 = list2;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list3) {
                if (((Number) function1.invoke(obj2)).intValue() > i3) {
                    arrayList4.add(obj2);
                }
            }
            j(arrayList3, arrayList4, i3, function1, function2);
            arrayList3.trimToSize();
            ArrayList arrayList5 = new ArrayList();
            for (Object obj3 : list3) {
                if (((Number) function1.invoke(obj3)).intValue() == i3) {
                    arrayList5.add(obj3);
                }
            }
            arrayList.add(new io.ktor.http.cio.internals.a(cCharValue, arrayList5, arrayList3));
        }
    }

    public static void k(View view) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        if (view.getVisibility() == 8) {
            return;
        }
        b0 b0Var = new b0(view, view.getMeasuredHeight(), 2);
        b0Var.setDuration(300L);
        b0Var.setInterpolator(decelerateInterpolator);
        view.startAnimation(b0Var);
    }

    public static final float l(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        for (int i2 = 0; i2 < length; i2++) {
            f2 += fArr[i2] * fArr2[i2];
        }
        return f2;
    }

    public static void m(View view) {
        DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
        if (view.getVisibility() == 0) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(((View) view.getParent()).getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        int i2 = 1;
        view.getLayoutParams().height = 1;
        view.setVisibility(0);
        b0 b0Var = new b0(view, measuredHeight, 0);
        b0Var.setInterpolator(decelerateInterpolator);
        b0Var.setDuration(400L);
        view.startAnimation(b0Var);
        if (view.getVisibility() == 0) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(((View) view.getParent()).getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight2 = view.getMeasuredHeight();
        view.getLayoutParams().height = 1;
        view.setVisibility(0);
        b0 b0Var2 = new b0(view, measuredHeight2, i2);
        b0Var2.setInterpolator(decelerateInterpolator);
        b0Var2.setDuration(400L);
        b0Var2.setAnimationListener(null);
        view.startAnimation(b0Var2);
    }

    public static String n(in.swiggy.android.repositories.interfaces.a aVar, IFeatureFlags iFeatureFlags) {
        String str;
        aVar.getClass();
        iFeatureFlags.getClass();
        if (((in.swiggy.android.repositories.saveablecontexts.f) aVar).Q().booleanValue()) {
            String value = iFeatureFlags.getValue("eo_saver_one_black_lottie");
            if (value == null) {
                return "https://media-assets.swiggy.com/Food_EO/BLCK_EO_mov_unlocked_new-5.lottie";
            }
            str = StringsKt.T(value) ? null : value;
            return str != null ? str : "https://media-assets.swiggy.com/Food_EO/BLCK_EO_mov_unlocked_new-5.lottie";
        }
        String value2 = iFeatureFlags.getValue("eo_saver_one_lottie");
        if (value2 == null) {
            return "https://media-assets.swiggy.com/Food_EO/ONE_EO_mov_unlocked_new-5.lottie";
        }
        str = StringsKt.T(value2) ? null : value2;
        return str != null ? str : "https://media-assets.swiggy.com/Food_EO/ONE_EO_mov_unlocked_new-5.lottie";
    }

    public static final in.swiggy.android.instamart.config.i o(IFeatureFlags iFeatureFlags) {
        Object objB;
        iFeatureFlags.getClass();
        kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
        String value = iFeatureFlags.getValue("im_differential_assortment_branding_config");
        Object objB2 = null;
        if (value == null || StringsKt.T(value)) {
            objB = null;
        } else {
            try {
                kotlinx.serialization.json.r rVar2 = in.swiggy.android.commons.utils.t.f32023a;
                rVar2.getClass();
                objB = rVar2.b(value, in.swiggy.android.instamart.config.i.Companion.serializer());
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th.getMessage())));
                objB = null;
            }
        }
        in.swiggy.android.instamart.config.i iVar = (in.swiggy.android.instamart.config.i) objB;
        if (iVar != null) {
            return iVar;
        }
        kotlinx.serialization.json.r rVar3 = in.swiggy.android.commons.utils.t.f32023a;
        if (!StringsKt.T("{\"featuredProductCard\":{\"loaderText\":\"Upgrading your choices...\"},\"imReel\":{\"shimmerTitle\":\"Upgrading your choices\",\"shimmerIconId\":\"instamart-assets/Group%202147230366.png\",\"shimmerIconWidth\":116,\"shimmerIconHeight\":130,\"shimmerIconToTitleSpacing\":24,\"errorIconToTitleSpacing\":37}}")) {
            try {
                kotlinx.serialization.json.r rVar4 = in.swiggy.android.commons.utils.t.f32023a;
                rVar4.getClass();
                objB2 = rVar4.b("{\"featuredProductCard\":{\"loaderText\":\"Upgrading your choices...\"},\"imReel\":{\"shimmerTitle\":\"Upgrading your choices\",\"shimmerIconId\":\"instamart-assets/Group%202147230366.png\",\"shimmerIconWidth\":116,\"shimmerIconHeight\":130,\"shimmerIconToTitleSpacing\":24,\"errorIconToTitleSpacing\":37}}", in.swiggy.android.instamart.config.i.Companion.serializer());
            } catch (Throwable th2) {
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.commons.utils.t.class.getSimpleName(), new Exception(defpackage.w.k("Something wrong while decoding : ", th2.getMessage())));
            }
        }
        in.swiggy.android.instamart.config.i iVar2 = (in.swiggy.android.instamart.config.i) objB2;
        return iVar2 == null ? new in.swiggy.android.instamart.config.i() : iVar2;
    }

    public static String p(int i2) {
        if (i2 == 5) {
            return "qTESLA-p-I";
        }
        if (i2 == 6) {
            return "qTESLA-p-III";
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "unknown security category: "));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a A[PHI: r0
  0x001a: PHI (r0v11 java.lang.String) = (r0v2 java.lang.String), (r0v9 java.lang.String), (r0v10 java.lang.String) binds: [B:6:0x0018, B:18:0x0043, B:21:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    public static String q(String str, String str2, String str3) {
        String str4;
        str2.getClass();
        str3.getClass();
        if (StringsKt.K(str, "restaurantList", true)) {
            str4 = "food";
        } else {
            String str5 = "instamart";
            if (StringsKt.K(str, "instamart", true)) {
                str4 = str5;
            } else if (StringsKt.K(str, "swiggydiners", true)) {
                str4 = "dineout";
            } else if (StringsKt.K(str, "stores/go", true)) {
                str4 = "genie";
            } else if (StringsKt.K(str, "instamax", true)) {
                str4 = "mall";
            } else {
                str5 = "wine";
                if (StringsKt.K(str, "wine", true)) {
                    str4 = str5;
                } else {
                    str5 = "insanelygood";
                    if (StringsKt.K(str, "insanelygood", true)) {
                        str4 = str5;
                    } else {
                        str4 = "";
                    }
                }
            }
        }
        return !StringsKt.T(str4) ? com.airbnb.lottie.compose.a.n(str4, "w", str2, "h", str3) : str4;
    }

    public static long r(IFeatureFlags iFeatureFlags) {
        Object failure;
        iFeatureFlags.getClass();
        try {
            k kVar = Result.b;
            String value = iFeatureFlags.getValue("presearch_cache_duration");
            if (value == null) {
                value = "300000";
            }
            Long lS0 = StringsKt.s0(10, value);
            failure = Long.valueOf(lS0 != null ? lS0.longValue() : 300000L);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = 300000L;
        }
        return ((Number) failure).longValue();
    }

    public static final androidx.compose.ui.graphics.painter.c s(Icon icon, androidx.compose.runtime.m mVar) {
        int i2;
        icon.getClass();
        switch (com.swiggy.android.dw.renderer.compose.utils.res.i.f25570a[icon.ordinal()]) {
            case 1:
                i2 = in.swiggy.android.dls.i.dls_generic_placeholder_light_12dp;
                break;
            case 2:
                i2 = in.swiggy.android.dls.i.dls_generic_placeholder_light_16dp;
                break;
            case 3:
                i2 = in.swiggy.android.dls.i.dls_generic_placeholder_light_20dp;
                break;
            case 4:
                i2 = in.swiggy.android.dls.i.dls_generic_placeholder_light_24dp;
                break;
            case 5:
                i2 = in.swiggy.android.dls.i.dls_generic_close_12dp;
                break;
            case 6:
                i2 = in.swiggy.android.dls.i.dls_generic_close_16dp;
                break;
            case 7:
                i2 = in.swiggy.android.dls.i.dls_generic_close_20dp;
                break;
            case 8:
                i2 = in.swiggy.android.dls.i.dls_generic_close_24dp;
                break;
            case 9:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_front_12dp;
                break;
            case 10:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_front_16dp;
                break;
            case 11:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_front_20dp;
                break;
            case 12:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_front_24dp;
                break;
            case 13:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_back_12dp;
                break;
            case 14:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_back_16dp;
                break;
            case 15:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_back_20dp;
                break;
            case 16:
                i2 = in.swiggy.android.dls.i.dls_generic_nav_arrow_back_24dp;
                break;
            case 17:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_up_12dp;
                break;
            case 18:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_up_16dp;
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_up_20dp;
                break;
            case 20:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_up_24dp;
                break;
            case 21:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_right_12dp;
                break;
            case 22:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_right_16dp;
                break;
            case 23:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_right_20dp;
                break;
            case 24:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_right_24dp;
                break;
            case 25:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_down_12dp;
                break;
            case 26:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_down_16dp;
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_down_20dp;
                break;
            case 28:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_down_24dp;
                break;
            case 29:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_left_12dp;
                break;
            case 30:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_left_16dp;
                break;
            case 31:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_left_20dp;
                break;
            case 32:
                i2 = in.swiggy.android.dls.i.dls_generic_chevron_left_24dp;
                break;
            case 33:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_12dp;
                break;
            case 34:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_16dp;
                break;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_20dp;
                break;
            case 36:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_24dp;
                break;
            case 37:
                i2 = in.swiggy.android.dls.i.dls_generic_share_12dp;
                break;
            case 38:
                i2 = in.swiggy.android.dls.i.dls_generic_share_16dp;
                break;
            case 39:
                i2 = in.swiggy.android.dls.i.dls_generic_share_20dp;
                break;
            case 40:
                i2 = in.swiggy.android.dls.i.dls_generic_share_24dp;
                break;
            case RequestError.NO_DEV_KEY /* 41 */:
                i2 = in.swiggy.android.dls.i.dls_generic_filter_12dp;
                break;
            case 42:
                i2 = in.swiggy.android.dls.i.dls_generic_filter_16dp;
                break;
            case 43:
                i2 = in.swiggy.android.dls.i.dls_generic_filter_20dp;
                break;
            case 44:
                i2 = in.swiggy.android.dls.i.dls_generic_filter_24dp;
                break;
            case 45:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_12dp;
                break;
            case 46:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_16dp;
                break;
            case 47:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_20dp;
                break;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_24dp;
                break;
            case 49:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_filled_12dp;
                break;
            case 50:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_filled_16dp;
                break;
            case 51:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_filled_20dp;
                break;
            case 52:
                i2 = in.swiggy.android.dls.i.dls_generic_bookmark_filled_24dp;
                break;
            case 53:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_12dp;
                break;
            case 54:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_16dp;
                break;
            case 55:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_20dp;
                break;
            case 56:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_24dp;
                break;
            case 57:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_filled_12dp;
                break;
            case 58:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_filled_16dp;
                break;
            case 59:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_filled_20dp;
                break;
            case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                i2 = in.swiggy.android.dls.i.dls_generic_heart_filled_24dp;
                break;
            case 61:
                i2 = in.swiggy.android.dls.i.dls_generic_info_12dp;
                break;
            case 62:
                i2 = in.swiggy.android.dls.i.dls_generic_info_16dp;
                break;
            case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                i2 = in.swiggy.android.dls.i.dls_generic_info_20dp;
                break;
            case 64:
                i2 = in.swiggy.android.dls.i.dls_generic_info_24dp;
                break;
            case 65:
                i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_12dp;
                break;
            case 66:
                i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_16dp;
                break;
            case 67:
                i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_20dp;
                break;
            case 68:
                i2 = in.swiggy.android.dls.i.dls_generic_circular_warning_filled_24dp;
                break;
            case 69:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_12dp;
                break;
            case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_16dp;
                break;
            case 71:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_20dp;
                break;
            case 72:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_24dp;
                break;
            case 73:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_filled_12dp;
                break;
            case 74:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_filled_16dp;
                break;
            case 75:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_filled_20dp;
                break;
            case 76:
                i2 = in.swiggy.android.dls.i.dls_generic_warning_filled_24dp;
                break;
            case 77:
                i2 = in.swiggy.android.dls.i.dls_generic_search_12dp;
                break;
            case 78:
                i2 = in.swiggy.android.dls.i.dls_generic_search_16dp;
                break;
            case 79:
                i2 = in.swiggy.android.dls.i.dls_generic_search_20dp;
                break;
            case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                i2 = in.swiggy.android.dls.i.dls_generic_search_24dp;
                break;
            case 81:
                i2 = in.swiggy.android.dls.i.dls_generic_search_filled_12dp;
                break;
            case 82:
                i2 = in.swiggy.android.dls.i.dls_generic_search_filled_16dp;
                break;
            case 83:
                i2 = in.swiggy.android.dls.i.dls_generic_search_filled_20dp;
                break;
            case 84:
                i2 = in.swiggy.android.dls.i.dls_generic_search_filled_24dp;
                break;
            case 85:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_12dp;
                break;
            case 86:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_16dp;
                break;
            case 87:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_20dp;
                break;
            case 88:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_24dp;
                break;
            case 89:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_filled_12dp;
                break;
            case 90:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_filled_16dp;
                break;
            case 91:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_filled_20dp;
                break;
            case 92:
                i2 = in.swiggy.android.dls.i.dls_generic_bolt_filled_24dp;
                break;
            case 93:
                i2 = in.swiggy.android.dls.i.dls_generic_refresh_12dp;
                break;
            case 94:
                i2 = in.swiggy.android.dls.i.dls_generic_refresh_16dp;
                break;
            case 95:
                i2 = in.swiggy.android.dls.i.dls_generic_refresh_20dp;
                break;
            case 96:
                i2 = in.swiggy.android.dls.i.dls_generic_refresh_24dp;
                break;
            case 97:
                i2 = in.swiggy.android.dls.i.dls_generic_info_filled_12dp;
                break;
            case 98:
                i2 = in.swiggy.android.dls.i.dls_generic_info_filled_16dp;
                break;
            case 99:
                i2 = in.swiggy.android.dls.i.dls_generic_info_filled_20dp;
                break;
            case 100:
                i2 = in.swiggy.android.dls.i.dls_generic_info_filled_24dp;
                break;
            case 101:
                i2 = in.swiggy.android.dls.i.dls_generic_help_12dp;
                break;
            case 102:
                i2 = in.swiggy.android.dls.i.dls_generic_help_16dp;
                break;
            case PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE /* 103 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_20dp;
                break;
            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_24dp;
                break;
            case PayU3DS2ErrorConstants.HASH_NULL_ERROR_CODE /* 105 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_filled_12dp;
                break;
            case PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE /* 106 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_filled_16dp;
                break;
            case PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE /* 107 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_filled_20dp;
                break;
            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                i2 = in.swiggy.android.dls.i.dls_generic_help_filled_24dp;
                break;
            case 109:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_16dp;
                break;
            case 110:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_20dp;
                break;
            case 111:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_24dp;
                break;
            case 112:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_light_16dp;
                break;
            case 113:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_light_20dp;
                break;
            case Ed448PrivateKeyParameters.SIGNATURE_SIZE /* 114 */:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_light_24dp;
                break;
            case 115:
                i2 = in.swiggy.android.dls.i.dls_kebab_12dp;
                break;
            case 116:
                i2 = in.swiggy.android.dls.i.dls_kebab_16dp;
                break;
            case 117:
                i2 = in.swiggy.android.dls.i.dls_kebab_20dp;
                break;
            case 118:
                i2 = in.swiggy.android.dls.i.dls_kebab_24dp;
                break;
            case 119:
                i2 = in.swiggy.android.dls.i.dls_help_12dp;
                break;
            case 120:
                i2 = in.swiggy.android.dls.i.dls_help_16dp;
                break;
            case 121:
                i2 = in.swiggy.android.dls.i.dls_help_20dp;
                break;
            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                i2 = in.swiggy.android.dls.i.dls_help_24dp;
                break;
            case BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU /* 123 */:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_dark_16dp;
                break;
            case 124:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_dark_20dp;
                break;
            case 125:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_dark_24dp;
                break;
            case 126:
                i2 = in.swiggy.android.dls.i.dls_generic_double_tick_12dp;
                break;
            case 127:
                i2 = in.swiggy.android.dls.i.dls_generic_double_tick_16dp;
                break;
            case 128:
                i2 = in.swiggy.android.dls.i.dls_generic_double_tick_20dp;
                break;
            case 129:
                i2 = in.swiggy.android.dls.i.dls_generic_double_tick_24dp;
                break;
            case 130:
                i2 = in.swiggy.android.dls.i.dls_generic_error_12dp;
                break;
            case 131:
                i2 = in.swiggy.android.dls.i.dls_generic_error_16dp;
                break;
            case 132:
                i2 = in.swiggy.android.dls.i.dls_generic_error_20dp;
                break;
            case 133:
                i2 = in.swiggy.android.dls.i.dls_generic_error_24dp;
                break;
            case 134:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_12dp;
                break;
            case 135:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_16dp;
                break;
            case 136:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_20dp;
                break;
            case 137:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_24dp;
                break;
            case 138:
                i2 = in.swiggy.android.dls.i.dls_offer_12dp;
                break;
            case 139:
                i2 = in.swiggy.android.dls.i.dls_offer_16dp;
                break;
            case 140:
                i2 = in.swiggy.android.dls.i.dls_offer_20dp;
                break;
            case 141:
                i2 = in.swiggy.android.dls.i.dls_offer_24dp;
                break;
            case 142:
                i2 = in.swiggy.android.dls.i.dls_mute_12dp;
                break;
            case 143:
                i2 = in.swiggy.android.dls.i.dls_mute_16dp;
                break;
            case 144:
                i2 = in.swiggy.android.dls.i.dls_mute_20dp;
                break;
            case 145:
                i2 = in.swiggy.android.dls.i.dls_mute_24dp;
                break;
            case 146:
                i2 = in.swiggy.android.dls.i.dls_unmute_12dp;
                break;
            case 147:
                i2 = in.swiggy.android.dls.i.dls_unmute_16dp;
                break;
            case 148:
                i2 = in.swiggy.android.dls.i.dls_unmute_20dp;
                break;
            case 149:
                i2 = in.swiggy.android.dls.i.dls_unmute_24dp;
                break;
            case 150:
                i2 = in.swiggy.android.dls.i.dls_pause_12dp;
                break;
            case 151:
                i2 = in.swiggy.android.dls.i.dls_pause_16dp;
                break;
            case 152:
                i2 = in.swiggy.android.dls.i.dls_pause_20dp;
                break;
            case 153:
                i2 = in.swiggy.android.dls.i.dls_pause_24dp;
                break;
            case 154:
                i2 = in.swiggy.android.dls.i.dls_play_12dp;
                break;
            case 155:
                i2 = in.swiggy.android.dls.i.dls_play_16dp;
                break;
            case 156:
                i2 = in.swiggy.android.dls.i.dls_play_20dp;
                break;
            case 157:
                i2 = in.swiggy.android.dls.i.dls_play_24dp;
                break;
            case 158:
                i2 = in.swiggy.android.dls.i.dls_sparkle_12dp;
                break;
            case 159:
                i2 = in.swiggy.android.dls.i.dls_sparkle_16dp;
                break;
            case 160:
                i2 = in.swiggy.android.dls.i.dls_sparkle_20dp;
                break;
            case 161:
                i2 = in.swiggy.android.dls.i.dls_sparkle_24dp;
                break;
            case 162:
                i2 = in.swiggy.android.dls.i.dls_outlined_edit_12dp;
                break;
            case 163:
                i2 = in.swiggy.android.dls.i.dls_outlined_edit_16dp;
                break;
            case 164:
                i2 = in.swiggy.android.dls.i.dls_outlined_edit_20dp;
                break;
            case 165:
                i2 = in.swiggy.android.dls.i.dls_outlined_edit_24dp;
                break;
            case 166:
                i2 = in.swiggy.android.dls.i.dls_generic_share_variant_2_12dp;
                break;
            case 167:
                i2 = in.swiggy.android.dls.i.dls_generic_share_variant_2_16dp;
                break;
            case 168:
                i2 = in.swiggy.android.dls.i.dls_generic_share_variant_2_20dp;
                break;
            case 169:
                i2 = in.swiggy.android.dls.i.dls_generic_share_variant_2_24dp;
                break;
            case 170:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_filled_12dp;
                break;
            case 171:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_filled_16dp;
                break;
            case 172:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_filled_20dp;
                break;
            case 173:
                i2 = in.swiggy.android.dls.i.dls_generic_delete_filled_24dp;
                break;
            case 174:
                i2 = in.swiggy.android.dls.i.dls_generic_bag_filled_12dp;
                break;
            case 175:
                i2 = in.swiggy.android.dls.i.dls_generic_bag_filled_16dp;
                break;
            case 176:
                i2 = in.swiggy.android.dls.i.dls_generic_bag_filled_20dp;
                break;
            case 177:
                i2 = in.swiggy.android.dls.i.dls_generic_bag_filled_24dp;
                break;
            case 178:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_filled_12dp;
                break;
            case 179:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_filled_16dp;
                break;
            case 180:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_filled_20dp;
                break;
            case 181:
                i2 = in.swiggy.android.dls.i.dls_generic_clear_filled_24dp;
                break;
            case 182:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_filled_12dp;
                break;
            case 183:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_filled_16dp;
                break;
            case 184:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_filled_20dp;
                break;
            case 185:
                i2 = in.swiggy.android.dls.i.dls_generic_tick_filled_24dp;
                break;
            case 186:
                i2 = in.swiggy.android.dls.i.contract_12dp;
                break;
            case 187:
                i2 = in.swiggy.android.dls.i.contract_16dp;
                break;
            case 188:
                i2 = in.swiggy.android.dls.i.contract_20dp;
                break;
            case 189:
                i2 = in.swiggy.android.dls.i.contract_24dp;
                break;
            case 190:
                i2 = in.swiggy.android.dls.i.expand_12dp;
                break;
            case 191:
                i2 = in.swiggy.android.dls.i.expand_16dp;
                break;
            case 192:
                i2 = in.swiggy.android.dls.i.expand_20dp;
                break;
            case 193:
                i2 = in.swiggy.android.dls.i.expand_24dp;
                break;
            case 194:
                i2 = in.swiggy.android.dls.i.dls_one_blck_express_12dp;
                break;
            case 195:
                i2 = in.swiggy.android.dls.i.dls_one_blck_express_14dp;
                break;
            case 196:
                i2 = in.swiggy.android.dls.i.dls_one_blck_express_16dp;
                break;
            case 197:
                i2 = in.swiggy.android.dls.i.dls_one_blck_express_20dp;
                break;
            case 198:
                i2 = in.swiggy.android.dls.i.scan_camera_12dp;
                break;
            case 199:
                i2 = in.swiggy.android.dls.i.scan_camera_16dp;
                break;
            case 200:
                i2 = in.swiggy.android.dls.i.scan_camera_20dp;
                break;
            case MlKitException.CODE_SCANNER_CANCELLED /* 201 */:
                i2 = in.swiggy.android.dls.i.scan_camera_24dp;
                break;
            case MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED /* 202 */:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_outlined_12dp;
                break;
            case MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE /* 203 */:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_outlined_16dp;
                break;
            case MlKitException.CODE_SCANNER_TASK_IN_PROGRESS /* 204 */:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_outlined_20dp;
                break;
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
                i2 = in.swiggy.android.dls.i.dls_generic_mic_outlined_24dp;
                break;
            case MlKitException.CODE_SCANNER_PIPELINE_INFERENCE_ERROR /* 206 */:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_12dp;
                break;
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_16dp;
                break;
            case 208:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_20dp;
                break;
            case 209:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_24dp;
                break;
            case 210:
                i2 = in.swiggy.android.dls.i.dls_location_pin_12dp;
                break;
            case 211:
                i2 = in.swiggy.android.dls.i.dls_location_pin_16dp;
                break;
            case 212:
                i2 = in.swiggy.android.dls.i.dls_location_pin_20dp;
                break;
            case 213:
                i2 = in.swiggy.android.dls.i.dls_location_pin_24dp;
                break;
            case 214:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_subtle_inverse_12dp;
                break;
            case 215:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_subtle_inverse_16dp;
                break;
            case 216:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_subtle_inverse_20dp;
                break;
            case 217:
                i2 = in.swiggy.android.dls.i.dls_clear_filled_subtle_inverse_24dp;
                break;
            case 218:
                i2 = in.swiggy.android.dls.i.dls_home_outlined_12dp;
                break;
            case 219:
                i2 = in.swiggy.android.dls.i.dls_home_outlined_16dp;
                break;
            case 220:
                i2 = in.swiggy.android.dls.i.dls_home_outlined_20dp;
                break;
            case 221:
                i2 = in.swiggy.android.dls.i.dls_home_outlined_24dp;
                break;
            case 222:
                i2 = in.swiggy.android.dls.i.dls_home_filled_12dp;
                break;
            case 223:
                i2 = in.swiggy.android.dls.i.dls_home_filled_16dp;
                break;
            case 224:
                i2 = in.swiggy.android.dls.i.dls_home_filled_20dp;
                break;
            case 225:
                i2 = in.swiggy.android.dls.i.dls_home_filled_24dp;
                break;
            case 226:
                i2 = in.swiggy.android.dls.i.dls_work_outlined_12dp;
                break;
            case 227:
                i2 = in.swiggy.android.dls.i.dls_work_outlined_16dp;
                break;
            case 228:
                i2 = in.swiggy.android.dls.i.dls_work_outlined_20dp;
                break;
            case 229:
                i2 = in.swiggy.android.dls.i.dls_work_outlined_24dp;
                break;
            case 230:
                i2 = in.swiggy.android.dls.i.dls_work_filled_12dp;
                break;
            case 231:
                i2 = in.swiggy.android.dls.i.dls_work_filled_16dp;
                break;
            case 232:
                i2 = in.swiggy.android.dls.i.dls_work_filled_20dp;
                break;
            case 233:
                i2 = in.swiggy.android.dls.i.dls_work_filled_24dp;
                break;
            case 234:
                i2 = in.swiggy.android.dls.i.dls_location_outlined_12dp;
                break;
            case 235:
                i2 = in.swiggy.android.dls.i.dls_location_outlined_16dp;
                break;
            case 236:
                i2 = in.swiggy.android.dls.i.dls_location_outlined_20dp;
                break;
            case 237:
                i2 = in.swiggy.android.dls.i.dls_location_outlined_24dp;
                break;
            case 238:
                i2 = in.swiggy.android.dls.i.dls_location_filled_12dp;
                break;
            case 239:
                i2 = in.swiggy.android.dls.i.dls_location_filled_16dp;
                break;
            case 240:
                i2 = in.swiggy.android.dls.i.dls_location_filled_20dp;
                break;
            case 241:
                i2 = in.swiggy.android.dls.i.dls_location_filled_24dp;
                break;
            case 242:
                i2 = in.swiggy.android.dls.i.dls_recent_location_outlined_12dp;
                break;
            case 243:
                i2 = in.swiggy.android.dls.i.dls_recent_location_outlined_16dp;
                break;
            case 244:
                i2 = in.swiggy.android.dls.i.dls_recent_location_outlined_20dp;
                break;
            case 245:
                i2 = in.swiggy.android.dls.i.dls_recent_location_outlined_24dp;
                break;
            case 246:
                i2 = in.swiggy.android.dls.i.dls_recent_location_filled_12dp;
                break;
            case 247:
                i2 = in.swiggy.android.dls.i.dls_recent_location_filled_16dp;
                break;
            case 248:
                i2 = in.swiggy.android.dls.i.dls_recent_location_filled_20dp;
                break;
            case 249:
                i2 = in.swiggy.android.dls.i.dls_recent_location_filled_24dp;
                break;
            case AnalyticsEvent.EVENT_TYPE_LIMIT /* 250 */:
                i2 = in.swiggy.android.dls.i.dls_fnf_filled_12dp;
                break;
            case 251:
                i2 = in.swiggy.android.dls.i.dls_fnf_filled_16dp;
                break;
            case 252:
                i2 = in.swiggy.android.dls.i.dls_fnf_filled_20dp;
                break;
            case 253:
                i2 = in.swiggy.android.dls.i.dls_fnf_filled_24dp;
                break;
            case 254:
                i2 = in.swiggy.android.dls.i.dls_fnf_outlined_12dp;
                break;
            case 255:
                i2 = in.swiggy.android.dls.i.dls_fnf_outlined_16dp;
                break;
            case 256:
                i2 = in.swiggy.android.dls.i.dls_fnf_outlined_20dp;
                break;
            case 257:
                i2 = in.swiggy.android.dls.i.dls_fnf_outlined_24dp;
                break;
            case 258:
                i2 = in.swiggy.android.dls.i.dls_stop_circle_12dp;
                break;
            case 259:
                i2 = in.swiggy.android.dls.i.dls_stop_circle_16dp;
                break;
            case 260:
                i2 = in.swiggy.android.dls.i.dls_stop_circle_20dp;
                break;
            case 261:
                i2 = in.swiggy.android.dls.i.dls_stop_circle_24dp;
                break;
            case 262:
                i2 = in.swiggy.android.dls.i.dls_call_12dp;
                break;
            case 263:
                i2 = in.swiggy.android.dls.i.dls_call_16dp;
                break;
            case 264:
                i2 = in.swiggy.android.dls.i.dls_call_20dp;
                break;
            case 265:
                i2 = in.swiggy.android.dls.i.dls_call_24dp;
                break;
            case 266:
                i2 = in.swiggy.android.dls.i.dls_undo_12dp;
                break;
            case 267:
                i2 = in.swiggy.android.dls.i.dls_undo_16dp;
                break;
            case 268:
                i2 = in.swiggy.android.dls.i.dls_undo_20dp;
                break;
            case 269:
                i2 = in.swiggy.android.dls.i.dls_undo_24dp;
                break;
            case 270:
                i2 = in.swiggy.android.dls.i.dls_double_chevron_right_12dp;
                break;
            case 271:
                i2 = in.swiggy.android.dls.i.dls_double_chevron_right_16dp;
                break;
            case 272:
                i2 = in.swiggy.android.dls.i.dls_double_chevron_right_20dp;
                break;
            case 273:
                i2 = in.swiggy.android.dls.i.dls_double_chevron_right_24dp;
                break;
            default:
                androidx.work.impl.model.p.j();
                return null;
        }
        return com.google.android.play.core.appupdate.b.A0(i2, mVar, 0);
    }

    public static final ObjectAnimator t(float f2, ImageView imageView) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imageView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.25f, 2.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.25f, 2.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.ALPHA, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        objectAnimatorOfPropertyValuesHolder.getClass();
        objectAnimatorOfPropertyValuesHolder.setDuration(1200L);
        objectAnimatorOfPropertyValuesHolder.setRepeatCount(-1);
        objectAnimatorOfPropertyValuesHolder.setRepeatMode(1);
        objectAnimatorOfPropertyValuesHolder.start();
        imageView.setVisibility(0);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static boolean u(int i2, Rect rect, Rect rect2) {
        if (i2 == 17) {
            int i3 = rect.right;
            int i4 = rect2.right;
            if ((i3 > i4 || rect.left >= i4) && rect.left > rect2.left) {
                return true;
            }
        } else if (i2 == 33) {
            int i5 = rect.bottom;
            int i6 = rect2.bottom;
            if ((i5 > i6 || rect.top >= i6) && rect.top > rect2.top) {
                return true;
            }
        } else if (i2 == 66) {
            int i7 = rect.left;
            int i8 = rect2.left;
            if ((i7 < i8 || rect.right <= i8) && rect.right < rect2.right) {
                return true;
            }
        } else {
            if (i2 != 130) {
                com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return false;
            }
            int i9 = rect.top;
            int i10 = rect2.top;
            if ((i9 < i10 || rect.bottom <= i10) && rect.bottom < rect2.bottom) {
                return true;
            }
        }
        return false;
    }

    public static boolean v(IFeatureFlags iFeatureFlags, AppType appType) {
        in.swiggy.android.constants.c cVar;
        boolean z;
        iFeatureFlags.getClass();
        appType.getClass();
        String value = iFeatureFlags.getValue("app_presearch_caching");
        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        boolean zO = com.facebook.appevents.j.O(value, false);
        String value2 = iFeatureFlags.getValue("app_presearch_caching_enabled_v2");
        if (value2 != null) {
            str = value2;
        }
        boolean z2 = com.facebook.appevents.j.O(str, false) && zO;
        String value3 = iFeatureFlags.getValue("im_search_app_config");
        if (value3 == null) {
            value3 = "{\"imShell\":true,\"swiggy\":true}";
        }
        try {
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            rVar.getClass();
            cVar = (in.swiggy.android.constants.c) rVar.b(value3, in.swiggy.android.constants.c.Companion.serializer());
        } catch (Exception unused) {
            cVar = new in.swiggy.android.constants.c();
        }
        int i2 = in.swiggy.android.constants.d.f39052a[appType.ordinal()];
        if (i2 != 1) {
            z = i2 != 2 ? false : cVar.b;
        } else {
            z = cVar.f39051a;
        }
        return z2 && z;
    }

    public static boolean w() {
        return b;
    }

    public static int x(int i2, Rect rect, Rect rect2) {
        int i3;
        int i4;
        if (i2 == 17) {
            i3 = rect.left;
            i4 = rect2.right;
        } else if (i2 == 33) {
            i3 = rect.top;
            i4 = rect2.bottom;
        } else if (i2 == 66) {
            i3 = rect2.left;
            i4 = rect.right;
        } else {
            if (i2 != 130) {
                com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                return 0;
            }
            i3 = rect2.top;
            i4 = rect.bottom;
        }
        return Math.max(0, i3 - i4);
    }

    public static final void y(TextView textView, int i2) {
        textView.getClass();
        TextStyleV2 textStyleV2A = in.swiggy.android.dish.dishviewmodels.s.A(i2);
        if (textStyleV2A == null) {
            return;
        }
        Resources.Theme theme = textView.getContext().getTheme();
        theme.getClass();
        textView.setTextAppearance(m.O(theme, textStyleV2A.getFontStyleAttr()));
    }

    public static int z(int i2, Rect rect, Rect rect2) {
        if (i2 != 17) {
            if (i2 != 33) {
                if (i2 != 66) {
                    if (i2 != 130) {
                        com.google.gson.internal.c.t("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        return 0;
                    }
                }
            }
            return Math.abs(((rect.width() / 2) + rect.left) - ((rect2.width() / 2) + rect2.left));
        }
        return Math.abs(((rect.height() / 2) + rect.top) - ((rect2.height() / 2) + rect2.top));
    }
}

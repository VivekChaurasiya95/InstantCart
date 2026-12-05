package in.swiggy.android.widget.rxcards.viewmodels.rig;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.style.SuperscriptSpan;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import androidx.appcompat.app.c0;
import androidx.appcompat.widget.a1;
import androidx.compose.animation.core.d1;
import androidx.compose.foundation.f2;
import androidx.compose.foundation.layout.g2;
import androidx.compose.foundation.layout.i2;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.material.k1;
import androidx.compose.material.q1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.b1;
import androidx.compose.ui.text.s0;
import androidx.recyclerview.widget.RecyclerView;
import com.fingerprintjs.android.fingerprint.fingerprinting_signals.FingerprintingSignal;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.payu.threedsbase.constants.APIConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.irctc.fragment.IrctcFragment;
import in.swiggy.android.mxn.bindingadapters.d0;
import in.swiggy.android.print.PrintDocumentActivity;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jose4j.json.internal.json_simple.JSONArray;
import org.jose4j.json.internal.json_simple.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    public static void A(Activity activity, Bundle bundle) {
        activity.getClass();
        Intent intent = new Intent(activity, (Class<?>) PrintDocumentActivity.class);
        if (bundle != null) {
            intent.putExtras(bundle);
            ArrayList<Uri> parcelableArrayList = bundle.getParcelableArrayList("shared_file_uris_for_print");
            if (parcelableArrayList != null) {
                for (Uri uri : parcelableArrayList) {
                    intent.addFlags(1);
                    activity.grantUriPermission(activity.getPackageName(), uri, 1);
                }
            }
        }
        activity.startActivity(intent);
    }

    public static IrctcFragment B(Bundle bundle) {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.g("", "irctc"));
        IrctcFragment irctcFragment = new IrctcFragment();
        irctcFragment.setArguments(bundle);
        return irctcFragment;
    }

    public static final int C(Random.Default r1, IntRange intRange) {
        r1.getClass();
        if (intRange.isEmpty()) {
            com.facebook.appevents.h.g(intRange, "Cannot get random in empty range: ");
            return 0;
        }
        int i2 = intRange.b;
        int i3 = intRange.f87487a;
        if (i2 < Integer.MAX_VALUE) {
            return Random.b.d(i3, i2 + 1);
        }
        if (i3 <= Integer.MIN_VALUE) {
            return Random.b.b();
        }
        return Random.b.d(i3 - 1, i2) + 1;
    }

    public static final long D(Random.Default r6, kotlin.ranges.p pVar) {
        r6.getClass();
        if (pVar.isEmpty()) {
            com.facebook.appevents.h.g(pVar, "Cannot get random in empty range: ");
            return 0L;
        }
        long j2 = pVar.b;
        long j3 = pVar.f87493a;
        if (j2 < Long.MAX_VALUE) {
            return Random.b.g(j3, j2 + 1);
        }
        if (j3 <= Long.MIN_VALUE) {
            return Random.b.e();
        }
        return Random.b.g(j3 - 1, j2) + 1;
    }

    public static final Uri E(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return Uri.parse(str);
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("UriUtil", e2);
            }
        }
        return null;
    }

    public static final void F(RecyclerView recyclerView, Boolean bool, Integer num, Long l2) {
        recyclerView.getClass();
        Object tag = recyclerView.getTag(in.swiggy.android.mxn.k.tag_auto_marquee);
        d0 d0Var = tag instanceof d0 ? (d0) tag : null;
        if (!bool.equals(Boolean.TRUE)) {
            if (d0Var != null) {
                d0Var.f58303d = false;
                RecyclerView recyclerView2 = d0Var.f58301a;
                recyclerView2.removeCallbacks(d0Var);
                recyclerView2.removeOnAttachStateChangeListener(d0Var);
            }
            recyclerView.setTag(in.swiggy.android.mxn.k.tag_auto_marquee, null);
            return;
        }
        if (d0Var == null) {
            d0 d0Var2 = new d0(recyclerView, num.intValue(), l2 != null ? l2.longValue() : 16L);
            recyclerView.setTag(in.swiggy.android.mxn.k.tag_auto_marquee, d0Var2);
            if (d0Var2.f58303d) {
                return;
            }
            d0Var2.f58303d = true;
            recyclerView.addOnAttachStateChangeListener(d0Var2);
            recyclerView.removeCallbacks(d0Var2);
            recyclerView.postDelayed(d0Var2, 500L);
            return;
        }
        int iIntValue = num.intValue();
        long jLongValue = l2 != null ? l2.longValue() : 16L;
        d0Var.b = iIntValue;
        d0Var.f58302c = jLongValue;
        RecyclerView recyclerView3 = d0Var.f58301a;
        if (d0Var.f58303d) {
            return;
        }
        d0Var.f58303d = true;
        recyclerView3.addOnAttachStateChangeListener(d0Var);
        recyclerView3.removeCallbacks(d0Var);
        recyclerView3.postDelayed(d0Var, 500L);
    }

    public static final int G(int i2, int i3) {
        return (i2 >>> (32 - i3)) & ((-i3) >> 31);
    }

    public static final String H(Pair pair) {
        return pair.f87263a + " : " + pair.b;
    }

    public static final androidx.compose.ui.text.h I(String str) {
        StringBuilder sb = new StringBuilder(16);
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        Spanned spannedFromHtml = Html.fromHtml(str, 63);
        spannedFromHtml.getClass();
        sb.append(spannedFromHtml.toString());
        Object[] spans = spannedFromHtml.getSpans(0, spannedFromHtml.length(), SuperscriptSpan.class);
        spans.getClass();
        for (Object obj : spans) {
            SuperscriptSpan superscriptSpan = (SuperscriptSpan) obj;
            s0 s0Var = new s0(0L, com.google.android.gms.dynamite.f.o0(10), null, null, null, null, null, 0L, new androidx.compose.ui.text.style.a(0.5f), null, null, 0L, null, null, 65277);
            int spanStart = spannedFromHtml.getSpanStart(superscriptSpan);
            int i2 = spanStart < 0 ? 0 : spanStart;
            int spanEnd = spannedFromHtml.getSpanEnd(superscriptSpan);
            int length = spannedFromHtml.length();
            arrayList.add(new androidx.compose.ui.text.c(null, i2, spanEnd > length ? length : spanEnd, 8, s0Var));
        }
        String string = sb.toString();
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            arrayList2.add(((androidx.compose.ui.text.c) arrayList.get(i3)).a(sb.length()));
        }
        return new androidx.compose.ui.text.h(string, arrayList2);
    }

    public static final String J(FingerprintingSignal fingerprintingSignal, Function2 function2) {
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        for (Object obj : (Iterable) fingerprintingSignal.getValue()) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            function2.invoke(sb, obj);
            if (i2 != a0.i((List) fingerprintingSignal.getValue())) {
                sb.append('\n');
            }
            i2 = i3;
        }
        return sb.toString();
    }

    public static final String K(FingerprintingSignal fingerprintingSignal) {
        return String.valueOf(((Number) fingerprintingSignal.getValue()).longValue());
    }

    public static final String L(FingerprintingSignal fingerprintingSignal) {
        Object value = fingerprintingSignal.getValue();
        if (((String) value).length() <= 0) {
            value = null;
        }
        String str = (String) value;
        return str == null ? "Unknown" : str;
    }

    public static void M(Object obj, StringWriter stringWriter) throws IOException {
        if (obj == null) {
            stringWriter.write("null");
            return;
        }
        if (obj instanceof String) {
            stringWriter.write(34);
            stringWriter.write(s((String) obj));
            stringWriter.write(34);
            return;
        }
        if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (d2.isInfinite() || d2.isNaN()) {
                stringWriter.write("null");
                return;
            } else {
                stringWriter.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (f2.isInfinite() || f2.isNaN()) {
                stringWriter.write("null");
                return;
            } else {
                stringWriter.write(obj.toString());
                return;
            }
        }
        if (obj instanceof Number) {
            stringWriter.write(obj.toString());
            return;
        }
        if (obj instanceof Boolean) {
            stringWriter.write(obj.toString());
            return;
        }
        if (obj instanceof org.jose4j.json.internal.json_simple.b) {
            ((org.jose4j.json.internal.json_simple.b) obj).b(stringWriter);
            return;
        }
        if (obj instanceof org.jose4j.json.internal.json_simple.a) {
            stringWriter.write(((org.jose4j.json.internal.json_simple.a) obj).a());
            return;
        }
        if (obj instanceof Map) {
            JSONObject.c((Map) obj, stringWriter);
            return;
        }
        if (obj instanceof Collection) {
            JSONArray.c((Collection) obj, stringWriter);
            return;
        }
        int i2 = 1;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int i3 = JSONArray.f90165a;
            if (bArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf((int) bArr[0]));
            while (i2 < bArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf((int) bArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int i4 = JSONArray.f90165a;
            if (sArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf((int) sArr[0]));
            while (i2 < sArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf((int) sArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            int i5 = JSONArray.f90165a;
            if (iArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf(iArr[0]));
            while (i2 < iArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf(iArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int i6 = JSONArray.f90165a;
            if (jArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf(jArr[0]));
            while (i2 < jArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf(jArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof float[]) {
            float[] fArr = (float[]) obj;
            int i7 = JSONArray.f90165a;
            if (fArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf(fArr[0]));
            while (i2 < fArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf(fArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int i8 = JSONArray.f90165a;
            if (dArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf(dArr[0]));
            while (i2 < dArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf(dArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int i9 = JSONArray.f90165a;
            if (zArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[");
            stringWriter.write(String.valueOf(zArr[0]));
            while (i2 < zArr.length) {
                stringWriter.write(",");
                stringWriter.write(String.valueOf(zArr[i2]));
                i2++;
            }
            stringWriter.write("]");
            return;
        }
        if (obj instanceof char[]) {
            char[] cArr = (char[]) obj;
            int i10 = JSONArray.f90165a;
            if (cArr.length == 0) {
                stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
                return;
            }
            stringWriter.write("[\"");
            stringWriter.write(s(String.valueOf(cArr[0])));
            while (i2 < cArr.length) {
                stringWriter.write("\",\"");
                stringWriter.write(s(String.valueOf(cArr[i2])));
                i2++;
            }
            stringWriter.write("\"]");
            return;
        }
        if (!(obj instanceof Object[])) {
            M(obj.toString(), stringWriter);
            return;
        }
        Object[] objArr = (Object[]) obj;
        int i11 = JSONArray.f90165a;
        if (objArr.length == 0) {
            stringWriter.write(APIConstants.AUTHENTICATION_INFO_VALUE);
            return;
        }
        stringWriter.write("[");
        M(objArr[0], stringWriter);
        while (i2 < objArr.length) {
            stringWriter.write(",");
            M(objArr[i2], stringWriter);
            i2++;
        }
        stringWriter.write("]");
    }

    public static String N(File file) {
        if (!file.getName().endsWith(".apk")) {
            com.google.gson.internal.c.t("Non-apk found in splits directory.");
            return null;
        }
        String strReplaceFirst = file.getName().replaceFirst("(_\\d+)?\\.apk", "");
        if (strReplaceFirst.equals("base-master") || strReplaceFirst.equals("base-main")) {
            return "";
        }
        return strReplaceFirst.startsWith("base-") ? strReplaceFirst.replace("base-", "config.") : strReplaceFirst.replace("-", ".config.").replace(".config.master", "").replace(".config.main", "");
    }

    public static final void a(String str, androidx.compose.runtime.m mVar, int i2) {
        i0 i0Var;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-58868687);
        int i3 = i2 | (i0Var2.g(str) ? 4 : 2);
        if (i0Var2.Z(i3 & 1, (i3 & 3) != 2)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6887j, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function0);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, i2VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var2, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var2, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var2, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var2, qVarD, androidx.compose.ui.node.f.f7794d);
            TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_REGULAR;
            TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
            com.facebook.internal.x.g("•", textStyleV2, textColor, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), 0, null, 0, false, null, false, null, null, null, i0Var2, 3510, 0, 8176);
            com.facebook.internal.x.g(str, textStyleV2, textColor, null, 0, null, 0, false, null, false, null, null, null, i0Var2, (i3 & 14) | 432, 0, 8184);
            i0Var = i0Var2;
            i0Var.s(true);
        } else {
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.appUpdate.a(str, i2, 9);
        }
    }

    public static final void b(String str, TextStyleV2 textStyleV2, androidx.compose.ui.q qVar, String str2, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.ui.q qVar2;
        str.getClass();
        textStyleV2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1611415261);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(str) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.e(textStyleV2.ordinal()) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= i0Var.g(str2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
            int i5 = 0;
            for (int i6 = 0; i6 < str.length(); i6++) {
                char cCharAt = str.charAt(i6);
                if ('0' <= cCharAt && cCharAt < ':') {
                    i5++;
                }
            }
            boolean z = i5 <= 3;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarThen = n2.g(nVar, 19.0f).then(z ? n2.s(nVar, 35.0f) : nVar);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarThen);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.bg_actual_price, i0Var, 0), null, androidx.compose.foundation.layout.w.f3660a.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            androidx.compose.ui.text.h hVarI = I(str2 == null ? str : str2);
            TextColor textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
            androidx.compose.ui.q qVarM = z ? nVar : androidx.compose.foundation.layout.k.m(4.5f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, nVar);
            Object objU = i0Var.U();
            if (objU == androidx.compose.runtime.l.f6605a) {
                objU = new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(23);
                i0Var.t0(objU);
            }
            com.facebook.internal.x.d(n1.f(qVarM, (Function1) objU), hVarI, textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, ((i4 << 3) & 896) | 1600512, 1952);
            i0Var = i0Var;
            i0Var.s(true);
            qVar2 = nVar;
        } else {
            i0Var.c0();
            qVar2 = qVar;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 21, str, textStyleV2, qVar2, str2);
        }
    }

    public static final void c(String str, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        str.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(162751265);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if (i0Var.Z(i3 & 1, (i3 & 3) != 2)) {
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6882e, false);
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
            androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(in.swiggy.dls.componentkit.f.dls_ck_deal_rush_item_price_bg, i0Var, 0), null, androidx.compose.foundation.layout.w.f3660a.b(nVar), null, androidx.compose.ui.layout.o.f7684g, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var, 24632, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
            com.facebook.internal.x.d(androidx.compose.foundation.layout.k.n(nVar, 3.0f, 3.0f, 7.0f, 3.0f), I(str), TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, 1, null, 1, false, null, null, false, i0Var, 1600896, 1952);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.customization.ui.widgets.b(str, i2, 4);
        }
    }

    public static final void d(String str, String str2, String str3, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, TextStyleV2 textStyleV4, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        str.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        textStyleV4.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(1403204880);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(str3) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.e(textStyleV2.ordinal()) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= i0Var.e(textColor.ordinal()) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= i0Var.e(textStyleV3.ordinal()) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= i0Var.e(textColor2.ordinal()) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= i0Var.e(textStyleV4.ordinal()) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i3 |= i0Var.g(qVar) ? 67108864 : 33554432;
        }
        int i4 = i3;
        if (i0Var.Z(i4 & 1, (i4 & 38347923) != 38347922)) {
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
            i0Var.j0(-1275358663);
            if (str3 == null || StringsKt.T(str3)) {
                i0Var.j0(-1275336747);
                int i5 = i4 >> 3;
                com.facebook.internal.x.d(null, I(str2 == null ? str : str2), textStyleV2, textColor, 1, null, 1, false, null, null, false, i0Var, (i5 & 896) | 1597440 | (i5 & 7168), 1953);
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(-1277640760);
                i0Var.s(false);
                int i6 = i4 >> 12;
                com.facebook.internal.x.g(str3, textStyleV3, textColor2, null, 1, null, 1, false, null, false, null, null, androidx.compose.ui.text.style.k.f8661d, i0Var, 1597440 | ((i4 >> 6) & 14) | (i6 & 112) | (i6 & 896), 384, 4008);
                b(str, textStyleV4, null, str2, i0Var, (i4 & 14) | ((i4 >> 18) & 112) | ((i4 << 6) & 7168));
                i0Var = i0Var;
                i0Var.s(false);
            }
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.compose.instamart.giftcard.orders.ui.g(str, str2, str3, textStyleV2, textColor, textStyleV3, textColor2, textStyleV4, qVar, i2);
        }
    }

    public static final void e(in.swiggy.android.accounts.components.data.footer.d dVar, Haptic haptic, ThemeType themeType, androidx.compose.runtime.m mVar, int i2) {
        ThemeColorMode themeColorMode;
        themeType.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1885609320);
        int i3 = (i0Var.g(dVar) ? 4 : 2) | i2 | 48 | (i0Var.e(themeType.ordinal()) ? 256 : 128);
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            haptic = Haptic.Weak;
            View view = (View) i0Var.k(AndroidCompositionLocals_androidKt.f7936f);
            int i4 = in.swiggy.android.accounts.components.ui.footer.b.f29430a[themeType.ordinal()];
            if (i4 == 1) {
                themeColorMode = ThemeColorMode.POP;
            } else if (i4 != 2) {
                themeColorMode = i4 != 3 ? ThemeColorMode.Light : ThemeColorMode.TOING;
            } else {
                themeColorMode = ThemeColorMode.InstamartLight;
            }
            n1.a(i0Var, n2.g(androidx.compose.ui.n.b, 8.0f));
            com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(1423221709, new androidx.compose.foundation.j(19, view, haptic, dVar), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        Haptic haptic2 = haptic;
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.foundation.j(dVar, haptic2, themeType, i2, 20);
        }
    }

    public static final void f(in.swiggy.android.feature.userConsent.ui.c cVar, Function1 function1, Function0 function0, Function0 function2, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        Function0 function3;
        i0 i0Var;
        Function0 function4 = function0;
        cVar.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(-1563434140);
        if ((i2 & 6) == 0) {
            i3 = (i0Var2.g(cVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var2.i(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var2.i(function4) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var2.Z(i3 & 1, (i3 & 1171) != 1170)) {
            String str = cVar.f50545a;
            String str2 = cVar.b;
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarE = n2.e(nVar, 1.0f);
            androidx.compose.ui.e eVar = androidx.compose.ui.b.f6890m;
            androidx.compose.foundation.layout.d dVar = androidx.compose.foundation.layout.k.f3587c;
            androidx.compose.foundation.layout.a0 a0VarA = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM = i0Var2.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var2, qVarE);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function5 = androidx.compose.ui.node.f.b;
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            Function2 function6 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var2, a0VarA, function6);
            Function2 function7 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var2, kVarM, function7);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function8 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var2, numValueOf, function8);
            Function1 function9 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var2, function9);
            Function2 function10 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var2, qVarD, function10);
            n1.a(i0Var2, n2.g(nVar, 10.0f));
            String strZ = in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.w.share_your_number_title, new Object[]{str, str2}, i0Var2);
            androidx.compose.ui.q qVarN = androidx.compose.foundation.layout.k.n(nVar, 16.0f, 16.0f, 16.0f, 6.0f);
            boolean z = cVar.f50546c;
            boolean z2 = (i3 & 112) == 32;
            Object objU = i0Var2.U();
            w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (z2 || objU == w0Var) {
                objU = new d1(29, function1);
                i0Var2.t0(objU);
            }
            in.swiggy.android.composer.feature.settings.ui.f.m(0, i0Var2, qVarN, strZ, (Function1) objU, z);
            n1.a(i0Var2, n2.g(nVar, 16.0f));
            int i4 = i3;
            in.swiggy.android.commons.utils.c.p("", androidx.compose.foundation.p.d(androidx.compose.foundation.layout.k.o(n2.e(n2.g(nVar, 1.0f), 1.0f), 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10), androidx.compose.ui.graphics.i0.b(335544320), androidx.compose.ui.graphics.i0.b), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, false, i0Var2, 54, 0, 262140);
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(com.swiggy.gandalf.widgets.v2.h.l(nVar, 16.0f, i0Var2, nVar, 1.0f), 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(dVar, eVar, i0Var2, 0);
            int iHashCode2 = Long.hashCode(i0Var2.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var2.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var2, qVarO);
            i0Var2.n0();
            if (i0Var2.S) {
                i0Var2.l(function5);
            } else {
                i0Var2.w0();
            }
            androidx.compose.runtime.j.r(i0Var2, a0VarA2, function6);
            androidx.compose.runtime.j.r(i0Var2, kVarM2, function7);
            androidx.activity.a.u(iHashCode2, i0Var2, function8, i0Var2, function9);
            androidx.compose.runtime.j.r(i0Var2, qVarD2, function10);
            a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.w.rx_can_connect_you), i0Var2, 0);
            n1.a(i0Var2, n2.g(nVar, 6.0f));
            a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.w.cannot_withdraw_contact_details), i0Var2, 0);
            n1.a(i0Var2, n2.g(nVar, 6.0f));
            a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.w.can_withdraw_contact_details_with_new_rx), i0Var2, 0);
            n1.a(i0Var2, n2.g(nVar, 6.0f));
            b1 b1VarB = b1.b(androidx.compose.ui.text.android.k.f(TextStyleV2.OVERLINE_NEUTRAL_REGULAR, i0Var2), androidx.compose.ui.text.android.k.e(TextColor.TEXT_COLOR_LOW_EMPHASIS, i0Var2), 0L, null, null, 0L, 0, 0L, null, null, 16777214);
            n1.a(i0Var2, n2.g(nVar, 92.0f));
            i0Var2.j0(1081752010);
            androidx.compose.ui.text.d dVar2 = new androidx.compose.ui.text.d();
            dVar2.c(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.w.by_sharing_you_accept, new Object[]{""}, i0Var2));
            dVar2.g("TNC", "TNC");
            i0Var2.j0(1081758516);
            androidx.compose.ui.text.font.t tVar = androidx.compose.ui.text.font.t.f8456j;
            androidx.compose.ui.text.style.k kVar = androidx.compose.ui.text.style.k.f8660c;
            int i5 = dVar2.i(new s0(0L, 0L, tVar, null, null, null, null, 0L, null, null, null, 0L, kVar, null, 61435));
            try {
                dVar2.c(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.w.terms_of_service));
                dVar2.f(i5);
                i0Var2.s(false);
                dVar2.e();
                dVar2.c(" & ");
                dVar2.g("PrivacyPolicy", "PrivacyPolicy");
                i0Var2.j0(1081771473);
                int i6 = dVar2.i(new s0(0L, 0L, androidx.compose.ui.text.font.t.f8457k, null, null, null, null, 0L, null, null, null, 0L, kVar, null, 61435));
                try {
                    dVar2.c(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var2, in.swiggy.android.w.privacy_policy));
                    dVar2.f(i6);
                    i0Var2.s(false);
                    dVar2.e();
                    androidx.compose.ui.text.h hVarJ = dVar2.j();
                    i0Var2.s(false);
                    boolean zG = i0Var2.g(hVarJ) | ((i4 & 896) == 256) | ((i4 & 7168) == 2048);
                    Object objU2 = i0Var2.U();
                    if (zG || objU2 == w0Var) {
                        function4 = function0;
                        function3 = function2;
                        objU2 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(hVarJ, function4, function3, 5);
                        i0Var2.t0(objU2);
                    } else {
                        function4 = function0;
                        function3 = function2;
                    }
                    in.swiggy.android.restaurantlistingpage.repeatitems.e.b(hVarJ, null, b1VarB, false, 0, 0, null, (Function1) objU2, i0Var2, 0, ModuleDescriptor.MODULE_VERSION);
                    i0Var = i0Var2;
                    x0.u(i0Var, true, nVar, 48.0f, i0Var);
                    i0Var.s(true);
                } catch (Throwable th) {
                    dVar2.f(i6);
                    throw th;
                }
            } catch (Throwable th2) {
                dVar2.f(i5);
                throw th2;
            }
        } else {
            function3 = function2;
            i0Var = i0Var2;
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.runtime.internal.d(i2, 24, cVar, function1, function4, function3);
        }
    }

    public static final void g(String str, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1697202362);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 << 6;
            int i5 = i3 << 9;
            in.swiggy.android.nux.fragments.b.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.w.start_sharing_contact_details), in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.w.going_forward_share_your_number, new Object[]{str, str2}, i0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.foodcartcommons.f.yes_capitalize), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.foodcartcommons.f.no_capitalize), function0, function1, true, function2, function3, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.ui.n.b)), i0Var, (i4 & 458752) | (57344 & i4) | 1572864 | (29360128 & i5) | (i5 & 234881024), 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.userConsent.ui.e(str, str2, function0, function1, function2, function3, i2, 0);
        }
    }

    public static final void h(String str, String str2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, androidx.compose.runtime.m mVar, int i2) {
        str.getClass();
        str2.getClass();
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(2093726594);
        int i3 = i2 | (i0Var.g(str) ? 4 : 2) | (i0Var.g(str2) ? 32 : 16) | (i0Var.i(function0) ? 256 : 128) | (i0Var.i(function1) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function2) ? 16384 : 8192) | (i0Var.i(function3) ? 131072 : Streams.DEFAULT_BUFFER_SIZE);
        if (i0Var.Z(i3 & 1, (74899 & i3) != 74898)) {
            int i4 = i3 << 6;
            int i5 = i3 << 9;
            in.swiggy.android.nux.fragments.b.a(in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.w.stop_sharing_contact_details), in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.w.going_forward_stop_sharing_your_number, new Object[]{str, str2}, i0Var), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.foodcartcommons.f.yes_capitalize), in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.foodcartcommons.f.no_capitalize), function0, function1, true, function2, function3, com.facebook.appevents.codeless.i.H(com.mixpanel.android.sessionreplay.extensions.a.a(androidx.compose.ui.n.b)), i0Var, (i4 & 458752) | (57344 & i4) | 1572864 | (29360128 & i5) | (i5 & 234881024), 0);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.feature.userConsent.ui.e(str, str2, function0, function1, function2, function3, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:62:0x018f  */
    /* JADX WARN: Code duplicated, block: B:65:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01df  */
    /* JADX WARN: Code duplicated, block: B:69:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0274  */
    /* JADX WARN: Code duplicated, block: B:78:0x0280  */
    /* JADX WARN: Code duplicated, block: B:81:0x028a  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void i(ArrayList arrayList, Function0 function0, Function0 function1, androidx.compose.ui.q qVar, androidx.compose.runtime.m mVar, int i2, int i3) {
        androidx.compose.ui.q qVar2;
        boolean z;
        androidx.compose.ui.q qVar3;
        y1 y1VarW;
        androidx.compose.ui.n nVar;
        Iterator it;
        int i4;
        int i5;
        boolean z2;
        Function0 function2;
        boolean zI;
        Object objU;
        int i6;
        boolean z3;
        String strA;
        Function0 function3;
        boolean z4;
        function0.getClass();
        function1.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(98562108);
        int i7 = (i0Var.i(arrayList) ? 4 : 2) | i2 | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128);
        int i8 = i3 & 8;
        if (i8 == 0) {
            if ((i2 & 3072) == 0) {
                qVar2 = qVar;
                i7 |= i0Var.g(qVar2) ? Barcode.FORMAT_PDF417 : 1024;
            }
            if ((i7 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (i0Var.Z(i7 & 1, z)) {
                nVar = androidx.compose.ui.n.b;
                if (i8 != 0) {
                    qVar3 = nVar;
                } else {
                    qVar3 = qVar2;
                }
                int size = arrayList.size();
                if (arrayList.isEmpty()) {
                    i4 = 0;
                } else {
                    it = arrayList.iterator();
                    i4 = 0;
                    while (it.hasNext()) {
                        if (!((in.swiggy.android.compose.instamart.print.composable.v) it.next()).b && (i4 = i4 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                i5 = size - i4;
                if (i4 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                androidx.compose.ui.q qVarE = n2.e(qVar3, 1.0f);
                androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                int iHashCode = Long.hashCode(i0Var.T);
                androidx.compose.runtime.internal.k kVarM = i0Var.m();
                androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarE);
                androidx.compose.ui.node.g.N0.getClass();
                function2 = androidx.compose.ui.node.f.b;
                i0Var.n0();
                if (i0Var.S) {
                    i0Var.l(function2);
                } else {
                    i0Var.w0();
                }
                androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.document_status_title_format, new Object[]{Integer.valueOf(i4), Integer.valueOf(size), in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.document_capitalized, i0Var, size)}, i0Var), TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
                androidx.compose.ui.q qVarI = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp * 0.45f, 1, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 24.0f, 12.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8));
                zI = i0Var.i(arrayList);
                objU = i0Var.U();
                if (!zI || objU == androidx.compose.runtime.l.f6605a) {
                    i6 = 3;
                    objU = new androidx.compose.foundation.pager.x(i6, arrayList);
                    i0Var.t0(objU);
                } else {
                    i6 = 3;
                }
                int i9 = i6;
                androidx.compose.foundation.lazy.s.a(qVarI, null, null, null, null, null, false, null, (Function1) objU, i0Var, 0, 510);
                i0Var = i0Var;
                androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 24.0f, 24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
                in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
                if (z2) {
                    i0Var.j0(2146972220);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.reupload_unsuccessful_documents, i0Var, i5);
                    z3 = false;
                    i0Var.s(false);
                } else {
                    z3 = false;
                    i0Var.j0(2147092190);
                    strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.continue_to_print);
                    i0Var.s(false);
                }
                String str = strA;
                if (z2) {
                    function3 = function1;
                } else {
                    function3 = function0;
                }
                in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function3, 1536), qVarO, null, null, null, null, i0Var, 0, 60);
                if (!z2 || i5 <= 0) {
                    z4 = z3;
                    i0Var.j0(2141819152);
                } else {
                    i0Var.j0(2147443079);
                    String strW = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.reupload_unsuccessful_documents, i0Var, i5);
                    TextStyleV2 textStyleV2 = TextStyleV2.BODY1_NEUTRAL_BOLD;
                    TextColor textColor = TextColor.COLOR_PRIMARY;
                    androidx.compose.ui.q qVarO2 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    z4 = z3;
                    com.facebook.internal.x.g(strW, textStyleV2, textColor, androidx.compose.foundation.p.k(qVarO2, false, null, null, null, function1, 15), 0, new androidx.compose.ui.text.style.j(i9), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
                    i0Var = i0Var;
                }
                i0Var.s(z4);
                i0Var.s(true);
            } else {
                i0Var.c0();
                qVar3 = qVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new q1(arrayList, function0, function1, qVar3, i2, i3, 3);
            }
        }
        i7 |= 3072;
        qVar2 = qVar;
        if ((i7 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (i0Var.Z(i7 & 1, z)) {
            nVar = androidx.compose.ui.n.b;
            if (i8 != 0) {
                qVar3 = nVar;
            } else {
                qVar3 = qVar2;
            }
            int size2 = arrayList.size();
            if (arrayList.isEmpty()) {
                i4 = 0;
            } else {
                it = arrayList.iterator();
                i4 = 0;
                while (it.hasNext()) {
                    if (!((in.swiggy.android.compose.instamart.print.composable.v) it.next()).b) {
                    }
                }
            }
            i5 = size2 - i4;
            if (i4 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            androidx.compose.ui.q qVarE2 = n2.e(qVar3, 1.0f);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarE2);
            androidx.compose.ui.node.g.N0.getClass();
            function2 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function2);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, androidx.compose.ui.node.f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM2, androidx.compose.ui.node.f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode2), androidx.compose.ui.node.f.f7800j);
            androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD2, androidx.compose.ui.node.f.f7794d);
            com.facebook.internal.x.g(in.swiggy.android.widget.instamart.grid.di.a.z(in.swiggy.android.print.v.document_status_title_format, new Object[]{Integer.valueOf(i4), Integer.valueOf(size2), in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.document_capitalized, i0Var, size2)}, i0Var), TextStyleV2.HEADER2_NEUTRAL_BOLD, TextColor.TEXT_COLOR_HIGH_EMPHASIS, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 8.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8), 0, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, i0Var, 432, 0, 8144);
            androidx.compose.ui.q qVarI2 = n2.i(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((Configuration) i0Var.k(AndroidCompositionLocals_androidKt.f7932a)).screenHeightDp * 0.45f, 1, androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 24.0f, 12.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8));
            zI = i0Var.i(arrayList);
            objU = i0Var.U();
            if (zI) {
                i6 = 3;
                objU = new androidx.compose.foundation.pager.x(i6, arrayList);
                i0Var.t0(objU);
            } else {
                i6 = 3;
                objU = new androidx.compose.foundation.pager.x(i6, arrayList);
                i0Var.t0(objU);
            }
            int i10 = i6;
            androidx.compose.foundation.lazy.s.a(qVarI2, null, null, null, null, null, false, null, (Function1) objU, i0Var, 0, 510);
            i0Var = i0Var;
            androidx.compose.ui.q qVarO3 = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 24.0f, 24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            in.swiggy.android.dls.compose.superbutton.o oVar2 = new in.swiggy.android.dls.compose.superbutton.o(null);
            if (z2) {
                i0Var.j0(2146972220);
                strA = in.swiggy.android.widget.instamart.grid.di.a.w(in.swiggy.android.print.u.reupload_unsuccessful_documents, i0Var, i5);
                z3 = false;
                i0Var.s(false);
            } else {
                z3 = false;
                i0Var.j0(2147092190);
                strA = in.swiggy.android.widget.instamart.grid.di.a.A(i0Var, in.swiggy.android.print.v.continue_to_print);
                i0Var.s(false);
            }
            String str2 = strA;
            if (z2) {
                function3 = function1;
            } else {
                function3 = function0;
            }
            in.swiggy.android.instamart_widgets.di.b.i(new in.swiggy.android.dls.compose.superbutton.y(oVar2, in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, in.swiggy.android.dls.compose.superbutton.e.f44492a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str2, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, function3, 1536), qVarO3, null, null, null, null, i0Var, 0, 60);
            if (z2) {
                z4 = z3;
                i0Var.j0(2141819152);
            } else {
                z4 = z3;
                i0Var.j0(2141819152);
            }
            i0Var.s(z4);
            i0Var.s(true);
        } else {
            i0Var.c0();
            qVar3 = qVar2;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new q1(arrayList, function0, function1, qVar3, i2, i3, 3);
        }
    }

    public static final void j(in.swiggy.android.compose.instamart.print.composable.v vVar, boolean z, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        String str;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1715214234);
        int i4 = i2 | (i0Var.g(vVar) ? 4 : 2) | (i0Var.h(z) ? 32 : 16);
        if (i0Var.Z(i4 & 1, (i4 & 19) != 18)) {
            androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarO = androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), 16.0f, 12.0f, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarO);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function0 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            Function2 function2 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, a0VarA, function2);
            Function2 function3 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function3);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function4 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function4);
            Function1 function1 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function1);
            Function2 function5 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD, function5);
            i2 i2VarA = g2.a(androidx.compose.foundation.layout.k.f3586a, androidx.compose.ui.b.f6888k, i0Var, 48);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, nVar);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, i2VarA, function2);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function3);
            androidx.activity.a.u(iHashCode2, i0Var, function4, i0Var, function1);
            androidx.compose.runtime.j.r(i0Var, qVarD2, function5);
            k1.b(com.google.android.play.core.appupdate.b.A0(vVar.b ? in.swiggy.android.apputils.u.green_tick_circular : in.swiggy.android.print.r.ic_error_circle, i0Var, 0), null, n2.o(nVar, 16.0f), androidx.compose.ui.graphics.a0.f7015k, i0Var, 3512, 0);
            com.facebook.internal.x.g(vVar.f33585a, TextStyleV2.BODY1_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_HIGHEST_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), 1, null, 2, false, null, false, null, null, null, i0Var, 1600944, 0, 8096);
            i0Var = i0Var;
            i0Var.s(true);
            if (vVar.b || (str = vVar.f33586c) == null || str.length() == 0) {
                i3 = 217375942;
                i0Var.j0(217375942);
            } else {
                i0Var.j0(224750098);
                i3 = 217375942;
                com.facebook.internal.x.g(vVar.f33586c, TextStyleV2.OVERLINE_NEUTRAL_REGULAR, TextColor.TEXT_COLOR_MED_EMPHASIS, androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 4.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 0, null, 0, false, null, false, null, null, null, i0Var, 3504, 0, 8176);
                i0Var = i0Var;
            }
            i0Var.s(false);
            if (z) {
                i0Var.j0(225049899);
                androidx.compose.ui.q qVarG = n2.g(androidx.compose.foundation.layout.k.o(n2.e(nVar, 1.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13), 1.0f);
                i0Var.j0(468356887);
                androidx.compose.foundation.layout.r.a(androidx.compose.foundation.p.d(qVarG, com.swiggy.gandalf.widgets.v2.h.f(i0Var, false, (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b), 0.12f, 14), androidx.compose.ui.graphics.i0.b), i0Var, 0);
            } else {
                i0Var.j0(i3);
            }
            i0Var.s(false);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.accounts.components.ui.activeOrder.a(i2, z, vVar, 3);
        }
    }

    public static final void k(in.swiggy.android.feature.userConsent.ui.c cVar, final Function0 function0, Function1 function1, final Function1 function2, Function0 function3, Function0 function4, final Function1 function5, androidx.compose.runtime.m mVar, int i2) {
        Function1 function6;
        androidx.compose.ui.n nVar;
        boolean z;
        boolean z2;
        cVar.getClass();
        in.swiggy.android.feature.userConsent.ui.a aVar = cVar.f50547d;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1718103804);
        int i3 = i2 | (i0Var.g(cVar) ? 4 : 2) | (i0Var.i(function0) ? 32 : 16) | (i0Var.i(function1) ? 256 : 128) | (i0Var.i(function2) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var.i(function3) ? 16384 : 8192) | (i0Var.i(function4) ? 131072 : Streams.DEFAULT_BUFFER_SIZE) | (i0Var.i(function5) ? 1048576 : 524288);
        if (i0Var.Z(i3 & 1, (599187 & i3) != 599186)) {
            String str = cVar.f50545a;
            String str2 = cVar.b;
            androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
            androidx.compose.ui.q qVarW = n2.w(n2.e(nVar2, 1.0f), null, 3);
            i0Var.j0(468356887);
            in.swiggy.android.dls.compose.theme.w wVar = (in.swiggy.android.dls.compose.theme.w) i0Var.k(in.swiggy.android.dls.compose.theme.i0.b);
            i0Var.s(false);
            long jI = wVar.I();
            u0 u0Var = androidx.compose.ui.graphics.i0.b;
            androidx.compose.ui.q qVarD = androidx.compose.foundation.p.d(qVarW, jI, u0Var);
            z0 z0VarD = androidx.compose.foundation.layout.r.d(androidx.compose.ui.b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM = i0Var.m();
            androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(i0Var, qVarD);
            androidx.compose.ui.node.g.N0.getClass();
            Function0 function7 = androidx.compose.ui.node.f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            Function2 function8 = androidx.compose.ui.node.f.f7797g;
            androidx.compose.runtime.j.r(i0Var, z0VarD, function8);
            Function2 function9 = androidx.compose.ui.node.f.f7796f;
            androidx.compose.runtime.j.r(i0Var, kVarM, function9);
            Integer numValueOf = Integer.valueOf(iHashCode);
            Function2 function10 = androidx.compose.ui.node.f.f7800j;
            androidx.compose.runtime.j.r(i0Var, numValueOf, function10);
            Function1 function11 = androidx.compose.ui.node.f.f7801k;
            androidx.compose.runtime.j.q(i0Var, function11);
            Function2 function12 = androidx.compose.ui.node.f.f7794d;
            androidx.compose.runtime.j.r(i0Var, qVarD2, function12);
            Boolean boolValueOf = aVar != null ? Boolean.valueOf(aVar.f50543a) : null;
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.e(boolValueOf, bool)) {
                i0Var.j0(-1962017453);
                boolean zE = Intrinsics.e(aVar != null ? Boolean.valueOf(aVar.b) : null, bool);
                w0 w0Var = androidx.compose.runtime.l.f6605a;
                if (zE) {
                    i0Var.j0(-1961975975);
                    int i4 = i3 & 112;
                    int i5 = i3 & 3670016;
                    boolean z3 = ((i3 & 7168) == 2048) | (i4 == 32) | (i5 == 1048576);
                    Object objU = i0Var.U();
                    if (z3 || objU == w0Var) {
                        final int i6 = 1;
                        objU = new Function0() { // from class: in.swiggy.android.feature.userConsent.ui.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i7 = i6;
                                Function1 function13 = function5;
                                Function0 function14 = function0;
                                Function1 function15 = function2;
                                switch (i7) {
                                    case 0:
                                        function15.invoke(Boolean.FALSE);
                                        function14.invoke();
                                        function13.invoke(new b(PopUpType.STOP_SHARING, EventType.CLICK_YES));
                                        break;
                                    default:
                                        function15.invoke(Boolean.TRUE);
                                        function14.invoke();
                                        function13.invoke(new b(PopUpType.START_SHARING, EventType.CLICK_YES));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU);
                    }
                    Function0 function13 = (Function0) objU;
                    boolean z4 = (i4 == 32) | (i5 == 1048576);
                    Object objU2 = i0Var.U();
                    if (z4 || objU2 == w0Var) {
                        objU2 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function5, 6);
                        i0Var.t0(objU2);
                    }
                    Function0 function14 = (Function0) objU2;
                    boolean z5 = (i4 == 32) | (i5 == 1048576);
                    Object objU3 = i0Var.U();
                    if (z5 || objU3 == w0Var) {
                        objU3 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function5, 7);
                        i0Var.t0(objU3);
                    }
                    Function0 function15 = (Function0) objU3;
                    boolean z6 = i5 == 1048576;
                    Object objU4 = i0Var.U();
                    if (z6 || objU4 == w0Var) {
                        objU4 = new in.swiggy.address.formV2.ui.common.d(23, function5);
                        i0Var.t0(objU4);
                    }
                    Function0 function16 = (Function0) objU4;
                    nVar = nVar2;
                    function6 = function11;
                    g(str, str2, function13, function14, function15, function16, i0Var, 0);
                    z = false;
                    i0Var.s(false);
                } else {
                    function6 = function11;
                    nVar = nVar2;
                    i0Var.j0(-1960911652);
                    int i7 = i3 & 112;
                    int i8 = i3 & 3670016;
                    boolean z7 = ((i3 & 7168) == 2048) | (i7 == 32) | (i8 == 1048576);
                    Object objU5 = i0Var.U();
                    if (z7 || objU5 == w0Var) {
                        final int i9 = 0;
                        objU5 = new Function0() { // from class: in.swiggy.android.feature.userConsent.ui.d
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                int i10 = i9;
                                Function1 function17 = function5;
                                Function0 function18 = function0;
                                Function1 function19 = function2;
                                switch (i10) {
                                    case 0:
                                        function19.invoke(Boolean.FALSE);
                                        function18.invoke();
                                        function17.invoke(new b(PopUpType.STOP_SHARING, EventType.CLICK_YES));
                                        break;
                                    default:
                                        function19.invoke(Boolean.TRUE);
                                        function18.invoke();
                                        function17.invoke(new b(PopUpType.START_SHARING, EventType.CLICK_YES));
                                        break;
                                }
                                return Unit.f87273a;
                            }
                        };
                        i0Var.t0(objU5);
                    }
                    Function0 function17 = (Function0) objU5;
                    boolean z8 = (i8 == 1048576) | (i7 == 32);
                    Object objU6 = i0Var.U();
                    if (z8 || objU6 == w0Var) {
                        objU6 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function5, 4);
                        i0Var.t0(objU6);
                    }
                    Function0 function18 = (Function0) objU6;
                    boolean z9 = (i7 == 32) | (i8 == 1048576);
                    Object objU7 = i0Var.U();
                    if (z9 || objU7 == w0Var) {
                        objU7 = new in.swiggy.address.formV2.ui.buildingPhoto.o(function0, function5, 5);
                        i0Var.t0(objU7);
                    }
                    Function0 function19 = (Function0) objU7;
                    boolean z10 = i8 == 1048576;
                    Object objU8 = i0Var.U();
                    if (z10 || objU8 == w0Var) {
                        objU8 = new in.swiggy.address.formV2.ui.common.d(22, function5);
                        i0Var.t0(objU8);
                    }
                    h(str, str2, function17, function18, function19, (Function0) objU8, i0Var, 0);
                    z = false;
                    i0Var.s(false);
                }
            } else {
                function6 = function11;
                nVar = nVar2;
                z = false;
                i0Var.j0(-1964916604);
            }
            i0Var.s(z);
            androidx.compose.ui.q qVarA = androidx.compose.foundation.layout.w.f3660a.a(n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.ui.b.f6885h);
            androidx.compose.foundation.layout.a0 a0VarA = z.a(new androidx.compose.foundation.layout.h(-85.0f, true, new c0(z)), androidx.compose.ui.b.n, i0Var, 54);
            int iHashCode2 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM2 = i0Var.m();
            androidx.compose.ui.q qVarD3 = androidx.compose.ui.j.d(i0Var, qVarA);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA, r22);
            androidx.compose.runtime.j.r(i0Var, kVarM2, function9);
            Function1 function20 = function6;
            androidx.activity.a.u(iHashCode2, i0Var, function10, i0Var, function20);
            androidx.compose.runtime.j.r(i0Var, qVarD3, function12);
            androidx.compose.ui.q qVarG = f2.g(androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.w(n2.e(nVar, 1.0f), null, 3), androidx.compose.foundation.shape.g.d(24.0f, 24.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12)), androidx.compose.ui.graphics.a0.f7009e, u0Var), f2.f(i0Var), true);
            androidx.compose.foundation.layout.a0 a0VarA2 = z.a(androidx.compose.foundation.layout.k.f3588d, androidx.compose.ui.b.f6890m, i0Var, 6);
            int iHashCode3 = Long.hashCode(i0Var.T);
            androidx.compose.runtime.internal.k kVarM3 = i0Var.m();
            androidx.compose.ui.q qVarD4 = androidx.compose.ui.j.d(i0Var, qVarG);
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function7);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, a0VarA2, function8);
            androidx.compose.runtime.j.r(i0Var, kVarM3, function9);
            androidx.activity.a.u(iHashCode3, i0Var, function10, i0Var, function20);
            androidx.compose.runtime.j.r(i0Var, qVarD4, function12);
            if (cVar.f50548e) {
                i0Var.j0(2116135401);
                com.payu.otpparser.d.v(i0Var, 0);
                i0Var.s(false);
                z2 = true;
            } else {
                i0Var.j0(2116220217);
                int i10 = (i3 & 14) | ((i3 >> 3) & 112);
                int i11 = i3 >> 6;
                z2 = true;
                f(cVar, function1, function3, function4, i0Var, i10 | (i11 & 896) | (i11 & 7168));
                i0Var.s(false);
            }
            a1.x(i0Var, z2, z2, z2);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new com.swiggy.android.dw.renderer.compose.view.j(cVar, function0, function1, function2, function3, function4, function5, i2, 4);
        }
    }

    public static String l() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String methodName = stackTrace[2].getMethodName();
        String className = stackTrace[2].getClassName();
        int lineNumber = stackTrace[2].getLineNumber();
        return className.substring(className.lastIndexOf(46) + 1) + ComposeSessionReplayConstants.Formats.COLON_SPACE + methodName + "() [" + lineNumber + "] - ";
    }

    public static void m(Serializable serializable) {
        LogInstrumentation.e("checkRoot", l().concat(String.valueOf(serializable)));
        LogInstrumentation.e("QLog", l().concat(String.valueOf(serializable)));
    }

    public static final ExtractedText n(androidx.compose.ui.text.input.y yVar) {
        ExtractedText extractedText = new ExtractedText();
        String str = yVar.f8540a.b;
        extractedText.text = str;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = str.length();
        extractedText.partialStartOffset = -1;
        long j2 = yVar.b;
        extractedText.selectionStart = androidx.compose.ui.text.a1.f(j2);
        extractedText.selectionEnd = androidx.compose.ui.text.a1.e(j2);
        extractedText.flags = !StringsKt.L(yVar.f8540a.b, '\n') ? 1 : 0;
        return extractedText;
    }

    public static List o(PackageManager packageManager) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("upi://pay")), 0) : null;
            if (listQueryIntentActivities == null) {
                listQueryIntentActivities = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = listQueryIntentActivities.iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = ((ResolveInfo) it.next()).activityInfo;
                String str = activityInfo != null ? activityInfo.packageName : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            failure = CollectionsKt.E0(CollectionsKt.H0(arrayList));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = EmptyList.f87280a;
        kotlin.k kVar3 = Result.b;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return (List) failure;
    }

    public static final String p(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static final void q(int i2, int i3) {
        if (i3 > i2) {
            return;
        }
        kotlinx.io.a.q(p(Integer.valueOf(i2), Integer.valueOf(i3)));
    }

    public static final void r(long j2, long j3) {
        if (j3 > j2) {
            return;
        }
        kotlinx.io.a.q(p(Long.valueOf(j2), Long.valueOf(j3)));
    }

    public static String s(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\f') {
                sb.append("\\f");
            } else if (cCharAt == '\r') {
                sb.append("\\r");
            } else if (cCharAt == '\"') {
                sb.append("\\\"");
            } else if (cCharAt != '\\') {
                switch (cCharAt) {
                    case '\b':
                        sb.append("\\b");
                        break;
                    case '\t':
                        sb.append("\\t");
                        break;
                    case '\n':
                        sb.append("\\n");
                        break;
                    default:
                        if ((cCharAt < 0 || cCharAt > 31) && ((cCharAt < 127 || cCharAt > 159) && (cCharAt < 8192 || cCharAt > 8447))) {
                            sb.append(cCharAt);
                        } else {
                            String hexString = Integer.toHexString(cCharAt);
                            sb.append("\\u");
                            for (int i3 = 0; i3 < 4 - hexString.length(); i3++) {
                                sb.append('0');
                            }
                            sb.append(hexString.toUpperCase());
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static final int t(int i2) {
        return 31 - Integer.numberOfLeadingZeros(i2);
    }

    public static final Object u(String str, Collection collection) {
        Object next;
        collection.getClass();
        Iterator it = collection.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.collections.x.u(((in.swiggy.android.dash.utils.a) next).b, str));
        in.swiggy.android.dash.utils.a aVar = (in.swiggy.android.dash.utils.a) next;
        if (aVar != null) {
            return aVar.f41341a;
        }
        return null;
    }

    public static int v(ThemeType themeType) {
        int i2 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i2 == 1) {
            return in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        }
        if (i2 != 2) {
            return i2 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        }
        return in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
    }

    public static ThemeType w(ThemeInfo themeInfo) {
        in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType = themeInfo != null ? themeInfo.getThemeType() : null;
        int i2 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.f45339a[themeType.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? ThemeType.DEFAULT : ThemeType.DARK;
        }
        return ThemeType.LIGHT;
    }

    public static final int x(androidx.navigation.r rVar) {
        return System.identityHashCode(rVar);
    }

    public static final int y(float f2, int i2, int i3) {
        float fC = kotlin.ranges.r.c(f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        return Color.argb(kotlin.math.c.b(((Color.alpha(i3) - Color.alpha(i2)) * fC) + Color.alpha(i2)), kotlin.math.c.b(((Color.red(i3) - Color.red(i2)) * fC) + Color.red(i2)), kotlin.math.c.b(((Color.green(i3) - Color.green(i2)) * fC) + Color.green(i2)), kotlin.math.c.b(((Color.blue(i3) - Color.blue(i2)) * fC) + Color.blue(i2)));
    }

    public static boolean z(int i2) {
        int type = Character.getType(i2);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }
}

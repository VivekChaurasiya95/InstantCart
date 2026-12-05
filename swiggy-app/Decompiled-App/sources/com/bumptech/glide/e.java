package com.bumptech.glide;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import androidx.appcompat.widget.k2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.w1;
import androidx.compose.ui.node.x1;
import androidx.core.view.d2;
import androidx.work.impl.model.z;
import androidx.work.r;
import com.bumptech.glide.e;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.moengage.core.internal.model.initialisation.OperationBlocker;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.util.Streams;
import defpackage.w;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.theme.ThemeType;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile in.swiggy.android.analytics.newrelic.a f15018a;

    public static final boolean A(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            failure = Boolean.valueOf(Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.DINEOUT.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static final boolean B(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(Intrinsics.e(Uri.parse(str).getHost(), "events_home"));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static boolean D(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }

    public static final boolean E(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            failure = Boolean.valueOf(Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.GIFTING.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static final boolean F(String str) {
        str.getClass();
        try {
            Uri uri = Uri.parse(str);
            return Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue());
        } catch (Exception unused) {
        }
    }

    public static final boolean G(t tVar) {
        tVar.getClass();
        return w(tVar).b;
    }

    public static final boolean H(String str) {
        Object failure;
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            failure = Boolean.valueOf(Intrinsics.e(uri.getQueryParameter("screen_type"), DiscoveryType.LANDING.getValue()) && Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.EVENTS.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static final boolean I(String str) {
        str.getClass();
        try {
            kotlin.k kVar = Result.b;
            Uri uri = Uri.parse(str);
            String authority = uri.getAuthority();
            boolean zE = Intrinsics.e(uri.getQueryParameter("layout_type"), LayoutType.EVENTS.getValue());
            if (Intrinsics.e(uri.getHost(), "discovery") && zE) {
                return true;
            }
            return Intrinsics.e(authority, "events_home");
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
            return Boolean.FALSE.booleanValue();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024 A[Catch: Exception -> 0x0032, TRY_LEAVE, TryCatch #0 {Exception -> 0x0032, blocks: (B:8:0x000f, B:10:0x0024), top: B:19:0x000f }] */
    public static final boolean J(String str, String str2) {
        in.swiggy.android.screenshotcapture.kit.t tVar;
        if (str != null && str.equalsIgnoreCase("true")) {
            return false;
        }
        if (str2 != null) {
            try {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                tVar = (in.swiggy.android.screenshotcapture.kit.t) aVar.b(str2, in.swiggy.android.screenshotcapture.kit.t.Companion.serializer());
                if (tVar == null) {
                    tVar = new in.swiggy.android.screenshotcapture.kit.t();
                }
            } catch (Exception unused) {
                return false;
            }
        } else {
            tVar = new in.swiggy.android.screenshotcapture.kit.t();
        }
        return tVar.f63376a && tVar.b > 0;
    }

    public static final boolean K(t tVar) {
        tVar.getClass();
        return w(tVar).b(OperationBlocker.SDK_DISABLED);
    }

    public static final boolean L(t tVar) {
        tVar.getClass();
        return K(tVar) && w(tVar).b(OperationBlocker.USER_STATE_CONTEXT_INVALID);
    }

    public static String M(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            com.google.gson.internal.c.t("Invalid input received");
            return null;
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i2 = 0; i2 < str.length(); i2++) {
            sb.append(str.charAt(i2));
            if (str2.length() > i2) {
                sb.append(str2.charAt(i2));
            }
        }
        return sb.toString();
    }

    public static int N(int i2) {
        int i3 = i2 % Streams.DEFAULT_BUFFER_SIZE;
        return i3 >= 0 ? i3 : i3 + Streams.DEFAULT_BUFFER_SIZE;
    }

    public static final BusinessLine O(in.swiggy.android.deeplink.interfaces.b bVar, String str) {
        bVar.getClass();
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        String strE = ((in.swiggy.android.deeplinks.a) bVar).e(str);
        if (com.facebook.appevents.cloudbridge.c.C(str)) {
            return BusinessLine.Food;
        }
        if (F(strE)) {
            return BusinessLine.Instamart;
        }
        if (A(strE)) {
            return BusinessLine.Dineout;
        }
        if (I(strE) || H(strE)) {
            return BusinessLine.Events;
        }
        if (E(strE)) {
            return BusinessLine.Gifting;
        }
        return null;
    }

    public static final void R(NormalButton normalButton, in.swiggy.android.dls.button.a aVar) {
        normalButton.getClass();
        normalButton.setBorder(aVar);
    }

    public static final void S(NormalButton normalButton, ThemeType themeType) {
        normalButton.getClass();
        themeType.getClass();
        normalButton.f(themeType);
    }

    public static final void T(Function1 function1, kotlin.coroutines.d dVar) throws Throwable {
        try {
            kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.a(function1, dVar));
            kotlin.k kVar = Result.b;
            kotlinx.coroutines.internal.f.d(Unit.f87273a, dVarC);
        } catch (Throwable th) {
            i(th, dVar);
            throw null;
        }
    }

    public static final void U(Function2 function2, Object obj, kotlin.coroutines.d dVar) {
        try {
            kotlin.coroutines.d dVarC = kotlin.coroutines.intrinsics.a.c(kotlin.coroutines.intrinsics.a.b(function2, obj, dVar));
            kotlin.k kVar = Result.b;
            kotlinx.coroutines.internal.f.d(Unit.f87273a, dVarC);
        } catch (Throwable th) {
            i(th, dVar);
            throw null;
        }
    }

    public static byte[] V(androidx.work.g gVar) {
        gVar.getClass();
        HashMap map = gVar.f12390a;
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeShort(-21521);
                dataOutputStream.writeShort(1);
                dataOutputStream.writeInt(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    W(dataOutputStream, (String) entry.getKey(), entry.getValue());
                }
                dataOutputStream.flush();
                if (dataOutputStream.size() > 10240) {
                    throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                dataOutputStream.close();
                byteArray.getClass();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(dataOutputStream, th);
                    throw th2;
                }
            }
        } catch (IOException e2) {
            r.e().d(androidx.work.h.f12393a, "Error in Data#toByteArray: ", e2);
            return new byte[0];
        }
    }

    public static final void W(DataOutputStream dataOutputStream, String str, Object obj) throws IOException {
        int i2;
        if (obj == null) {
            dataOutputStream.writeByte(0);
        } else if (obj instanceof Boolean) {
            dataOutputStream.writeByte(1);
            dataOutputStream.writeBoolean(((Boolean) obj).booleanValue());
        } else if (obj instanceof Byte) {
            dataOutputStream.writeByte(2);
            dataOutputStream.writeByte(((Number) obj).byteValue());
        } else if (obj instanceof Integer) {
            dataOutputStream.writeByte(3);
            dataOutputStream.writeInt(((Number) obj).intValue());
        } else if (obj instanceof Long) {
            dataOutputStream.writeByte(4);
            dataOutputStream.writeLong(((Number) obj).longValue());
        } else if (obj instanceof Float) {
            dataOutputStream.writeByte(5);
            dataOutputStream.writeFloat(((Number) obj).floatValue());
        } else if (obj instanceof Double) {
            dataOutputStream.writeByte(6);
            dataOutputStream.writeDouble(((Number) obj).doubleValue());
        } else if (obj instanceof String) {
            dataOutputStream.writeByte(7);
            dataOutputStream.writeUTF((String) obj);
        } else {
            if (!(obj instanceof Object[])) {
                d2.q(q.a(obj.getClass()).f(), "Unsupported value type ");
                return;
            }
            Object[] objArr = (Object[]) obj;
            kotlin.jvm.internal.f fVarA = q.a(objArr.getClass());
            if (fVarA.equals(q.a(Boolean[].class))) {
                i2 = 8;
            } else if (fVarA.equals(q.a(Byte[].class))) {
                i2 = 9;
            } else if (fVarA.equals(q.a(Integer[].class))) {
                i2 = 10;
            } else if (fVarA.equals(q.a(Long[].class))) {
                i2 = 11;
            } else if (fVarA.equals(q.a(Float[].class))) {
                i2 = 12;
            } else if (fVarA.equals(q.a(Double[].class))) {
                i2 = 13;
            } else {
                if (!fVarA.equals(q.a(String[].class))) {
                    d2.q(q.a(objArr.getClass()).e(), "Unsupported value type ");
                    return;
                }
                i2 = 14;
            }
            dataOutputStream.writeByte(i2);
            dataOutputStream.writeInt(objArr.length);
            for (Object obj2 : objArr) {
                if (i2 == 8) {
                    Boolean bool = obj2 instanceof Boolean ? (Boolean) obj2 : null;
                    dataOutputStream.writeBoolean(bool != null ? bool.booleanValue() : false);
                } else if (i2 == 9) {
                    Byte b = obj2 instanceof Byte ? (Byte) obj2 : null;
                    dataOutputStream.writeByte(b != null ? b.byteValue() : (byte) 0);
                } else if (i2 == 10) {
                    Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
                    dataOutputStream.writeInt(num != null ? num.intValue() : 0);
                } else if (i2 == 11) {
                    Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
                    dataOutputStream.writeLong(l2 != null ? l2.longValue() : 0L);
                } else if (i2 == 12) {
                    Float f2 = obj2 instanceof Float ? (Float) obj2 : null;
                    dataOutputStream.writeFloat(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else if (i2 == 13) {
                    Double d2 = obj2 instanceof Double ? (Double) obj2 : null;
                    dataOutputStream.writeDouble(d2 != null ? d2.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                } else if (i2 == 14) {
                    String str2 = obj2 instanceof String ? (String) obj2 : null;
                    if (str2 == null) {
                        str2 = "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d";
                    }
                    dataOutputStream.writeUTF(str2);
                }
            }
        }
        dataOutputStream.writeUTF(str);
    }

    public static final androidx.compose.ui.unit.f a(Context context) {
        float f2 = context.getResources().getConfiguration().fontScale;
        float f3 = context.getResources().getDisplayMetrics().density;
        androidx.compose.ui.unit.fontscaling.a aVarA = androidx.compose.ui.unit.fontscaling.b.a(f2);
        if (aVarA == null) {
            aVarA = new androidx.compose.ui.unit.n(f2);
        }
        return new androidx.compose.ui.unit.f(f3, f2, aVarA);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009e  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void b(final in.swiggy.android.dls.compose.inputfield.model.q qVar, final androidx.compose.ui.q qVar2, final Function1 function1, final Function1 function2, androidx.compose.ui.focus.r rVar, final h1 h1Var, boolean z, androidx.compose.runtime.m mVar, final int i2, final int i3) {
        androidx.compose.ui.focus.r rVar2;
        int i4;
        androidx.compose.ui.focus.r rVar3;
        i0 i0Var;
        final boolean z2;
        final androidx.compose.ui.focus.r rVar4;
        Object objU;
        y1 y1VarW;
        int i5;
        qVar.getClass();
        qVar2.getClass();
        function1.getClass();
        function2.getClass();
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(18433584);
        int i6 = (i0Var2.g(qVar) ? 4 : 2) | i2 | (i0Var2.g(qVar2) ? 32 : 16) | (i0Var2.i(function1) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i6 |= i0Var2.i(function2) ? Barcode.FORMAT_PDF417 : 1024;
        }
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                rVar2 = rVar;
                i6 |= i0Var2.g(rVar2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if (i0Var2.g(h1Var)) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i6 |= i5;
            }
            i4 = i6 | 14155776;
            if ((4793491 & i4) == 4793490 || !i0Var2.I()) {
                if (i7 != 0) {
                    i0Var2.j0(1849434622);
                    objU = i0Var2.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = w.d(i0Var2);
                    }
                    i0Var2.s(false);
                    rVar3 = (androidx.compose.ui.focus.r) objU;
                } else {
                    rVar3 = rVar2;
                }
                i0Var = i0Var2;
                in.swiggy.android.dls.compose.inputfield.core.o.b(new in.swiggy.android.dls.compose.inputfield.model.o(qVar), qVar2, function1, function2, rVar3, h1Var, null, null, i0Var, (i4 & 524272) | 905969664);
                z2 = true;
                rVar4 = rVar3;
            } else {
                i0Var2.c0();
                z2 = z;
                i0Var = i0Var2;
                rVar4 = rVar2;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.inputfield.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        e.b(qVar, qVar2, function1, function2, rVar4, h1Var, z2, (m) obj, j.t(i2 | 1), i3);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i6 |= 24576;
        rVar2 = rVar;
        if ((196608 & i2) == 0) {
            if (i0Var2.g(h1Var)) {
                i5 = 131072;
            } else {
                i5 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i6 |= i5;
        }
        i4 = i6 | 14155776;
        if ((4793491 & i4) == 4793490) {
            if (i7 != 0) {
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = w.d(i0Var2);
                }
                i0Var2.s(false);
                rVar3 = (androidx.compose.ui.focus.r) objU;
            } else {
                rVar3 = rVar2;
            }
            i0Var = i0Var2;
            in.swiggy.android.dls.compose.inputfield.core.o.b(new in.swiggy.android.dls.compose.inputfield.model.o(qVar), qVar2, function1, function2, rVar3, h1Var, null, null, i0Var, (i4 & 524272) | 905969664);
            z2 = true;
            rVar4 = rVar3;
        } else {
            if (i7 != 0) {
                i0Var2.j0(1849434622);
                objU = i0Var2.U();
                if (objU == androidx.compose.runtime.l.f6605a) {
                    objU = w.d(i0Var2);
                }
                i0Var2.s(false);
                rVar3 = (androidx.compose.ui.focus.r) objU;
            } else {
                rVar3 = rVar2;
            }
            i0Var = i0Var2;
            in.swiggy.android.dls.compose.inputfield.core.o.b(new in.swiggy.android.dls.compose.inputfield.model.o(qVar), qVar2, function1, function2, rVar3, h1Var, null, null, i0Var, (i4 & 524272) | 905969664);
            z2 = true;
            rVar4 = rVar3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: in.swiggy.android.dls.compose.inputfield.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e.b(qVar, qVar2, function1, function2, rVar4, h1Var, z2, (m) obj, j.t(i2 | 1), i3);
                    return Unit.f87273a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final androidx.compose.ui.semantics.t c(f0 f0Var, boolean z) {
        androidx.compose.ui.p pVar = (androidx.compose.ui.p) f0Var.G.f7783g;
        androidx.compose.ui.node.i iVar = null;
        if ((pVar.f7913d & 8) != 0) {
            loop0: while (pVar != null) {
                if ((pVar.f7912c & 8) == 0) {
                    if ((pVar.f7913d & 8) != 0) {
                        break;
                        break;
                    }
                    pVar = pVar.f7915f;
                } else {
                    androidx.compose.ui.p pVarC = pVar;
                    androidx.compose.runtime.collection.c cVar = null;
                    while (pVarC != null) {
                        if (pVarC instanceof x1) {
                            iVar = pVarC;
                            break loop0;
                        }
                        if ((pVarC.f7912c & 8) != 0 && (pVarC instanceof androidx.compose.ui.node.j)) {
                            int i2 = 0;
                            for (androidx.compose.ui.p pVar2 = ((androidx.compose.ui.node.j) pVarC).p; pVar2 != null; pVar2 = pVar2.f7915f) {
                                if ((pVar2.f7912c & 8) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        pVarC = pVar2;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                        }
                                        if (pVarC != null) {
                                            cVar.b(pVarC);
                                            pVarC = null;
                                        }
                                        cVar.b(pVar2);
                                    }
                                }
                            }
                            if (i2 == 1) {
                            }
                        }
                        pVarC = androidx.compose.ui.node.k.c(cVar);
                    }
                    if ((pVar.f7913d & 8) != 0) {
                        break;
                    }
                    pVar = pVar.f7915f;
                }
            }
        }
        iVar.getClass();
        androidx.compose.ui.p pVar3 = ((androidx.compose.ui.p) ((x1) iVar)).f7911a;
        androidx.compose.ui.semantics.n nVarX = f0Var.x();
        if (nVarX == null) {
            nVarX = new androidx.compose.ui.semantics.n();
        }
        return new androidx.compose.ui.semantics.t(pVar3, z, f0Var, nVarX);
    }

    public static final long d(float f2, float f3) {
        return (((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32);
    }

    public static final w1 e(kotlinx.serialization.json.b bVar, String str) {
        bVar.getClass();
        str.getClass();
        return new w1(str, bVar.f88605a);
    }

    public static void f(boolean z, String str) {
        if (z) {
            return;
        }
        com.google.gson.internal.c.t(str);
    }

    public static void g(Object obj) {
        h(obj, "Argument must not be null");
    }

    public static void h(Object obj, String str) {
        if (obj != null) {
            return;
        }
        com.google.gson.internal.c.s(str);
    }

    public static final void i(Throwable th, kotlin.coroutines.d dVar) throws Throwable {
        if (th instanceof DispatchException) {
            th = ((DispatchException) th).f87695a;
        }
        kotlin.k kVar = Result.b;
        dVar.resumeWith(kotlin.l.a(th));
        throw th;
    }

    public static androidx.work.g j(byte[] bArr) {
        bArr.getClass();
        if (bArr.length > 10240) {
            defpackage.e.f("Data cannot occupy more than 10240 bytes when serialized");
            return null;
        }
        if (bArr.length == 0) {
            return androidx.work.g.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            byte[] bArr2 = new byte[2];
            byteArrayInputStream.read(bArr2);
            int i2 = 0;
            boolean z = bArr2[0] == -84 && bArr2[1] == -19;
            byteArrayInputStream.reset();
            if (z) {
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    int i3 = objectInputStream.readInt();
                    while (i2 < i3) {
                        String utf = objectInputStream.readUTF();
                        utf.getClass();
                        linkedHashMap.put(utf, objectInputStream.readObject());
                        i2++;
                    }
                    objectInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(objectInputStream, th);
                        throw th2;
                    }
                }
            } else {
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                try {
                    short s = dataInputStream.readShort();
                    if (s == -21521) {
                        short s2 = dataInputStream.readShort();
                        if (s2 != 1) {
                            androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.i(s2, "Unsupported version number: "));
                        }
                    } else {
                        androidx.work.impl.model.p.g(androidx.camera.camera2.internal.l.i(s, "Magic number doesn't match: "));
                    }
                    int i4 = dataInputStream.readInt();
                    while (i2 < i4) {
                        Serializable serializableK = k(dataInputStream.readByte(), dataInputStream);
                        String utf2 = dataInputStream.readUTF();
                        utf2.getClass();
                        linkedHashMap.put(utf2, serializableK);
                        i2++;
                    }
                    dataInputStream.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        com.facebook.appevents.c.j(dataInputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (IOException e2) {
            r.e().d(androidx.work.h.f12393a, "Error in Data#fromByteArray: ", e2);
        } catch (ClassNotFoundException e3) {
            r.e().d(androidx.work.h.f12393a, "Error in Data#fromByteArray: ", e3);
        }
        return new androidx.work.g(linkedHashMap);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Serializable, java.lang.Double[]] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.Float[]] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.Long[]] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Serializable, java.lang.Integer[]] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Serializable, java.lang.Byte[]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Serializable, java.lang.Boolean[]] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Serializable, java.lang.String[]] */
    public static final Serializable k(byte b, DataInputStream dataInputStream) throws IOException {
        if (b == 0) {
            return null;
        }
        if (b == 1) {
            return Boolean.valueOf(dataInputStream.readBoolean());
        }
        if (b == 2) {
            return Byte.valueOf(dataInputStream.readByte());
        }
        if (b == 3) {
            return Integer.valueOf(dataInputStream.readInt());
        }
        if (b == 4) {
            return Long.valueOf(dataInputStream.readLong());
        }
        if (b == 5) {
            return Float.valueOf(dataInputStream.readFloat());
        }
        if (b == 6) {
            return Double.valueOf(dataInputStream.readDouble());
        }
        if (b == 7) {
            return dataInputStream.readUTF();
        }
        int i2 = 0;
        if (b == 8) {
            int i3 = dataInputStream.readInt();
            ?? r0 = new Boolean[i3];
            while (i2 < i3) {
                r0[i2] = Boolean.valueOf(dataInputStream.readBoolean());
                i2++;
            }
            return r0;
        }
        if (b == 9) {
            int i4 = dataInputStream.readInt();
            ?? r1 = new Byte[i4];
            while (i2 < i4) {
                r1[i2] = Byte.valueOf(dataInputStream.readByte());
                i2++;
            }
            return r1;
        }
        if (b == 10) {
            int i5 = dataInputStream.readInt();
            ?? r2 = new Integer[i5];
            while (i2 < i5) {
                r2[i2] = Integer.valueOf(dataInputStream.readInt());
                i2++;
            }
            return r2;
        }
        if (b == 11) {
            int i6 = dataInputStream.readInt();
            ?? r3 = new Long[i6];
            while (i2 < i6) {
                r3[i2] = Long.valueOf(dataInputStream.readLong());
                i2++;
            }
            return r3;
        }
        if (b == 12) {
            int i7 = dataInputStream.readInt();
            ?? r4 = new Float[i7];
            while (i2 < i7) {
                r4[i2] = Float.valueOf(dataInputStream.readFloat());
                i2++;
            }
            return r4;
        }
        if (b == 13) {
            int i8 = dataInputStream.readInt();
            ?? r5 = new Double[i8];
            while (i2 < i8) {
                r5[i2] = Double.valueOf(dataInputStream.readDouble());
                i2++;
            }
            return r5;
        }
        if (b != 14) {
            defpackage.e.f(androidx.camera.camera2.internal.l.i(b, "Unsupported type "));
            return null;
        }
        int i9 = dataInputStream.readInt();
        ?? r6 = new String[i9];
        while (i2 < i9) {
            String utf = dataInputStream.readUTF();
            if (Intrinsics.e(utf, "androidx.work.Data-95ed6082-b8e9-46e8-a73f-ff56f00f5d9d")) {
                utf = null;
            }
            r6[i2] = utf;
            i2++;
        }
        return r6;
    }

    public static final long l(long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f;
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static ColorStateList m(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListB;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListB = androidx.compose.ui.graphics.b.b(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListB;
    }

    public static ColorStateList n(Context context, z zVar, int i2) {
        int resourceId;
        ColorStateList colorStateListB;
        TypedArray typedArray = (TypedArray) zVar.f12685c;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListB = androidx.compose.ui.graphics.b.b(context, resourceId)) == null) ? zVar.o(i2) : colorStateListB;
    }

    public static final String o(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            return ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a();
        }
        return null;
    }

    public static int p(Context context, TypedArray typedArray, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i2, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i2, i3);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i3);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable q(Context context, int i2) {
        return k2.c().d(context, i2);
    }

    public static Drawable r(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableQ;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableQ = q(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableQ;
    }

    public static final double t(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        return ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
    }

    public static final double u(in.swiggy.koordinates.compass.core.b bVar) {
        bVar.getClass();
        return ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.b;
    }

    public static Object v(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return androidx.core.os.d.d(bundle, str, cls);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (cls.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static final com.moengage.core.internal.state.b w(t tVar) {
        tVar.getClass();
        return (com.moengage.core.internal.state.b) com.moengage.core.internal.state.b.f24565f.f(tVar.f24462a.f24344a, new com.moengage.analytics.internal.a(tVar, 11));
    }

    public static Serializable x(Bundle bundle, String str, Class cls) {
        if (Build.VERSION.SDK_INT >= 34) {
            return androidx.core.os.d.g(bundle, str, cls);
        }
        Serializable serializable = bundle.getSerializable(str);
        if (cls.isInstance(serializable)) {
            return serializable;
        }
        return null;
    }

    public static final in.swiggy.android.nux.feature.fraudDetection.d y(IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        String value = iFeatureFlags.getValue("virtual_environment_detection_config");
        if (value == null) {
            value = "{\"is_feature_enabled\": false, \"suspicious_libs_pattern\": [\"libva\", \"libsandbox\", \"libvirtual\", \"libhack\", \"waxmoon\", \"multiapp\", \"virtualapp\", \"parallel\", \"libsubstrate\", \"libxposed\", \"libepic\", \"libart_fake\", \"libandroid_runtime_fake\"]}";
        }
        try {
            if (StringsKt.T(value)) {
                return new in.swiggy.android.nux.feature.fraudDetection.d();
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            return (in.swiggy.android.nux.feature.fraudDetection.d) aVar.b(value, in.swiggy.android.nux.feature.fraudDetection.d.Companion.serializer());
        } catch (Exception unused) {
            return new in.swiggy.android.nux.feature.fraudDetection.d();
        }
    }

    public static final boolean z(t tVar) {
        tVar.getClass();
        return w(tVar).b(OperationBlocker.ACCOUNT_SUSPENDED);
    }

    public abstract boolean C();

    public abstract void P(boolean z);

    public abstract void Q(boolean z);

    public abstract TransformationMethod X(TransformationMethod transformationMethod);

    public abstract InputFilter[] s(InputFilter[] inputFilterArr);
}

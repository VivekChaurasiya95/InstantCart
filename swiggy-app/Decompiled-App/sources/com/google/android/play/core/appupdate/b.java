package com.google.android.play.core.appupdate;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import android.view.ViewParent;
import androidx.appcompat.app.v;
import androidx.collection.b0;
import androidx.compose.runtime.i0;
import androidx.compose.ui.autofill.s;
import androidx.compose.ui.graphics.colorspace.o;
import androidx.compose.ui.graphics.vector.k0;
import androidx.compose.ui.graphics.vector.m0;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.ResourceResolutionException;
import androidx.compose.ui.text.a1;
import androidx.compose.ui.text.input.y;
import androidx.compose.ui.text.r0;
import androidx.core.view.d2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.work.BackoffPolicy;
import androidx.work.impl.model.p;
import com.facebook.internal.x;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.e0;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import com.moengage.core.DataCenter;
import com.moengage.core.exceptions.InvalidEncryptionKeyException;
import com.moengage.core.exceptions.SdkNotInitializedException;
import com.moengage.core.internal.model.t;
import com.moengage.core.internal.n;
import com.moengage.core.internal.rest.RequestType;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.squareup.wire.internal.MathMethodsKt;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.dls.compose.theme.DlsTextV2RenderingMode;
import in.swiggy.android.dls.textview.SizeMultiplier;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.r;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.time.DurationUnit;
import kotlin.time.q;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.o1;
import okhttp3.HttpUrl;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONException;
import org.json.JSONObject;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Decoder, kotlinx.serialization.encoding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static v f22619a;
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f22620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static com.google.gson.internal.c f22621d;

    public static final androidx.compose.ui.graphics.painter.c A0(int i2, androidx.compose.runtime.m mVar, int i3) {
        TypedValue typedValue;
        boolean z;
        i0 i0Var = (i0) mVar;
        Context context = (Context) i0Var.k(AndroidCompositionLocals_androidKt.b);
        Resources resources = (Resources) i0Var.k(AndroidCompositionLocals_androidKt.f7933c);
        androidx.compose.ui.res.d dVar = (androidx.compose.ui.res.d) i0Var.k(AndroidCompositionLocals_androidKt.f7935e);
        synchronized (dVar) {
            typedValue = (TypedValue) dVar.f8185a.b(i2);
            z = true;
            if (typedValue == null) {
                typedValue = new TypedValue();
                resources.getValue(i2, typedValue, true);
                b0 b0Var = dVar.f8185a;
                int iD = b0Var.d(i2);
                Object[] objArr = b0Var.f2179c;
                Object obj = objArr[iD];
                b0Var.b[iD] = i2;
                objArr[iD] = typedValue;
            }
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence == null || !StringsKt.M(charSequence, ".xml")) {
            i0Var.j0(-1771643000);
            Resources.Theme theme = context.getTheme();
            boolean zG = i0Var.g(charSequence);
            if ((((i3 & 14) ^ 6) <= 4 || !i0Var.e(i2)) && (i3 & 6) != 4) {
                z = false;
            }
            boolean zG2 = zG | z | i0Var.g(theme);
            Object objU = i0Var.U();
            if (zG2 || objU == androidx.compose.runtime.l.f6605a) {
                try {
                    objU = com.payu.otpparser.d.P(i2, resources);
                    i0Var.t0(objU);
                } catch (Exception e2) {
                    throw new ResourceResolutionException("Error attempting to load resource: " + ((Object) charSequence), e2);
                }
            }
            androidx.compose.ui.graphics.painter.a aVar = new androidx.compose.ui.graphics.painter.a((androidx.compose.ui.graphics.i) objU);
            i0Var.s(false);
            return aVar;
        }
        i0Var.j0(-1771798434);
        Resources.Theme theme2 = context.getTheme();
        int i4 = typedValue.changingConfigurations;
        androidx.compose.ui.res.c cVar = (androidx.compose.ui.res.c) i0Var.k(AndroidCompositionLocals_androidKt.f7934d);
        androidx.compose.ui.res.b bVar = new androidx.compose.ui.res.b(theme2, i2);
        WeakReference weakReference = (WeakReference) cVar.f8184a.get(bVar);
        androidx.compose.ui.res.a aVarS = weakReference != null ? (androidx.compose.ui.res.a) weakReference.get() : null;
        if (aVarS == null) {
            XmlResourceParser xml = resources.getXml(i2);
            int next = xml.next();
            while (next != 2 && next != 1) {
                next = xml.next();
            }
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (!Intrinsics.e(xml.getName(), "vector")) {
                com.google.gson.internal.c.t("Only VectorDrawables and rasterized asset types are supported ex. PNG, JPG, WEBP");
                return null;
            }
            aVarS = u.S(theme2, resources, xml, i4);
            cVar.f8184a.put(bVar, new WeakReference(aVarS));
        }
        k0 k0VarF = m0.f(aVarS.f8182a, i0Var);
        i0Var.s(false);
        return k0VarF;
    }

    public static androidx.core.content.res.d B0(XmlResourceParser xmlResourceParser, Resources resources) throws Exception {
        int next;
        int i2;
        String str;
        TypedArray typedArray;
        Throwable th;
        do {
            next = xmlResourceParser.next();
            i2 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        androidx.core.content.res.d dVar = null;
        xmlResourceParser.require(2, null, ComposeSessionReplayConstants.CSS.FONT_FAMILY);
        if (!xmlResourceParser.getName().equals(ComposeSessionReplayConstants.CSS.FONT_FAMILY)) {
            H0(xmlResourceParser);
            return null;
        }
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.core.g.FontFamily);
        String string = typedArrayObtainAttributes.getString(androidx.core.g.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(androidx.core.g.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(androidx.core.g.FontFamily_fontProviderQuery);
        String string4 = typedArrayObtainAttributes.getString(androidx.core.g.FontFamily_fontProviderFallbackQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(androidx.core.g.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(androidx.core.g.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(androidx.core.g.FontFamily_fontProviderFetchTimeout, 500);
        String string5 = typedArrayObtainAttributes.getString(androidx.core.g.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlResourceParser.next() != 3) {
                if (xmlResourceParser.getEventType() == 2) {
                    if (xmlResourceParser.getName().equals("font")) {
                        TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.core.g.FontFamilyFont);
                        int i3 = typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(androidx.core.g.FontFamilyFont_fontWeight) ? androidx.core.g.FontFamilyFont_fontWeight : androidx.core.g.FontFamilyFont_android_fontWeight, r.ERROR_CODE_BAD_REQUEST);
                        boolean z = 1 == typedArrayObtainAttributes2.getInt(typedArrayObtainAttributes2.hasValue(androidx.core.g.FontFamilyFont_fontStyle) ? androidx.core.g.FontFamilyFont_fontStyle : androidx.core.g.FontFamilyFont_android_fontStyle, 0);
                        int i4 = typedArrayObtainAttributes2.hasValue(androidx.core.g.FontFamilyFont_ttcIndex) ? androidx.core.g.FontFamilyFont_ttcIndex : androidx.core.g.FontFamilyFont_android_ttcIndex;
                        String string6 = typedArrayObtainAttributes2.getString(typedArrayObtainAttributes2.hasValue(androidx.core.g.FontFamilyFont_fontVariationSettings) ? androidx.core.g.FontFamilyFont_fontVariationSettings : androidx.core.g.FontFamilyFont_android_fontVariationSettings);
                        int i5 = typedArrayObtainAttributes2.getInt(i4, 0);
                        int i6 = typedArrayObtainAttributes2.hasValue(androidx.core.g.FontFamilyFont_font) ? androidx.core.g.FontFamilyFont_font : androidx.core.g.FontFamilyFont_android_font;
                        int resourceId2 = typedArrayObtainAttributes2.getResourceId(i6, 0);
                        String string7 = typedArrayObtainAttributes2.getString(i6);
                        typedArrayObtainAttributes2.recycle();
                        while (xmlResourceParser.next() != 3) {
                            H0(xmlResourceParser);
                        }
                        arrayList.add(new androidx.core.content.res.f(i3, i5, resourceId2, string7, string6, z));
                    } else {
                        H0(xmlResourceParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new androidx.core.content.res.e((androidx.core.content.res.f[]) arrayList.toArray(new androidx.core.content.res.f[0]));
        }
        List listE0 = E0(resourceId, resources);
        ArrayList arrayList2 = new ArrayList();
        while (xmlResourceParser.next() != 3) {
            if (xmlResourceParser.getEventType() == i2) {
                if (xmlResourceParser.getName().equals("fallback")) {
                    TypedArray typedArrayObtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.core.g.FontFamilyProviderFallback);
                    try {
                        String string8 = typedArrayObtainAttributes3.getString(androidx.core.g.FontFamilyProviderFallback_fontProviderQuery);
                        String string9 = typedArrayObtainAttributes3.getString(androidx.core.g.FontFamilyProviderFallback_fontProviderSystemFontFamily);
                        String string10 = typedArrayObtainAttributes3.getString(androidx.core.g.FontFamilyProviderFallback_fontVariationSettings);
                        if (string8 == null) {
                            typedArray = typedArrayObtainAttributes3;
                            throw new XmlPullParserException("query attribute must be set in fallback element");
                        }
                        while (xmlResourceParser.next() != 3) {
                            try {
                                H0(xmlResourceParser);
                            } catch (Throwable th2) {
                                th = th2;
                                typedArray = typedArrayObtainAttributes3;
                            }
                        }
                        try {
                            typedArray = typedArrayObtainAttributes3;
                            str = string5;
                            try {
                                androidx.core.provider.d dVar2 = new androidx.core.provider.d(string, string2, string8, string9, string10, listE0);
                                androidx.activity.a.v(typedArray);
                                arrayList2.add(dVar2);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            typedArray = typedArrayObtainAttributes3;
                        }
                        th = th3;
                    } catch (Throwable th5) {
                        th = th5;
                        typedArray = typedArrayObtainAttributes3;
                    }
                    th = th;
                    if (typedArray == null) {
                        throw th;
                    }
                    try {
                        androidx.activity.a.v(typedArray);
                        throw th;
                    } catch (Throwable th6) {
                        th.addSuppressed(th6);
                        throw th;
                    }
                }
                str = string5;
                H0(xmlResourceParser);
                integer2 = integer2;
                string5 = str;
                dVar = dVar;
                i2 = 2;
            }
        }
        androidx.core.content.res.d dVar3 = dVar;
        int i7 = integer2;
        String str2 = string5;
        if (!arrayList2.isEmpty()) {
            return new androidx.core.content.res.g(arrayList2, integer, i7, str2);
        }
        if (string3 == null) {
            com.google.gson.internal.c.t("The provider font XML requires query attribute or fallback children.");
            return dVar3;
        }
        arrayList2.add(new androidx.core.provider.d(string, string2, string3, null, null, listE0));
        if (string4 != null) {
            arrayList2.add(new androidx.core.provider.d(string, string2, string4, null, null, listE0));
        }
        return new androidx.core.content.res.g(arrayList2, integer, i7, str2);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017a A[LOOP:5: B:102:0x0178->B:103:0x017a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0190  */
    /* JADX WARN: Code duplicated, block: B:108:0x019a  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b3 A[LOOP:7: B:112:0x01b1->B:113:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:142:0x023d  */
    /* JADX WARN: Code duplicated, block: B:144:0x0241  */
    /* JADX WARN: Code duplicated, block: B:146:0x0245  */
    /* JADX WARN: Code duplicated, block: B:148:0x0249  */
    /* JADX WARN: Code duplicated, block: B:149:0x024b  */
    /* JADX WARN: Code duplicated, block: B:150:0x024e  */
    /* JADX WARN: Code duplicated, block: B:151:0x0251  */
    /* JADX WARN: Code duplicated, block: B:152:0x0254  */
    /* JADX WARN: Code duplicated, block: B:154:0x0258  */
    /* JADX WARN: Code duplicated, block: B:155:0x025a  */
    /* JADX WARN: Code duplicated, block: B:162:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x026d  */
    /* JADX WARN: Code duplicated, block: B:166:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:167:0x027b  */
    /* JADX WARN: Code duplicated, block: B:169:0x028e  */
    /* JADX WARN: Code duplicated, block: B:200:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x02bc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0231 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0275 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0173 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01ac A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x009f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0130  */
    /* JADX WARN: Code duplicated, block: B:88:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:96:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x0161  */
    public static long C0(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        int i9;
        long j3;
        char cCharAt;
        DurationUnit durationUnit;
        long jH;
        int i10;
        int iMin;
        int i11;
        int i12;
        int i13;
        int iMin2;
        int i14;
        int i15;
        double d2;
        long jC;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        q qVar;
        int i16;
        char cCharAt6;
        int i17;
        if (str.length() == 0) {
            com.google.gson.internal.c.t("The string is empty");
            return 0L;
        }
        char cCharAt7 = str.charAt(0);
        int i18 = 1;
        char c2 = '-';
        char c3 = '+';
        if (cCharAt7 != '+') {
            i3 = cCharAt7 != '-' ? 0 : 1;
            i2 = i3;
        } else {
            i2 = 0;
            i3 = 1;
        }
        if (str.length() <= i3) {
            com.google.gson.internal.c.t("No components");
            return 0L;
        }
        if (str.charAt(i3) != 'P') {
            com.google.gson.internal.c.t("");
            return 0L;
        }
        int i19 = i3 + 1;
        if (i19 == str.length()) {
            com.google.gson.internal.c.t("");
            return 0L;
        }
        int i20 = 0;
        DurationUnit durationUnit2 = null;
        long jB = 0;
        long j4 = 0;
        while (i19 < str.length()) {
            char cCharAt8 = str.charAt(i19);
            if (cCharAt8 != 'T') {
                q qVar2 = q.f87589d;
                in.swiggy.android.widgetlist.menufooter.di.a.u();
                q qVar3 = q.f87589d;
                if (qVar3.f87590a) {
                    i4 = i18;
                    char cCharAt9 = str.charAt(i19);
                    if (cCharAt9 == c3) {
                        i5 = i19 + 1;
                        i6 = i4;
                    } else if (cCharAt9 == c2) {
                        i5 = i19 + 1;
                        i6 = -1;
                    }
                    while (i5 < str.length() && str.charAt(i5) == '0') {
                        i5++;
                    }
                    j2 = 0;
                    while (true) {
                        if (i5 < str.length()) {
                            cCharAt5 = str.charAt(i5);
                            qVar = qVar3;
                            if ('0' > cCharAt5 && cCharAt5 < ':') {
                                i16 = cCharAt5 - '0';
                                if (j2 <= qVar.b) {
                                    if (j2 == qVar.b) {
                                        i17 = i2;
                                        if (i16 > qVar.f87591c) {
                                            i8 = i17;
                                        }
                                    } else {
                                        i17 = i2;
                                    }
                                    int i21 = i17;
                                    j2 = (j2 << 3) + (j2 << i4) + ((long) i16);
                                    i5++;
                                    qVar3 = qVar;
                                    i19 = i19;
                                    i2 = i21;
                                } else {
                                    i8 = i2;
                                }
                                int i22 = i19;
                                while (i5 < str.length() && '0' <= (cCharAt6 = str.charAt(i5)) && cCharAt6 < ':') {
                                    i5++;
                                }
                                if (i5 != str.length()) {
                                    if (i5 != i22 + ((cCharAt8 == '+' || cCharAt8 == '-') ? i4 : 0)) {
                                        q qVar4 = q.f87589d;
                                        j2 = 4611686018427387903L;
                                    }
                                }
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            j3 = j2;
                            if (str.charAt(i5) == '.') {
                                i10 = i5 + 1;
                                iMin = Math.min(i5 + 7, str.length());
                                i12 = 0;
                                for (i11 = i10; i11 < iMin; i11++) {
                                    cCharAt4 = str.charAt(i11);
                                    if ('0' <= cCharAt4 || cCharAt4 >= ':') {
                                        for (i13 = 0; i13 < 6 - (i11 - i10); i13++) {
                                            i12 = (i12 << 1) + (i12 << 3);
                                        }
                                        iMin2 = Math.min(i11 + 9, str.length());
                                        i5 = i11;
                                        i14 = 0;
                                        while (i5 < iMin2) {
                                            cCharAt3 = str.charAt(i5);
                                            int i23 = iMin2;
                                            if ('0' <= cCharAt3 || cCharAt3 >= ':') {
                                                for (i15 = 0; i15 < 9 - (i5 - i11); i15++) {
                                                    i14 = (i14 << 1) + (i14 << 3);
                                                }
                                                while (i5 < str.length() && '0' <= (cCharAt2 = str.charAt(i5)) && cCharAt2 < ':') {
                                                    i5++;
                                                }
                                                if (i5 != i10 || i5 == str.length() || str.charAt(i5) != 'S') {
                                                    com.google.gson.internal.c.t("");
                                                    return 0L;
                                                }
                                                long j5 = (((long) i12) * MathMethodsKt.NANOS_PER_SECOND) + ((long) i14);
                                                long j6 = i6;
                                                DurationUnit durationUnit3 = DurationUnit.SECONDS;
                                                double d3 = j5;
                                                switch (kotlin.time.h.f87581a[durationUnit3.ordinal()]) {
                                                    case 1:
                                                        d2 = 1.0E-12d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 2:
                                                        d2 = 1.0E-15d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 3:
                                                        d2 = 1.0E-9d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 4:
                                                        d2 = 1.0E-6d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 5:
                                                        d2 = 6.0E-5d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 6:
                                                        d2 = 0.0036d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    case 7:
                                                        d2 = 0.0864d;
                                                        jC = kotlin.math.c.c(d3 * d2);
                                                        break;
                                                    default:
                                                        com.google.gson.internal.c.j(durationUnit3, "Unknown unit: ");
                                                        jC = 0;
                                                        break;
                                                }
                                                j4 = jC * j6;
                                            } else {
                                                i14 = (cCharAt3 - '0') + (i14 << 3) + (i14 << 1);
                                                i5++;
                                                iMin2 = i23;
                                            }
                                        }
                                        while (i15 < 9 - (i5 - i11)) {
                                            i14 = (i14 << 1) + (i14 << 3);
                                        }
                                        while (i5 < str.length()) {
                                            i5++;
                                        }
                                        if (i5 != i10) {
                                        }
                                        com.google.gson.internal.c.t("");
                                        return 0L;
                                    }
                                    i12 = (cCharAt4 - '0') + (i12 << 3) + (i12 << 1);
                                }
                                while (i13 < 6 - (i11 - i10)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                iMin2 = Math.min(i11 + 9, str.length());
                                i5 = i11;
                                i14 = 0;
                                while (i5 < iMin2) {
                                    cCharAt3 = str.charAt(i5);
                                    int i24 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i15 < 9 - (i5 - i11)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    while (i5 < str.length()) {
                                        i5++;
                                    }
                                    if (i5 != i10) {
                                    }
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                while (i15 < 9 - (i5 - i11)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length()) {
                                    i5++;
                                }
                                if (i5 != i10) {
                                }
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            cCharAt = str.charAt(i5);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                            }
                            if (durationUnit2 == null && durationUnit2.compareTo(durationUnit) <= 0) {
                                com.google.gson.internal.c.t("Unexpected order of duration components");
                                return 0L;
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i20 != 0) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jB = kotlin.time.k.b(j3, durationUnit) * ((long) i6);
                            } else {
                                if (i20 == 0) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jH = H(jB, kotlin.time.k.b(j3, durationUnit) * ((long) i6));
                                if (jH == 9223372036854759646L) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jB = jH;
                            }
                            i19 = i5 + 1;
                            durationUnit2 = durationUnit;
                            i18 = i4;
                            i2 = i8;
                            c2 = '-';
                            c3 = '+';
                        }
                        i7 = i19;
                        i8 = i2;
                        if (i5 == str.length()) {
                            if (cCharAt8 != '+' || cCharAt8 == '-') {
                                i9 = i4;
                            } else {
                                i9 = 0;
                            }
                            if (i5 == i7 + i9) {
                            }
                            j3 = j2;
                            if (str.charAt(i5) == '.') {
                                i10 = i5 + 1;
                                iMin = Math.min(i5 + 7, str.length());
                                i12 = 0;
                                while (i11 < iMin) {
                                    cCharAt4 = str.charAt(i11);
                                    if ('0' <= cCharAt4) {
                                    }
                                    while (i13 < 6 - (i11 - i10)) {
                                        i12 = (i12 << 1) + (i12 << 3);
                                    }
                                    iMin2 = Math.min(i11 + 9, str.length());
                                    i5 = i11;
                                    i14 = 0;
                                    while (i5 < iMin2) {
                                        cCharAt3 = str.charAt(i5);
                                        int i25 = iMin2;
                                        if ('0' <= cCharAt3) {
                                        }
                                        while (i15 < 9 - (i5 - i11)) {
                                            i14 = (i14 << 1) + (i14 << 3);
                                        }
                                        while (i5 < str.length()) {
                                            i5++;
                                        }
                                        if (i5 != i10) {
                                        }
                                        com.google.gson.internal.c.t("");
                                        return 0L;
                                    }
                                    while (i15 < 9 - (i5 - i11)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    while (i5 < str.length()) {
                                        i5++;
                                    }
                                    if (i5 != i10) {
                                    }
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                while (i13 < 6 - (i11 - i10)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                iMin2 = Math.min(i11 + 9, str.length());
                                i5 = i11;
                                i14 = 0;
                                while (i5 < iMin2) {
                                    cCharAt3 = str.charAt(i5);
                                    int i26 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i15 < 9 - (i5 - i11)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    while (i5 < str.length()) {
                                        i5++;
                                    }
                                    if (i5 != i10) {
                                    }
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                while (i15 < 9 - (i5 - i11)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length()) {
                                    i5++;
                                }
                                if (i5 != i10) {
                                }
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            cCharAt = str.charAt(i5);
                            if (cCharAt == 'D') {
                                durationUnit = DurationUnit.DAYS;
                            } else if (cCharAt == 'H') {
                                durationUnit = DurationUnit.HOURS;
                            } else if (cCharAt == 'M') {
                                durationUnit = DurationUnit.MINUTES;
                            } else if (cCharAt != 'S') {
                                durationUnit = null;
                            } else {
                                durationUnit = DurationUnit.SECONDS;
                            }
                            if (durationUnit == null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                            }
                            if (durationUnit2 == null) {
                            }
                            if (durationUnit == DurationUnit.DAYS) {
                                if (i20 != 0) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jB = kotlin.time.k.b(j3, durationUnit) * ((long) i6);
                            } else {
                                if (i20 == 0) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jH = H(jB, kotlin.time.k.b(j3, durationUnit) * ((long) i6));
                                if (jH == 9223372036854759646L) {
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                jB = jH;
                            }
                            i19 = i5 + 1;
                            durationUnit2 = durationUnit;
                            i18 = i4;
                            i2 = i8;
                            c2 = '-';
                            c3 = '+';
                        }
                        com.google.gson.internal.c.t("");
                        return 0L;
                    }
                }
                i4 = i18;
                i5 = i19;
                i6 = i4;
                while (i5 < str.length()) {
                    i5++;
                }
                j2 = 0;
                while (true) {
                    if (i5 < str.length()) {
                        cCharAt5 = str.charAt(i5);
                        qVar = qVar3;
                        if ('0' > cCharAt5) {
                        }
                    }
                    i7 = i19;
                    i8 = i2;
                    if (i5 == str.length()) {
                        if (cCharAt8 != '+') {
                            i9 = i4;
                        } else {
                            i9 = i4;
                        }
                        if (i5 == i7 + i9) {
                        }
                        j3 = j2;
                        if (str.charAt(i5) == '.') {
                            i10 = i5 + 1;
                            iMin = Math.min(i5 + 7, str.length());
                            i12 = 0;
                            while (i11 < iMin) {
                                cCharAt4 = str.charAt(i11);
                                if ('0' <= cCharAt4) {
                                }
                                while (i13 < 6 - (i11 - i10)) {
                                    i12 = (i12 << 1) + (i12 << 3);
                                }
                                iMin2 = Math.min(i11 + 9, str.length());
                                i5 = i11;
                                i14 = 0;
                                while (i5 < iMin2) {
                                    cCharAt3 = str.charAt(i5);
                                    int i27 = iMin2;
                                    if ('0' <= cCharAt3) {
                                    }
                                    while (i15 < 9 - (i5 - i11)) {
                                        i14 = (i14 << 1) + (i14 << 3);
                                    }
                                    while (i5 < str.length()) {
                                        i5++;
                                    }
                                    if (i5 != i10) {
                                    }
                                    com.google.gson.internal.c.t("");
                                    return 0L;
                                }
                                while (i15 < 9 - (i5 - i11)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length()) {
                                    i5++;
                                }
                                if (i5 != i10) {
                                }
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            while (i13 < 6 - (i11 - i10)) {
                                i12 = (i12 << 1) + (i12 << 3);
                            }
                            iMin2 = Math.min(i11 + 9, str.length());
                            i5 = i11;
                            i14 = 0;
                            while (i5 < iMin2) {
                                cCharAt3 = str.charAt(i5);
                                int i28 = iMin2;
                                if ('0' <= cCharAt3) {
                                }
                                while (i15 < 9 - (i5 - i11)) {
                                    i14 = (i14 << 1) + (i14 << 3);
                                }
                                while (i5 < str.length()) {
                                    i5++;
                                }
                                if (i5 != i10) {
                                }
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            while (i15 < 9 - (i5 - i11)) {
                                i14 = (i14 << 1) + (i14 << 3);
                            }
                            while (i5 < str.length()) {
                                i5++;
                            }
                            if (i5 != i10) {
                            }
                            com.google.gson.internal.c.t("");
                            return 0L;
                        }
                        cCharAt = str.charAt(i5);
                        if (cCharAt == 'D') {
                            durationUnit = DurationUnit.DAYS;
                        } else if (cCharAt == 'H') {
                            durationUnit = DurationUnit.HOURS;
                        } else if (cCharAt == 'M') {
                            durationUnit = DurationUnit.MINUTES;
                        } else if (cCharAt != 'S') {
                            durationUnit = null;
                        } else {
                            durationUnit = DurationUnit.SECONDS;
                        }
                        if (durationUnit == null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i5));
                        }
                        if (durationUnit2 == null) {
                        }
                        if (durationUnit == DurationUnit.DAYS) {
                            if (i20 != 0) {
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            jB = kotlin.time.k.b(j3, durationUnit) * ((long) i6);
                        } else {
                            if (i20 == 0) {
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            jH = H(jB, kotlin.time.k.b(j3, durationUnit) * ((long) i6));
                            if (jH == 9223372036854759646L) {
                                com.google.gson.internal.c.t("");
                                return 0L;
                            }
                            jB = jH;
                        }
                        i19 = i5 + 1;
                        durationUnit2 = durationUnit;
                        i18 = i4;
                        i2 = i8;
                        c2 = '-';
                        c3 = '+';
                    }
                    com.google.gson.internal.c.t("");
                    return 0L;
                    int i29 = i17;
                    j2 = (j2 << 3) + (j2 << i4) + ((long) i16);
                    i5++;
                    qVar3 = qVar;
                    i19 = i19;
                    i2 = i29;
                }
            } else {
                if (i20 != 0 || (i19 = i19 + 1) == str.length()) {
                    com.google.gson.internal.c.t("");
                    return 0L;
                }
                i20 = i18;
            }
        }
        int i30 = i2;
        long j7 = kotlin.time.f.j(K0(jB, DurationUnit.MILLISECONDS), K0(j4, DurationUnit.NANOSECONDS));
        if (i30 == 0) {
            return j7;
        }
        kotlin.time.f.b.getClass();
        return !kotlin.time.f.d(j7, kotlin.time.f.f87578e) ? kotlin.time.f.l(j7) : j7;
    }

    public static androidx.compose.ui.q D0(androidx.compose.ui.q qVar, androidx.compose.ui.input.pointer.a aVar) {
        return qVar.then(new androidx.compose.ui.input.pointer.k(aVar));
    }

    public static List E0(int i2, Resources resources) {
        if (i2 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i2);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (typedArrayObtainTypedArray.getType(0) == 1) {
                for (int i3 = 0; i3 < typedArrayObtainTypedArray.length(); i3++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i3, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i2);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static androidx.compose.ui.graphics.i F(int i2, int i3, int i4, int i5) {
        Bitmap bitmapCreateBitmap;
        if ((i5 & 4) != 0) {
            i4 = 0;
        }
        o oVar = androidx.compose.ui.graphics.colorspace.c.f7033e;
        Bitmap.Config configE = s.e(i4);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = s.b(i2, i3, i4, oVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i2, i3, configE);
            bitmapCreateBitmap.setHasAlpha(true);
        }
        return new androidx.compose.ui.graphics.i(bitmapCreateBitmap);
    }

    public static final void F0(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static final String G(Object[] objArr, int i2, int i3, kotlin.collections.k kVar) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == kVar) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void G0(Status status, Object obj, com.google.android.gms.tasks.i iVar) {
        if (status.a()) {
            iVar.b(obj);
        } else {
            iVar.a(com.facebook.appevents.f.t(status));
        }
    }

    public static final long H(long j2, long j3) {
        if (j2 != 4611686018427387903L && j2 != -4611686018427387903L) {
            return (j3 == 4611686018427387903L || j3 == -4611686018427387903L) ? j3 : kotlin.ranges.r.f(j2 + j3, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j3 || j3 >= 4611686018427387903L) && (j3 ^ j2) < 0) {
            return 9223372036854759646L;
        }
        return j2;
    }

    public static void H0(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i2++;
            } else if (next == 3) {
                i2--;
            }
        }
    }

    public static final void I(Lifecycle lifecycle, LifecycleObserver... lifecycleObserverArr) {
        lifecycle.getClass();
        for (LifecycleObserver lifecycleObserver : lifecycleObserverArr) {
            lifecycle.addObserver(lifecycleObserver);
        }
    }

    public static final long I0(double d2, DurationUnit durationUnit) {
        durationUnit.getClass();
        double dA = kotlin.time.i.a(d2, durationUnit, DurationUnit.NANOSECONDS);
        if (Double.isNaN(dA)) {
            com.google.gson.internal.c.t("Duration value cannot be NaN.");
            return 0L;
        }
        long jC = kotlin.math.c.c(dA);
        return (-4611686018426999999L > jC || jC >= 4611686018427000000L) ? S(kotlin.math.c.c(kotlin.time.i.a(d2, durationUnit, DurationUnit.MILLISECONDS))) : T(jC);
    }

    public static long J(boolean z, int i2, BackoffPolicy backoffPolicy, long j2, long j3, int i3, boolean z2, long j4, long j5, long j6, long j7) {
        backoffPolicy.getClass();
        if (j7 != Long.MAX_VALUE && z2) {
            if (i3 != 0) {
                long j8 = j3 + 900000;
                if (j7 < j8) {
                    return j8;
                }
            }
            return j7;
        }
        if (z) {
            long jScalb = backoffPolicy == BackoffPolicy.LINEAR ? j2 * ((long) i2) : (long) Math.scalb(j2, i2 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
            return j3 + jScalb;
        }
        if (z2) {
            long j9 = i3 == 0 ? j3 + j4 : j3 + j6;
            return (j5 == j6 || i3 != 0) ? j9 : (j6 - j5) + j9;
        }
        if (j3 == -1) {
            return Long.MAX_VALUE;
        }
        return j3 + j4;
    }

    public static final long J0(int i2, DurationUnit durationUnit) {
        durationUnit.getClass();
        if (durationUnit.compareTo(DurationUnit.SECONDS) > 0) {
            return K0(i2, durationUnit);
        }
        long j2 = i2;
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        durationUnit2.getClass();
        return T(durationUnit2.getTimeUnit().convert(j2, durationUnit.getTimeUnit()));
    }

    public static final String K(String str) {
        str.getClass();
        return CollectionsKt.b0(StringsKt__StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null), " ", null, null, new in.swiggy.android.analytics.thirdparty.moengage.a(28), 30);
    }

    public static final long K0(long j2, DurationUnit durationUnit) {
        durationUnit.getClass();
        DurationUnit durationUnit2 = DurationUnit.NANOSECONDS;
        durationUnit2.getClass();
        long jConvert = durationUnit.getTimeUnit().convert(4611686018426999999L, durationUnit2.getTimeUnit());
        if ((-jConvert) <= j2 && j2 <= jConvert) {
            return T(durationUnit2.getTimeUnit().convert(j2, durationUnit.getTimeUnit()));
        }
        DurationUnit durationUnit3 = DurationUnit.MILLISECONDS;
        if (durationUnit.compareTo(durationUnit3) < 0) {
            durationUnit3.getClass();
            return R(kotlin.ranges.r.f(durationUnit3.getTimeUnit().convert(j2, durationUnit.getTimeUnit()), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j2);
        if (j2 < -9223372036854775807L) {
            j2 = -9223372036854775807L;
        }
        return R(kotlin.time.k.b(Math.abs(j2), durationUnit) * jSignum);
    }

    public static void L(Object obj, Object obj2) {
        if (obj == null) {
            com.google.gson.internal.c.s(w.j(obj2, "null key in entry: null="));
        } else {
            if (obj2 != null) {
                return;
            }
            com.google.gson.internal.c.s(androidx.camera.camera2.internal.l.m(obj, "null value in entry: ", "=null"));
        }
    }

    public static final String L0(String str) {
        Object failure;
        if (str == null) {
            return null;
        }
        try {
            kotlin.k kVar = Result.b;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            Charset charsetForName = Charset.forName("UTF-8");
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString((b2 & 255) | 256);
                hexString.getClass();
                stringBuffer.append(hexString.substring(1, 3));
            }
            failure = stringBuffer.toString();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        kotlin.k kVar3 = Result.b;
        return (String) (failure instanceof Result.Failure ? null : failure);
    }

    public static void M(int i2, String str) {
        if (i2 >= 0) {
            return;
        }
        com.google.gson.internal.c.t(androidx.compose.ui.unit.a.i(i2, str, " cannot be negative but was: "));
    }

    public static boolean M0(Status status, Object obj, com.google.android.gms.tasks.i iVar) {
        return status.a() ? iVar.f21802a.v(obj) : iVar.c(com.facebook.appevents.f.t(status));
    }

    public static final boolean N(Bundle bundle, String str) {
        str.getClass();
        return bundle.containsKey(str);
    }

    public static final androidx.compose.ui.geometry.c N0(c0 c0Var) {
        androidx.compose.ui.geometry.c cVarQ = x.q(c0Var, true);
        long jI = c0Var.i(cVarQ.d());
        float f2 = cVarQ.f6994c;
        float f3 = cVarQ.f6995d;
        long jI2 = c0Var.i((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
        return new androidx.compose.ui.geometry.c(Float.intBitsToFloat((int) (jI >> 32)), Float.intBitsToFloat((int) (jI & 4294967295L)), Float.intBitsToFloat((int) (jI2 >> 32)), Float.intBitsToFloat((int) (jI2 & 4294967295L)));
    }

    public static boolean P(FragmentManager fragmentManager) {
        boolean zP;
        List<Fragment> fragments = fragmentManager.getFragments();
        fragments.getClass();
        ArrayList<Fragment> arrayListS = CollectionsKt.S(fragments);
        if (arrayListS.isEmpty()) {
            return false;
        }
        for (Fragment fragment : arrayListS) {
            String tag = fragment.getTag();
            if (tag != null && tag.hashCode() == -1816590430 && tag.equals("LocationAddressHalfFragment")) {
                BottomSheetDialogFragment bottomSheetDialogFragment = fragment instanceof BottomSheetDialogFragment ? (BottomSheetDialogFragment) fragment : null;
                if (bottomSheetDialogFragment != null) {
                    bottomSheetDialogFragment.dismiss();
                }
                zP = true;
            } else {
                FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                childFragmentManager.getClass();
                zP = P(childFragmentManager);
            }
            if (zP) {
                return true;
            }
        }
        return false;
    }

    public static int Q(float f2, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        try {
            return (int) ((displayMetrics.densityDpi / 160.0f) * f2);
        } catch (NoSuchFieldError unused) {
            return (int) TypedValue.applyDimension(1, f2, displayMetrics);
        }
    }

    public static final long R(long j2) {
        long j3 = (j2 << 1) + 1;
        kotlin.time.f.b.getClass();
        int i2 = kotlin.time.g.f87580a;
        return j3;
    }

    public static final long S(long j2) {
        return (-4611686018426L > j2 || j2 >= 4611686018427L) ? R(kotlin.ranges.r.f(j2, -4611686018427387903L, 4611686018427387903L)) : T(j2 * Constants.Network.MAX_PAYLOAD_SIZE);
    }

    public static final long T(long j2) {
        long j3 = j2 << 1;
        kotlin.time.f.b.getClass();
        int i2 = kotlin.time.g.f87580a;
        return j3;
    }

    public static final boolean U(String str) {
        return str == null || str.length() == 0;
    }

    public static final androidx.navigation.q V(View view) {
        view.getClass();
        androidx.navigation.q qVar = (androidx.navigation.q) kotlin.sequences.s.h(kotlin.sequences.s.m(kotlin.sequences.q.c(new r0(10), view), new r0(11)));
        if (qVar != null) {
            return qVar;
        }
        d2.o(view, "View ", " does not have a NavController set");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003c A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0011, B:8:0x0017, B:15:0x0036, B:17:0x003c, B:24:0x005e, B:23:0x005b, B:14:0x0033, B:11:0x002f, B:20:0x0057), top: B:39:0x0011, inners: #0, #2 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x003c, please report this as an issue */
    public static String W(Context context) {
        String str;
        context.getClass();
        if (com.facebook.appevents.g.a() == null) {
            synchronized (com.facebook.appevents.g.c()) {
                if (com.facebook.appevents.g.a() == null) {
                    String string = context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getString("anonymousAppDeviceGUID", null);
                    if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.g.class)) {
                        try {
                            com.facebook.appevents.g.f16035g = string;
                        } catch (Throwable th) {
                            com.facebook.internal.instrument.crashshield.a.a(th, com.facebook.appevents.g.class);
                        }
                        if (com.facebook.appevents.g.a() == null) {
                            str = "XZ" + UUID.randomUUID();
                            if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.g.class)) {
                                com.facebook.appevents.g.f16035g = str;
                            }
                            context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", com.facebook.appevents.g.a()).apply();
                        }
                    } else if (com.facebook.appevents.g.a() == null) {
                        str = "XZ" + UUID.randomUUID();
                        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(com.facebook.appevents.g.class)) {
                            try {
                                com.facebook.appevents.g.f16035g = str;
                            } catch (Throwable th2) {
                                com.facebook.internal.instrument.crashshield.a.a(th2, com.facebook.appevents.g.class);
                            }
                        }
                        context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putString("anonymousAppDeviceGUID", com.facebook.appevents.g.a()).apply();
                    }
                }
            }
        }
        String strA = com.facebook.appevents.g.a();
        if (strA != null) {
            return strA;
        }
        defpackage.e.f("Required value was null.");
        return null;
    }

    public static final in.swiggy.android.seo.a X(HomeActivity homeActivity, boolean z, boolean z2) {
        in.swiggy.android.seo.a aVar = new in.swiggy.android.seo.a(homeActivity.D1().getString("app_launch_url", "-"), homeActivity.D1().getString("app_launch_referrer", "-"), z);
        if (z2) {
            SharedPreferences.Editor editorEdit = homeActivity.D1().edit();
            editorEdit.remove("app_launch_source");
            editorEdit.remove("app_launch_referrer");
            editorEdit.remove("app_launch_url");
            editorEdit.apply();
        }
        return aVar;
    }

    public static final e0 Y(Context context, t tVar) throws JSONException, InvalidEncryptionKeyException {
        context.getClass();
        tVar.getClass();
        c1 c1Var = com.moengage.core.internal.h.f(context, tVar).b;
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        if (!dVar.d().f23936a.f23928a) {
            return new e0(dVar.f24133a, b0(context, tVar), c1Var.I(), com.moengage.core.internal.global.a.b(context), (com.bumptech.glide.manager.q) null, 48);
        }
        String string = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getString("network_data_encryption_key", null);
        if (string == null) {
            throw new InvalidEncryptionKeyException(0);
        }
        JSONObject jSONObject = new JSONObject(string);
        if (!jSONObject.has(PayU3DS2Constants.KEY) || !jSONObject.has(LoggingConstants.VERSION_KEY)) {
            throw new InvalidEncryptionKeyException();
        }
        String str = dVar.f24133a;
        com.moengage.core.internal.utils.f fVarB0 = b0(context, tVar);
        String strI = c1Var.I();
        String string2 = jSONObject.getString(PayU3DS2Constants.KEY);
        string2.getClass();
        String string3 = jSONObject.getString(LoggingConstants.VERSION_KEY);
        string3.getClass();
        return new e0(str, fVarB0, strI, com.moengage.core.internal.global.a.b(context), new com.bumptech.glide.manager.q(true, string2, string3), 32);
    }

    public static final com.moengage.core.internal.rest.i Z(Uri uri, RequestType requestType, t tVar, com.bumptech.glide.manager.q qVar, Map map, boolean z) throws SdkNotInitializedException {
        uri.getClass();
        requestType.getClass();
        tVar.getClass();
        qVar.getClass();
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        if (StringsKt.T(dVar.f24133a)) {
            throw new SdkNotInitializedException("App ID has not been set");
        }
        com.moengage.core.internal.rest.i iVar = new com.moengage.core.internal.rest.i(uri, requestType);
        String str = dVar.f24133a;
        str.getClass();
        LinkedHashMap linkedHashMap = iVar.f24539c;
        linkedHashMap.put("MOE-APPKEY", str);
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        if (z) {
            com.google.android.play.core.integrity.d dVar2 = com.moengage.core.internal.authorization.a.f23991d;
            arrayList.add(new com.moengage.core.internal.rest.interceptor.a(x.V(tVar), i2));
        }
        if (dVar.d().f23936a.f23928a) {
            arrayList.add(new com.moengage.core.internal.rest.interceptor.c(i2));
        }
        arrayList.add(new com.moengage.core.internal.rest.interceptor.d());
        ArrayList arrayList2 = iVar.f24544h;
        arrayList2.addAll(arrayList);
        com.moengage.core.internal.rest.interceptor.b bVar = new com.moengage.core.internal.rest.interceptor.b();
        bVar.f24549a = -1L;
        bVar.b = -1L;
        arrayList2.add(bVar);
        ArrayList arrayList3 = new ArrayList();
        int i3 = 0;
        if (z) {
            com.google.android.play.core.integrity.d dVar3 = com.moengage.core.internal.authorization.a.f23991d;
            arrayList3.add(new com.moengage.core.internal.rest.interceptor.a(x.V(tVar), i3));
        }
        if (dVar.d().f23936a.f23928a) {
            arrayList3.add(new com.moengage.core.internal.rest.interceptor.c(i3));
        }
        arrayList2.addAll(arrayList3);
        iVar.f24545i = qVar;
        iVar.f24547k = z;
        if (!StringsKt.T(dVar.e().f23959a)) {
            String str2 = dVar.e().f23959a;
            str2.getClass();
            linkedHashMap.put("MOE-PROJECT-CODE", str2);
        }
        return iVar;
    }

    public static final Uri.Builder a0(t tVar) {
        tVar.getClass();
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        DataCenter dataCenter = dVar.b;
        com.moengage.core.internal.utils.d.s(dVar.b().f23978a);
        com.moengage.core.internal.remoteconfig.a aVar = tVar.b().f24505m;
        dataCenter.getClass();
        String str = aVar.f24492a;
        if (str == null || StringsKt.T(str)) {
            switch (n.f24470a[dataCenter.ordinal()]) {
                case 1:
                    str = "sdk-01.moengage.com";
                    break;
                case 2:
                    str = "sdk-02.moengage.com";
                    break;
                case 3:
                    str = "sdk-03.moengage.com";
                    break;
                case 4:
                    str = "sdk-04.moengage.com";
                    break;
                case 5:
                    str = "sdk-05.moengage.com";
                    break;
                case 6:
                    str = "sdk-06.moengage.com";
                    break;
                case 7:
                    str = "sdk-101.moengage.com";
                    break;
                default:
                    p.j();
                    return null;
            }
        }
        Uri.Builder builderEncodedAuthority = new Uri.Builder().scheme("https").encodedAuthority(q0(dVar.d().f23938d, str));
        builderEncodedAuthority.getClass();
        return builderEncodedAuthority;
    }

    public static final com.moengage.core.internal.utils.f b0(Context context, t tVar) throws JSONException {
        com.moengage.core.internal.ads.b bVarA;
        context.getClass();
        tVar.getClass();
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(0);
        com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.moengage.core.model.f fVarB = com.moengage.core.internal.global.a.b(context);
        String str = fVarB.f24613a;
        JSONObject jSONObject = (JSONObject) fVar.f24608a;
        jSONObject.put("os", str);
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        jSONObject.put("app_id", dVar.f24133a);
        jSONObject.put("sdk_ver", String.valueOf(com.moengage.core.internal.utils.d.l()));
        c1 c1Var = cVarF.b;
        jSONObject.put("unique_id", c1Var.I());
        jSONObject.put("device_ts", String.valueOf(jCurrentTimeMillis));
        jSONObject.put("device_tz_offset", String.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis())));
        jSONObject.put("app_ver", String.valueOf(com.moengage.core.internal.global.a.a(context).f6494a));
        String str2 = fVarB.b;
        if (str2 != null) {
            jSONObject.put("moe_os_type", str2);
        }
        if (!c1Var.N().f24338a) {
            jSONObject.put("app_version_name", (String) com.moengage.core.internal.global.a.a(context).b);
            if (c1Var.M().b) {
                String strP = c1Var.P();
                if (StringsKt.T(strP) && (bVarA = com.moengage.core.internal.ads.a.a(context)) != null) {
                    strP = bVarA.g();
                }
                if (!StringsKt.T(strP)) {
                    jSONObject.put("moe_gaid", strP);
                }
            }
        }
        jSONObject.put("moe_push_ser", c1Var.R());
        if (!StringsKt.T(dVar.e().f23959a)) {
            jSONObject.put("project_code", dVar.e().f23959a);
        }
        return fVar;
    }

    public static final double c0(TextStyleV2 textStyleV2, SizeMultiplier sizeMultiplier) {
        return textStyleV2.getMultiplier().getMultiplier() * ((double) sizeMultiplier.getBaseSize());
    }

    public static final int d0(Bundle bundle, String str) {
        str.getClass();
        int i2 = bundle.getInt(str, Integer.MIN_VALUE);
        if (i2 != Integer.MIN_VALUE || bundle.getInt(str, Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static final int[] e0(Bundle bundle, String str) {
        str.getClass();
        int[] intArray = bundle.getIntArray(str);
        if (intArray != null) {
            return intArray;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static final long f0(TextStyleV2 textStyleV2, DlsTextV2RenderingMode dlsTextV2RenderingMode) {
        int i2 = in.swiggy.android.dls.compose.theme.m0.f44806a[dlsTextV2RenderingMode.ordinal()];
        if (i2 == 1) {
            return com.google.android.gms.dynamite.f.F0(4294967296L, ((float) textStyleV2.getMultiplier().getMultiplier()) / textStyleV2.getCharacterSpacing());
        }
        if (i2 != 2) {
            p.j();
            return 0L;
        }
        float characterSpacing = 1.0f / textStyleV2.getCharacterSpacing();
        int i3 = in.swiggy.android.dls.compose.theme.m0.b[textStyleV2.ordinal()];
        float f2 = 0.008f;
        if (i3 != 39) {
            if (i3 != 40) {
                switch (i3) {
                    case 3:
                        f2 = 0.0128f;
                        break;
                    case 4:
                        f2 = 0.0054f;
                        break;
                    case 5:
                        f2 = 0.0051f;
                        break;
                    case 6:
                        f2 = 0.0065f;
                        break;
                    case 7:
                    case 9:
                        f2 = 0.003f;
                        break;
                    case 8:
                        f2 = -0.001f;
                        break;
                    case 10:
                        break;
                    case 11:
                        f2 = 0.0196f;
                        break;
                    case 12:
                        f2 = 0.0082f;
                        break;
                    case 13:
                        f2 = 0.0154f;
                        break;
                    case 14:
                        f2 = 0.0115f;
                        break;
                    case 15:
                        f2 = 0.013f;
                        break;
                    default:
                        switch (i3) {
                            case 30:
                                f2 = 0.01f;
                                break;
                            case 31:
                                f2 = 0.005f;
                                break;
                            case 32:
                                break;
                            case 33:
                                f2 = 0.0032f;
                                break;
                            case 34:
                                f2 = 0.0075f;
                                break;
                            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                                f2 = 0.002f;
                                break;
                            default:
                                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                break;
                        }
                        break;
                }
            } else {
                f2 = 0.0035f;
            }
        }
        return com.google.android.gms.dynamite.f.F0(8589934592L, characterSpacing + f2);
    }

    public static final int g0(TextStyleV2 textStyleV2, DlsTextV2RenderingMode dlsTextV2RenderingMode) {
        if (dlsTextV2RenderingMode == DlsTextV2RenderingMode.Legacy) {
            return 0;
        }
        int i2 = in.swiggy.android.dls.compose.theme.m0.b[textStyleV2.ordinal()];
        if (i2 != 1 && i2 != 2) {
            switch (i2) {
                case 7:
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    switch (i2) {
                        case 16:
                        case 17:
                        case 18:
                        case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                        case 36:
                        case 37:
                        case 38:
                            break;
                        default:
                            return androidx.compose.ui.text.style.e.b;
                    }
                    break;
            }
        }
        return androidx.compose.ui.text.style.e.f8649c;
    }

    public static final long h0(TextStyleV2 textStyleV2, SizeMultiplier sizeMultiplier, DlsTextV2RenderingMode dlsTextV2RenderingMode) {
        int i2 = in.swiggy.android.dls.compose.theme.m0.f44806a[dlsTextV2RenderingMode.ordinal()];
        if (i2 == 1) {
            return com.google.android.gms.dynamite.f.o0(kotlin.math.c.a(c0(textStyleV2, sizeMultiplier) * ((double) textStyleV2.getLineHeightMultiplier())));
        }
        if (i2 != 2) {
            p.j();
            return 0L;
        }
        int[] iArr = in.swiggy.android.dls.compose.theme.m0.b;
        switch (iArr[textStyleV2.ordinal()]) {
            case 36:
            case 37:
            case 38:
                return androidx.compose.ui.unit.o.f8739c;
            default:
                double dC0 = c0(textStyleV2, sizeMultiplier) * ((double) textStyleV2.getLineHeightMultiplier());
                double d2 = -0.2d;
                switch (iArr[textStyleV2.ordinal()]) {
                    case 1:
                    case 2:
                    case 7:
                    case 8:
                    case 9:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        d2 = -0.4d;
                        break;
                    case 10:
                        d2 = -0.3d;
                        break;
                    default:
                        d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        break;
                }
                return com.google.android.gms.dynamite.f.n0(dC0 + d2);
        }
    }

    public static final ViewParent i0(View view) {
        view.getClass();
        ViewParent parent = view.getParent();
        if (parent != null) {
            return parent;
        }
        Object tag = view.getTag(androidx.core.viewtree.a.view_tree_disjoint_parent);
        if (tag instanceof ViewParent) {
            return (ViewParent) tag;
        }
        return null;
    }

    public static final androidx.work.impl.l j0(Context context, t tVar) {
        com.moengage.core.internal.ads.b bVarA;
        context.getClass();
        tVar.getClass();
        com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar);
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.moengage.core.model.f fVarB = com.moengage.core.internal.global.a.b(context);
        androidx.work.impl.l lVar = new androidx.work.impl.l(1);
        lVar.d("os", fVarB.f24613a);
        com.moengage.core.internal.initialisation.d dVar = tVar.b;
        lVar.d("app_id", dVar.f24133a);
        lVar.d("sdk_ver", String.valueOf(com.moengage.core.internal.utils.d.l()));
        c1 c1Var = cVarF.b;
        lVar.d("unique_id", c1Var.I());
        lVar.d("device_ts", String.valueOf(jCurrentTimeMillis));
        lVar.d("device_tz_offset", String.valueOf(TimeZone.getDefault().getOffset(System.currentTimeMillis())));
        lVar.d("app_ver", String.valueOf(com.moengage.core.internal.global.a.a(context).f6494a));
        lVar.d("moe_push_ser", c1Var.R());
        String str = fVarB.b;
        if (str != null) {
            lVar.d("moe_os_type", str);
        }
        if (!c1Var.N().f24338a) {
            lVar.d("app_version_name", (String) com.moengage.core.internal.global.a.a(context).b);
            if (c1Var.M().b) {
                String strP = c1Var.P();
                if (StringsKt.T(strP) && (bVarA = com.moengage.core.internal.ads.a.a(context)) != null) {
                    strP = bVarA.g();
                }
                if (!StringsKt.T(strP)) {
                    lVar.d("moe_gaid", strP);
                }
            }
        }
        if (!StringsKt.T(dVar.e().f23959a)) {
            lVar.d("project_code", dVar.e().f23959a);
        }
        return lVar;
    }

    public static final Bundle k0(Bundle bundle, String str) {
        str.getClass();
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static final androidx.compose.ui.text.h l0(y yVar) {
        androidx.compose.ui.text.h hVar = yVar.f8540a;
        long j2 = yVar.b;
        hVar.getClass();
        return hVar.subSequence(a1.f(j2), a1.e(j2));
    }

    public static final String m0(Bundle bundle, String str) {
        str.getClass();
        String string = bundle.getString(str);
        if (string != null) {
            return string;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static final ArrayList n0(Bundle bundle, String str) {
        str.getClass();
        ArrayList<String> stringArrayList = bundle.getStringArrayList(str);
        if (stringArrayList != null) {
            return stringArrayList;
        }
        androidx.camera.core.impl.utils.p.L(str);
        throw null;
    }

    public static final androidx.compose.ui.text.h o0(y yVar, int i2) {
        androidx.compose.ui.text.h hVar = yVar.f8540a;
        androidx.compose.ui.text.h hVar2 = yVar.f8540a;
        long j2 = yVar.b;
        int iE = a1.e(j2);
        int iE2 = a1.e(j2);
        int length = iE2 + i2;
        if (((i2 ^ length) & (iE2 ^ length)) < 0) {
            length = hVar2.b.length();
        }
        return hVar.subSequence(iE, Math.min(length, hVar2.b.length()));
    }

    public static final androidx.compose.ui.text.h p0(y yVar, int i2) {
        androidx.compose.ui.text.h hVar = yVar.f8540a;
        long j2 = yVar.b;
        int iF = a1.f(j2);
        int i3 = iF - i2;
        if (((iF ^ i3) & (i2 ^ iF)) < 0) {
            i3 = 0;
        }
        return hVar.subSequence(Math.max(0, i3), a1.f(j2));
    }

    public static final String q0(com.moengage.core.config.i iVar, String str) {
        iVar.getClass();
        str.getClass();
        String str2 = iVar.f23947a;
        return !StringsKt.T(str2) ? kotlin.text.x.v(str, "moengage.com", str2) : str;
    }

    public static final boolean r0(in.swiggy.android.tejas.utils.b bVar, in.swiggy.android.tejas.utils.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        return (bVar.a() & bVar2.a()) == bVar2.a();
    }

    public static final int s0(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final boolean t0(String str) {
        return str == null || str.length() == 0;
    }

    public static final void u0(String str, Function1 function1) {
        str.getClass();
        if (v0(str)) {
            function1.invoke(str);
        }
    }

    public static final boolean v0(String str) {
        return (str != null ? str.length() : 0) > 0;
    }

    public static final boolean w0(Bundle bundle, String str) {
        str.getClass();
        return N(bundle, str) && bundle.get(str) == null;
    }

    public static boolean x0(String str) {
        String strT;
        List<String> listPathSegments;
        if (str == null) {
            return false;
        }
        if (kotlin.text.x.x(str, "swiggy://", false)) {
            strT = kotlin.text.x.t(str, "swiggy://", "https://www.swiggy.com/", false);
        } else if (kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
            strT = kotlin.text.x.t(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
        } else if (kotlin.text.x.x(str, "toing://", false)) {
            strT = kotlin.text.x.t(str, "toing://", "https://www.swiggy.com/", false);
        } else {
            strT = kotlin.text.x.x(str, "instamart://", false) ? kotlin.text.x.t(str, "instamart://", "https://www.swiggy.com/", false) : str;
        }
        HttpUrl httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
        if (kotlin.text.x.x(str, "swiggy://", false) || kotlin.text.x.x(str, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str, "instamart://", false) || kotlin.text.x.x(str, "swiggydiners://", false) || kotlin.text.x.x(str, "toing://", false)) {
            try {
                int length = str.length();
                int iQ = StringsKt.Q(str, ':', 0, 6);
                int i2 = iQ + 2;
                if (length > i2 && str.charAt(iQ + 1) == '/' && str.charAt(i2) == '/') {
                    int i3 = iQ + 3;
                    int i4 = i3;
                    while (i4 < length) {
                        char cCharAt = str.charAt(i4);
                        if (cCharAt == '#' || cCharAt == '/' || cCharAt == '?' || cCharAt == '\\') {
                            break;
                        }
                        i4++;
                    }
                    str.substring(i3, i4);
                }
            } catch (Exception unused) {
            }
        } else if (httpUrlV != null) {
            httpUrlV.getHost();
        }
        if (httpUrlV != null) {
            httpUrlV.query();
        }
        ArrayList arrayListL = (httpUrlV == null || (listPathSegments = httpUrlV.pathSegments()) == null) ? a0.l(RemoteSettings.FORWARD_SLASH_STRING) : new ArrayList(listPathSegments);
        if (httpUrlV != null) {
            httpUrlV.encodedPath();
        }
        return Intrinsics.e(CollectionsKt.W(0, arrayListL), "push_notification_resub");
    }

    public static boolean y0(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static final boolean z0(String str) {
        return (str != null ? str.length() : 0) > 0;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean A() {
        return true;
    }

    @Override // kotlinx.serialization.encoding.a
    public Decoder B(o1 o1Var, int i2) {
        o1Var.getClass();
        return p(o1Var.h(i2));
    }

    @Override // kotlinx.serialization.encoding.a
    public double C(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return t();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public byte E() {
        O();
        throw null;
    }

    public void O() {
        throw new SerializationException(kotlin.jvm.internal.q.a(getClass()) + " can't retrieve untyped values");
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public kotlinx.serialization.encoding.a b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.a
    public void c(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
    }

    @Override // kotlinx.serialization.encoding.a
    public char e(o1 o1Var, int i2) {
        o1Var.getClass();
        return w();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int f(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public long g(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return l();
    }

    @Override // kotlinx.serialization.encoding.a
    public byte h(o1 o1Var, int i2) {
        o1Var.getClass();
        return E();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public int j() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public int k(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return j();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public long l() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public String m(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return y();
    }

    @Override // kotlinx.serialization.encoding.a
    public Object n(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj) {
        serialDescriptor.getClass();
        bVar.getClass();
        if (bVar.getDescriptor().b() || A()) {
            return D(bVar);
        }
        return null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public Decoder p(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return this;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public short q() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public float r() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public float s(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return r();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public double t() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public short u(o1 o1Var, int i2) {
        o1Var.getClass();
        return q();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean v() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public char w() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public Object x(SerialDescriptor serialDescriptor, int i2, kotlinx.serialization.b bVar, Object obj) {
        serialDescriptor.getClass();
        bVar.getClass();
        return D(bVar);
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public String y() {
        O();
        throw null;
    }

    @Override // kotlinx.serialization.encoding.a
    public boolean z(SerialDescriptor serialDescriptor, int i2) {
        serialDescriptor.getClass();
        return v();
    }
}

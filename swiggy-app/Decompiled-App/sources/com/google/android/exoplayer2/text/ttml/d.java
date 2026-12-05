package com.google.android.exoplayer2.text.ttml;

import android.text.Layout;
import android.text.TextUtils;
import androidx.camera.core.imagecapture.k;
import androidx.compose.material.f1;
import com.airbnb.lottie.parser.l;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.x;
import com.google.common.base.n;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.n1;
import com.google.common.collect.s1;
import com.google.common.collect.y0;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends com.google.android.exoplayer2.text.e {
    public static final Pattern n = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    public static final Pattern o = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    public static final Pattern p = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    public static final Pattern q = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    public static final Pattern r = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    public static final Pattern s = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
    public static final Pattern t = Pattern.compile("^(\\d+) (\\d+)$");
    public static final c u = new c(30.0f, 1, 1);
    public static final l v = new l(15, 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final XmlPullParserFactory f19158m;

    public d() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.f19158m = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            retrofit2.b.c("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static g h(g gVar) {
        return gVar == null ? new g() : gVar;
    }

    public static boolean i(String str) {
        return str.equals("tt") || str.equals("head") || str.equals(Constants.SessionReplay.OFFLINE_KEY_BODY) || str.equals("div") || str.equals("p") || str.equals("span") || str.equals("br") || str.equals(ComposeSessionReplayConstants.CSS.STYLE) || str.equals("styling") || str.equals("layout") || str.equals("region") || str.equals("metadata") || str.equals(CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE) || str.equals("data") || str.equals("information");
    }

    public static l j(XmlPullParser xmlPullParser, l lVar) throws SubtitleDecoderException {
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
        if (attributeValue == null) {
            return lVar;
        }
        Matcher matcher = t.matcher(attributeValue);
        if (!matcher.matches()) {
            LogInstrumentation.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return lVar;
        }
        try {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int i2 = Integer.parseInt(strGroup);
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            int i3 = Integer.parseInt(strGroup2);
            if (i2 != 0 && i3 != 0) {
                return new l(i3, 1);
            }
            StringBuilder sb = new StringBuilder(47);
            sb.append("Invalid cell resolution ");
            sb.append(i2);
            sb.append(" ");
            sb.append(i3);
            throw new SubtitleDecoderException(sb.toString());
        } catch (NumberFormatException unused) {
            LogInstrumentation.w("TtmlDecoder", attributeValue.length() != 0 ? "Ignoring malformed cell resolution: ".concat(attributeValue) : new String("Ignoring malformed cell resolution: "));
            return lVar;
        }
    }

    public static void k(String str, g gVar) throws SubtitleDecoderException {
        Matcher matcher;
        int i2 = x.f19759a;
        String[] strArrSplit = str.split("\\s+", -1);
        int length = strArrSplit.length;
        Pattern pattern = p;
        if (length == 1) {
            matcher = pattern.matcher(str);
        } else {
            if (strArrSplit.length != 2) {
                int length2 = strArrSplit.length;
                StringBuilder sb = new StringBuilder(52);
                sb.append("Invalid number of entries for fontSize: ");
                sb.append(length2);
                sb.append(CLConstants.DOT_SALT_DELIMETER);
                throw new SubtitleDecoderException(sb.toString());
            }
            matcher = pattern.matcher(strArrSplit[1]);
            LogInstrumentation.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        }
        if (!matcher.matches()) {
            StringBuilder sb2 = new StringBuilder(str.length() + 36);
            sb2.append("Invalid expression for fontSize: '");
            sb2.append(str);
            sb2.append("'.");
            throw new SubtitleDecoderException(sb2.toString());
        }
        String strGroup = matcher.group(3);
        strGroup.getClass();
        switch (strGroup) {
            case "%":
                gVar.f19188j = 3;
                break;
            case "em":
                gVar.f19188j = 2;
                break;
            case "px":
                gVar.f19188j = 1;
                break;
            default:
                StringBuilder sb3 = new StringBuilder(strGroup.length() + 30);
                sb3.append("Invalid unit for fontSize: '");
                sb3.append(strGroup);
                sb3.append("'.");
                throw new SubtitleDecoderException(sb3.toString());
        }
        String strGroup2 = matcher.group(1);
        strGroup2.getClass();
        gVar.f19189k = Float.parseFloat(strGroup2);
    }

    public static c l(XmlPullParser xmlPullParser) throws SubtitleDecoderException {
        float f2;
        String attributeValue = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
        String attributeValue2 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (attributeValue2 != null) {
            int i3 = x.f19759a;
            String[] strArrSplit = attributeValue2.split(" ", -1);
            if (strArrSplit.length != 2) {
                throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
            }
            f2 = Integer.parseInt(strArrSplit[0]) / Integer.parseInt(strArrSplit[1]);
        } else {
            f2 = 1.0f;
        }
        c cVar = u;
        int i4 = cVar.b;
        String attributeValue3 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (attributeValue3 != null) {
            i4 = Integer.parseInt(attributeValue3);
        }
        int i5 = cVar.f19157c;
        String attributeValue4 = xmlPullParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (attributeValue4 != null) {
            i5 = Integer.parseInt(attributeValue4);
        }
        return new c(i2 * f2, i4, i5);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x0207  */
    /* JADX WARN: Code duplicated, block: B:107:0x022b  */
    /* JADX WARN: Code duplicated, block: B:109:0x0235  */
    /* JADX WARN: Code duplicated, block: B:110:0x023a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0244  */
    /* JADX WARN: Code duplicated, block: B:139:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0165 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0147  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x015a  */
    /* JADX WARN: Code duplicated, block: B:71:0x018f  */
    /* JADX WARN: Code duplicated, block: B:73:0x019e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:98:0x0201  */
    /* JADX WARN: Code duplicated, block: B:99:0x0204 A[PHI: r14
  0x0204: PHI (r14v2 int) = (r14v1 int), (r14v0 int) binds: [B:100:0x0207, B:96:0x01fd] A[DONT_GENERATE, DONT_INLINE]] */
    public static void m(XmlPullParser xmlPullParser, HashMap map, l lVar, f1 f1Var, HashMap map2, HashMap map3) throws XmlPullParserException, IOException {
        String strN;
        float f2;
        float f3;
        String strN2;
        Matcher matcher;
        Matcher matcher2;
        float f4;
        float f5;
        String strN3;
        float f6;
        int i2;
        String strN4;
        int i3;
        f fVar;
        String strF;
        String strF2;
        String str;
        String str2;
        String[] strArrSplit;
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, ComposeSessionReplayConstants.CSS.STYLE)) {
                String strN5 = com.google.android.exoplayer2.util.c.n(xmlPullParser, ComposeSessionReplayConstants.CSS.STYLE);
                g gVarO = o(xmlPullParser, new g());
                if (strN5 != null) {
                    String strTrim = strN5.trim();
                    if (strTrim.isEmpty()) {
                        strArrSplit = new String[0];
                    } else {
                        int i4 = x.f19759a;
                        strArrSplit = strTrim.split("\\s+", -1);
                    }
                    for (String str3 : strArrSplit) {
                        gVarO.a((g) map.get(str3));
                    }
                }
                String str4 = gVarO.f19190l;
                if (str4 != null) {
                    map.put(str4, gVarO);
                }
            } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "region")) {
                String strN6 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "id");
                if (strN6 != null) {
                    String strN7 = com.google.android.exoplayer2.util.c.n(xmlPullParser, FirebaseAnalytics.Param.ORIGIN);
                    if (strN7 != null) {
                        Pattern pattern = r;
                        Matcher matcher3 = pattern.matcher(strN7);
                        Pattern pattern2 = s;
                        Matcher matcher4 = pattern2.matcher(strN7);
                        int i5 = 2;
                        if (matcher3.matches()) {
                            try {
                                String strGroup = matcher3.group(1);
                                strGroup.getClass();
                                f2 = Float.parseFloat(strGroup) / 100.0f;
                                String strGroup2 = matcher3.group(2);
                                strGroup2.getClass();
                                f3 = Float.parseFloat(strGroup2) / 100.0f;
                                strN2 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "extent");
                                if (strN2 != null) {
                                    matcher = pattern.matcher(strN2);
                                    matcher2 = pattern2.matcher(strN2);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            strGroup3.getClass();
                                            f4 = Float.parseFloat(strGroup3) / 100.0f;
                                            String strGroup4 = matcher.group(2);
                                            strGroup4.getClass();
                                            f5 = Float.parseFloat(strGroup4) / 100.0f;
                                        } catch (NumberFormatException unused) {
                                            LogInstrumentation.w("TtmlDecoder", strN7.length() != 0 ? "Ignoring region with malformed extent: ".concat(strN7) : new String("Ignoring region with malformed extent: "));
                                            fVar = null;
                                        }
                                    } else if (matcher2.matches()) {
                                        if (strN7.length() != 0) {
                                            str = "Ignoring region with unsupported extent: ".concat(strN7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                        LogInstrumentation.w("TtmlDecoder", str);
                                    } else if (f1Var == null) {
                                        if (strN7.length() != 0) {
                                            str2 = "Ignoring region with missing tts:extent: ".concat(strN7);
                                        } else {
                                            str2 = new String("Ignoring region with missing tts:extent: ");
                                        }
                                        LogInstrumentation.w("TtmlDecoder", str2);
                                    } else {
                                        try {
                                            String strGroup5 = matcher2.group(1);
                                            strGroup5.getClass();
                                            int i6 = Integer.parseInt(strGroup5);
                                            String strGroup6 = matcher2.group(2);
                                            strGroup6.getClass();
                                            int i7 = Integer.parseInt(strGroup6);
                                            f4 = i6 / f1Var.b;
                                            f5 = i7 / f1Var.f5574c;
                                        } catch (NumberFormatException unused2) {
                                            LogInstrumentation.w("TtmlDecoder", strN7.length() != 0 ? "Ignoring region with malformed extent: ".concat(strN7) : new String("Ignoring region with malformed extent: "));
                                            fVar = null;
                                        }
                                    }
                                    float f7 = f4;
                                    strN3 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "displayAlign");
                                    if (strN3 != null) {
                                        strF2 = n.f(strN3);
                                        strF2.getClass();
                                        if (!strF2.equals(ComposeSessionReplayConstants.CSS.CENTER)) {
                                            f6 = f3 + (f5 / 2.0f);
                                            i2 = 1;
                                        } else if (strF2.equals("after")) {
                                            f6 = f3 + f5;
                                            i2 = 2;
                                        } else {
                                            f6 = f3;
                                            i2 = 0;
                                        }
                                    } else {
                                        f6 = f3;
                                        i2 = 0;
                                    }
                                    float f8 = 1.0f / lVar.b;
                                    strN4 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "writingMode");
                                    if (strN4 != null) {
                                        strF = n.f(strN4);
                                        strF.getClass();
                                        switch (strF) {
                                            case "tb":
                                            case "tblr":
                                                i3 = i5;
                                                break;
                                            case "tbrl":
                                                i3 = 1;
                                                break;
                                            default:
                                                i5 = Integer.MIN_VALUE;
                                                i3 = i5;
                                                break;
                                        }
                                    } else {
                                        i5 = Integer.MIN_VALUE;
                                        i3 = i5;
                                    }
                                    fVar = new f(strN6, f2, f6, 0, i2, f7, f5, 1, f8, i3);
                                } else {
                                    LogInstrumentation.w("TtmlDecoder", "Ignoring region without an extent");
                                }
                            } catch (NumberFormatException unused3) {
                                LogInstrumentation.w("TtmlDecoder", strN7.length() != 0 ? "Ignoring region with malformed origin: ".concat(strN7) : new String("Ignoring region with malformed origin: "));
                            }
                        } else if (!matcher4.matches()) {
                            LogInstrumentation.w("TtmlDecoder", strN7.length() != 0 ? "Ignoring region with unsupported origin: ".concat(strN7) : new String("Ignoring region with unsupported origin: "));
                        } else if (f1Var == null) {
                            LogInstrumentation.w("TtmlDecoder", strN7.length() != 0 ? "Ignoring region with missing tts:extent: ".concat(strN7) : new String("Ignoring region with missing tts:extent: "));
                        } else {
                            try {
                                String strGroup7 = matcher4.group(1);
                                strGroup7.getClass();
                                int i8 = Integer.parseInt(strGroup7);
                                String strGroup8 = matcher4.group(2);
                                strGroup8.getClass();
                                int i9 = Integer.parseInt(strGroup8);
                                float f9 = i8 / f1Var.b;
                                f3 = i9 / f1Var.f5574c;
                                f2 = f9;
                                strN2 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "extent");
                                if (strN2 != null) {
                                    matcher = pattern.matcher(strN2);
                                    matcher2 = pattern2.matcher(strN2);
                                    if (matcher.matches()) {
                                        String strGroup9 = matcher.group(1);
                                        strGroup9.getClass();
                                        f4 = Float.parseFloat(strGroup9) / 100.0f;
                                        String strGroup10 = matcher.group(2);
                                        strGroup10.getClass();
                                        f5 = Float.parseFloat(strGroup10) / 100.0f;
                                    } else if (matcher2.matches()) {
                                        if (strN7.length() != 0) {
                                            str = "Ignoring region with unsupported extent: ".concat(strN7);
                                        } else {
                                            str = new String("Ignoring region with unsupported extent: ");
                                        }
                                        LogInstrumentation.w("TtmlDecoder", str);
                                    } else if (f1Var == null) {
                                        if (strN7.length() != 0) {
                                            str2 = "Ignoring region with missing tts:extent: ".concat(strN7);
                                        } else {
                                            str2 = new String("Ignoring region with missing tts:extent: ");
                                        }
                                        LogInstrumentation.w("TtmlDecoder", str2);
                                    } else {
                                        String strGroup11 = matcher2.group(1);
                                        strGroup11.getClass();
                                        int i10 = Integer.parseInt(strGroup11);
                                        String strGroup12 = matcher2.group(2);
                                        strGroup12.getClass();
                                        int i11 = Integer.parseInt(strGroup12);
                                        f4 = i10 / f1Var.b;
                                        f5 = i11 / f1Var.f5574c;
                                    }
                                    float f10 = f4;
                                    strN3 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "displayAlign");
                                    if (strN3 != null) {
                                        strF2 = n.f(strN3);
                                        strF2.getClass();
                                        if (!strF2.equals(ComposeSessionReplayConstants.CSS.CENTER)) {
                                            f6 = f3 + (f5 / 2.0f);
                                            i2 = 1;
                                        } else if (strF2.equals("after")) {
                                            f6 = f3;
                                            i2 = 0;
                                        } else {
                                            f6 = f3 + f5;
                                            i2 = 2;
                                        }
                                    } else {
                                        f6 = f3;
                                        i2 = 0;
                                    }
                                    float f11 = 1.0f / lVar.b;
                                    strN4 = com.google.android.exoplayer2.util.c.n(xmlPullParser, "writingMode");
                                    if (strN4 != null) {
                                        strF = n.f(strN4);
                                        strF.getClass();
                                        switch (strF) {
                                            case 3694:
                                                if (!strF.equals("tb")) {
                                                }
                                                break;
                                            case 3553396:
                                                if (!strF.equals("tblr")) {
                                                }
                                                break;
                                            case 3553576:
                                                if (!strF.equals("tbrl")) {
                                                }
                                                break;
                                            default:
                                                break;
                                        }
                                        /*  JADX ERROR: Method code generation error
                                            java.lang.NullPointerException: Switch insn not found in header
                                            	at java.base/java.util.Objects.requireNonNull(Objects.java:235)
                                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:320)
                                            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeLoop(RegionGen.java:216)
                                            	at jadx.core.dex.regions.loops.LoopRegion.generate(LoopRegion.java:173)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                                            */
                                        /*
                                            Method dump skipped, instruction units count: 738
                                            To view this dump add '--comments-level debug' option
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.text.ttml.d.m(org.xmlpull.v1.XmlPullParser, java.util.HashMap, com.airbnb.lottie.parser.l, androidx.compose.material.f1, java.util.HashMap, java.util.HashMap):void");
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:6:0x003c  */
                                    public static e n(XmlPullParser xmlPullParser, e eVar, HashMap map, c cVar) throws SubtitleDecoderException {
                                        long j2;
                                        String[] strArrSplit;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        String[] strArr = null;
                                        g gVarO = o(xmlPullParser, null);
                                        String strSubstring = null;
                                        String str = "";
                                        long jP = -9223372036854775807L;
                                        long jP2 = -9223372036854775807L;
                                        long jP3 = -9223372036854775807L;
                                        for (int i2 = 0; i2 < attributeCount; i2++) {
                                            String attributeName = xmlPullParser.getAttributeName(i2);
                                            String attributeValue = xmlPullParser.getAttributeValue(i2);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "region":
                                                    if (map.containsKey(attributeValue)) {
                                                        str = attributeValue;
                                                        continue;
                                                    }
                                                    break;
                                                case "dur":
                                                    jP3 = p(attributeValue, cVar);
                                                    break;
                                                case "end":
                                                    jP2 = p(attributeValue, cVar);
                                                    break;
                                                case "begin":
                                                    jP = p(attributeValue, cVar);
                                                    break;
                                                case "style":
                                                    String strTrim = attributeValue.trim();
                                                    if (strTrim.isEmpty()) {
                                                        strArrSplit = new String[0];
                                                    } else {
                                                        int i3 = x.f19759a;
                                                        strArrSplit = strTrim.split("\\s+", -1);
                                                    }
                                                    if (strArrSplit.length > 0) {
                                                        strArr = strArrSplit;
                                                        break;
                                                    }
                                                    break;
                                                case "backgroundImage":
                                                    if (attributeValue.startsWith(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) {
                                                        strSubstring = attributeValue.substring(1);
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                        if (eVar != null) {
                                            long j3 = eVar.f19161d;
                                            if (j3 != -9223372036854775807L) {
                                                if (jP != -9223372036854775807L) {
                                                    jP += j3;
                                                }
                                                if (jP2 != -9223372036854775807L) {
                                                    jP2 += j3;
                                                }
                                            }
                                        }
                                        if (jP2 != -9223372036854775807L) {
                                            j2 = jP2;
                                        } else {
                                            if (jP3 != -9223372036854775807L) {
                                                jP2 = jP + jP3;
                                            } else if (eVar != null) {
                                                long j4 = eVar.f19162e;
                                                if (j4 != -9223372036854775807L) {
                                                    j2 = j4;
                                                }
                                            }
                                            j2 = jP2;
                                        }
                                        return new e(xmlPullParser.getName(), null, jP, j2, gVarO, strArr, str, strSubstring, eVar);
                                    }

                                    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                                    /* JADX WARN: Code duplicated, block: B:116:0x019d  */
                                    /* JADX WARN: Code duplicated, block: B:137:0x01fd  */
                                    /* JADX WARN: Code duplicated, block: B:139:0x0211  */
                                    /* JADX WARN: Code duplicated, block: B:145:0x021f  */
                                    /* JADX WARN: Code duplicated, block: B:148:0x022d  */
                                    /* JADX WARN: Code duplicated, block: B:153:0x024c  */
                                    /* JADX WARN: Code duplicated, block: B:155:0x025d  */
                                    /* JADX WARN: Code duplicated, block: B:158:0x0263  */
                                    /* JADX WARN: Code duplicated, block: B:161:0x026d  */
                                    /* JADX WARN: Code duplicated, block: B:165:0x0283  */
                                    /* JADX WARN: Code duplicated, block: B:167:0x0288  */
                                    /* JADX WARN: Code duplicated, block: B:170:0x028e  */
                                    /* JADX WARN: Code duplicated, block: B:173:0x0298  */
                                    /* JADX WARN: Code duplicated, block: B:175:0x02a0  */
                                    /* JADX WARN: Code duplicated, block: B:176:0x02a2  */
                                    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
                                    /* JADX WARN: Code duplicated, block: B:72:0x0103  */
                                    public static g o(XmlPullParser xmlPullParser, g gVar) {
                                        byte b;
                                        int i2;
                                        n1 n1VarM;
                                        n1 n1VarM2;
                                        n1 n1VarM3;
                                        String str;
                                        int iHashCode;
                                        String str2;
                                        int iHashCode2;
                                        int i3;
                                        b bVar;
                                        String str3;
                                        int iHashCode3;
                                        int attributeCount = xmlPullParser.getAttributeCount();
                                        g gVarH = gVar;
                                        for (int i4 = 0; i4 < attributeCount; i4++) {
                                            String attributeValue = xmlPullParser.getAttributeValue(i4);
                                            String attributeName = xmlPullParser.getAttributeName(i4);
                                            attributeName.getClass();
                                            switch (attributeName) {
                                                case "fontStyle":
                                                    b = 0;
                                                    break;
                                                case "fontFamily":
                                                    b = 1;
                                                    break;
                                                case "textAlign":
                                                    b = 2;
                                                    break;
                                                case "textDecoration":
                                                    b = 3;
                                                    break;
                                                case "fontWeight":
                                                    b = 4;
                                                    break;
                                                case "id":
                                                    b = 5;
                                                    break;
                                                case "ruby":
                                                    b = 6;
                                                    break;
                                                case "color":
                                                    b = 7;
                                                    break;
                                                case "shear":
                                                    b = 8;
                                                    break;
                                                case "textCombine":
                                                    b = 9;
                                                    break;
                                                case "fontSize":
                                                    b = 10;
                                                    break;
                                                case "textEmphasis":
                                                    b = 11;
                                                    break;
                                                case "rubyPosition":
                                                    b = 12;
                                                    break;
                                                case "backgroundColor":
                                                    b = 13;
                                                    break;
                                                case "multiRowAlign":
                                                    b = 14;
                                                    break;
                                                default:
                                                    b = -1;
                                                    break;
                                            }
                                            Layout.Alignment alignment = null;
                                            switch (b) {
                                                case 0:
                                                    gVarH = h(gVarH);
                                                    gVarH.f19187i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 1:
                                                    gVarH = h(gVarH);
                                                    gVarH.f19180a = attributeValue;
                                                    break;
                                                case 2:
                                                    gVarH = h(gVarH);
                                                    String strF = n.f(attributeValue);
                                                    strF.getClass();
                                                    switch (strF) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarH.o = alignment;
                                                    break;
                                                case 3:
                                                    String strF2 = n.f(attributeValue);
                                                    strF2.getClass();
                                                    switch (strF2) {
                                                        case "nounderline":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19185g = 0;
                                                            break;
                                                        case "underline":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19185g = 1;
                                                            break;
                                                        case "nolinethrough":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19184f = 0;
                                                            break;
                                                        case "linethrough":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19184f = 1;
                                                            break;
                                                    }
                                                    break;
                                                case 4:
                                                    gVarH = h(gVarH);
                                                    gVarH.f19186h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                                                    break;
                                                case 5:
                                                    if (ComposeSessionReplayConstants.CSS.STYLE.equals(xmlPullParser.getName())) {
                                                        gVarH = h(gVarH);
                                                        gVarH.f19190l = attributeValue;
                                                    }
                                                    break;
                                                case 6:
                                                    String strF3 = n.f(attributeValue);
                                                    strF3.getClass();
                                                    switch (strF3) {
                                                        case "baseContainer":
                                                        case "base":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19191m = 2;
                                                            break;
                                                        case "container":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19191m = 1;
                                                            break;
                                                        case "delimiter":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19191m = 4;
                                                            break;
                                                        case "textContainer":
                                                        case "text":
                                                            gVarH = h(gVarH);
                                                            gVarH.f19191m = 3;
                                                            break;
                                                    }
                                                    break;
                                                case 7:
                                                    gVarH = h(gVarH);
                                                    try {
                                                        gVarH.b = com.google.android.exoplayer2.util.d.a(attributeValue, false);
                                                        gVarH.f19181c = true;
                                                    } catch (IllegalArgumentException unused) {
                                                        String strValueOf = String.valueOf(attributeValue);
                                                        LogInstrumentation.w("TtmlDecoder", strValueOf.length() != 0 ? "Failed parsing color value: ".concat(strValueOf) : new String("Failed parsing color value: "));
                                                    }
                                                    break;
                                                case 8:
                                                    g gVarH2 = h(gVarH);
                                                    Matcher matcher = q.matcher(attributeValue);
                                                    float fMin = Float.MAX_VALUE;
                                                    if (matcher.matches()) {
                                                        try {
                                                            String strGroup = matcher.group(1);
                                                            strGroup.getClass();
                                                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup)));
                                                        } catch (NumberFormatException e2) {
                                                            String strValueOf2 = String.valueOf(attributeValue);
                                                            com.google.android.exoplayer2.util.b.r("TtmlDecoder", strValueOf2.length() != 0 ? "Failed to parse shear: ".concat(strValueOf2) : new String("Failed to parse shear: "), e2);
                                                        }
                                                    } else {
                                                        String strValueOf3 = String.valueOf(attributeValue);
                                                        LogInstrumentation.w("TtmlDecoder", strValueOf3.length() != 0 ? "Invalid value for shear: ".concat(strValueOf3) : new String("Invalid value for shear: "));
                                                    }
                                                    gVarH2.s = fMin;
                                                    gVarH = gVarH2;
                                                    break;
                                                case 9:
                                                    String strF4 = n.f(attributeValue);
                                                    strF4.getClass();
                                                    if (strF4.equals("all")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.q = 1;
                                                    } else if (strF4.equals("none")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.q = 0;
                                                    }
                                                    break;
                                                case 10:
                                                    try {
                                                        gVarH = h(gVarH);
                                                        k(attributeValue, gVarH);
                                                    } catch (SubtitleDecoderException unused2) {
                                                        String strValueOf4 = String.valueOf(attributeValue);
                                                        LogInstrumentation.w("TtmlDecoder", strValueOf4.length() != 0 ? "Failed parsing fontSize value: ".concat(strValueOf4) : new String("Failed parsing fontSize value: "));
                                                    }
                                                    break;
                                                case 11:
                                                    gVarH = h(gVarH);
                                                    Pattern pattern = b.f19149d;
                                                    if (attributeValue == null) {
                                                        bVar = null;
                                                    } else {
                                                        String strF5 = n.f(attributeValue.trim());
                                                        if (strF5.isEmpty()) {
                                                            bVar = null;
                                                        } else {
                                                            ImmutableSet immutableSetM = ImmutableSet.m(TextUtils.split(strF5, b.f19149d));
                                                            String str4 = (String) s1.c("outside", in.swiggy.android.instamart_widgets.di.b.M(b.f19153h, immutableSetM));
                                                            int iHashCode4 = str4.hashCode();
                                                            if (iHashCode4 != -1392885889) {
                                                                if (iHashCode4 != -1106037339) {
                                                                    if (iHashCode4 == 92734940 && str4.equals("after")) {
                                                                        i2 = 2;
                                                                    }
                                                                } else if (str4.equals("outside")) {
                                                                    i2 = -2;
                                                                }
                                                                n1VarM = in.swiggy.android.instamart_widgets.di.b.M(b.f19150e, immutableSetM);
                                                                if (n1VarM.isEmpty()) {
                                                                    n1VarM2 = in.swiggy.android.instamart_widgets.di.b.M(b.f19152g, immutableSetM);
                                                                    n1VarM3 = in.swiggy.android.instamart_widgets.di.b.M(b.f19151f, immutableSetM);
                                                                    if (n1VarM2.isEmpty() || !n1VarM3.isEmpty()) {
                                                                        str = (String) s1.c("filled", n1VarM2);
                                                                        iHashCode = str.hashCode();
                                                                        if (iHashCode != -1274499742) {
                                                                            int i5 = (iHashCode != 3417674 && str.equals(in.swiggy.android.tejas.oldapi.models.help.b.OPEN)) ? 2 : 1;
                                                                            str2 = (String) s1.c("circle", n1VarM3);
                                                                            iHashCode2 = str2.hashCode();
                                                                            if (iHashCode2 != -1360216880) {
                                                                                if (iHashCode2 != -905816648) {
                                                                                    if (iHashCode2 == 99657 && str2.equals("dot")) {
                                                                                        i3 = 2;
                                                                                    }
                                                                                } else if (str2.equals("sesame")) {
                                                                                    i3 = 3;
                                                                                }
                                                                                bVar = new b(i3, i5, i2);
                                                                            } else {
                                                                                str2.equals("circle");
                                                                            }
                                                                            i3 = 1;
                                                                            bVar = new b(i3, i5, i2);
                                                                        } else {
                                                                            str.equals("filled");
                                                                        }
                                                                        str2 = (String) s1.c("circle", n1VarM3);
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i3 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i3 = 3;
                                                                            }
                                                                            bVar = new b(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        bVar = new b(i3, i5, i2);
                                                                    } else {
                                                                        bVar = new b(-1, 0, i2);
                                                                    }
                                                                } else {
                                                                    str3 = (String) new y0(n1VarM).next();
                                                                    iHashCode3 = str3.hashCode();
                                                                    if (iHashCode3 != 3005871) {
                                                                        int i6 = (iHashCode3 != 3387192 && str3.equals("none")) ? 0 : -1;
                                                                        bVar = new b(i6, 0, i2);
                                                                    } else {
                                                                        str3.equals(ComposeSessionReplayConstants.CSS.AUTO);
                                                                    }
                                                                    bVar = new b(i6, 0, i2);
                                                                }
                                                            } else {
                                                                str4.equals("before");
                                                            }
                                                            i2 = 1;
                                                            n1VarM = in.swiggy.android.instamart_widgets.di.b.M(b.f19150e, immutableSetM);
                                                            if (n1VarM.isEmpty()) {
                                                                str3 = (String) new y0(n1VarM).next();
                                                                iHashCode3 = str3.hashCode();
                                                                if (iHashCode3 != 3005871) {
                                                                    if (iHashCode3 != 3387192) {
                                                                    }
                                                                    bVar = new b(i6, 0, i2);
                                                                } else {
                                                                    str3.equals(ComposeSessionReplayConstants.CSS.AUTO);
                                                                }
                                                                bVar = new b(i6, 0, i2);
                                                            } else {
                                                                n1VarM2 = in.swiggy.android.instamart_widgets.di.b.M(b.f19152g, immutableSetM);
                                                                n1VarM3 = in.swiggy.android.instamart_widgets.di.b.M(b.f19151f, immutableSetM);
                                                                if (n1VarM2.isEmpty()) {
                                                                    str = (String) s1.c("filled", n1VarM2);
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        str2 = (String) s1.c("circle", n1VarM3);
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i3 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i3 = 3;
                                                                            }
                                                                            bVar = new b(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        bVar = new b(i3, i5, i2);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    str2 = (String) s1.c("circle", n1VarM3);
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i3 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i3 = 3;
                                                                        }
                                                                        bVar = new b(i3, i5, i2);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i3 = 1;
                                                                    bVar = new b(i3, i5, i2);
                                                                } else {
                                                                    str = (String) s1.c("filled", n1VarM2);
                                                                    iHashCode = str.hashCode();
                                                                    if (iHashCode != -1274499742) {
                                                                        if (iHashCode != 3417674) {
                                                                        }
                                                                        str2 = (String) s1.c("circle", n1VarM3);
                                                                        iHashCode2 = str2.hashCode();
                                                                        if (iHashCode2 != -1360216880) {
                                                                            if (iHashCode2 != -905816648) {
                                                                                if (iHashCode2 == 99657) {
                                                                                    i3 = 2;
                                                                                }
                                                                            } else if (str2.equals("sesame")) {
                                                                                i3 = 3;
                                                                            }
                                                                            bVar = new b(i3, i5, i2);
                                                                        } else {
                                                                            str2.equals("circle");
                                                                        }
                                                                        i3 = 1;
                                                                        bVar = new b(i3, i5, i2);
                                                                    } else {
                                                                        str.equals("filled");
                                                                    }
                                                                    str2 = (String) s1.c("circle", n1VarM3);
                                                                    iHashCode2 = str2.hashCode();
                                                                    if (iHashCode2 != -1360216880) {
                                                                        if (iHashCode2 != -905816648) {
                                                                            if (iHashCode2 == 99657) {
                                                                                i3 = 2;
                                                                            }
                                                                        } else if (str2.equals("sesame")) {
                                                                            i3 = 3;
                                                                        }
                                                                        bVar = new b(i3, i5, i2);
                                                                    } else {
                                                                        str2.equals("circle");
                                                                    }
                                                                    i3 = 1;
                                                                    bVar = new b(i3, i5, i2);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    gVarH.r = bVar;
                                                    break;
                                                case 12:
                                                    String strF6 = n.f(attributeValue);
                                                    strF6.getClass();
                                                    if (strF6.equals("before")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.n = 1;
                                                    } else if (strF6.equals("after")) {
                                                        gVarH = h(gVarH);
                                                        gVarH.n = 2;
                                                    }
                                                    break;
                                                case 13:
                                                    gVarH = h(gVarH);
                                                    try {
                                                        gVarH.f19182d = com.google.android.exoplayer2.util.d.a(attributeValue, false);
                                                        gVarH.f19183e = true;
                                                    } catch (IllegalArgumentException unused3) {
                                                        String strValueOf5 = String.valueOf(attributeValue);
                                                        LogInstrumentation.w("TtmlDecoder", strValueOf5.length() != 0 ? "Failed parsing background value: ".concat(strValueOf5) : new String("Failed parsing background value: "));
                                                    }
                                                    break;
                                                case 14:
                                                    gVarH = h(gVarH);
                                                    String strF7 = n.f(attributeValue);
                                                    strF7.getClass();
                                                    switch (strF7) {
                                                        case "center":
                                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                                            break;
                                                        case "end":
                                                        case "right":
                                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                            break;
                                                        case "left":
                                                        case "start":
                                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                                            break;
                                                    }
                                                    gVarH.p = alignment;
                                                    break;
                                            }
                                        }
                                        return gVarH;
                                    }

                                    public static long p(String str, c cVar) throws SubtitleDecoderException {
                                        double d2;
                                        double d3;
                                        Matcher matcher = n.matcher(str);
                                        if (matcher.matches()) {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            double d4 = Long.parseLong(strGroup) * 3600;
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            double d5 = d4 + (Long.parseLong(strGroup2) * 60);
                                            String strGroup3 = matcher.group(3);
                                            strGroup3.getClass();
                                            double d6 = d5 + Long.parseLong(strGroup3);
                                            String strGroup4 = matcher.group(4);
                                            double d7 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                                            double d8 = d6 + (strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d);
                                            String strGroup5 = matcher.group(5);
                                            double d9 = d8 + (strGroup5 != null ? Long.parseLong(strGroup5) / cVar.f19156a : 0.0d);
                                            String strGroup6 = matcher.group(6);
                                            if (strGroup6 != null) {
                                                d7 = (Long.parseLong(strGroup6) / ((double) cVar.b)) / ((double) cVar.f19156a);
                                            }
                                            return (long) ((d9 + d7) * 1000000.0d);
                                        }
                                        Matcher matcher2 = o.matcher(str);
                                        if (!matcher2.matches()) {
                                            String strValueOf = String.valueOf(str);
                                            throw new SubtitleDecoderException(strValueOf.length() != 0 ? "Malformed time expression: ".concat(strValueOf) : new String("Malformed time expression: "));
                                        }
                                        String strGroup7 = matcher2.group(1);
                                        strGroup7.getClass();
                                        double d10 = Double.parseDouble(strGroup7);
                                        String strGroup8 = matcher2.group(2);
                                        strGroup8.getClass();
                                        switch (strGroup8) {
                                            case "f":
                                                d2 = cVar.f19156a;
                                                d10 /= d2;
                                                return (long) (d10 * 1000000.0d);
                                            case "h":
                                                d3 = 3600.0d;
                                                break;
                                            case "m":
                                                d3 = 60.0d;
                                                break;
                                            case "t":
                                                d2 = cVar.f19157c;
                                                d10 /= d2;
                                                return (long) (d10 * 1000000.0d);
                                            case "ms":
                                                d2 = 1000.0d;
                                                d10 /= d2;
                                                return (long) (d10 * 1000000.0d);
                                            default:
                                                return (long) (d10 * 1000000.0d);
                                        }
                                        d10 *= d3;
                                        return (long) (d10 * 1000000.0d);
                                    }

                                    public static f1 q(XmlPullParser xmlPullParser) {
                                        String strN = com.google.android.exoplayer2.util.c.n(xmlPullParser, "extent");
                                        if (strN == null) {
                                            return null;
                                        }
                                        Matcher matcher = s.matcher(strN);
                                        if (!matcher.matches()) {
                                            LogInstrumentation.w("TtmlDecoder", strN.length() != 0 ? "Ignoring non-pixel tts extent: ".concat(strN) : new String("Ignoring non-pixel tts extent: "));
                                            return null;
                                        }
                                        try {
                                            String strGroup = matcher.group(1);
                                            strGroup.getClass();
                                            int i2 = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            strGroup2.getClass();
                                            return new f1(i2, Integer.parseInt(strGroup2), 4);
                                        } catch (NumberFormatException unused) {
                                            LogInstrumentation.w("TtmlDecoder", strN.length() != 0 ? "Ignoring malformed tts extent: ".concat(strN) : new String("Ignoring malformed tts extent: "));
                                            return null;
                                        }
                                    }

                                    @Override // com.google.android.exoplayer2.text.e
                                    public final com.google.android.exoplayer2.text.f e(int i2, boolean z, byte[] bArr) throws SubtitleDecoderException {
                                        com.google.android.exoplayer2.text.f fVar;
                                        com.google.android.exoplayer2.text.f fVar2 = null;
                                        try {
                                            try {
                                                XmlPullParser xmlPullParserNewPullParser = this.f19158m.newPullParser();
                                                HashMap map = new HashMap();
                                                HashMap map2 = new HashMap();
                                                HashMap map3 = new HashMap();
                                                map2.put("", new f("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
                                                xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, 0, i2), null);
                                                ArrayDeque arrayDeque = new ArrayDeque();
                                                int eventType = xmlPullParserNewPullParser.getEventType();
                                                c cVarL = u;
                                                l lVar = v;
                                                k kVar = null;
                                                f1 f1VarQ = null;
                                                int i3 = 0;
                                                l lVarJ = lVar;
                                                while (eventType != 1) {
                                                    e eVar = (e) arrayDeque.peek();
                                                    if (i3 == 0) {
                                                        fVar = fVar2;
                                                        try {
                                                            String name = xmlPullParserNewPullParser.getName();
                                                            if (eventType == 2) {
                                                                if ("tt".equals(name)) {
                                                                    cVarL = l(xmlPullParserNewPullParser);
                                                                    lVarJ = j(xmlPullParserNewPullParser, lVar);
                                                                    f1VarQ = q(xmlPullParserNewPullParser);
                                                                }
                                                                f1 f1Var = f1VarQ;
                                                                c cVar = cVarL;
                                                                if (i(name)) {
                                                                    if ("head".equals(name)) {
                                                                        m(xmlPullParserNewPullParser, map, lVarJ, f1Var, map2, map3);
                                                                    } else {
                                                                        try {
                                                                            e eVarN = n(xmlPullParserNewPullParser, eVar, map2, cVar);
                                                                            arrayDeque.push(eVarN);
                                                                            if (eVar != null) {
                                                                                if (eVar.f19170m == null) {
                                                                                    eVar.f19170m = new ArrayList();
                                                                                }
                                                                                eVar.f19170m.add(eVarN);
                                                                            }
                                                                        } catch (SubtitleDecoderException e2) {
                                                                            com.google.android.exoplayer2.util.b.r("TtmlDecoder", "Suppressing parser error", e2);
                                                                            i3++;
                                                                        }
                                                                    }
                                                                    f1VarQ = f1Var;
                                                                    cVarL = cVar;
                                                                } else {
                                                                    String strValueOf = String.valueOf(xmlPullParserNewPullParser.getName());
                                                                    LogInstrumentation.i("TtmlDecoder", strValueOf.length() != 0 ? "Ignoring unsupported tag: ".concat(strValueOf) : new String("Ignoring unsupported tag: "));
                                                                }
                                                                i3++;
                                                                f1VarQ = f1Var;
                                                                cVarL = cVar;
                                                            } else if (eventType == 4) {
                                                                eVar.getClass();
                                                                e eVarA = e.a(xmlPullParserNewPullParser.getText());
                                                                if (eVar.f19170m == null) {
                                                                    eVar.f19170m = new ArrayList();
                                                                }
                                                                eVar.f19170m.add(eVarA);
                                                            } else if (eventType == 3) {
                                                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                                                    e eVar2 = (e) arrayDeque.peek();
                                                                    eVar2.getClass();
                                                                    kVar = new k(eVar2, map, map2, map3);
                                                                }
                                                                arrayDeque.pop();
                                                            }
                                                        } catch (IOException e3) {
                                                            e = e3;
                                                            kotlinx.io.a.l("Unexpected error when reading input.", e);
                                                            return fVar;
                                                        }
                                                    } else {
                                                        fVar = fVar2;
                                                        if (eventType == 2) {
                                                            i3++;
                                                        } else if (eventType == 3) {
                                                            i3--;
                                                        }
                                                    }
                                                    xmlPullParserNewPullParser.next();
                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                    fVar2 = fVar;
                                                }
                                                fVar = fVar2;
                                                if (kVar != null) {
                                                    return kVar;
                                                }
                                                throw new SubtitleDecoderException("No TTML subtitles found");
                                            } catch (XmlPullParserException e4) {
                                                throw new SubtitleDecoderException("Unable to decode source", e4);
                                            }
                                        } catch (IOException e5) {
                                            e = e5;
                                            fVar = fVar2;
                                        }
                                    }
                                }

package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.util.Xml;
import androidx.camera.camera2.internal.t2;
import com.appsflyer.attribution.RequestError;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class j2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f15783d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q1 f15781a = null;
    public v0 b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15782c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15784e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SVGParser$SVGElem f15785f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public StringBuilder f15786g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f15787h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public StringBuilder f15788i = null;

    public static Matrix A(String str) throws SVGParseException {
        Matrix matrix = new Matrix();
        h2 h2Var = new h2(str);
        h2Var.y();
        while (!h2Var.m()) {
            String str2 = (String) h2Var.f15774c;
            String strSubstring = null;
            if (!h2Var.m()) {
                int i2 = h2Var.f15773a;
                int iCharAt = str2.charAt(i2);
                while (true) {
                    if ((iCharAt >= 97 && iCharAt <= 122) || (iCharAt >= 65 && iCharAt <= 90)) {
                        iCharAt = h2Var.g();
                    }
                }
                int i3 = h2Var.f15773a;
                while (h2.o(iCharAt)) {
                    iCharAt = h2Var.g();
                }
                if (iCharAt == 40) {
                    h2Var.f15773a++;
                    strSubstring = str2.substring(i2, i3);
                } else {
                    h2Var.f15773a = i2;
                }
            }
            if (strSubstring == null) {
                throw new SVGParseException("Bad transform function encountered in transform list: ".concat(str));
            }
            switch (strSubstring) {
                case "matrix":
                    h2Var.y();
                    float fQ = h2Var.q();
                    h2Var.x();
                    float fQ2 = h2Var.q();
                    h2Var.x();
                    float fQ3 = h2Var.q();
                    h2Var.x();
                    float fQ4 = h2Var.q();
                    h2Var.x();
                    float fQ5 = h2Var.q();
                    h2Var.x();
                    float fQ6 = h2Var.q();
                    h2Var.y();
                    if (Float.isNaN(fQ6) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    Matrix matrix2 = new Matrix();
                    matrix2.setValues(new float[]{fQ, fQ3, fQ5, fQ2, fQ4, fQ6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f});
                    matrix.preConcat(matrix2);
                    break;
                    break;
                case "rotate":
                    h2Var.y();
                    float fQ7 = h2Var.q();
                    float fW = h2Var.w();
                    float fW2 = h2Var.w();
                    h2Var.y();
                    if (Float.isNaN(fQ7) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (Float.isNaN(fW)) {
                        matrix.preRotate(fQ7);
                    } else {
                        if (Float.isNaN(fW2)) {
                            throw new SVGParseException("Invalid transform list: ".concat(str));
                        }
                        matrix.preRotate(fQ7, fW, fW2);
                    }
                    break;
                    break;
                case "scale":
                    h2Var.y();
                    float fQ8 = h2Var.q();
                    float fW3 = h2Var.w();
                    h2Var.y();
                    if (Float.isNaN(fQ8) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fW3)) {
                        matrix.preScale(fQ8, fW3);
                    } else {
                        matrix.preScale(fQ8, fQ8);
                    }
                    break;
                    break;
                case "skewX":
                    h2Var.y();
                    float fQ9 = h2Var.q();
                    h2Var.y();
                    if (Float.isNaN(fQ9) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew((float) Math.tan(Math.toRadians(fQ9)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    break;
                    break;
                case "skewY":
                    h2Var.y();
                    float fQ10 = h2Var.q();
                    h2Var.y();
                    if (Float.isNaN(fQ10) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    matrix.preSkew(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (float) Math.tan(Math.toRadians(fQ10)));
                    break;
                    break;
                case "translate":
                    h2Var.y();
                    float fQ11 = h2Var.q();
                    float fW4 = h2Var.w();
                    h2Var.y();
                    if (Float.isNaN(fQ11) || !h2Var.j(')')) {
                        throw new SVGParseException("Invalid transform list: ".concat(str));
                    }
                    if (!Float.isNaN(fW4)) {
                        matrix.preTranslate(fQ11, fW4);
                    } else {
                        matrix.preTranslate(fQ11, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    break;
                    break;
                default:
                    throw new SVGParseException(defpackage.w.D("Invalid transform list fn: ", strSubstring, ")"));
            }
            if (h2Var.m()) {
                return matrix;
            }
            h2Var.x();
        }
        return matrix;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:128:0x0297  */
    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:155:0x02de  */
    /* JADX WARN: Code duplicated, block: B:190:0x0346  */
    /* JADX WARN: Code duplicated, block: B:224:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:283:0x046e  */
    public static void E(r0 r0Var, String str, String str2) {
        d0 d0VarR;
        String strU;
        d0 d0VarT;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int i2 = b2.b[SVGParser$SVGAttr.fromString(str).ordinal()];
        v vVar = v.f15841a;
        SVG$Style$FillRule sVG$Style$FillRule = null;
        d0 d0VarT2 = null;
        SVG$Style$RenderQuality sVG$Style$RenderQuality = null;
        SVG$Style$VectorEffect sVG$Style$VectorEffect = null;
        SVG$Style$FillRule sVG$Style$FillRule2 = null;
        fVar = null;
        fVar = null;
        androidx.appcompat.view.f fVar = null;
        Boolean bool = null;
        SVG$Style$TextAnchor sVG$Style$TextAnchor = null;
        SVG$Style$TextDirection sVG$Style$TextDirection = null;
        SVG$Style$TextDecoration sVG$Style$TextDecoration = null;
        SVG$Style$FontStyle sVG$Style$FontStyle = null;
        String strSubstring = null;
        d0VarArr = null;
        d0VarArr = null;
        d0VarArr = null;
        d0VarArr = null;
        d0VarArr = null;
        d0[] d0VarArr = null;
        SVG$Style$LineJoin sVG$Style$LineJoin = null;
        SVG$Style$LineCap sVG$Style$LineCap = null;
        try {
            switch (i2) {
                case 47:
                    a1 a1VarX = x(str2);
                    r0Var.b = a1VarX;
                    if (a1VarX != null) {
                        r0Var.f15807a |= 1;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                    if ("nonzero".equals(str2)) {
                        sVG$Style$FillRule = SVG$Style$FillRule.NonZero;
                    } else if ("evenodd".equals(str2)) {
                        sVG$Style$FillRule = SVG$Style$FillRule.EvenOdd;
                    }
                    r0Var.f15808c = sVG$Style$FillRule;
                    if (sVG$Style$FillRule != null) {
                        r0Var.f15807a |= 2;
                    }
                    break;
                case 49:
                    Float fW = w(str2);
                    r0Var.f15809d = fW;
                    if (fW != null) {
                        r0Var.f15807a |= 4;
                    }
                    break;
                case 50:
                    a1 a1VarX2 = x(str2);
                    r0Var.f15810e = a1VarX2;
                    if (a1VarX2 != null) {
                        r0Var.f15807a |= 8;
                    }
                    break;
                case 51:
                    Float fW2 = w(str2);
                    r0Var.f15811f = fW2;
                    if (fW2 != null) {
                        r0Var.f15807a |= 16;
                    }
                    break;
                case 52:
                    r0Var.f15812g = t(str2);
                    r0Var.f15807a |= 32;
                    break;
                case 53:
                    if ("butt".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Butt;
                    } else if ("round".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Round;
                    } else if ("square".equals(str2)) {
                        sVG$Style$LineCap = SVG$Style$LineCap.Square;
                    }
                    r0Var.f15813h = sVG$Style$LineCap;
                    if (sVG$Style$LineCap != null) {
                        r0Var.f15807a |= 64;
                    }
                    break;
                case 54:
                    if ("miter".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Miter;
                    } else if ("round".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Round;
                    } else if ("bevel".equals(str2)) {
                        sVG$Style$LineJoin = SVG$Style$LineJoin.Bevel;
                    }
                    r0Var.f15814i = sVG$Style$LineJoin;
                    if (sVG$Style$LineJoin != null) {
                        r0Var.f15807a |= 128;
                    }
                    break;
                case 55:
                    r0Var.f15815j = Float.valueOf(q(str2));
                    r0Var.f15807a |= 256;
                    break;
                case 56:
                    if (!"none".equals(str2)) {
                        h2 h2Var = new h2(str2);
                        h2Var.y();
                        if (!h2Var.m() && (d0VarR = h2Var.r()) != null && !d0VarR.f()) {
                            float f2 = d0VarR.f15761a;
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(d0VarR);
                            while (true) {
                                if (!h2Var.m()) {
                                    h2Var.x();
                                    d0 d0VarR2 = h2Var.r();
                                    if (d0VarR2 != null && !d0VarR2.f()) {
                                        arrayList.add(d0VarR2);
                                        f2 += d0VarR2.f15761a;
                                    }
                                } else if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    d0VarArr = (d0[]) arrayList.toArray(new d0[arrayList.size()]);
                                }
                            }
                        }
                        r0Var.f15816k = d0VarArr;
                        if (d0VarArr != null) {
                            r0Var.f15807a |= 512;
                        }
                    } else {
                        r0Var.f15816k = null;
                        r0Var.f15807a |= 512;
                    }
                    break;
                case 57:
                    r0Var.f15817l = t(str2);
                    r0Var.f15807a |= FileUtils.ONE_KB;
                    break;
                case 58:
                    r0Var.f15818m = w(str2);
                    r0Var.f15807a |= 2048;
                    break;
                case 59:
                    r0Var.n = o(str2);
                    r0Var.f15807a |= 4096;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_CREATED /* 60 */:
                    if ("|caption|icon|menu|message-box|small-caption|status-bar|".contains(CLConstants.SALT_DELIMETER + str2 + '|')) {
                        h2 h2Var2 = new h2(str2);
                        Integer num = null;
                        SVG$Style$FontStyle sVG$Style$FontStyle2 = null;
                        String str3 = null;
                        while (true) {
                            strU = h2Var2.u(IOUtils.DIR_SEPARATOR_UNIX, false);
                            h2Var2.y();
                            if (strU == null) {
                                break;
                            } else if (num == null || sVG$Style$FontStyle2 == null) {
                                if (!strU.equals("normal") && (num != null || (num = (Integer) f2.f15769a.get(strU)) == null)) {
                                    if (sVG$Style$FontStyle2 == null) {
                                        switch (strU) {
                                            case "oblique":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Oblique;
                                                break;
                                            case "italic":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Italic;
                                                break;
                                            case "normal":
                                                sVG$Style$FontStyle2 = SVG$Style$FontStyle.Normal;
                                                break;
                                            default:
                                                sVG$Style$FontStyle2 = null;
                                                break;
                                        }
                                        if (sVG$Style$FontStyle2 != null) {
                                            continue;
                                        }
                                    }
                                    if (str3 == null && strU.equals("small-caps")) {
                                        str3 = strU;
                                    }
                                }
                            }
                        }
                        try {
                            d0VarT = (d0) e2.f15767a.get(strU);
                            if (d0VarT == null) {
                                d0VarT = t(strU);
                            }
                        } catch (SVGParseException unused) {
                            d0VarT = null;
                        }
                        if (h2Var2.j(IOUtils.DIR_SEPARATOR_UNIX)) {
                            h2Var2.y();
                            String strT = h2Var2.t();
                            if (strT != null) {
                                t(strT);
                            }
                            h2Var2.y();
                        }
                        if (!h2Var2.m()) {
                            int i3 = h2Var2.f15773a;
                            h2Var2.f15773a = h2Var2.b;
                            strSubstring = ((String) h2Var2.f15774c).substring(i3);
                        }
                        r0Var.o = r(strSubstring);
                        r0Var.p = d0VarT;
                        r0Var.q = Integer.valueOf(num == null ? in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST : num.intValue());
                        if (sVG$Style$FontStyle2 == null) {
                            sVG$Style$FontStyle2 = SVG$Style$FontStyle.Normal;
                        }
                        r0Var.r = sVG$Style$FontStyle2;
                        r0Var.f15807a |= 122880;
                        break;
                    }
                    break;
                case 61:
                    ArrayList arrayListR = r(str2);
                    r0Var.o = arrayListR;
                    if (arrayListR != null) {
                        r0Var.f15807a |= 8192;
                    }
                    break;
                case 62:
                    try {
                        d0 d0Var = (d0) e2.f15767a.get(str2);
                        d0VarT2 = d0Var == null ? t(str2) : d0Var;
                        break;
                    } catch (SVGParseException unused2) {
                    }
                    r0Var.p = d0VarT2;
                    if (d0VarT2 != null) {
                        r0Var.f15807a |= 16384;
                    }
                    break;
                case SkeinParameters.PARAM_TYPE_OUTPUT /* 63 */:
                    Integer num2 = (Integer) f2.f15769a.get(str2);
                    r0Var.q = num2;
                    if (num2 != null) {
                        r0Var.f15807a |= 32768;
                    }
                    break;
                case 64:
                    switch (str2) {
                        case "oblique":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Oblique;
                            break;
                        case "italic":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Italic;
                            break;
                        case "normal":
                            sVG$Style$FontStyle = SVG$Style$FontStyle.Normal;
                            break;
                    }
                    r0Var.r = sVG$Style$FontStyle;
                    if (sVG$Style$FontStyle != null) {
                        r0Var.f15807a |= 65536;
                    }
                    break;
                case 65:
                    switch (str2) {
                        case "line-through":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.LineThrough;
                            break;
                        case "underline":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Underline;
                            break;
                        case "none":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.None;
                            break;
                        case "blink":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Blink;
                            break;
                        case "overline":
                            sVG$Style$TextDecoration = SVG$Style$TextDecoration.Overline;
                            break;
                    }
                    r0Var.s = sVG$Style$TextDecoration;
                    if (sVG$Style$TextDecoration != null) {
                        r0Var.f15807a |= 131072;
                    }
                    break;
                case 66:
                    if (str2.equals("ltr")) {
                        sVG$Style$TextDirection = SVG$Style$TextDirection.LTR;
                    } else if (str2.equals("rtl")) {
                        sVG$Style$TextDirection = SVG$Style$TextDirection.RTL;
                    }
                    r0Var.t = sVG$Style$TextDirection;
                    if (sVG$Style$TextDirection != null) {
                        r0Var.f15807a |= 68719476736L;
                    }
                    break;
                case 67:
                    switch (str2) {
                        case "middle":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.Middle;
                            break;
                        case "end":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.End;
                            break;
                        case "start":
                            sVG$Style$TextAnchor = SVG$Style$TextAnchor.Start;
                            break;
                    }
                    r0Var.u = sVG$Style$TextAnchor;
                    if (sVG$Style$TextAnchor != null) {
                        r0Var.f15807a |= 262144;
                    }
                    break;
                case 68:
                    switch (str2) {
                        case "hidden":
                        case "scroll":
                            bool = Boolean.FALSE;
                            break;
                        case "auto":
                        case "visible":
                            bool = Boolean.TRUE;
                            break;
                    }
                    r0Var.v = bool;
                    if (bool != null) {
                        r0Var.f15807a |= 524288;
                    }
                    break;
                case 69:
                    String strS = s(str2);
                    r0Var.x = strS;
                    r0Var.y = strS;
                    r0Var.z = strS;
                    r0Var.f15807a |= 14680064;
                    break;
                case JPAKEParticipant.STATE_ROUND_3_VALIDATED /* 70 */:
                    r0Var.x = s(str2);
                    r0Var.f15807a |= 2097152;
                    break;
                case 71:
                    r0Var.y = s(str2);
                    r0Var.f15807a |= 4194304;
                    break;
                case 72:
                    r0Var.z = s(str2);
                    r0Var.f15807a |= 8388608;
                    break;
                case 73:
                    if (str2.indexOf(124) < 0) {
                        if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".contains(CLConstants.SALT_DELIMETER + str2 + '|')) {
                            r0Var.A = Boolean.valueOf(!str2.equals("none"));
                            r0Var.f15807a |= 16777216;
                            break;
                        }
                    }
                    break;
                case 74:
                    if (str2.indexOf(124) < 0) {
                        if ("|visible|hidden|collapse|".contains(CLConstants.SALT_DELIMETER + str2 + '|')) {
                            r0Var.B = Boolean.valueOf(str2.equals("visible"));
                            r0Var.f15807a |= 33554432;
                            break;
                        }
                    }
                    break;
                case 75:
                    if (str2.equals("currentColor")) {
                        r0Var.C = vVar;
                    } else {
                        try {
                            r0Var.C = o(str2);
                        } catch (SVGParseException e2) {
                            LogInstrumentation.w("SVGParser", e2.getMessage());
                            return;
                        }
                    }
                    r0Var.f15807a |= 67108864;
                    break;
                case 76:
                    r0Var.D = w(str2);
                    r0Var.f15807a |= 134217728;
                    break;
                case 77:
                    if (!ComposeSessionReplayConstants.CSS.AUTO.equals(str2) && str2.startsWith("rect(")) {
                        h2 h2Var3 = new h2(str2.substring(5));
                        h2Var3.y();
                        d0 d0VarV = v(h2Var3);
                        h2Var3.x();
                        d0 d0VarV2 = v(h2Var3);
                        h2Var3.x();
                        d0 d0VarV3 = v(h2Var3);
                        h2Var3.x();
                        d0 d0VarV4 = v(h2Var3);
                        h2Var3.y();
                        if (h2Var3.j(')') || h2Var3.m()) {
                            fVar = new androidx.appcompat.view.f(11, false);
                            fVar.b = d0VarV;
                            fVar.f369c = d0VarV2;
                            fVar.f370d = d0VarV3;
                            fVar.f371e = d0VarV4;
                        }
                    }
                    r0Var.w = fVar;
                    if (fVar != null) {
                        r0Var.f15807a |= FileUtils.ONE_MB;
                    }
                    break;
                case 78:
                    r0Var.E = s(str2);
                    r0Var.f15807a |= 268435456;
                    break;
                case 79:
                    if ("nonzero".equals(str2)) {
                        sVG$Style$FillRule2 = SVG$Style$FillRule.NonZero;
                    } else if ("evenodd".equals(str2)) {
                        sVG$Style$FillRule2 = SVG$Style$FillRule.EvenOdd;
                    }
                    r0Var.F = sVG$Style$FillRule2;
                    r0Var.f15807a |= 536870912;
                    break;
                case in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_CHILD_WIDGET_DIRECTION /* 80 */:
                    r0Var.G = s(str2);
                    r0Var.f15807a |= FileUtils.ONE_GB;
                    break;
                case 81:
                    if (str2.equals("currentColor")) {
                        r0Var.H = vVar;
                    } else {
                        try {
                            r0Var.H = o(str2);
                        } catch (SVGParseException e3) {
                            LogInstrumentation.w("SVGParser", e3.getMessage());
                            return;
                        }
                    }
                    r0Var.f15807a |= 2147483648L;
                    break;
                case 82:
                    r0Var.I = w(str2);
                    r0Var.f15807a |= 4294967296L;
                    break;
                case 83:
                    if (str2.equals("currentColor")) {
                        r0Var.J = vVar;
                    } else {
                        try {
                            r0Var.J = o(str2);
                        } catch (SVGParseException e4) {
                            LogInstrumentation.w("SVGParser", e4.getMessage());
                            return;
                        }
                    }
                    r0Var.f15807a |= 8589934592L;
                    break;
                case 84:
                    r0Var.K = w(str2);
                    r0Var.f15807a |= 17179869184L;
                    break;
                case 85:
                    if (str2.equals("none")) {
                        sVG$Style$VectorEffect = SVG$Style$VectorEffect.None;
                    } else if (str2.equals("non-scaling-stroke")) {
                        sVG$Style$VectorEffect = SVG$Style$VectorEffect.NonScalingStroke;
                    }
                    r0Var.L = sVG$Style$VectorEffect;
                    if (sVG$Style$VectorEffect != null) {
                        r0Var.f15807a |= 34359738368L;
                    }
                    break;
                case 86:
                    switch (str2) {
                        case "optimizeQuality":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.optimizeQuality;
                            break;
                        case "auto":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.auto;
                            break;
                        case "optimizeSpeed":
                            sVG$Style$RenderQuality = SVG$Style$RenderQuality.optimizeSpeed;
                            break;
                    }
                    r0Var.M = sVG$Style$RenderQuality;
                    if (sVG$Style$RenderQuality != null) {
                        r0Var.f15807a |= 137438953472L;
                    }
                    break;
            }
        } catch (SVGParseException unused3) {
        }
    }

    public static int b(float f2) {
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            return 0;
        }
        if (f2 > 255.0f) {
            return 255;
        }
        return Math.round(f2);
    }

    public static int d(float f2, float f3, float f4) {
        float f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float f6 = f2 % 360.0f;
        if (f2 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f6 += 360.0f;
        }
        float f7 = f6 / 60.0f;
        float f8 = f3 / 100.0f;
        float f9 = f4 / 100.0f;
        if (f8 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f8 = 0.0f;
        } else if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        if (f9 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f5 = f9 > 1.0f ? 1.0f : f9;
        }
        float f10 = f5 <= 0.5f ? (f8 + 1.0f) * f5 : (f5 + f8) - (f8 * f5);
        float f11 = (f5 * 2.0f) - f10;
        return b(e(f11, f10, f7 - 2.0f) * 256.0f) | (b(e(f11, f10, f7 + 2.0f) * 256.0f) << 16) | (b(e(f11, f10, f7) * 256.0f) << 8);
    }

    public static float e(float f2, float f3, float f4) {
        if (f4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f4 += 6.0f;
        }
        if (f4 >= 6.0f) {
            f4 -= 6.0f;
        }
        if (f4 < 1.0f) {
            return androidx.appcompat.widget.a1.a(f3, f2, f4, f2);
        }
        if (f4 < 3.0f) {
            return f3;
        }
        return f4 < 4.0f ? androidx.appcompat.widget.a1.a(4.0f, f4, f3 - f2, f2) : f2;
    }

    public static void g(t0 t0Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()]) {
                case 21:
                    h2 h2Var = new h2(strTrim);
                    HashSet hashSet = new HashSet();
                    while (!h2Var.m()) {
                        String strT = h2Var.t();
                        if (strT.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                            hashSet.add(strT.substring(35));
                        } else {
                            hashSet.add("UNSUPPORTED");
                        }
                        h2Var.y();
                    }
                    t0Var.e(hashSet);
                    break;
                case 22:
                    t0Var.j(strTrim);
                    break;
                case 23:
                    h2 h2Var2 = new h2(strTrim);
                    HashSet hashSet2 = new HashSet();
                    while (!h2Var2.m()) {
                        String strT2 = h2Var2.t();
                        int iIndexOf = strT2.indexOf(45);
                        if (iIndexOf != -1) {
                            strT2 = strT2.substring(0, iIndexOf);
                        }
                        hashSet2.add(new Locale(strT2, "", "").getLanguage());
                        h2Var2.y();
                    }
                    t0Var.g(hashSet2);
                    break;
                case 24:
                    h2 h2Var3 = new h2(strTrim);
                    HashSet hashSet3 = new HashSet();
                    while (!h2Var3.m()) {
                        hashSet3.add(h2Var3.t());
                        h2Var3.y();
                    }
                    t0Var.k(hashSet3);
                    break;
                case 25:
                    ArrayList arrayListR = r(strTrim);
                    t0Var.i(arrayListR != null ? new HashSet(arrayListR) : new HashSet(0));
                    break;
            }
        }
    }

    public static void h(x0 x0Var, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String qName = attributes.getQName(i2);
            if (qName.equals("id") || qName.equals("xml:id")) {
                x0Var.f15847c = attributes.getValue(i2).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i2).trim();
                if ("default".equals(strTrim)) {
                    x0Var.f15848d = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SVGParseException(defpackage.w.k("Invalid value for \"xml:space\" attribute: ", strTrim));
                    }
                    x0Var.f15848d = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    public static void i(y yVar, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
            if (i3 != 6) {
                switch (i3) {
                    case 32:
                        if ("objectBoundingBox".equals(strTrim)) {
                            yVar.f15857i = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim)) {
                                coil.request.f.i("Invalid value for attribute gradientUnits");
                                return;
                            }
                            yVar.f15857i = Boolean.TRUE;
                        }
                        break;
                    case 33:
                        yVar.f15858j = A(strTrim);
                        break;
                    case 34:
                        try {
                            yVar.f15859k = SVG$GradientSpread.valueOf(strTrim);
                        } catch (IllegalArgumentException unused) {
                            throw new SVGParseException(defpackage.w.D("Invalid spreadMethod attribute. \"", strTrim, "\" is not a valid value."));
                        }
                        break;
                }
            } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                yVar.f15860l = strTrim;
            }
        }
    }

    public static void j(m0 m0Var, Attributes attributes, String str) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)) == SVGParser$SVGAttr.points) {
                h2 h2Var = new h2(attributes.getValue(i2));
                ArrayList arrayList = new ArrayList();
                h2Var.y();
                while (!h2Var.m()) {
                    float fQ = h2Var.q();
                    if (Float.isNaN(fQ)) {
                        throw new SVGParseException(defpackage.w.D("Invalid <", str, "> points attribute. Non-coordinate content found in list."));
                    }
                    h2Var.x();
                    float fQ2 = h2Var.q();
                    if (Float.isNaN(fQ2)) {
                        throw new SVGParseException(defpackage.w.D("Invalid <", str, "> points attribute. There should be an even number of coordinates."));
                    }
                    h2Var.x();
                    arrayList.add(Float.valueOf(fQ));
                    arrayList.add(Float.valueOf(fQ2));
                }
                m0Var.o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    m0Var.o[i3] = ((Float) it.next()).floatValue();
                    i3++;
                }
            }
        }
    }

    public static void k(x0 x0Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            if (strTrim.length() != 0) {
                int i3 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                if (i3 == 45) {
                    h2 h2Var = new h2(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strU = h2Var.u(':', false);
                        h2Var.y();
                        if (!h2Var.j(':')) {
                            break;
                        }
                        h2Var.y();
                        String strU2 = h2Var.u(';', true);
                        if (strU2 == null) {
                            break;
                        }
                        h2Var.y();
                        if (h2Var.m() || h2Var.j(';')) {
                            if (x0Var.f15850f == null) {
                                x0Var.f15850f = new r0();
                            }
                            E(x0Var.f15850f, strU, strU2);
                            h2Var.y();
                        }
                    }
                } else if (i3 != 46) {
                    if (x0Var.f15849e == null) {
                        x0Var.f15849e = new r0();
                    }
                    E(x0Var.f15849e, attributes.getLocalName(i2), attributes.getValue(i2).trim());
                } else {
                    c cVar = new c(strTrim);
                    ArrayList arrayList = null;
                    while (!cVar.m()) {
                        String strT = cVar.t();
                        if (strT != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(strT);
                            cVar.y();
                        }
                    }
                    x0Var.f15851g = arrayList;
                }
            }
        }
    }

    public static void l(m1 m1Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
            if (i3 == 1) {
                m1Var.n = u(strTrim);
            } else if (i3 == 2) {
                m1Var.o = u(strTrim);
            } else if (i3 == 19) {
                m1Var.p = u(strTrim);
            } else if (i3 == 20) {
                m1Var.q = u(strTrim);
            }
        }
    }

    public static void m(b0 b0Var, Attributes attributes) {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            if (SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)) == SVGParser$SVGAttr.transform) {
                b0Var.l(A(attributes.getValue(i2)));
            }
        }
    }

    public static void n(d1 d1Var, Attributes attributes) throws SVGParseException {
        for (int i2 = 0; i2 < attributes.getLength(); i2++) {
            String strTrim = attributes.getValue(i2).trim();
            int i3 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
            if (i3 == 7) {
                y(d1Var, strTrim);
            } else if (i3 != 87) {
                continue;
            } else {
                h2 h2Var = new h2(strTrim);
                h2Var.y();
                float fQ = h2Var.q();
                h2Var.x();
                float fQ2 = h2Var.q();
                h2Var.x();
                float fQ3 = h2Var.q();
                h2Var.x();
                float fQ4 = h2Var.q();
                if (Float.isNaN(fQ) || Float.isNaN(fQ2) || Float.isNaN(fQ3) || Float.isNaN(fQ4)) {
                    coil.request.f.i("Invalid viewBox definition - should have four numbers");
                    return;
                } else if (fQ3 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    coil.request.f.i("Invalid viewBox. width cannot be negative");
                    return;
                } else {
                    if (fQ4 < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        coil.request.f.i("Invalid viewBox. height cannot be negative");
                        return;
                    }
                    d1Var.o = new t2(fQ, fQ2, fQ3, fQ4);
                }
            }
        }
    }

    public static u o(String str) throws SVGParseException {
        long j2;
        int i2;
        if (str.charAt(0) == '#') {
            int length = str.length();
            n nVar = null;
            if (1 < length) {
                long j3 = 0;
                int i3 = 1;
                while (true) {
                    if (i3 < length) {
                        char cCharAt = str.charAt(i3);
                        if (cCharAt < '0' || cCharAt > '9') {
                            if (cCharAt >= 'A' && cCharAt <= 'F') {
                                j2 = j3 * 16;
                                i2 = cCharAt - 'A';
                            } else if (cCharAt >= 'a' && cCharAt <= 'f') {
                                j2 = j3 * 16;
                                i2 = cCharAt - 'a';
                            }
                            j3 = j2 + ((long) i2) + 10;
                        } else {
                            j3 = (j3 * 16) + ((long) (cCharAt - '0'));
                        }
                        if (j3 <= 4294967295L) {
                            i3++;
                        }
                    }
                    if (i3 != 1) {
                        nVar = new n(j3, i3);
                    }
                }
            }
            if (nVar == null) {
                throw new SVGParseException("Bad hex colour value: ".concat(str));
            }
            long j4 = nVar.b;
            int i4 = nVar.f15795a;
            if (i4 == 4) {
                int i5 = (int) j4;
                int i6 = i5 & 3840;
                int i7 = i5 & 240;
                int i8 = i5 & 15;
                return new u(i8 | (i6 << 8) | (-16777216) | (i6 << 12) | (i7 << 8) | (i7 << 4) | (i8 << 4));
            }
            if (i4 != 5) {
                if (i4 == 7) {
                    return new u(((int) j4) | (-16777216));
                }
                if (i4 != 9) {
                    throw new SVGParseException("Bad hex colour value: ".concat(str));
                }
                int i9 = (int) j4;
                return new u((i9 >>> 8) | (i9 << 24));
            }
            int i10 = (int) j4;
            int i11 = 61440 & i10;
            int i12 = i10 & 3840;
            int i13 = i10 & 240;
            int i14 = i10 & 15;
            return new u((i14 << 24) | (i14 << 28) | (i11 << 8) | (i11 << 4) | (i12 << 4) | i12 | i13 | (i13 >> 4));
        }
        String lowerCase = str.toLowerCase(Locale.US);
        boolean zStartsWith = lowerCase.startsWith("rgba(");
        if (zStartsWith || lowerCase.startsWith("rgb(")) {
            h2 h2Var = new h2(str.substring(zStartsWith ? 5 : 4));
            h2Var.y();
            float fQ = h2Var.q();
            if (!Float.isNaN(fQ) && h2Var.j('%')) {
                fQ = (fQ * 256.0f) / 100.0f;
            }
            float fI = h2Var.i(fQ);
            if (!Float.isNaN(fI) && h2Var.j('%')) {
                fI = (fI * 256.0f) / 100.0f;
            }
            float fI2 = h2Var.i(fI);
            if (!Float.isNaN(fI2) && h2Var.j('%')) {
                fI2 = (fI2 * 256.0f) / 100.0f;
            }
            if (!zStartsWith) {
                h2Var.y();
                if (Float.isNaN(fI2) || !h2Var.j(')')) {
                    throw new SVGParseException("Bad rgb() colour value: ".concat(str));
                }
                return new u((b(fQ) << 16) | (-16777216) | (b(fI) << 8) | b(fI2));
            }
            float fI3 = h2Var.i(fI2);
            h2Var.y();
            if (Float.isNaN(fI3) || !h2Var.j(')')) {
                throw new SVGParseException("Bad rgba() colour value: ".concat(str));
            }
            return new u((b(fI3 * 256.0f) << 24) | (b(fQ) << 16) | (b(fI) << 8) | b(fI2));
        }
        boolean zStartsWith2 = lowerCase.startsWith("hsla(");
        if (!zStartsWith2 && !lowerCase.startsWith("hsl(")) {
            Integer num = (Integer) d2.f15762a.get(lowerCase);
            if (num != null) {
                return new u(num.intValue());
            }
            throw new SVGParseException("Invalid colour keyword: ".concat(lowerCase));
        }
        h2 h2Var2 = new h2(str.substring(zStartsWith2 ? 5 : 4));
        h2Var2.y();
        float fQ2 = h2Var2.q();
        float fI4 = h2Var2.i(fQ2);
        if (!Float.isNaN(fI4)) {
            h2Var2.j('%');
        }
        float fI5 = h2Var2.i(fI4);
        if (!Float.isNaN(fI5)) {
            h2Var2.j('%');
        }
        if (!zStartsWith2) {
            h2Var2.y();
            if (Float.isNaN(fI5) || !h2Var2.j(')')) {
                throw new SVGParseException("Bad hsl() colour value: ".concat(str));
            }
            return new u(d(fQ2, fI4, fI5) | (-16777216));
        }
        float fI6 = h2Var2.i(fI5);
        h2Var2.y();
        if (Float.isNaN(fI6) || !h2Var2.j(')')) {
            throw new SVGParseException("Bad hsla() colour value: ".concat(str));
        }
        return new u((b(fI6 * 256.0f) << 24) | d(fQ2, fI4, fI5));
    }

    public static float p(int i2, String str) throws SVGParseException {
        float fA = new o().a(0, i2, str);
        if (Float.isNaN(fA)) {
            throw new SVGParseException(defpackage.w.k("Invalid float value: ", str));
        }
        return fA;
    }

    public static float q(String str) throws SVGParseException {
        int length = str.length();
        if (length != 0) {
            return p(length, str);
        }
        coil.request.f.i("Invalid float value (empty string)");
        return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
    }

    public static ArrayList r(String str) {
        h2 h2Var = new h2(str);
        ArrayList arrayList = null;
        do {
            String strS = h2Var.s();
            if (strS == null) {
                strS = h2Var.u(',', true);
            }
            if (strS == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strS);
            h2Var.x();
        } while (!h2Var.m());
        return arrayList;
    }

    public static String s(String str) {
        if (!str.equals("none") && str.startsWith("url(")) {
            return str.endsWith(")") ? str.substring(4, str.length() - 1).trim() : str.substring(4).trim();
        }
        return null;
    }

    public static d0 t(String str) throws SVGParseException {
        if (str.length() == 0) {
            coil.request.f.i("Invalid length value (empty string)");
            return null;
        }
        int length = str.length();
        SVG$Unit sVG$UnitValueOf = SVG$Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            sVG$UnitValueOf = SVG$Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                sVG$UnitValueOf = SVG$Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SVGParseException("Invalid length unit specifier: ".concat(str));
            }
        }
        try {
            return new d0(p(length, str), sVG$UnitValueOf);
        } catch (NumberFormatException e2) {
            throw new SVGParseException("Invalid length value: ".concat(str), e2);
        }
    }

    public static ArrayList u(String str) throws SVGParseException {
        if (str.length() == 0) {
            coil.request.f.i("Invalid length list (empty string)");
            return null;
        }
        ArrayList arrayList = new ArrayList(1);
        h2 h2Var = new h2(str);
        h2Var.y();
        while (!h2Var.m()) {
            float fQ = h2Var.q();
            if (Float.isNaN(fQ)) {
                StringBuilder sb = new StringBuilder("Invalid length list value: ");
                String str2 = (String) h2Var.f15774c;
                int i2 = h2Var.f15773a;
                while (!h2Var.m() && !h2.o(str2.charAt(h2Var.f15773a))) {
                    h2Var.f15773a++;
                }
                String strSubstring = str2.substring(i2, h2Var.f15773a);
                h2Var.f15773a = i2;
                sb.append(strSubstring);
                throw new SVGParseException(sb.toString());
            }
            SVG$Unit sVG$UnitV = h2Var.v();
            if (sVG$UnitV == null) {
                sVG$UnitV = SVG$Unit.px;
            }
            arrayList.add(new d0(fQ, sVG$UnitV));
            h2Var.x();
        }
        return arrayList;
    }

    public static d0 v(h2 h2Var) {
        return h2Var.k(ComposeSessionReplayConstants.CSS.AUTO) ? new d0(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : h2Var.r();
    }

    public static Float w(String str) {
        try {
            float fQ = q(str);
            float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (fQ < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                fQ = f2;
            } else {
                f2 = 1.0f;
                if (fQ > 1.0f) {
                    fQ = f2;
                }
            }
            return Float.valueOf(fQ);
        } catch (SVGParseException unused) {
            return null;
        }
    }

    public static a1 x(String str) {
        boolean zStartsWith = str.startsWith("url(");
        a1 a1VarO = u.f15832c;
        v vVar = v.f15841a;
        a1 a1Var = null;
        if (!zStartsWith) {
            if (str.equals("none")) {
                return a1VarO;
            }
            if (str.equals("currentColor")) {
                return vVar;
            }
            try {
                return o(str);
            } catch (SVGParseException unused) {
                return null;
            }
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            return new i0(str.substring(4).trim(), null);
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        if (strTrim2.length() > 0) {
            if (!strTrim2.equals("none")) {
                if (strTrim2.equals("currentColor")) {
                    a1VarO = vVar;
                } else {
                    try {
                        a1VarO = o(strTrim2);
                    } catch (SVGParseException unused2) {
                        a1VarO = null;
                    }
                }
            }
            a1Var = a1VarO;
        }
        return new i0(strTrim, a1Var);
    }

    public static void y(b1 b1Var, String str) throws SVGParseException {
        PreserveAspectRatio$Scale preserveAspectRatio$Scale;
        h2 h2Var = new h2(str);
        h2Var.y();
        String strT = h2Var.t();
        if ("defer".equals(strT)) {
            h2Var.y();
            strT = h2Var.t();
        }
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment = (PreserveAspectRatio$Alignment) c2.f15760a.get(strT);
        h2Var.y();
        if (h2Var.m()) {
            preserveAspectRatio$Scale = null;
        } else {
            String strT2 = h2Var.t();
            strT2.getClass();
            if (strT2.equals("meet")) {
                preserveAspectRatio$Scale = PreserveAspectRatio$Scale.meet;
            } else {
                if (!strT2.equals("slice")) {
                    throw new SVGParseException("Invalid preserveAspectRatio definition: ".concat(str));
                }
                preserveAspectRatio$Scale = PreserveAspectRatio$Scale.slice;
            }
        }
        b1Var.n = new p(preserveAspectRatio$Alignment, preserveAspectRatio$Scale);
    }

    public static HashMap z(h2 h2Var) {
        HashMap map = new HashMap();
        h2Var.y();
        String strU = h2Var.u('=', false);
        while (strU != null) {
            h2Var.j('=');
            map.put(strU, h2Var.s());
            h2Var.y();
            strU = h2Var.u('=', false);
        }
        return map;
    }

    public final void B(InputStream inputStream) throws SVGParseException {
        LogInstrumentation.d("SVGParser", "Falling back to SAX parser");
        try {
            SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-general-entities", false);
            sAXParserFactoryNewInstance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
            g2 g2Var = new g2(this);
            xMLReader.setContentHandler(g2Var);
            xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", g2Var);
            xMLReader.parse(new InputSource(inputStream));
        } catch (IOException e2) {
            throw new SVGParseException("Stream error", e2);
        } catch (ParserConfigurationException e3) {
            throw new SVGParseException("XML parser problem", e3);
        } catch (SAXException e4) {
            throw new SVGParseException("SVG parse error", e4);
        }
    }

    public final void C(InputStream inputStream) throws SVGParseException {
        try {
            try {
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                i2 i2Var = new i2();
                i2Var.f15778a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-docdecl", false);
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                xmlPullParserNewPullParser.setInput(inputStream, null);
                for (int eventType = xmlPullParserNewPullParser.getEventType(); eventType != 1; eventType = xmlPullParserNewPullParser.nextToken()) {
                    if (eventType == 0) {
                        F();
                    } else if (eventType == 8) {
                        LogInstrumentation.d("SVGParser", "PROC INSTR: " + xmlPullParserNewPullParser.getText());
                        h2 h2Var = new h2(xmlPullParserNewPullParser.getText());
                        String strT = h2Var.t();
                        z(h2Var);
                        strT.equals("xml-stylesheet");
                    } else if (eventType == 10) {
                        if (this.f15781a.f15804a == null && xmlPullParserNewPullParser.getText().contains("<!ENTITY ")) {
                            try {
                                LogInstrumentation.d("SVGParser", "Switching to SAX parser to process entities");
                                inputStream.reset();
                                B(inputStream);
                                return;
                            } catch (IOException unused) {
                                LogInstrumentation.w("SVGParser", "Detected internal entity definitions, but could not parse them.");
                                return;
                            }
                        }
                    } else if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name = xmlPullParserNewPullParser.getPrefix() + ':' + name;
                        }
                        G(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name, i2Var);
                    } else if (eventType == 3) {
                        String name2 = xmlPullParserNewPullParser.getName();
                        if (xmlPullParserNewPullParser.getPrefix() != null) {
                            name2 = xmlPullParserNewPullParser.getPrefix() + ':' + name2;
                        }
                        c(xmlPullParserNewPullParser.getNamespace(), xmlPullParserNewPullParser.getName(), name2);
                    } else if (eventType == 4) {
                        int[] iArr = new int[2];
                        I(xmlPullParserNewPullParser.getTextCharacters(iArr), iArr[0], iArr[1]);
                    } else if (eventType == 5) {
                        H(xmlPullParserNewPullParser.getText());
                    }
                }
            } catch (IOException e2) {
                throw new SVGParseException("Stream error", e2);
            }
        } catch (XmlPullParserException e3) {
            throw new SVGParseException("XML parser problem", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0319  */
    /* JADX WARN: Code duplicated, block: B:118:0x0320  */
    /* JADX WARN: Code duplicated, block: B:151:0x035e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0340 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v3, types: [byte[], java.io.Serializable] */
    public final void D(Attributes attributes) throws SVGParseException {
        int iIntValue;
        char c2;
        float fQ;
        float f2;
        float f3;
        float f4;
        float f5;
        int i2;
        char cCharAt;
        Attributes attributes2 = attributes;
        v0 v0Var = this.b;
        if (v0Var == null) {
            coil.request.f.i("Invalid document. Root element must be <svg>");
            return;
        }
        j0 j0Var = new j0();
        j0Var.f15874a = this.f15781a;
        j0Var.b = v0Var;
        h(j0Var, attributes2);
        k(j0Var, attributes2);
        m(j0Var, attributes2);
        g(j0Var, attributes2);
        int i3 = 0;
        int i4 = 0;
        while (i4 < attributes2.getLength()) {
            String strTrim = attributes2.getValue(i4).trim();
            int i5 = b2.b[SVGParser$SVGAttr.fromString(attributes2.getLocalName(i4)).ordinal()];
            float f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            if (i5 == 8) {
                h2 h2Var = new h2(strTrim);
                h2 h2Var2 = new h2();
                h2Var2.f15773a = i3;
                h2Var2.b = i3;
                h2Var2.f15774c = new byte[8];
                h2Var2.f15775d = new float[16];
                if (!h2Var.m() && ((iIntValue = h2Var.p().intValue()) == 77 || iIntValue == 109)) {
                    float f7 = 0.0f;
                    float f8 = 0.0f;
                    float f9 = 0.0f;
                    float f10 = 0.0f;
                    float f11 = 0.0f;
                    float f12 = 0.0f;
                    while (true) {
                        h2Var.y();
                        int i6 = PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE;
                        float f13 = f6;
                        switch (iIntValue) {
                            case 65:
                            case 97:
                                c2 = 'm';
                                float fQ2 = h2Var.q();
                                float fI = h2Var.i(fQ2);
                                float f14 = f9;
                                float fI2 = h2Var.i(fI);
                                Boolean boolH = h2Var.h(Float.valueOf(fI2));
                                Boolean boolH2 = h2Var.h(boolH);
                                if (boolH2 == null) {
                                    fQ = Float.NaN;
                                } else {
                                    h2Var.x();
                                    fQ = h2Var.q();
                                }
                                i4 = i4;
                                float f15 = fQ;
                                float fI3 = h2Var.i(f15);
                                if (!Float.isNaN(fI3) && fQ2 >= f13 && fI >= f13) {
                                    if (iIntValue == 97) {
                                        f2 = f15 + f7;
                                        fI3 += f14;
                                    } else {
                                        f2 = f15;
                                    }
                                    boolean zBooleanValue = boolH.booleanValue();
                                    boolean zBooleanValue2 = boolH2.booleanValue();
                                    float f16 = f2;
                                    h2Var2.d(fQ2, fI, fI2, zBooleanValue, zBooleanValue2, f16, fI3);
                                    f7 = f16;
                                    f8 = f7;
                                    f9 = fI3;
                                    f10 = f9;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b && (((cCharAt = ((String) h2Var.f15774c).charAt(i2)) >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z'))) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                }
                                break;
                            case 67:
                            case 99:
                                float fQ3 = h2Var.q();
                                float fI4 = h2Var.i(fQ3);
                                float fI5 = h2Var.i(fI4);
                                float fI6 = h2Var.i(fI5);
                                float fI7 = h2Var.i(fI6);
                                float fI8 = h2Var.i(fI7);
                                if (!Float.isNaN(fI8)) {
                                    if (iIntValue == 99) {
                                        fI7 += f7;
                                        fI8 += f9;
                                        fQ3 += f7;
                                        fI4 += f9;
                                        fI5 += f7;
                                        fI6 += f9;
                                    }
                                    float f17 = fQ3;
                                    f3 = fI5;
                                    f4 = fI8;
                                    c2 = 'm';
                                    f10 = fI6;
                                    float f18 = fI4;
                                    f5 = fI7;
                                    h2Var2.c(f17, f18, f3, f10, f5, f4);
                                    f8 = f3;
                                    f7 = f5;
                                    f9 = f4;
                                    i4 = i4;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 72:
                            case PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE /* 104 */:
                                float fQ4 = h2Var.q();
                                if (!Float.isNaN(fQ4)) {
                                    if (iIntValue == 104) {
                                        fQ4 += f7;
                                    }
                                    f7 = fQ4;
                                    h2Var2.e(f7, f9);
                                    c2 = 'm';
                                    f8 = f7;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 76:
                            case PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE /* 108 */:
                                float fQ5 = h2Var.q();
                                float fI9 = h2Var.i(fQ5);
                                if (!Float.isNaN(fI9)) {
                                    if (iIntValue == 108) {
                                        fQ5 += f7;
                                        fI9 += f9;
                                    }
                                    f7 = fQ5;
                                    f9 = fI9;
                                    h2Var2.e(f7, f9);
                                    c2 = 'm';
                                    f10 = f9;
                                    f8 = f7;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 77:
                            case 109:
                                float fQ6 = h2Var.q();
                                float fI10 = h2Var.i(fQ6);
                                if (!Float.isNaN(fI10)) {
                                    if (iIntValue == 109 && h2Var2.f15773a != 0) {
                                        fQ6 += f7;
                                        fI10 += f9;
                                    }
                                    f7 = fQ6;
                                    f9 = fI10;
                                    h2Var2.b(f7, f9);
                                    if (iIntValue != 109) {
                                        i6 = 76;
                                    }
                                    i4 = i4;
                                    f11 = f7;
                                    c2 = 'm';
                                    f10 = f9;
                                    f12 = f10;
                                    iIntValue = i6;
                                    f8 = f11;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 81:
                            case 113:
                                float fQ7 = h2Var.q();
                                float fI11 = h2Var.i(fQ7);
                                float fI12 = h2Var.i(fI11);
                                float fI13 = h2Var.i(fI12);
                                if (!Float.isNaN(fI13)) {
                                    if (iIntValue == 113) {
                                        fI12 += f7;
                                        fI13 += f9;
                                        fQ7 += f7;
                                        fI11 += f9;
                                    }
                                    f7 = fI12;
                                    f9 = fI13;
                                    h2Var2.a(fQ7, fI11, f7, f9);
                                    i4 = i4;
                                    c2 = 'm';
                                    f8 = fQ7;
                                    f10 = fI11;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 83:
                            case 115:
                                float f19 = (f7 * 2.0f) - f8;
                                float f20 = (2.0f * f9) - f10;
                                float fQ8 = h2Var.q();
                                float fI14 = h2Var.i(fQ8);
                                float fI15 = h2Var.i(fI14);
                                float fI16 = h2Var.i(fI15);
                                if (!Float.isNaN(fI16)) {
                                    if (iIntValue == 115) {
                                        fI15 += f7;
                                        fI16 += f9;
                                        fQ8 += f7;
                                        fI14 += f9;
                                    }
                                    f3 = fQ8;
                                    f10 = fI14;
                                    f4 = fI16;
                                    c2 = 'm';
                                    f5 = fI15;
                                    h2Var2.c(f19, f20, f3, f10, f5, f4);
                                    f8 = f3;
                                    f7 = f5;
                                    f9 = f4;
                                    i4 = i4;
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 84:
                            case 116:
                                f8 = (f7 * 2.0f) - f8;
                                f10 = (2.0f * f9) - f10;
                                float fQ9 = h2Var.q();
                                float fI17 = h2Var.i(fQ9);
                                if (!Float.isNaN(fI17)) {
                                    if (iIntValue == 116) {
                                        fQ9 += f7;
                                        fI17 += f9;
                                    }
                                    f7 = fQ9;
                                    f9 = fI17;
                                    h2Var2.a(f8, f10, f7, f9);
                                    i4 = i4;
                                    c2 = 'm';
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 86:
                            case 118:
                                float fQ10 = h2Var.q();
                                if (!Float.isNaN(fQ10)) {
                                    if (iIntValue == 118) {
                                        fQ10 += f9;
                                    }
                                    f9 = fQ10;
                                    h2Var2.e(f7, f9);
                                    f10 = f9;
                                    c2 = 'm';
                                    h2Var.x();
                                    if (h2Var.m()) {
                                        i2 = h2Var.f15773a;
                                        if (i2 != h2Var.b) {
                                            iIntValue = h2Var.p().intValue();
                                        }
                                        f6 = f13;
                                        i4 = i4;
                                    }
                                } else {
                                    LogInstrumentation.e("SVGParser", "Bad path coords for " + ((char) iIntValue) + " path segment");
                                    i4 = i4;
                                }
                                break;
                            case 90:
                            case ModuleDescriptor.MODULE_VERSION /* 122 */:
                                h2Var2.close();
                                f7 = f11;
                                f8 = f7;
                                f9 = f12;
                                f10 = f9;
                                c2 = 'm';
                                h2Var.x();
                                if (h2Var.m()) {
                                    i2 = h2Var.f15773a;
                                    if (i2 != h2Var.b) {
                                        iIntValue = h2Var.p().intValue();
                                    }
                                    f6 = f13;
                                    i4 = i4;
                                }
                                break;
                            default:
                                i4 = i4;
                                break;
                        }
                    }
                } else {
                    i4 = i4;
                }
                j0Var.o = h2Var2;
            } else {
                if (i5 == 9 && q(strTrim) < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    coil.request.f.i("Invalid <path> element. pathLength cannot be negative");
                    return;
                }
                i4 = i4;
            }
            i4++;
            attributes2 = attributes;
            i3 = 0;
        }
        this.b.h(j0Var);
    }

    public final void F() {
        q1 q1Var = new q1();
        q1Var.f15804a = null;
        q1Var.b = new com.airbnb.lottie.animation.content.c((byte) 0, 1);
        q1Var.f15805c = new HashMap();
        this.f15781a = q1Var;
    }

    public final void G(String str, String str2, String str3, Attributes attributes) throws SVGParseException {
        boolean z;
        if (this.f15782c) {
            this.f15783d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            SVGParser$SVGElem sVGParser$SVGElemFromString = SVGParser$SVGElem.fromString(str2.length() > 0 ? str2 : str3);
            int i2 = 0;
            switch (b2.f15758a[sVGParser$SVGElemFromString.ordinal()]) {
                case 1:
                    s0 s0Var = new s0();
                    s0Var.f15874a = this.f15781a;
                    s0Var.b = this.b;
                    h(s0Var, attributes);
                    k(s0Var, attributes);
                    g(s0Var, attributes);
                    n(s0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim = attributes.getValue(i2).trim();
                        int i3 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i3 == 1) {
                            s0Var.p = t(strTrim);
                        } else if (i3 == 2) {
                            s0Var.q = t(strTrim);
                        } else if (i3 == 3) {
                            d0 d0VarT = t(strTrim);
                            s0Var.r = d0VarT;
                            if (d0VarT.f()) {
                                coil.request.f.i("Invalid <svg> element. width cannot be negative");
                                return;
                            }
                        } else if (i3 != 4) {
                            continue;
                        } else {
                            d0 d0VarT2 = t(strTrim);
                            s0Var.s = d0VarT2;
                            if (d0VarT2.f()) {
                                coil.request.f.i("Invalid <svg> element. height cannot be negative");
                                return;
                            }
                        }
                        i2++;
                    }
                    v0 v0Var = this.b;
                    if (v0Var == null) {
                        this.f15781a.f15804a = s0Var;
                    } else {
                        v0Var.h(s0Var);
                    }
                    this.b = s0Var;
                    return;
                case 2:
                case 3:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    a0 a0Var = new a0();
                    a0Var.f15874a = this.f15781a;
                    a0Var.b = this.b;
                    h(a0Var, attributes);
                    k(a0Var, attributes);
                    m(a0Var, attributes);
                    g(a0Var, attributes);
                    this.b.h(a0Var);
                    this.b = a0Var;
                    return;
                case 4:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    w wVar = new w();
                    wVar.f15874a = this.f15781a;
                    wVar.b = this.b;
                    h(wVar, attributes);
                    k(wVar, attributes);
                    m(wVar, attributes);
                    this.b.h(wVar);
                    this.b = wVar;
                    return;
                case 5:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    o1 o1Var = new o1();
                    o1Var.f15874a = this.f15781a;
                    o1Var.b = this.b;
                    h(o1Var, attributes);
                    k(o1Var, attributes);
                    m(o1Var, attributes);
                    g(o1Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim2 = attributes.getValue(i2).trim();
                        int i4 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i4 == 1) {
                            o1Var.p = t(strTrim2);
                        } else if (i4 == 2) {
                            o1Var.q = t(strTrim2);
                        } else if (i4 == 3) {
                            d0 d0VarT3 = t(strTrim2);
                            o1Var.r = d0VarT3;
                            if (d0VarT3.f()) {
                                coil.request.f.i("Invalid <use> element. width cannot be negative");
                                return;
                            }
                        } else if (i4 == 4) {
                            d0 d0VarT4 = t(strTrim2);
                            o1Var.s = d0VarT4;
                            if (d0VarT4.f()) {
                                coil.request.f.i("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (i4 == 6 && ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2)))) {
                            o1Var.o = strTrim2;
                        }
                        i2++;
                    }
                    this.b.h(o1Var);
                    this.b = o1Var;
                    return;
                case 6:
                    D(attributes);
                    return;
                case 7:
                    v0 v0Var2 = this.b;
                    if (v0Var2 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    o0 o0Var = new o0();
                    o0Var.f15874a = this.f15781a;
                    o0Var.b = v0Var2;
                    h(o0Var, attributes);
                    k(o0Var, attributes);
                    m(o0Var, attributes);
                    g(o0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim3 = attributes.getValue(i2).trim();
                        int i5 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i5 == 1) {
                            o0Var.o = t(strTrim3);
                        } else if (i5 == 2) {
                            o0Var.p = t(strTrim3);
                        } else if (i5 == 3) {
                            d0 d0VarT5 = t(strTrim3);
                            o0Var.q = d0VarT5;
                            if (d0VarT5.f()) {
                                coil.request.f.i("Invalid <rect> element. width cannot be negative");
                                return;
                            }
                        } else if (i5 == 4) {
                            d0 d0VarT6 = t(strTrim3);
                            o0Var.r = d0VarT6;
                            if (d0VarT6.f()) {
                                coil.request.f.i("Invalid <rect> element. height cannot be negative");
                                return;
                            }
                        } else if (i5 == 10) {
                            d0 d0VarT7 = t(strTrim3);
                            o0Var.s = d0VarT7;
                            if (d0VarT7.f()) {
                                coil.request.f.i("Invalid <rect> element. rx cannot be negative");
                                return;
                            }
                        } else if (i5 != 11) {
                            continue;
                        } else {
                            d0 d0VarT8 = t(strTrim3);
                            o0Var.t = d0VarT8;
                            if (d0VarT8.f()) {
                                coil.request.f.i("Invalid <rect> element. ry cannot be negative");
                                return;
                            }
                        }
                        i2++;
                    }
                    this.b.h(o0Var);
                    return;
                case 8:
                    v0 v0Var3 = this.b;
                    if (v0Var3 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    s sVar = new s();
                    sVar.f15874a = this.f15781a;
                    sVar.b = v0Var3;
                    h(sVar, attributes);
                    k(sVar, attributes);
                    m(sVar, attributes);
                    g(sVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim4 = attributes.getValue(i2).trim();
                        switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()]) {
                            case 12:
                                sVar.o = t(strTrim4);
                                break;
                            case 13:
                                sVar.p = t(strTrim4);
                                break;
                            case 14:
                                d0 d0VarT9 = t(strTrim4);
                                sVar.q = d0VarT9;
                                if (d0VarT9.f()) {
                                    coil.request.f.i("Invalid <circle> element. r cannot be negative");
                                    return;
                                }
                                break;
                                break;
                        }
                        i2++;
                    }
                    this.b.h(sVar);
                    return;
                case 9:
                    v0 v0Var4 = this.b;
                    if (v0Var4 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    x xVar = new x();
                    xVar.f15874a = this.f15781a;
                    xVar.b = v0Var4;
                    h(xVar, attributes);
                    k(xVar, attributes);
                    m(xVar, attributes);
                    g(xVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim5 = attributes.getValue(i2).trim();
                        switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()]) {
                            case 10:
                                d0 d0VarT10 = t(strTrim5);
                                xVar.q = d0VarT10;
                                if (d0VarT10.f()) {
                                    coil.request.f.i("Invalid <ellipse> element. rx cannot be negative");
                                    return;
                                }
                                break;
                                break;
                            case 11:
                                d0 d0VarT11 = t(strTrim5);
                                xVar.r = d0VarT11;
                                if (d0VarT11.f()) {
                                    coil.request.f.i("Invalid <ellipse> element. ry cannot be negative");
                                    return;
                                }
                                break;
                                break;
                            case 12:
                                xVar.o = t(strTrim5);
                                break;
                            case 13:
                                xVar.p = t(strTrim5);
                                break;
                        }
                        i2++;
                    }
                    this.b.h(xVar);
                    return;
                case 10:
                    v0 v0Var5 = this.b;
                    if (v0Var5 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    e0 e0Var = new e0();
                    e0Var.f15874a = this.f15781a;
                    e0Var.b = v0Var5;
                    h(e0Var, attributes);
                    k(e0Var, attributes);
                    m(e0Var, attributes);
                    g(e0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim6 = attributes.getValue(i2).trim();
                        switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()]) {
                            case 15:
                                e0Var.o = t(strTrim6);
                                break;
                            case 16:
                                e0Var.p = t(strTrim6);
                                break;
                            case 17:
                                e0Var.q = t(strTrim6);
                                break;
                            case 18:
                                e0Var.r = t(strTrim6);
                                break;
                        }
                        i2++;
                    }
                    this.b.h(e0Var);
                    return;
                case 11:
                    v0 v0Var6 = this.b;
                    if (v0Var6 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    m0 m0Var = new m0();
                    m0Var.f15874a = this.f15781a;
                    m0Var.b = v0Var6;
                    h(m0Var, attributes);
                    k(m0Var, attributes);
                    m(m0Var, attributes);
                    g(m0Var, attributes);
                    j(m0Var, attributes, "polyline");
                    this.b.h(m0Var);
                    return;
                case 12:
                    v0 v0Var7 = this.b;
                    if (v0Var7 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    n0 n0Var = new n0();
                    n0Var.f15874a = this.f15781a;
                    n0Var.b = v0Var7;
                    h(n0Var, attributes);
                    k(n0Var, attributes);
                    m(n0Var, attributes);
                    g(n0Var, attributes);
                    j(n0Var, attributes, "polygon");
                    this.b.h(n0Var);
                    return;
                case 13:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    i1 i1Var = new i1();
                    i1Var.f15874a = this.f15781a;
                    i1Var.b = this.b;
                    h(i1Var, attributes);
                    k(i1Var, attributes);
                    m(i1Var, attributes);
                    g(i1Var, attributes);
                    l(i1Var, attributes);
                    this.b.h(i1Var);
                    this.b = i1Var;
                    return;
                case 14:
                    v0 v0Var8 = this.b;
                    if (v0Var8 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(v0Var8 instanceof k1)) {
                        coil.request.f.i("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                        return;
                    }
                    h1 h1Var = new h1();
                    h1Var.f15874a = this.f15781a;
                    h1Var.b = this.b;
                    h(h1Var, attributes);
                    k(h1Var, attributes);
                    g(h1Var, attributes);
                    l(h1Var, attributes);
                    this.b.h(h1Var);
                    this.b = h1Var;
                    v0 v0Var9 = h1Var.b;
                    if (v0Var9 instanceof i1) {
                        h1Var.r = (i1) v0Var9;
                        return;
                    } else {
                        h1Var.r = ((j1) v0Var9).c();
                        return;
                    }
                case 15:
                    v0 v0Var10 = this.b;
                    if (v0Var10 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(v0Var10 instanceof k1)) {
                        coil.request.f.i("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                        return;
                    }
                    g1 g1Var = new g1();
                    g1Var.f15874a = this.f15781a;
                    g1Var.b = this.b;
                    h(g1Var, attributes);
                    k(g1Var, attributes);
                    g(g1Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim7 = attributes.getValue(i2).trim();
                        if (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()] == 6 && ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2)))) {
                            g1Var.n = strTrim7;
                        }
                        i2++;
                    }
                    this.b.h(g1Var);
                    v0 v0Var11 = g1Var.b;
                    if (v0Var11 instanceof i1) {
                        g1Var.o = (i1) v0Var11;
                        return;
                    } else {
                        g1Var.o = ((j1) v0Var11).c();
                        return;
                    }
                case 16:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    e1 e1Var = new e1();
                    e1Var.f15874a = this.f15781a;
                    e1Var.b = this.b;
                    h(e1Var, attributes);
                    k(e1Var, attributes);
                    m(e1Var, attributes);
                    g(e1Var, attributes);
                    this.b.h(e1Var);
                    this.b = e1Var;
                    return;
                case 17:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    f1 f1Var = new f1();
                    f1Var.f15874a = this.f15781a;
                    f1Var.b = this.b;
                    h(f1Var, attributes);
                    k(f1Var, attributes);
                    g(f1Var, attributes);
                    n(f1Var, attributes);
                    this.b.h(f1Var);
                    this.b = f1Var;
                    return;
                case 18:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    f0 f0Var = new f0();
                    f0Var.f15874a = this.f15781a;
                    f0Var.b = this.b;
                    h(f0Var, attributes);
                    k(f0Var, attributes);
                    g(f0Var, attributes);
                    n(f0Var, attributes);
                    for (int i6 = 0; i6 < attributes.getLength(); i6++) {
                        String strTrim8 = attributes.getValue(i6).trim();
                        switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i6)).ordinal()]) {
                            case 26:
                                f0Var.q = t(strTrim8);
                                break;
                            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                                f0Var.r = t(strTrim8);
                                break;
                            case 28:
                                d0 d0VarT12 = t(strTrim8);
                                f0Var.s = d0VarT12;
                                if (d0VarT12.f()) {
                                    coil.request.f.i("Invalid <marker> element. markerWidth cannot be negative");
                                    return;
                                }
                                break;
                                break;
                            case 29:
                                d0 d0VarT13 = t(strTrim8);
                                f0Var.t = d0VarT13;
                                if (d0VarT13.f()) {
                                    coil.request.f.i("Invalid <marker> element. markerHeight cannot be negative");
                                    return;
                                }
                                break;
                                break;
                            case 30:
                                if ("strokeWidth".equals(strTrim8)) {
                                    f0Var.p = false;
                                } else {
                                    if (!"userSpaceOnUse".equals(strTrim8)) {
                                        coil.request.f.i("Invalid value for attribute markerUnits");
                                        return;
                                    }
                                    f0Var.p = true;
                                }
                                break;
                            case 31:
                                if (ComposeSessionReplayConstants.CSS.AUTO.equals(strTrim8)) {
                                    f0Var.u = Float.valueOf(Float.NaN);
                                } else {
                                    f0Var.u = Float.valueOf(q(strTrim8));
                                }
                                break;
                        }
                    }
                    this.b.h(f0Var);
                    this.b = f0Var;
                    return;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    y0 y0Var = new y0();
                    y0Var.f15874a = this.f15781a;
                    y0Var.b = this.b;
                    h(y0Var, attributes);
                    k(y0Var, attributes);
                    i(y0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim9 = attributes.getValue(i2).trim();
                        switch (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()]) {
                            case 15:
                                y0Var.f15861m = t(strTrim9);
                                break;
                            case 16:
                                y0Var.n = t(strTrim9);
                                break;
                            case 17:
                                y0Var.o = t(strTrim9);
                                break;
                            case 18:
                                y0Var.p = t(strTrim9);
                                break;
                        }
                        i2++;
                    }
                    this.b.h(y0Var);
                    this.b = y0Var;
                    return;
                case 20:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    c1 c1Var = new c1();
                    c1Var.f15874a = this.f15781a;
                    c1Var.b = this.b;
                    h(c1Var, attributes);
                    k(c1Var, attributes);
                    i(c1Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim10 = attributes.getValue(i2).trim();
                        int i7 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i7 == 35) {
                            c1Var.p = t(strTrim10);
                        } else if (i7 != 36) {
                            switch (i7) {
                                case 12:
                                    c1Var.f15759m = t(strTrim10);
                                    break;
                                case 13:
                                    c1Var.n = t(strTrim10);
                                    break;
                                case 14:
                                    d0 d0VarT14 = t(strTrim10);
                                    c1Var.o = d0VarT14;
                                    if (d0VarT14.f()) {
                                        coil.request.f.i("Invalid <radialGradient> element. r cannot be negative");
                                        return;
                                    }
                                    break;
                                    break;
                            }
                        } else {
                            c1Var.q = t(strTrim10);
                        }
                        i2++;
                    }
                    this.b.h(c1Var);
                    this.b = c1Var;
                    return;
                case 21:
                    v0 v0Var12 = this.b;
                    if (v0Var12 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    if (!(v0Var12 instanceof y)) {
                        coil.request.f.i("Invalid document. <stop> elements are only valid inside <linearGradient> or <radialGradient> elements.");
                        return;
                    }
                    q0 q0Var = new q0();
                    q0Var.f15874a = this.f15781a;
                    q0Var.b = v0Var12;
                    h(q0Var, attributes);
                    k(q0Var, attributes);
                    for (int i8 = 0; i8 < attributes.getLength(); i8++) {
                        String strTrim11 = attributes.getValue(i8).trim();
                        if (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i8)).ordinal()] == 37) {
                            if (strTrim11.length() == 0) {
                                coil.request.f.i("Invalid offset value in <stop> (empty string)");
                                return;
                            }
                            int length = strTrim11.length();
                            if (strTrim11.charAt(strTrim11.length() - 1) == '%') {
                                length--;
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                float fP = p(length, strTrim11);
                                float f2 = 100.0f;
                                if (z) {
                                    fP /= 100.0f;
                                }
                                if (fP < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                    f2 = 0.0f;
                                } else if (fP <= 100.0f) {
                                    f2 = fP;
                                }
                                q0Var.f15803h = Float.valueOf(f2);
                            } catch (NumberFormatException e2) {
                                throw new SVGParseException("Invalid offset value in <stop>: ".concat(strTrim11), e2);
                            }
                        }
                    }
                    this.b.h(q0Var);
                    this.b = q0Var;
                    return;
                case 22:
                case 23:
                    this.f15784e = true;
                    this.f15785f = sVGParser$SVGElemFromString;
                    return;
                case 24:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    t tVar = new t();
                    tVar.f15874a = this.f15781a;
                    tVar.b = this.b;
                    h(tVar, attributes);
                    k(tVar, attributes);
                    m(tVar, attributes);
                    g(tVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim12 = attributes.getValue(i2).trim();
                        if (b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()] == 38) {
                            if ("objectBoundingBox".equals(strTrim12)) {
                                tVar.o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim12)) {
                                    coil.request.f.i("Invalid value for attribute clipPathUnits");
                                    return;
                                }
                                tVar.o = Boolean.TRUE;
                            }
                        }
                        i2++;
                    }
                    this.b.h(tVar);
                    this.b = tVar;
                    return;
                case 25:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    l1 l1Var = new l1();
                    l1Var.f15874a = this.f15781a;
                    l1Var.b = this.b;
                    h(l1Var, attributes);
                    k(l1Var, attributes);
                    g(l1Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim13 = attributes.getValue(i2).trim();
                        int i9 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i9 != 6) {
                            if (i9 == 39) {
                                l1Var.o = t(strTrim13);
                            }
                        } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            l1Var.n = strTrim13;
                        }
                        i2++;
                    }
                    this.b.h(l1Var);
                    this.b = l1Var;
                    v0 v0Var13 = l1Var.b;
                    if (v0Var13 instanceof i1) {
                        l1Var.p = (i1) v0Var13;
                        return;
                    } else {
                        l1Var.p = ((j1) v0Var13).c();
                        return;
                    }
                case 26:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    l0 l0Var = new l0();
                    l0Var.f15874a = this.f15781a;
                    l0Var.b = this.b;
                    h(l0Var, attributes);
                    k(l0Var, attributes);
                    g(l0Var, attributes);
                    n(l0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim14 = attributes.getValue(i2).trim();
                        int i10 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i10 == 1) {
                            l0Var.s = t(strTrim14);
                        } else if (i10 == 2) {
                            l0Var.t = t(strTrim14);
                        } else if (i10 == 3) {
                            d0 d0VarT15 = t(strTrim14);
                            l0Var.u = d0VarT15;
                            if (d0VarT15.f()) {
                                coil.request.f.i("Invalid <pattern> element. width cannot be negative");
                                return;
                            }
                        } else if (i10 == 4) {
                            d0 d0VarT16 = t(strTrim14);
                            l0Var.v = d0VarT16;
                            if (d0VarT16.f()) {
                                coil.request.f.i("Invalid <pattern> element. height cannot be negative");
                                return;
                            }
                        } else if (i10 != 6) {
                            switch (i10) {
                                case 40:
                                    if ("objectBoundingBox".equals(strTrim14)) {
                                        l0Var.p = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim14)) {
                                            coil.request.f.i("Invalid value for attribute patternUnits");
                                            return;
                                        }
                                        l0Var.p = Boolean.TRUE;
                                    }
                                    break;
                                case RequestError.NO_DEV_KEY /* 41 */:
                                    if ("objectBoundingBox".equals(strTrim14)) {
                                        l0Var.q = Boolean.FALSE;
                                    } else {
                                        if (!"userSpaceOnUse".equals(strTrim14)) {
                                            coil.request.f.i("Invalid value for attribute patternContentUnits");
                                            return;
                                        }
                                        l0Var.q = Boolean.TRUE;
                                    }
                                    break;
                                case 42:
                                    l0Var.r = A(strTrim14);
                                    break;
                            }
                        } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            l0Var.w = strTrim14;
                        }
                        i2++;
                    }
                    this.b.h(l0Var);
                    this.b = l0Var;
                    return;
                case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    c0 c0Var = new c0();
                    c0Var.f15874a = this.f15781a;
                    c0Var.b = this.b;
                    h(c0Var, attributes);
                    k(c0Var, attributes);
                    m(c0Var, attributes);
                    g(c0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim15 = attributes.getValue(i2).trim();
                        int i11 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i11 == 1) {
                            c0Var.p = t(strTrim15);
                        } else if (i11 == 2) {
                            c0Var.q = t(strTrim15);
                        } else if (i11 == 3) {
                            d0 d0VarT17 = t(strTrim15);
                            c0Var.r = d0VarT17;
                            if (d0VarT17.f()) {
                                coil.request.f.i("Invalid <use> element. width cannot be negative");
                                return;
                            }
                        } else if (i11 == 4) {
                            d0 d0VarT18 = t(strTrim15);
                            c0Var.s = d0VarT18;
                            if (d0VarT18.f()) {
                                coil.request.f.i("Invalid <use> element. height cannot be negative");
                                return;
                            }
                        } else if (i11 != 6) {
                            if (i11 == 7) {
                                y(c0Var, strTrim15);
                            }
                        } else if ("".equals(attributes.getURI(i2)) || "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            c0Var.o = strTrim15;
                        }
                        i2++;
                    }
                    this.b.h(c0Var);
                    this.b = c0Var;
                    return;
                case 28:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    p1 p1Var = new p1();
                    p1Var.f15874a = this.f15781a;
                    p1Var.b = this.b;
                    h(p1Var, attributes);
                    g(p1Var, attributes);
                    n(p1Var, attributes);
                    this.b.h(p1Var);
                    this.b = p1Var;
                    return;
                case 29:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    g0 g0Var = new g0();
                    g0Var.f15874a = this.f15781a;
                    g0Var.b = this.b;
                    h(g0Var, attributes);
                    k(g0Var, attributes);
                    g(g0Var, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim16 = attributes.getValue(i2).trim();
                        int i12 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i12 == 1) {
                            t(strTrim16);
                        } else if (i12 == 2) {
                            t(strTrim16);
                        } else if (i12 == 3) {
                            d0 d0VarT19 = t(strTrim16);
                            g0Var.p = d0VarT19;
                            if (d0VarT19.f()) {
                                coil.request.f.i("Invalid <mask> element. width cannot be negative");
                                return;
                            }
                        } else if (i12 == 4) {
                            d0 d0VarT20 = t(strTrim16);
                            g0Var.q = d0VarT20;
                            if (d0VarT20.f()) {
                                coil.request.f.i("Invalid <mask> element. height cannot be negative");
                                return;
                            }
                        } else if (i12 != 43) {
                            if (i12 != 44) {
                                continue;
                            } else if ("objectBoundingBox".equals(strTrim16)) {
                                g0Var.o = Boolean.FALSE;
                            } else {
                                if (!"userSpaceOnUse".equals(strTrim16)) {
                                    coil.request.f.i("Invalid value for attribute maskContentUnits");
                                    return;
                                }
                                g0Var.o = Boolean.TRUE;
                            }
                        } else if ("objectBoundingBox".equals(strTrim16)) {
                            g0Var.n = Boolean.FALSE;
                        } else {
                            if (!"userSpaceOnUse".equals(strTrim16)) {
                                coil.request.f.i("Invalid value for attribute maskUnits");
                                return;
                            }
                            g0Var.n = Boolean.TRUE;
                        }
                        i2++;
                    }
                    this.b.h(g0Var);
                    this.b = g0Var;
                    return;
                case 30:
                    if (this.b == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    while (i2 < attributes.getLength()) {
                        String strTrim17 = attributes.getValue(i2).trim();
                        int i13 = b2.b[SVGParser$SVGAttr.fromString(attributes.getLocalName(i2)).ordinal()];
                        if (i13 == 88) {
                            zEquals = strTrim17.equals("text/css");
                        } else if (i13 == 89) {
                            str4 = strTrim17;
                        }
                        i2++;
                    }
                    if (zEquals) {
                        CSSParser$MediaType cSSParser$MediaType = CSSParser$MediaType.screen;
                        c cVar = new c(str4);
                        cVar.y();
                        for (CSSParser$MediaType cSSParser$MediaType2 : m.c(cVar)) {
                            if (cSSParser$MediaType2 == CSSParser$MediaType.all || cSSParser$MediaType2 == cSSParser$MediaType) {
                                this.f15787h = true;
                                return;
                            }
                        }
                    }
                    this.f15782c = true;
                    this.f15783d = 1;
                    return;
                case 31:
                    v0 v0Var14 = this.b;
                    if (v0Var14 == null) {
                        coil.request.f.i("Invalid document. Root element must be <svg>");
                        return;
                    }
                    p0 p0Var = new p0();
                    p0Var.f15874a = this.f15781a;
                    p0Var.b = v0Var14;
                    h(p0Var, attributes);
                    k(p0Var, attributes);
                    this.b.h(p0Var);
                    this.b = p0Var;
                    return;
                default:
                    this.f15782c = true;
                    this.f15783d = 1;
                    return;
            }
        }
    }

    public final void H(String str) {
        if (this.f15782c) {
            return;
        }
        if (this.f15784e) {
            if (this.f15786g == null) {
                this.f15786g = new StringBuilder(str.length());
            }
            this.f15786g.append(str);
        } else if (this.f15787h) {
            if (this.f15788i == null) {
                this.f15788i = new StringBuilder(str.length());
            }
            this.f15788i.append(str);
        } else if (this.b instanceof k1) {
            a(str);
        }
    }

    public final void I(char[] cArr, int i2, int i3) {
        if (this.f15782c) {
            return;
        }
        if (this.f15784e) {
            if (this.f15786g == null) {
                this.f15786g = new StringBuilder(i3);
            }
            this.f15786g.append(cArr, i2, i3);
        } else if (this.f15787h) {
            if (this.f15788i == null) {
                this.f15788i = new StringBuilder(i3);
            }
            this.f15788i.append(cArr, i2, i3);
        } else if (this.b instanceof k1) {
            a(new String(cArr, i2, i3));
        }
    }

    public final void a(String str) {
        u0 u0Var = (u0) this.b;
        int size = u0Var.f15834i.size();
        z0 z0Var = size == 0 ? null : (z0) u0Var.f15834i.get(size - 1);
        if (z0Var instanceof n1) {
            n1 n1Var = (n1) z0Var;
            n1Var.f15796c = androidx.camera.camera2.internal.l.v(new StringBuilder(), n1Var.f15796c, str);
        } else {
            v0 v0Var = this.b;
            n1 n1Var2 = new n1();
            n1Var2.f15796c = str;
            v0Var.h(n1Var2);
        }
    }

    public final void c(String str, String str2, String str3) {
        if (this.f15782c) {
            int i2 = this.f15783d - 1;
            this.f15783d = i2;
            if (i2 == 0) {
                this.f15782c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            if (str2.length() <= 0) {
                str2 = str3;
            }
            int i3 = b2.f15758a[SVGParser$SVGElem.fromString(str2).ordinal()];
            if (i3 != 1 && i3 != 2 && i3 != 4 && i3 != 5 && i3 != 13 && i3 != 14) {
                switch (i3) {
                    case 22:
                    case 23:
                        this.f15784e = false;
                        if (this.f15786g != null) {
                            SVGParser$SVGElem sVGParser$SVGElem = this.f15785f;
                            if (sVGParser$SVGElem == SVGParser$SVGElem.title || sVGParser$SVGElem == SVGParser$SVGElem.desc) {
                                this.f15781a.getClass();
                            }
                            this.f15786g.setLength(0);
                        }
                        break;
                    case 30:
                        StringBuilder sb = this.f15788i;
                        if (sb != null) {
                            this.f15787h = false;
                            String string = sb.toString();
                            m mVar = new m(CSSParser$MediaType.screen, CSSParser$Source.Document);
                            q1 q1Var = this.f15781a;
                            c cVar = new c(string);
                            cVar.y();
                            q1Var.b.c(mVar.e(cVar));
                            this.f15788i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.b = ((z0) this.b).b;
        }
    }

    public final q1 f(InputStream inputStream) {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i2 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i2 == 35615) {
                inputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            }
        } catch (IOException unused) {
        }
        try {
            inputStream.mark(4096);
            C(inputStream);
            return this.f15781a;
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                LogInstrumentation.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }
}

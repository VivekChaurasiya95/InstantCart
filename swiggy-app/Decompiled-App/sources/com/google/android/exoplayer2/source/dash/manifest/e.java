package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.t0;
import com.google.android.exoplayer2.upstream.j0;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends DefaultHandler implements j0 {
    public static final Pattern b = Pattern.compile("(\\d+)(?:/(\\d+))?");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f18350c = Pattern.compile("CC([1-4])=.*");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f18351d = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f18352e = {-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final XmlPullParserFactory f18353a;

    public e() {
        try {
            this.f18353a = XmlPullParserFactory.newInstance();
        } catch (XmlPullParserException e2) {
            retrofit2.b.c("Couldn't create XmlPullParserFactory instance", e2);
            throw null;
        }
    }

    public static long a(ArrayList arrayList, long j2, long j3, int i2, long j4) {
        int i3;
        if (i2 >= 0) {
            i3 = i2 + 1;
        } else {
            int i4 = x.f19759a;
            i3 = (int) ((((j4 - j2) + j3) - 1) / j3);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            arrayList.add(new q(j2, j3));
            j2 += j3;
        }
        return j2;
    }

    public static void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() == 2) {
            int i2 = 1;
            while (i2 != 0) {
                xmlPullParser.next();
                if (xmlPullParser.getEventType() == 2) {
                    i2++;
                } else if (xmlPullParser.getEventType() == 3) {
                    i2--;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    public static int c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = null;
        }
        attributeValue.getClass();
        byte b2 = 3;
        int i2 = 2;
        int i3 = -1;
        switch (attributeValue) {
            case "urn:mpeg:dash:23003:3:audio_channel_configuration:2011":
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue2 != null) {
                    i3 = Integer.parseInt(attributeValue2);
                    break;
                }
                break;
            case "tag:dolby.com,2014:dash:audio_channel_configuration:2011":
            case "urn:dolby:dash:audio_channel_configuration:2011":
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "value");
                if (attributeValue3 != null) {
                    String strF = com.google.common.base.n.f(attributeValue3);
                    strF.getClass();
                    switch (strF.hashCode()) {
                        case 1596796:
                            b2 = !strF.equals("4000") ? (byte) -1 : (byte) 0;
                            break;
                        case 2937391:
                            b2 = !strF.equals("a000") ? (byte) -1 : (byte) 1;
                            break;
                        case 3094035:
                            b2 = !strF.equals("f801") ? (byte) -1 : (byte) 2;
                            break;
                        case 3133436:
                            if (!strF.equals("fa01")) {
                                b2 = -1;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        case 0:
                            i2 = 1;
                            break;
                        case 1:
                            break;
                        case 2:
                            i2 = 6;
                            break;
                        case 3:
                            i2 = 8;
                            break;
                        default:
                            i2 = -1;
                            break;
                    }
                } else {
                    i2 = -1;
                }
                i3 = i2;
                break;
            case "urn:mpeg:mpegB:cicp:ChannelConfiguration":
                String attributeValue4 = xmlPullParser.getAttributeValue(null, "value");
                int i4 = attributeValue4 == null ? -1 : Integer.parseInt(attributeValue4);
                if (i4 >= 0) {
                    int[] iArr = f18352e;
                    if (i4 < iArr.length) {
                        i3 = iArr[i4];
                    }
                    break;
                }
                break;
        }
        do {
            xmlPullParser.next();
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "AudioChannelConfiguration"));
        return i3;
    }

    public static long d(XmlPullParser xmlPullParser, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "availabilityTimeOffset");
        if (attributeValue == null) {
            return j2;
        }
        if ("INF".equals(attributeValue)) {
            return Long.MAX_VALUE;
        }
        return (long) (Float.parseFloat(attributeValue) * 1000000.0f);
    }

    public static ArrayList e(XmlPullParser xmlPullParser, ArrayList arrayList, boolean z) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "dvb:priority");
        int i2 = attributeValue != null ? Integer.parseInt(attributeValue) : z ? 1 : Integer.MIN_VALUE;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "dvb:weight");
        int i3 = attributeValue2 != null ? Integer.parseInt(attributeValue2) : 1;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "serviceLocation");
        String text = "";
        do {
            xmlPullParser.next();
            if (xmlPullParser.getEventType() == 4) {
                text = xmlPullParser.getText();
            } else {
                b(xmlPullParser);
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "BaseURL"));
        if (text != null && com.google.android.exoplayer2.util.b.g(text)[0] != -1) {
            if (attributeValue3 == null) {
                attributeValue3 = text;
            }
            return com.bumptech.glide.d.l0(new b(i2, i3, text, attributeValue3));
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            b bVar = (b) arrayList.get(i4);
            String strO = com.google.android.exoplayer2.util.b.o(bVar.f18328a, text);
            String str = attributeValue3 == null ? strO : attributeValue3;
            if (z) {
                i2 = bVar.f18329c;
                i3 = bVar.f18330d;
                str = bVar.b;
            }
            arrayList2.add(new b(i2, i3, strO, str));
        }
        return arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0110  */
    /* JADX WARN: Code duplicated, block: B:78:0x0133  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v8 */
    public static Pair f(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String attributeValue;
        UUID uuid;
        UUID uuid2;
        ?? attributeValue2;
        ?? L;
        UUID uuid3;
        String attributeValue3;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue4 != null) {
            String strF = com.google.common.base.n.f(attributeValue4);
            strF.getClass();
            switch (strF) {
                case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                    uuid = com.google.android.exoplayer2.h.f17826e;
                    attributeValue = null;
                    uuid2 = null;
                    attributeValue2 = uuid2;
                    L = uuid2;
                    break;
                case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                    uuid = com.google.android.exoplayer2.h.f17825d;
                    attributeValue = null;
                    uuid2 = null;
                    attributeValue2 = uuid2;
                    L = uuid2;
                    break;
                case "urn:mpeg:dash:mp4protection:2011":
                    attributeValue = xmlPullParser.getAttributeValue(null, "value");
                    int attributeCount = xmlPullParser.getAttributeCount();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= attributeCount) {
                            attributeValue3 = null;
                        } else {
                            String attributeName = xmlPullParser.getAttributeName(i2);
                            int iIndexOf = attributeName.indexOf(58);
                            if (iIndexOf != -1) {
                                attributeName = attributeName.substring(iIndexOf + 1);
                            }
                            if (attributeName.equals("default_KID")) {
                                attributeValue3 = xmlPullParser.getAttributeValue(i2);
                            } else {
                                i2++;
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(attributeValue3) && !"00000000-0000-0000-0000-000000000000".equals(attributeValue3)) {
                        String[] strArrSplit = attributeValue3.split("\\s+");
                        UUID[] uuidArr = new UUID[strArrSplit.length];
                        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                            uuidArr[i3] = UUID.fromString(strArrSplit[i3]);
                        }
                        uuid = com.google.android.exoplayer2.h.b;
                        attributeValue2 = 0;
                        L = androidx.transition.o.l(uuid, uuidArr, null);
                        break;
                    } else {
                        uuid = null;
                        uuid2 = uuid;
                        attributeValue2 = uuid2;
                        L = uuid2;
                        break;
                    }
                    break;
                default:
                    attributeValue = null;
                    uuid = null;
                    uuid2 = uuid;
                    attributeValue2 = uuid2;
                    L = uuid2;
                    break;
            }
        } else {
            attributeValue = null;
            uuid = null;
            uuid2 = uuid;
            attributeValue2 = uuid2;
            L = uuid2;
        }
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "ms:laurl")) {
                L = L;
                attributeValue2 = xmlPullParser.getAttributeValue(null, "licenseUrl");
            } else if (L == 0 && xmlPullParser.getEventType() == 2) {
                String name = xmlPullParser.getName();
                int iIndexOf2 = name.indexOf(58);
                if (iIndexOf2 != -1) {
                    name = name.substring(iIndexOf2 + 1);
                }
                if (name.equals("pssh") && xmlPullParser.next() == 4) {
                    byte[] bArrDecode = Base64.decode(xmlPullParser.getText(), 0);
                    f.b bVarE = androidx.transition.o.E(bArrDecode);
                    UUID uuid4 = bVarE == null ? null : (UUID) bVarE.f27420a;
                    if (uuid4 == null) {
                        LogInstrumentation.w("MpdParser", "Skipping malformed cenc:pssh data");
                        uuid = uuid4;
                        L = 0;
                        attributeValue2 = attributeValue2;
                    } else {
                        UUID uuid5 = uuid4;
                        L = bArrDecode;
                        uuid = uuid5;
                        attributeValue2 = attributeValue2;
                    }
                } else if (L == 0) {
                    uuid3 = com.google.android.exoplayer2.h.f17826e;
                    if (!uuid3.equals(uuid)) {
                        b(xmlPullParser);
                        L = L;
                        attributeValue2 = attributeValue2;
                    } else {
                        b(xmlPullParser);
                        L = L;
                        attributeValue2 = attributeValue2;
                    }
                } else {
                    b(xmlPullParser);
                    L = L;
                    attributeValue2 = attributeValue2;
                }
            } else if (L == 0) {
                uuid3 = com.google.android.exoplayer2.h.f17826e;
                if (!uuid3.equals(uuid) && com.google.android.exoplayer2.util.c.q(xmlPullParser, "mspr:pro") && xmlPullParser.next() == 4) {
                    L = androidx.transition.o.l(uuid3, null, Base64.decode(xmlPullParser.getText(), 0));
                    attributeValue2 = attributeValue2;
                } else {
                    b(xmlPullParser);
                    L = L;
                    attributeValue2 = attributeValue2;
                }
            } else {
                b(xmlPullParser);
                L = L;
                attributeValue2 = attributeValue2;
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "ContentProtection"));
        return Pair.create(attributeValue, uuid != null ? new DrmInitData.SchemeData(uuid, attributeValue2, "video/mp4", L) : null);
    }

    public static int g(XmlPullParser xmlPullParser) {
        String attributeValue = xmlPullParser.getAttributeValue(null, AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE);
        if (TextUtils.isEmpty(attributeValue)) {
            return -1;
        }
        if ("audio".equals(attributeValue)) {
            return 1;
        }
        if (CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO.equals(attributeValue)) {
            return 2;
        }
        return ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT.equals(attributeValue) ? 3 : -1;
    }

    public static f h(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue(null, "schemeIdUri");
        if (attributeValue == null) {
            attributeValue = "";
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "value");
        if (attributeValue2 == null) {
            attributeValue2 = null;
        }
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "id");
        String str2 = attributeValue3 != null ? attributeValue3 : null;
        do {
            xmlPullParser.next();
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, str));
        return new f(attributeValue, attributeValue2, str2);
    }

    public static long i(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j2;
        }
        Matcher matcher = x.f19765h.matcher(attributeValue);
        if (!matcher.matches()) {
            return (long) (Double.parseDouble(attributeValue) * 3600.0d * 1000.0d);
        }
        boolean zIsEmpty = TextUtils.isEmpty(matcher.group(1));
        String strGroup = matcher.group(3);
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        double d3 = strGroup != null ? Double.parseDouble(strGroup) * 3.1556908E7d : 0.0d;
        String strGroup2 = matcher.group(5);
        double d4 = d3 + (strGroup2 != null ? Double.parseDouble(strGroup2) * 2629739.0d : 0.0d);
        String strGroup3 = matcher.group(7);
        double d5 = d4 + (strGroup3 != null ? Double.parseDouble(strGroup3) * 86400.0d : 0.0d);
        String strGroup4 = matcher.group(10);
        double d6 = d5 + (strGroup4 != null ? Double.parseDouble(strGroup4) * 3600.0d : 0.0d);
        String strGroup5 = matcher.group(12);
        double d7 = d6 + (strGroup5 != null ? Double.parseDouble(strGroup5) * 60.0d : 0.0d);
        String strGroup6 = matcher.group(14);
        if (strGroup6 != null) {
            d2 = Double.parseDouble(strGroup6);
        }
        long j3 = (long) ((d7 + d2) * 1000.0d);
        return !zIsEmpty ? -j3 : j3;
    }

    public static float j(XmlPullParser xmlPullParser, float f2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, "frameRate");
        if (attributeValue != null) {
            Matcher matcher = b.matcher(attributeValue);
            if (matcher.matches()) {
                int i2 = Integer.parseInt(matcher.group(1));
                String strGroup = matcher.group(2);
                return !TextUtils.isEmpty(strGroup) ? i2 / Integer.parseInt(strGroup) : i2;
            }
        }
        return f2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:289:0x08af  */
    /* JADX WARN: Code duplicated, block: B:291:0x08b6  */
    /* JADX WARN: Code duplicated, block: B:293:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:294:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:296:0x08c7  */
    /* JADX WARN: Code duplicated, block: B:298:0x08d1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x08d4  */
    /* JADX WARN: Code duplicated, block: B:302:0x08dc  */
    /* JADX WARN: Code duplicated, block: B:308:0x08ef A[PHI: r7
  0x08ef: PHI (r7v37 java.lang.String) = (r7v35 java.lang.String), (r7v38 java.lang.String), (r7v38 java.lang.String) binds: [B:313:0x0905, B:298:0x08d1, B:718:0x08ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:309:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:311:0x08fd A[PHI: r7
  0x08fd: PHI (r7v36 java.lang.String) = (r7v35 java.lang.String), (r7v38 java.lang.String) binds: [B:310:0x08fb, B:297:0x08cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:312:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:314:0x0907  */
    /* JADX WARN: Code duplicated, block: B:316:0x0913  */
    /* JADX WARN: Code duplicated, block: B:319:0x091d  */
    /* JADX WARN: Code duplicated, block: B:322:0x0928  */
    /* JADX WARN: Code duplicated, block: B:324:0x093e  */
    /* JADX WARN: Code duplicated, block: B:326:0x0946  */
    /* JADX WARN: Code duplicated, block: B:337:0x0968  */
    /* JADX WARN: Code duplicated, block: B:341:0x0975  */
    /* JADX WARN: Code duplicated, block: B:343:0x098b  */
    /* JADX WARN: Code duplicated, block: B:345:0x098f  */
    /* JADX WARN: Code duplicated, block: B:346:0x0991  */
    /* JADX WARN: Code duplicated, block: B:357:0x09b7  */
    /* JADX WARN: Code duplicated, block: B:359:0x09c7  */
    /* JADX WARN: Code duplicated, block: B:364:0x09db  */
    /* JADX WARN: Code duplicated, block: B:366:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:368:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:370:0x0a07 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:371:0x0a09  */
    /* JADX WARN: Code duplicated, block: B:372:0x0a0b  */
    /* JADX WARN: Code duplicated, block: B:374:0x0a12  */
    /* JADX WARN: Code duplicated, block: B:375:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:378:0x0a1d  */
    /* JADX WARN: Code duplicated, block: B:379:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:382:0x0a28  */
    /* JADX WARN: Code duplicated, block: B:383:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:386:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:387:0x0a35  */
    /* JADX WARN: Code duplicated, block: B:390:0x0a3e  */
    /* JADX WARN: Code duplicated, block: B:391:0x0a40  */
    /* JADX WARN: Code duplicated, block: B:394:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:397:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:398:0x0a50  */
    /* JADX WARN: Code duplicated, block: B:399:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:400:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:401:0x0a58  */
    /* JADX WARN: Code duplicated, block: B:402:0x0a5b  */
    /* JADX WARN: Code duplicated, block: B:406:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:407:0x0aa6  */
    /* JADX WARN: Code duplicated, block: B:409:0x0ab0  */
    /* JADX WARN: Code duplicated, block: B:410:0x0ab8  */
    /* JADX WARN: Code duplicated, block: B:412:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:414:0x0ac8  */
    /* JADX WARN: Code duplicated, block: B:417:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:419:0x0ae1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:429:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:431:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:434:0x0b20  */
    /* JADX WARN: Code duplicated, block: B:436:0x0b32 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:446:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:448:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:450:0x0b70  */
    /* JADX WARN: Code duplicated, block: B:453:0x0b7b  */
    /* JADX WARN: Code duplicated, block: B:454:0x0b7e  */
    /* JADX WARN: Code duplicated, block: B:457:0x0b97  */
    /* JADX WARN: Code duplicated, block: B:459:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:463:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:465:0x0bba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:466:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:467:0x0bbe  */
    /* JADX WARN: Code duplicated, block: B:472:0x0bde A[LOOP:9: B:243:0x066b->B:472:0x0bde, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:507:0x0d7d  */
    /* JADX WARN: Code duplicated, block: B:509:0x0d8d  */
    /* JADX WARN: Code duplicated, block: B:512:0x0d93  */
    /* JADX WARN: Code duplicated, block: B:515:0x0da2  */
    /* JADX WARN: Code duplicated, block: B:517:0x0db0  */
    /* JADX WARN: Code duplicated, block: B:520:0x0dc1  */
    /* JADX WARN: Code duplicated, block: B:523:0x0dc8  */
    /* JADX WARN: Code duplicated, block: B:527:0x0dd8  */
    /* JADX WARN: Code duplicated, block: B:540:0x0e12  */
    /* JADX WARN: Code duplicated, block: B:543:0x0e30  */
    /* JADX WARN: Code duplicated, block: B:545:0x0e46  */
    /* JADX WARN: Code duplicated, block: B:547:0x0e54  */
    /* JADX WARN: Code duplicated, block: B:553:0x0e96 A[LOOP:5: B:159:0x03f8->B:553:0x0e96, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:660:0x1250  */
    /* JADX WARN: Code duplicated, block: B:662:0x1254  */
    /* JADX WARN: Code duplicated, block: B:664:0x1258 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:666:0x125b  */
    /* JADX WARN: Code duplicated, block: B:670:0x1269  */
    /* JADX WARN: Code duplicated, block: B:672:0x1279  */
    /* JADX WARN: Code duplicated, block: B:674:0x1280 A[LOOP:1: B:45:0x00cd->B:674:0x1280, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:677:0x0e69 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x124c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0d6d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:688:0x0dff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x08a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x095b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:700:0x09a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:703:0x09ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:707:0x0b62 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:710:0x0b0e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:712:0x0b62 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0b5f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x08ef A[SYNTHETIC] */
    public static c l(XmlPullParser xmlPullParser, Uri uri) throws XmlPullParserException, IOException {
        boolean z;
        boolean z2;
        long j2;
        long j3;
        long j4;
        boolean z3;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        String str;
        String str2;
        String str3;
        long j5;
        long j6;
        ByteArrayOutputStream byteArrayOutputStream;
        String str4;
        String str5;
        ArrayList arrayList4;
        ByteArrayOutputStream byteArrayOutputStream2;
        String str6;
        long j7;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String str7;
        ArrayList arrayList7;
        int i2;
        long j8;
        long j9;
        ArrayList arrayList8;
        int i3;
        String str8;
        int i4;
        float f2;
        int i5;
        int i6;
        String str9;
        int i7;
        ArrayList arrayList9;
        String str10;
        long j10;
        String str11;
        long j11;
        String str12;
        ArrayList arrayList10;
        long j12;
        s sVarQ;
        String str13;
        String str14;
        String strD;
        String[] strArrL;
        int length;
        int i8;
        String strD2;
        ArrayList arrayList11;
        String str15;
        int i9;
        int i10;
        ArrayList arrayList12;
        int i11;
        int iN;
        int i12;
        int i13;
        ArrayList arrayList13;
        n0 n0Var;
        int i14;
        int i15;
        int i16;
        String str16;
        int i17;
        int i18;
        String str17;
        s rVar;
        ArrayList arrayList14;
        int i19;
        boolean z4;
        f fVar;
        int i20;
        String str18;
        String str19;
        byte b2;
        int iN2;
        f fVar2;
        f fVar3;
        String str20;
        int i21;
        int i22;
        String str21;
        int i23;
        ArrayList arrayList15;
        int i24;
        ArrayList arrayList16;
        n0 n0VarA;
        String str22;
        ArrayList arrayList17;
        long j13;
        ArrayList arrayList18;
        o0 o0Var;
        ImmutableList immutableList;
        s sVar;
        ArrayList arrayList19;
        ArrayList arrayList20;
        m kVar;
        int size;
        DrmInitData.SchemeData schemeData;
        int i25;
        DrmInitData.SchemeData schemeData2;
        String[] strArrSplit = new String[0];
        String str23 = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "profiles");
        if (attributeValue != null) {
            strArrSplit = attributeValue.split(",");
        }
        int length2 = strArrSplit.length;
        int i26 = 0;
        while (true) {
            z = true;
            if (i26 >= length2) {
                z2 = false;
                break;
            }
            if (strArrSplit[i26].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
                z2 = true;
                break;
            }
            i26++;
        }
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "availabilityStartTime");
        long j14 = -9223372036854775807L;
        long jG = attributeValue2 == null ? -9223372036854775807L : x.G(attributeValue2);
        long jI = i(xmlPullParser, "mediaPresentationDuration", -9223372036854775807L);
        long jI2 = i(xmlPullParser, "minBufferTime", -9223372036854775807L);
        boolean zEquals = "dynamic".equals(xmlPullParser.getAttributeValue(null, "type"));
        long jI3 = zEquals ? i(xmlPullParser, "minimumUpdatePeriod", -9223372036854775807L) : -9223372036854775807L;
        long jI4 = zEquals ? i(xmlPullParser, "timeShiftBufferDepth", -9223372036854775807L) : -9223372036854775807L;
        long jI5 = zEquals ? i(xmlPullParser, "suggestedPresentationDelay", -9223372036854775807L) : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "publishTime");
        long jG2 = attributeValue3 == null ? -9223372036854775807L : x.G(attributeValue3);
        long jD = zEquals ? 0L : -9223372036854775807L;
        ArrayList arrayListL0 = com.bumptech.glide.d.l0(new b(z2 ? 1 : Integer.MIN_VALUE, 1, uri.toString(), uri.toString()));
        ArrayList arrayList21 = new ArrayList();
        ArrayList arrayList22 = new ArrayList();
        long j15 = zEquals ? -9223372036854775807L : 0L;
        boolean z5 = false;
        boolean z6 = false;
        i iVar = null;
        com.airbnb.lottie.network.f fVar4 = null;
        Uri uriP = null;
        t0 t0Var = null;
        while (true) {
            xmlPullParser.next();
            String str24 = "BaseURL";
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "BaseURL")) {
                if (!z5) {
                    jD = d(xmlPullParser, jD);
                    z5 = z;
                }
                arrayList22.addAll(e(xmlPullParser, arrayListL0, z2));
                arrayListL0 = arrayListL0;
                j4 = j14;
                arrayList22 = arrayList22;
                j15 = j15;
                z2 = z2;
                z3 = z;
                arrayList21 = arrayList21;
            } else {
                String str25 = "lang";
                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "ProgramInformation")) {
                    String attributeValue4 = xmlPullParser.getAttributeValue(str23, "moreInformationURL");
                    String str26 = attributeValue4 == null ? str23 : attributeValue4;
                    String attributeValue5 = xmlPullParser.getAttributeValue(str23, "lang");
                    String str27 = attributeValue5 == null ? str23 : attributeValue5;
                    String strNextText = str23;
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        xmlPullParser.next();
                        j2 = j14;
                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Title")) {
                            strNextText = xmlPullParser.nextText();
                        } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Source")) {
                            strNextText2 = xmlPullParser.nextText();
                        } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Copyright")) {
                            strNextText3 = xmlPullParser.nextText();
                        } else {
                            b(xmlPullParser);
                        }
                        String str28 = strNextText;
                        String str29 = strNextText2;
                        String str30 = strNextText3;
                        if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "ProgramInformation")) {
                            i iVar2 = new i(str28, str29, str30, str26, str27);
                            arrayListL0 = arrayListL0;
                            arrayList22 = arrayList22;
                            j15 = j15;
                            iVar = iVar2;
                        } else {
                            strNextText = str28;
                            strNextText2 = str29;
                            strNextText3 = str30;
                            j14 = j2;
                        }
                    }
                } else {
                    j2 = j14;
                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "UTCTiming")) {
                        fVar4 = new com.airbnb.lottie.network.f(8, xmlPullParser.getAttributeValue(str23, "schemeIdUri"), xmlPullParser.getAttributeValue(str23, "value"));
                    } else {
                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Location")) {
                            uriP = com.google.android.exoplayer2.util.b.p(uri.toString(), xmlPullParser.nextText());
                        } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "ServiceDescription")) {
                            float f3 = -3.4028235E38f;
                            float f4 = -3.4028235E38f;
                            long j16 = j2;
                            long j17 = j16;
                            long j18 = j17;
                            while (true) {
                                xmlPullParser.next();
                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Latency")) {
                                    arrayListL0 = arrayListL0;
                                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "target");
                                    j16 = attributeValue6 == null ? j2 : Long.parseLong(attributeValue6);
                                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "min");
                                    j17 = attributeValue7 == null ? j2 : Long.parseLong(attributeValue7);
                                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "max");
                                    j18 = attributeValue8 == null ? j2 : Long.parseLong(attributeValue8);
                                } else {
                                    arrayListL0 = arrayListL0;
                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "PlaybackRate")) {
                                        String attributeValue9 = xmlPullParser.getAttributeValue(null, "min");
                                        f3 = attributeValue9 == null ? -3.4028235E38f : Float.parseFloat(attributeValue9);
                                        String attributeValue10 = xmlPullParser.getAttributeValue(null, "max");
                                        f4 = attributeValue10 == null ? -3.4028235E38f : Float.parseFloat(attributeValue10);
                                    }
                                }
                                long j19 = j16;
                                long j20 = jD;
                                long j21 = j17;
                                long j22 = jI4;
                                long j23 = j18;
                                if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "ServiceDescription")) {
                                    t0 t0Var2 = new t0();
                                    t0Var2.f18975a = j19;
                                    t0Var2.b = j21;
                                    t0Var2.f18976c = j23;
                                    t0Var2.f18977d = f3;
                                    t0Var2.f18978e = f4;
                                    t0Var = t0Var2;
                                    j15 = j15;
                                    z2 = z2;
                                    arrayList21 = arrayList21;
                                    jD = j20;
                                    j3 = j22;
                                    j4 = j2;
                                    z3 = true;
                                    arrayList22 = arrayList22;
                                } else {
                                    j18 = j23;
                                    jI4 = j22;
                                    arrayListL0 = arrayListL0;
                                    j17 = j21;
                                    jD = j20;
                                    j16 = j19;
                                }
                            }
                        } else {
                            arrayListL0 = arrayListL0;
                            long j24 = jD;
                            long j25 = jI4;
                            if (!com.google.android.exoplayer2.util.c.q(xmlPullParser, "Period") || z6) {
                                j15 = j15;
                                z2 = z2;
                                arrayList21 = arrayList21;
                                j3 = j25;
                                j4 = j2;
                                z3 = true;
                                arrayList22 = arrayList22;
                                j24 = j24;
                                b(xmlPullParser);
                            } else {
                                ArrayList arrayList23 = !arrayList22.isEmpty() ? arrayList22 : arrayListL0;
                                String str31 = "id";
                                String attributeValue11 = xmlPullParser.getAttributeValue(null, "id");
                                long jI6 = i(xmlPullParser, "start", j15);
                                String str32 = "duration";
                                String str33 = "value";
                                long j26 = jG != j2 ? jG + jI6 : j2;
                                long jI7 = i(xmlPullParser, "duration", j2);
                                ArrayList arrayList24 = new ArrayList();
                                ArrayList arrayList25 = new ArrayList();
                                ArrayList arrayList26 = new ArrayList();
                                long j27 = j2;
                                String str34 = "schemeIdUri";
                                Object obj = "Period";
                                long jD2 = j24;
                                s sVarR = null;
                                boolean z7 = false;
                                while (true) {
                                    xmlPullParser.next();
                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str24)) {
                                        if (!z7) {
                                            jD2 = d(xmlPullParser, jD2);
                                            z7 = true;
                                        }
                                        arrayList26.addAll(e(xmlPullParser, arrayList23, z2));
                                        arrayList = arrayList23;
                                        str2 = str31;
                                        j15 = j15;
                                        str24 = str24;
                                        str3 = str32;
                                        str = str33;
                                        z2 = z2;
                                        str25 = str25;
                                        j3 = j25;
                                        j5 = j26;
                                        arrayList24 = arrayList24;
                                        arrayList25 = arrayList25;
                                        z3 = true;
                                        j4 = -9223372036854775807L;
                                        arrayList2 = arrayList26;
                                        arrayList22 = arrayList22;
                                        j6 = jI7;
                                        j24 = j24;
                                        arrayList3 = arrayList21;
                                    } else {
                                        long j28 = jD2;
                                        arrayList = arrayList23;
                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "AdaptationSet")) {
                                            ArrayList arrayList27 = !arrayList26.isEmpty() ? arrayList26 : arrayList;
                                            String str35 = "SegmentTemplate";
                                            String attributeValue12 = xmlPullParser.getAttributeValue(null, str31);
                                            int i27 = attributeValue12 == null ? -1 : Integer.parseInt(attributeValue12);
                                            int iG = g(xmlPullParser);
                                            String str36 = "AdaptationSet";
                                            String attributeValue13 = xmlPullParser.getAttributeValue(null, "mimeType");
                                            ArrayList arrayList28 = arrayList26;
                                            String str37 = "codecs";
                                            String attributeValue14 = xmlPullParser.getAttributeValue(null, "codecs");
                                            ArrayList arrayList29 = arrayList22;
                                            String attributeValue15 = xmlPullParser.getAttributeValue(null, ComposeSessionReplayConstants.CSS.WIDTH);
                                            int i28 = attributeValue15 == null ? -1 : Integer.parseInt(attributeValue15);
                                            j15 = j15;
                                            String attributeValue16 = xmlPullParser.getAttributeValue(null, ComposeSessionReplayConstants.CSS.HEIGHT);
                                            int i29 = attributeValue16 == null ? -1 : Integer.parseInt(attributeValue16);
                                            float fJ = j(xmlPullParser, -1.0f);
                                            str3 = str32;
                                            String attributeValue17 = xmlPullParser.getAttributeValue(null, "audioSamplingRate");
                                            int i30 = attributeValue17 == null ? -1 : Integer.parseInt(attributeValue17);
                                            String attributeValue18 = xmlPullParser.getAttributeValue(null, str25);
                                            String str38 = str33;
                                            String attributeValue19 = xmlPullParser.getAttributeValue(null, Constants.ScionAnalytics.PARAM_LABEL);
                                            ArrayList arrayList30 = new ArrayList();
                                            String text = attributeValue19;
                                            ArrayList arrayList31 = new ArrayList();
                                            ArrayList arrayList32 = new ArrayList();
                                            String str39 = "SegmentList";
                                            ArrayList arrayList33 = new ArrayList();
                                            String str40 = "SegmentBase";
                                            ArrayList arrayList34 = new ArrayList();
                                            String str41 = "audioSamplingRate";
                                            ArrayList arrayList35 = new ArrayList();
                                            float f5 = fJ;
                                            ArrayList arrayList36 = new ArrayList();
                                            ArrayList arrayList37 = new ArrayList();
                                            String str42 = "mimeType";
                                            String str43 = str31;
                                            String str44 = ComposeSessionReplayConstants.CSS.WIDTH;
                                            s sVarR2 = sVarR;
                                            long j29 = j27;
                                            long jD3 = j28;
                                            String str45 = attributeValue18;
                                            boolean z8 = false;
                                            int iC = -1;
                                            String str46 = ComposeSessionReplayConstants.CSS.HEIGHT;
                                            int iH = iG;
                                            String str47 = null;
                                            while (true) {
                                                xmlPullParser.next();
                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str24)) {
                                                    if (!z8) {
                                                        jD3 = d(xmlPullParser, jD3);
                                                        z8 = true;
                                                    }
                                                    jD3 = jD3;
                                                    arrayList37.addAll(e(xmlPullParser, arrayList27, z2));
                                                } else {
                                                    jD3 = jD3;
                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "ContentProtection")) {
                                                        Pair pairF = f(xmlPullParser);
                                                        Object obj2 = pairF.first;
                                                        if (obj2 != null) {
                                                            str47 = (String) obj2;
                                                        }
                                                        Object obj3 = pairF.second;
                                                        if (obj3 != null) {
                                                            arrayList30.add((DrmInitData.SchemeData) obj3);
                                                        }
                                                    } else {
                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "ContentComponent")) {
                                                            String attributeValue20 = xmlPullParser.getAttributeValue(null, str25);
                                                            if (str45 == null) {
                                                                str45 = attributeValue20;
                                                            } else if (attributeValue20 != null) {
                                                                com.google.android.exoplayer2.util.c.i(str45.equals(attributeValue20));
                                                            }
                                                            int iG2 = g(xmlPullParser);
                                                            if (iH == -1) {
                                                                iH = iG2;
                                                            } else if (iG2 != -1) {
                                                                com.google.android.exoplayer2.util.c.i(iH == iG2);
                                                            }
                                                            jD3 = jD3;
                                                            str7 = str45;
                                                            arrayList37 = arrayList37;
                                                            z2 = z2;
                                                            j9 = jI7;
                                                            j7 = j26;
                                                            arrayList8 = arrayList31;
                                                            arrayList5 = arrayList27;
                                                            j24 = j24;
                                                            arrayList3 = arrayList21;
                                                            ArrayList arrayList38 = arrayList29;
                                                            arrayList6 = arrayList35;
                                                            ArrayList arrayList39 = arrayList28;
                                                            arrayList7 = arrayList32;
                                                            j3 = j25;
                                                            arrayList2 = arrayList39;
                                                            arrayList22 = arrayList38;
                                                        } else {
                                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Role")) {
                                                                arrayList33.add(h(xmlPullParser, "Role"));
                                                            } else {
                                                                String str48 = "AudioChannelConfiguration";
                                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "AudioChannelConfiguration")) {
                                                                    iC = c(xmlPullParser);
                                                                } else {
                                                                    String str49 = "ContentProtection";
                                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Accessibility")) {
                                                                        arrayList32.add(h(xmlPullParser, "Accessibility"));
                                                                    } else {
                                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "EssentialProperty")) {
                                                                            arrayList34.add(h(xmlPullParser, "EssentialProperty"));
                                                                        } else {
                                                                            str25 = str25;
                                                                            String str50 = "SupplementalProperty";
                                                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SupplementalProperty")) {
                                                                                arrayList35.add(h(xmlPullParser, "SupplementalProperty"));
                                                                                arrayList24 = arrayList24;
                                                                                arrayList25 = arrayList25;
                                                                                str35 = str35;
                                                                                str36 = str36;
                                                                                str3 = str3;
                                                                                str38 = str38;
                                                                                str39 = str39;
                                                                                str40 = str40;
                                                                                str41 = str41;
                                                                                f5 = f5;
                                                                                arrayList36 = arrayList36;
                                                                                str44 = str44;
                                                                                str43 = str43;
                                                                                str7 = str45;
                                                                                arrayList37 = arrayList37;
                                                                                z2 = z2;
                                                                                j9 = jI7;
                                                                                j7 = j26;
                                                                                arrayList8 = arrayList31;
                                                                                arrayList5 = arrayList27;
                                                                                i2 = iH;
                                                                                j24 = j24;
                                                                                j8 = j29;
                                                                                arrayList3 = arrayList21;
                                                                                ArrayList arrayList40 = arrayList29;
                                                                                arrayList6 = arrayList35;
                                                                                ArrayList arrayList41 = arrayList28;
                                                                                arrayList7 = arrayList32;
                                                                                j3 = j25;
                                                                                arrayList2 = arrayList41;
                                                                                arrayList22 = arrayList40;
                                                                                j29 = j8;
                                                                                iH = i2;
                                                                                text = text;
                                                                                jD3 = jD3;
                                                                            } else {
                                                                                arrayList33 = arrayList33;
                                                                                String str51 = "Representation";
                                                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Representation")) {
                                                                                    ArrayList arrayList42 = !arrayList37.isEmpty() ? arrayList37 : arrayList27;
                                                                                    arrayList30 = arrayList30;
                                                                                    String str52 = "InbandEventStream";
                                                                                    String str53 = str43;
                                                                                    String str54 = "EssentialProperty";
                                                                                    String attributeValue21 = xmlPullParser.getAttributeValue(null, str53);
                                                                                    str43 = str53;
                                                                                    String attributeValue22 = xmlPullParser.getAttributeValue(null, "bandwidth");
                                                                                    if (attributeValue22 == null) {
                                                                                        str8 = str42;
                                                                                        i3 = -1;
                                                                                    } else {
                                                                                        String str55 = str42;
                                                                                        i3 = Integer.parseInt(attributeValue22);
                                                                                        str8 = str55;
                                                                                    }
                                                                                    String attributeValue23 = xmlPullParser.getAttributeValue(null, str8);
                                                                                    String str56 = attributeValue23 == null ? attributeValue13 : attributeValue23;
                                                                                    String attributeValue24 = xmlPullParser.getAttributeValue(null, str37);
                                                                                    str42 = str8;
                                                                                    str44 = str44;
                                                                                    String str57 = attributeValue24 == null ? attributeValue14 : attributeValue24;
                                                                                    String attributeValue25 = xmlPullParser.getAttributeValue(null, str44);
                                                                                    if (attributeValue25 == null) {
                                                                                        str46 = str46;
                                                                                        i4 = i28;
                                                                                    } else {
                                                                                        str46 = str46;
                                                                                        i4 = Integer.parseInt(attributeValue25);
                                                                                    }
                                                                                    String attributeValue26 = xmlPullParser.getAttributeValue(null, str46);
                                                                                    if (attributeValue26 == null) {
                                                                                        f2 = f5;
                                                                                        i5 = i29;
                                                                                    } else {
                                                                                        f2 = f5;
                                                                                        i5 = Integer.parseInt(attributeValue26);
                                                                                    }
                                                                                    float fJ2 = j(xmlPullParser, f2);
                                                                                    f5 = f2;
                                                                                    String str58 = str41;
                                                                                    String attributeValue27 = xmlPullParser.getAttributeValue(null, str58);
                                                                                    int i31 = attributeValue27 == null ? i30 : Integer.parseInt(attributeValue27);
                                                                                    ArrayList arrayList43 = new ArrayList();
                                                                                    ArrayList arrayList44 = new ArrayList();
                                                                                    ArrayList arrayList45 = new ArrayList(arrayList34);
                                                                                    arrayList34 = arrayList34;
                                                                                    ArrayList arrayList46 = new ArrayList(arrayList35);
                                                                                    ArrayList arrayList47 = new ArrayList();
                                                                                    str41 = str58;
                                                                                    arrayList5 = arrayList27;
                                                                                    String str59 = str45;
                                                                                    int i32 = iH;
                                                                                    s sVarP = sVarR2;
                                                                                    long j30 = j29;
                                                                                    int iC2 = iC;
                                                                                    long jD4 = jD3;
                                                                                    boolean z9 = false;
                                                                                    String str60 = null;
                                                                                    while (true) {
                                                                                        xmlPullParser.next();
                                                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str24)) {
                                                                                            if (!z9) {
                                                                                                jD4 = d(xmlPullParser, jD4);
                                                                                                z9 = true;
                                                                                            }
                                                                                            i6 = i31;
                                                                                            arrayList47.addAll(e(xmlPullParser, arrayList42, z2));
                                                                                        } else {
                                                                                            i6 = i31;
                                                                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str48)) {
                                                                                                iC2 = c(xmlPullParser);
                                                                                            } else {
                                                                                                String str61 = str40;
                                                                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str61)) {
                                                                                                    str40 = str61;
                                                                                                    sVarP = p(xmlPullParser, (r) sVarP);
                                                                                                } else {
                                                                                                    String str62 = str39;
                                                                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str62)) {
                                                                                                        long jD5 = d(xmlPullParser, j30);
                                                                                                        str6 = str62;
                                                                                                        long j31 = jI7;
                                                                                                        str9 = str61;
                                                                                                        i7 = i6;
                                                                                                        long j32 = j26;
                                                                                                        arrayList9 = arrayList45;
                                                                                                        arrayList3 = arrayList21;
                                                                                                        str10 = str54;
                                                                                                        str11 = str49;
                                                                                                        str35 = str35;
                                                                                                        ArrayList arrayList48 = arrayList29;
                                                                                                        arrayList6 = arrayList35;
                                                                                                        long j33 = j25;
                                                                                                        arrayList2 = arrayList28;
                                                                                                        arrayList22 = arrayList48;
                                                                                                        j10 = j31;
                                                                                                        str12 = str52;
                                                                                                        j12 = jD5;
                                                                                                        z2 = z2;
                                                                                                        j11 = jD4;
                                                                                                        str51 = str51;
                                                                                                        sVarQ = q(xmlPullParser, (o) sVarP, j32, j31, jD4, jD5, j33);
                                                                                                        j7 = j32;
                                                                                                        j3 = j33;
                                                                                                        str13 = str60;
                                                                                                        arrayList43 = arrayList43;
                                                                                                        arrayList10 = arrayList46;
                                                                                                        iC2 = iC2;
                                                                                                    } else {
                                                                                                        str6 = str62;
                                                                                                        str9 = str61;
                                                                                                        i7 = i6;
                                                                                                        long j34 = j26;
                                                                                                        arrayList9 = arrayList45;
                                                                                                        str10 = str54;
                                                                                                        ArrayList arrayList49 = arrayList29;
                                                                                                        arrayList6 = arrayList35;
                                                                                                        long j35 = j25;
                                                                                                        arrayList2 = arrayList28;
                                                                                                        arrayList22 = arrayList49;
                                                                                                        str35 = str35;
                                                                                                        long j36 = jD4;
                                                                                                        j10 = jI7;
                                                                                                        arrayList3 = arrayList21;
                                                                                                        str11 = str49;
                                                                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str35)) {
                                                                                                            j3 = j35;
                                                                                                            long jD6 = d(xmlPullParser, j30);
                                                                                                            z2 = z2;
                                                                                                            j11 = j36;
                                                                                                            p pVarR = r(xmlPullParser, (p) sVarP, arrayList6, j34, j10, j11, jD6, j3);
                                                                                                            str12 = str52;
                                                                                                            j12 = jD6;
                                                                                                            j7 = j34;
                                                                                                            sVarQ = pVarR;
                                                                                                            arrayList10 = arrayList46;
                                                                                                        } else {
                                                                                                            z2 = z2;
                                                                                                            j11 = j36;
                                                                                                            j3 = j35;
                                                                                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str11)) {
                                                                                                                Pair pairF2 = f(xmlPullParser);
                                                                                                                Object obj4 = pairF2.first;
                                                                                                                if (obj4 != null) {
                                                                                                                    str60 = (String) obj4;
                                                                                                                }
                                                                                                                Object obj5 = pairF2.second;
                                                                                                                if (obj5 != null) {
                                                                                                                    arrayList43 = arrayList43;
                                                                                                                    arrayList43.add((DrmInitData.SchemeData) obj5);
                                                                                                                } else {
                                                                                                                    arrayList43 = arrayList43;
                                                                                                                }
                                                                                                                j7 = j34;
                                                                                                                str12 = str52;
                                                                                                                sVarQ = sVarP;
                                                                                                                arrayList10 = arrayList46;
                                                                                                                j12 = j30;
                                                                                                                str51 = str51;
                                                                                                            } else {
                                                                                                                str12 = str52;
                                                                                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str12)) {
                                                                                                                    j7 = j34;
                                                                                                                    arrayList44.add(h(xmlPullParser, str12));
                                                                                                                } else {
                                                                                                                    j7 = j34;
                                                                                                                    ArrayList arrayList50 = arrayList44;
                                                                                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str10)) {
                                                                                                                        arrayList44 = arrayList50;
                                                                                                                        arrayList9.add(h(xmlPullParser, str10));
                                                                                                                    } else {
                                                                                                                        arrayList44 = arrayList50;
                                                                                                                        String str63 = str50;
                                                                                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str63)) {
                                                                                                                            arrayList9 = arrayList9;
                                                                                                                            f fVarH = h(xmlPullParser, str63);
                                                                                                                            str50 = str63;
                                                                                                                            arrayList10 = arrayList46;
                                                                                                                            arrayList10.add(fVarH);
                                                                                                                        } else {
                                                                                                                            str50 = str63;
                                                                                                                            arrayList9 = arrayList9;
                                                                                                                            arrayList10 = arrayList46;
                                                                                                                            b(xmlPullParser);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    j12 = j30;
                                                                                                                    sVarQ = sVarP;
                                                                                                                }
                                                                                                                arrayList10 = arrayList46;
                                                                                                                j12 = j30;
                                                                                                                sVarQ = sVarP;
                                                                                                            }
                                                                                                            str13 = str60;
                                                                                                        }
                                                                                                        str13 = str60;
                                                                                                    }
                                                                                                }
                                                                                                if (com.google.android.exoplayer2.util.c.p(xmlPullParser, str51)) {
                                                                                                    if (com.google.android.exoplayer2.util.m.j(str56)) {
                                                                                                        strD = com.google.android.exoplayer2.util.m.a(str57);
                                                                                                    } else {
                                                                                                        if (com.google.android.exoplayer2.util.m.l(str56)) {
                                                                                                            strD = com.google.android.exoplayer2.util.m.i(str57);
                                                                                                        } else if (com.google.android.exoplayer2.util.m.k(str56)) {
                                                                                                            str14 = str56;
                                                                                                            if ("application/x-rawcc".equals(str14)) {
                                                                                                                strD = str14;
                                                                                                            } else if (str57 == null) {
                                                                                                                strD = null;
                                                                                                            } else {
                                                                                                                strArrL = x.L(str57);
                                                                                                                length = strArrL.length;
                                                                                                                i8 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i8 >= length) {
                                                                                                                        strD = null;
                                                                                                                    } else {
                                                                                                                        strD2 = com.google.android.exoplayer2.util.m.d(strArrL[i8]);
                                                                                                                        if (strD2 == null && com.google.android.exoplayer2.util.m.k(strD2)) {
                                                                                                                            strD = strD2;
                                                                                                                        } else {
                                                                                                                            i8++;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            str14 = str56;
                                                                                                            if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(str14))) {
                                                                                                                strD = str14;
                                                                                                            } else if ("application/mp4".equals(str14)) {
                                                                                                                strD = com.google.android.exoplayer2.util.m.d(str57);
                                                                                                                if ("text/vtt".equals(strD)) {
                                                                                                                    strD = "application/x-mp4-vtt";
                                                                                                                }
                                                                                                            } else {
                                                                                                                strD = null;
                                                                                                            }
                                                                                                        }
                                                                                                        if ("audio/eac3".equals(strD)) {
                                                                                                            i22 = 0;
                                                                                                            while (true) {
                                                                                                                str15 = "ec+3";
                                                                                                                if (i22 < arrayList10.size()) {
                                                                                                                    f fVar5 = (f) arrayList10.get(i22);
                                                                                                                    arrayList11 = arrayList10;
                                                                                                                    str21 = fVar5.f18354a;
                                                                                                                    String str64 = fVar5.b;
                                                                                                                    i23 = i22;
                                                                                                                    if (("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str21) || !"JOC".equals(str64)) && !("tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(str21) && "ec+3".equals(str64))) {
                                                                                                                        i22 = i23 + 1;
                                                                                                                        arrayList10 = arrayList11;
                                                                                                                    } else {
                                                                                                                        strD = "audio/eac3-joc";
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    arrayList11 = arrayList10;
                                                                                                                    strD = "audio/eac3";
                                                                                                                }
                                                                                                            }
                                                                                                            if (!"audio/eac3-joc".equals(strD)) {
                                                                                                            }
                                                                                                            i9 = 0;
                                                                                                            i10 = 0;
                                                                                                            while (i9 < arrayList33.size()) {
                                                                                                                ArrayList arrayList51 = arrayList33;
                                                                                                                int i33 = i9;
                                                                                                                fVar3 = (f) arrayList51.get(i9);
                                                                                                                long j37 = j10;
                                                                                                                if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                                    str20 = fVar3.b;
                                                                                                                    if (str20 == null && (str20.equals("forced_subtitle") || str20.equals("forced-subtitle"))) {
                                                                                                                        i21 = 2;
                                                                                                                    } else {
                                                                                                                        i21 = 0;
                                                                                                                    }
                                                                                                                    i10 |= i21;
                                                                                                                }
                                                                                                                i9 = i33 + 1;
                                                                                                                arrayList33 = arrayList51;
                                                                                                                j10 = j37;
                                                                                                            }
                                                                                                            long j38 = j10;
                                                                                                            arrayList12 = arrayList33;
                                                                                                            i11 = 0;
                                                                                                            iN = 0;
                                                                                                            while (i11 < arrayList12.size()) {
                                                                                                                fVar2 = (f) arrayList12.get(i11);
                                                                                                                int i34 = i11;
                                                                                                                if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                                    iN |= n(fVar2.b);
                                                                                                                }
                                                                                                                i11 = i34 + 1;
                                                                                                            }
                                                                                                            int i35 = iN;
                                                                                                            i12 = 0;
                                                                                                            i13 = 0;
                                                                                                            while (i12 < arrayList32.size()) {
                                                                                                                ArrayList arrayList52 = arrayList32;
                                                                                                                int i36 = i12;
                                                                                                                fVar = (f) arrayList52.get(i12);
                                                                                                                i20 = i13;
                                                                                                                str18 = fVar.f18354a;
                                                                                                                ArrayList arrayList53 = arrayList12;
                                                                                                                str19 = fVar.b;
                                                                                                                if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                                    iN2 = n(str19);
                                                                                                                } else {
                                                                                                                    if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                                        i13 = i20;
                                                                                                                    } else if (str19 == null) {
                                                                                                                        switch (str19.hashCode()) {
                                                                                                                            case 49:
                                                                                                                                if (str19.equals("1")) {
                                                                                                                                    b2 = 0;
                                                                                                                                } else {
                                                                                                                                    b2 = -1;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 50:
                                                                                                                                if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                                    b2 = 1;
                                                                                                                                } else {
                                                                                                                                    b2 = -1;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 51:
                                                                                                                                if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                                    b2 = 2;
                                                                                                                                } else {
                                                                                                                                    b2 = -1;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 52:
                                                                                                                                if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                                    b2 = 3;
                                                                                                                                } else {
                                                                                                                                    b2 = -1;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                            case 53:
                                                                                                                            default:
                                                                                                                                b2 = -1;
                                                                                                                                break;
                                                                                                                            case 54:
                                                                                                                                if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                                    b2 = 4;
                                                                                                                                } else {
                                                                                                                                    b2 = -1;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                        }
                                                                                                                        switch (b2) {
                                                                                                                            case 0:
                                                                                                                                iN2 = 512;
                                                                                                                                break;
                                                                                                                            case 1:
                                                                                                                                iN2 = Barcode.FORMAT_PDF417;
                                                                                                                                break;
                                                                                                                            case 2:
                                                                                                                                iN2 = 4;
                                                                                                                                break;
                                                                                                                            case 3:
                                                                                                                                iN2 = 8;
                                                                                                                                break;
                                                                                                                            case 4:
                                                                                                                                iN2 = 1;
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                iN2 = 0;
                                                                                                                                break;
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        iN2 = 0;
                                                                                                                    }
                                                                                                                    i12 = i36 + 1;
                                                                                                                    arrayList32 = arrayList52;
                                                                                                                    arrayList12 = arrayList53;
                                                                                                                }
                                                                                                                i13 = i20 | iN2;
                                                                                                                i12 = i36 + 1;
                                                                                                                arrayList32 = arrayList52;
                                                                                                                arrayList12 = arrayList53;
                                                                                                            }
                                                                                                            arrayList33 = arrayList12;
                                                                                                            arrayList13 = arrayList32;
                                                                                                            int iO = i35 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                            n0Var = new n0();
                                                                                                            n0Var.f18058a = attributeValue21;
                                                                                                            n0Var.f18066j = str14;
                                                                                                            n0Var.f18067k = strD;
                                                                                                            n0Var.f18064h = str15;
                                                                                                            n0Var.f18063g = i3;
                                                                                                            n0Var.f18060d = i10;
                                                                                                            n0Var.f18061e = iO;
                                                                                                            String str65 = str59;
                                                                                                            n0Var.f18059c = str65;
                                                                                                            if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                                n0Var.p = i4;
                                                                                                                n0Var.q = i5;
                                                                                                                n0Var.r = fJ2;
                                                                                                            } else {
                                                                                                                i14 = i4;
                                                                                                                i15 = i5;
                                                                                                                if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                                    n0Var.x = iC2;
                                                                                                                    n0Var.y = i7;
                                                                                                                } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                                    if ("application/cea-608".equals(strD)) {
                                                                                                                        i18 = 0;
                                                                                                                        while (true) {
                                                                                                                            if (i18 < arrayList13.size()) {
                                                                                                                                f fVar6 = (f) arrayList13.get(i18);
                                                                                                                                str17 = fVar6.f18354a;
                                                                                                                                String str66 = fVar6.b;
                                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(str17) && str66 != null) {
                                                                                                                                    Matcher matcher = f18350c.matcher(str66);
                                                                                                                                    if (matcher.matches()) {
                                                                                                                                        i17 = Integer.parseInt(matcher.group(1));
                                                                                                                                    } else {
                                                                                                                                        LogInstrumentation.w("MpdParser", str66.length() != 0 ? "Unable to parse CEA-608 channel number from: ".concat(str66) : new String("Unable to parse CEA-608 channel number from: "));
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                i18++;
                                                                                                                            } else {
                                                                                                                                i17 = -1;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else if ("application/cea-708".equals(strD)) {
                                                                                                                        i16 = 0;
                                                                                                                        while (true) {
                                                                                                                            if (i16 < arrayList13.size()) {
                                                                                                                                f fVar7 = (f) arrayList13.get(i16);
                                                                                                                                str16 = fVar7.f18354a;
                                                                                                                                String str67 = fVar7.b;
                                                                                                                                if (!"urn:scte:dash:cc:cea-708:2015".equals(str16) && str67 != null) {
                                                                                                                                    Matcher matcher2 = f18351d.matcher(str67);
                                                                                                                                    if (matcher2.matches()) {
                                                                                                                                        i17 = Integer.parseInt(matcher2.group(1));
                                                                                                                                    } else {
                                                                                                                                        LogInstrumentation.w("MpdParser", str67.length() != 0 ? "Unable to parse CEA-708 service block number from: ".concat(str67) : new String("Unable to parse CEA-708 service block number from: "));
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                i16++;
                                                                                                                            } else {
                                                                                                                                i17 = -1;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    } else {
                                                                                                                        i17 = -1;
                                                                                                                    }
                                                                                                                    n0Var.C = i17;
                                                                                                                } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                                    n0Var.p = i14;
                                                                                                                    n0Var.q = i15;
                                                                                                                }
                                                                                                            }
                                                                                                            o0 o0Var2 = new o0(n0Var);
                                                                                                            if (sVarQ != null) {
                                                                                                                rVar = sVarQ;
                                                                                                            } else {
                                                                                                                rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                            }
                                                                                                            if (arrayList47.isEmpty()) {
                                                                                                                arrayList14 = arrayList42;
                                                                                                            } else {
                                                                                                                arrayList14 = arrayList47;
                                                                                                            }
                                                                                                            d dVar = new d(o0Var2, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                            iH = com.google.android.exoplayer2.util.m.h(o0Var2.f18089l);
                                                                                                            i19 = i32;
                                                                                                            if (i19 != -1) {
                                                                                                                if (iH != -1) {
                                                                                                                    if (i19 == iH) {
                                                                                                                        z4 = true;
                                                                                                                    } else {
                                                                                                                        z4 = false;
                                                                                                                    }
                                                                                                                    com.google.android.exoplayer2.util.c.i(z4);
                                                                                                                }
                                                                                                                iH = i19;
                                                                                                            }
                                                                                                            ArrayList arrayList54 = arrayList36;
                                                                                                            arrayList54.add(dVar);
                                                                                                            str7 = str65;
                                                                                                            arrayList36 = arrayList54;
                                                                                                            arrayList7 = arrayList13;
                                                                                                            j9 = j38;
                                                                                                            arrayList8 = arrayList31;
                                                                                                            str40 = str9;
                                                                                                        } else {
                                                                                                            arrayList11 = arrayList10;
                                                                                                        }
                                                                                                        str15 = str57;
                                                                                                        i9 = 0;
                                                                                                        i10 = 0;
                                                                                                        while (i9 < arrayList33.size()) {
                                                                                                            ArrayList arrayList55 = arrayList33;
                                                                                                            int i37 = i9;
                                                                                                            fVar3 = (f) arrayList55.get(i9);
                                                                                                            long j39 = j10;
                                                                                                            if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                                str20 = fVar3.b;
                                                                                                                if (str20 == null) {
                                                                                                                    i21 = 0;
                                                                                                                } else {
                                                                                                                    i21 = 2;
                                                                                                                }
                                                                                                                i10 |= i21;
                                                                                                            }
                                                                                                            i9 = i37 + 1;
                                                                                                            arrayList33 = arrayList55;
                                                                                                            j10 = j39;
                                                                                                        }
                                                                                                        long j310 = j10;
                                                                                                        arrayList12 = arrayList33;
                                                                                                        i11 = 0;
                                                                                                        iN = 0;
                                                                                                        while (i11 < arrayList12.size()) {
                                                                                                            fVar2 = (f) arrayList12.get(i11);
                                                                                                            int i38 = i11;
                                                                                                            if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                                iN |= n(fVar2.b);
                                                                                                            }
                                                                                                            i11 = i38 + 1;
                                                                                                        }
                                                                                                        int i39 = iN;
                                                                                                        i12 = 0;
                                                                                                        i13 = 0;
                                                                                                        while (i12 < arrayList32.size()) {
                                                                                                            ArrayList arrayList56 = arrayList32;
                                                                                                            int i310 = i12;
                                                                                                            fVar = (f) arrayList56.get(i12);
                                                                                                            i20 = i13;
                                                                                                            str18 = fVar.f18354a;
                                                                                                            ArrayList arrayList57 = arrayList12;
                                                                                                            str19 = fVar.b;
                                                                                                            if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                                iN2 = n(str19);
                                                                                                            } else {
                                                                                                                if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                                    i13 = i20;
                                                                                                                } else if (str19 == null) {
                                                                                                                    switch (str19.hashCode()) {
                                                                                                                        case 49:
                                                                                                                            if (str19.equals("1")) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 0;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 50:
                                                                                                                            if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 51:
                                                                                                                            if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 2;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 52:
                                                                                                                            if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 3;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 53:
                                                                                                                        default:
                                                                                                                            b2 = -1;
                                                                                                                            break;
                                                                                                                        case 54:
                                                                                                                            if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 4;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    switch (b2) {
                                                                                                                        case 0:
                                                                                                                            iN2 = 512;
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            iN2 = Barcode.FORMAT_PDF417;
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            iN2 = 4;
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            iN2 = 8;
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            iN2 = 1;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            iN2 = 0;
                                                                                                                            break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    iN2 = 0;
                                                                                                                }
                                                                                                                i12 = i310 + 1;
                                                                                                                arrayList32 = arrayList56;
                                                                                                                arrayList12 = arrayList57;
                                                                                                            }
                                                                                                            i13 = i20 | iN2;
                                                                                                            i12 = i310 + 1;
                                                                                                            arrayList32 = arrayList56;
                                                                                                            arrayList12 = arrayList57;
                                                                                                        }
                                                                                                        arrayList33 = arrayList12;
                                                                                                        arrayList13 = arrayList32;
                                                                                                        int iO2 = i39 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                        n0Var = new n0();
                                                                                                        n0Var.f18058a = attributeValue21;
                                                                                                        n0Var.f18066j = str14;
                                                                                                        n0Var.f18067k = strD;
                                                                                                        n0Var.f18064h = str15;
                                                                                                        n0Var.f18063g = i3;
                                                                                                        n0Var.f18060d = i10;
                                                                                                        n0Var.f18061e = iO2;
                                                                                                        String str68 = str59;
                                                                                                        n0Var.f18059c = str68;
                                                                                                        if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                            n0Var.p = i4;
                                                                                                            n0Var.q = i5;
                                                                                                            n0Var.r = fJ2;
                                                                                                        } else {
                                                                                                            i14 = i4;
                                                                                                            i15 = i5;
                                                                                                            if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                                n0Var.x = iC2;
                                                                                                                n0Var.y = i7;
                                                                                                            } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                                    i18 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i18 < arrayList13.size()) {
                                                                                                                            f fVar8 = (f) arrayList13.get(i18);
                                                                                                                            str17 = fVar8.f18354a;
                                                                                                                            String str69 = fVar8.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                            }
                                                                                                                            i18++;
                                                                                                                        } else {
                                                                                                                            i17 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                                    i16 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i16 < arrayList13.size()) {
                                                                                                                            f fVar9 = (f) arrayList13.get(i16);
                                                                                                                            str16 = fVar9.f18354a;
                                                                                                                            String str610 = fVar9.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                            }
                                                                                                                            i16++;
                                                                                                                        } else {
                                                                                                                            i17 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                                n0Var.C = i17;
                                                                                                            } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                                n0Var.p = i14;
                                                                                                                n0Var.q = i15;
                                                                                                            }
                                                                                                        }
                                                                                                        o0 o0Var3 = new o0(n0Var);
                                                                                                        if (sVarQ != null) {
                                                                                                            rVar = sVarQ;
                                                                                                        } else {
                                                                                                            rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                        }
                                                                                                        if (arrayList47.isEmpty()) {
                                                                                                            arrayList14 = arrayList47;
                                                                                                        } else {
                                                                                                            arrayList14 = arrayList42;
                                                                                                        }
                                                                                                        d dVar2 = new d(o0Var3, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                        iH = com.google.android.exoplayer2.util.m.h(o0Var3.f18089l);
                                                                                                        i19 = i32;
                                                                                                        if (i19 != -1) {
                                                                                                            if (iH != -1) {
                                                                                                                if (i19 == iH) {
                                                                                                                    z4 = true;
                                                                                                                } else {
                                                                                                                    z4 = false;
                                                                                                                }
                                                                                                                com.google.android.exoplayer2.util.c.i(z4);
                                                                                                            }
                                                                                                            iH = i19;
                                                                                                        }
                                                                                                        ArrayList arrayList58 = arrayList36;
                                                                                                        arrayList58.add(dVar2);
                                                                                                        str7 = str68;
                                                                                                        arrayList36 = arrayList58;
                                                                                                        arrayList7 = arrayList13;
                                                                                                        j9 = j310;
                                                                                                        arrayList8 = arrayList31;
                                                                                                        str40 = str9;
                                                                                                    }
                                                                                                    str14 = str56;
                                                                                                    if ("audio/eac3".equals(strD)) {
                                                                                                        i22 = 0;
                                                                                                        while (true) {
                                                                                                            str15 = "ec+3";
                                                                                                            if (i22 < arrayList10.size()) {
                                                                                                                f fVar10 = (f) arrayList10.get(i22);
                                                                                                                arrayList11 = arrayList10;
                                                                                                                str21 = fVar10.f18354a;
                                                                                                                String str611 = fVar10.b;
                                                                                                                i23 = i22;
                                                                                                                if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str21)) {
                                                                                                                    i22 = i23 + 1;
                                                                                                                    arrayList10 = arrayList11;
                                                                                                                } else {
                                                                                                                    i22 = i23 + 1;
                                                                                                                    arrayList10 = arrayList11;
                                                                                                                }
                                                                                                                strD = "audio/eac3-joc";
                                                                                                            } else {
                                                                                                                arrayList11 = arrayList10;
                                                                                                                strD = "audio/eac3";
                                                                                                            }
                                                                                                        }
                                                                                                        if (!"audio/eac3-joc".equals(strD)) {
                                                                                                        }
                                                                                                        i9 = 0;
                                                                                                        i10 = 0;
                                                                                                        while (i9 < arrayList33.size()) {
                                                                                                            ArrayList arrayList59 = arrayList33;
                                                                                                            int i311 = i9;
                                                                                                            fVar3 = (f) arrayList59.get(i9);
                                                                                                            long j311 = j10;
                                                                                                            if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                                str20 = fVar3.b;
                                                                                                                if (str20 == null) {
                                                                                                                    i21 = 0;
                                                                                                                } else {
                                                                                                                    i21 = 2;
                                                                                                                }
                                                                                                                i10 |= i21;
                                                                                                            }
                                                                                                            i9 = i311 + 1;
                                                                                                            arrayList33 = arrayList59;
                                                                                                            j10 = j311;
                                                                                                        }
                                                                                                        long j312 = j10;
                                                                                                        arrayList12 = arrayList33;
                                                                                                        i11 = 0;
                                                                                                        iN = 0;
                                                                                                        while (i11 < arrayList12.size()) {
                                                                                                            fVar2 = (f) arrayList12.get(i11);
                                                                                                            int i312 = i11;
                                                                                                            if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                                iN |= n(fVar2.b);
                                                                                                            }
                                                                                                            i11 = i312 + 1;
                                                                                                        }
                                                                                                        int i313 = iN;
                                                                                                        i12 = 0;
                                                                                                        i13 = 0;
                                                                                                        while (i12 < arrayList32.size()) {
                                                                                                            ArrayList arrayList510 = arrayList32;
                                                                                                            int i314 = i12;
                                                                                                            fVar = (f) arrayList510.get(i12);
                                                                                                            i20 = i13;
                                                                                                            str18 = fVar.f18354a;
                                                                                                            ArrayList arrayList511 = arrayList12;
                                                                                                            str19 = fVar.b;
                                                                                                            if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                                iN2 = n(str19);
                                                                                                            } else {
                                                                                                                if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                                    i13 = i20;
                                                                                                                } else if (str19 == null) {
                                                                                                                    switch (str19.hashCode()) {
                                                                                                                        case 49:
                                                                                                                            if (str19.equals("1")) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 0;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 50:
                                                                                                                            if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 1;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 51:
                                                                                                                            if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 2;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 52:
                                                                                                                            if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 3;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                        case 53:
                                                                                                                        default:
                                                                                                                            b2 = -1;
                                                                                                                            break;
                                                                                                                        case 54:
                                                                                                                            if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                                b2 = -1;
                                                                                                                            } else {
                                                                                                                                b2 = 4;
                                                                                                                            }
                                                                                                                            break;
                                                                                                                    }
                                                                                                                    switch (b2) {
                                                                                                                        case 0:
                                                                                                                            iN2 = 512;
                                                                                                                            break;
                                                                                                                        case 1:
                                                                                                                            iN2 = Barcode.FORMAT_PDF417;
                                                                                                                            break;
                                                                                                                        case 2:
                                                                                                                            iN2 = 4;
                                                                                                                            break;
                                                                                                                        case 3:
                                                                                                                            iN2 = 8;
                                                                                                                            break;
                                                                                                                        case 4:
                                                                                                                            iN2 = 1;
                                                                                                                            break;
                                                                                                                        default:
                                                                                                                            iN2 = 0;
                                                                                                                            break;
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    iN2 = 0;
                                                                                                                }
                                                                                                                i12 = i314 + 1;
                                                                                                                arrayList32 = arrayList510;
                                                                                                                arrayList12 = arrayList511;
                                                                                                            }
                                                                                                            i13 = i20 | iN2;
                                                                                                            i12 = i314 + 1;
                                                                                                            arrayList32 = arrayList510;
                                                                                                            arrayList12 = arrayList511;
                                                                                                        }
                                                                                                        arrayList33 = arrayList12;
                                                                                                        arrayList13 = arrayList32;
                                                                                                        int iO3 = i313 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                        n0Var = new n0();
                                                                                                        n0Var.f18058a = attributeValue21;
                                                                                                        n0Var.f18066j = str14;
                                                                                                        n0Var.f18067k = strD;
                                                                                                        n0Var.f18064h = str15;
                                                                                                        n0Var.f18063g = i3;
                                                                                                        n0Var.f18060d = i10;
                                                                                                        n0Var.f18061e = iO3;
                                                                                                        String str612 = str59;
                                                                                                        n0Var.f18059c = str612;
                                                                                                        if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                            n0Var.p = i4;
                                                                                                            n0Var.q = i5;
                                                                                                            n0Var.r = fJ2;
                                                                                                        } else {
                                                                                                            i14 = i4;
                                                                                                            i15 = i5;
                                                                                                            if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                                n0Var.x = iC2;
                                                                                                                n0Var.y = i7;
                                                                                                            } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                                if ("application/cea-608".equals(strD)) {
                                                                                                                    i18 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i18 < arrayList13.size()) {
                                                                                                                            f fVar11 = (f) arrayList13.get(i18);
                                                                                                                            str17 = fVar11.f18354a;
                                                                                                                            String str613 = fVar11.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                            }
                                                                                                                            i18++;
                                                                                                                        } else {
                                                                                                                            i17 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else if ("application/cea-708".equals(strD)) {
                                                                                                                    i16 = 0;
                                                                                                                    while (true) {
                                                                                                                        if (i16 < arrayList13.size()) {
                                                                                                                            f fVar12 = (f) arrayList13.get(i16);
                                                                                                                            str16 = fVar12.f18354a;
                                                                                                                            String str614 = fVar12.b;
                                                                                                                            if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                            }
                                                                                                                            i16++;
                                                                                                                        } else {
                                                                                                                            i17 = -1;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                                n0Var.C = i17;
                                                                                                            } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                                n0Var.p = i14;
                                                                                                                n0Var.q = i15;
                                                                                                            }
                                                                                                        }
                                                                                                        o0 o0Var4 = new o0(n0Var);
                                                                                                        if (sVarQ != null) {
                                                                                                            rVar = sVarQ;
                                                                                                        } else {
                                                                                                            rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                        }
                                                                                                        if (arrayList47.isEmpty()) {
                                                                                                            arrayList14 = arrayList47;
                                                                                                        } else {
                                                                                                            arrayList14 = arrayList42;
                                                                                                        }
                                                                                                        d dVar3 = new d(o0Var4, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                        iH = com.google.android.exoplayer2.util.m.h(o0Var4.f18089l);
                                                                                                        i19 = i32;
                                                                                                        if (i19 != -1) {
                                                                                                            if (iH != -1) {
                                                                                                                if (i19 == iH) {
                                                                                                                    z4 = true;
                                                                                                                } else {
                                                                                                                    z4 = false;
                                                                                                                }
                                                                                                                com.google.android.exoplayer2.util.c.i(z4);
                                                                                                            }
                                                                                                            iH = i19;
                                                                                                        }
                                                                                                        ArrayList arrayList512 = arrayList36;
                                                                                                        arrayList512.add(dVar3);
                                                                                                        str7 = str612;
                                                                                                        arrayList36 = arrayList512;
                                                                                                        arrayList7 = arrayList13;
                                                                                                        j9 = j312;
                                                                                                        arrayList8 = arrayList31;
                                                                                                        str40 = str9;
                                                                                                    } else {
                                                                                                        arrayList11 = arrayList10;
                                                                                                    }
                                                                                                    str15 = str57;
                                                                                                    i9 = 0;
                                                                                                    i10 = 0;
                                                                                                    while (i9 < arrayList33.size()) {
                                                                                                        ArrayList arrayList513 = arrayList33;
                                                                                                        int i315 = i9;
                                                                                                        fVar3 = (f) arrayList513.get(i9);
                                                                                                        long j313 = j10;
                                                                                                        if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                            str20 = fVar3.b;
                                                                                                            if (str20 == null) {
                                                                                                                i21 = 0;
                                                                                                            } else {
                                                                                                                i21 = 2;
                                                                                                            }
                                                                                                            i10 |= i21;
                                                                                                        }
                                                                                                        i9 = i315 + 1;
                                                                                                        arrayList33 = arrayList513;
                                                                                                        j10 = j313;
                                                                                                    }
                                                                                                    long j314 = j10;
                                                                                                    arrayList12 = arrayList33;
                                                                                                    i11 = 0;
                                                                                                    iN = 0;
                                                                                                    while (i11 < arrayList12.size()) {
                                                                                                        fVar2 = (f) arrayList12.get(i11);
                                                                                                        int i316 = i11;
                                                                                                        if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                            iN |= n(fVar2.b);
                                                                                                        }
                                                                                                        i11 = i316 + 1;
                                                                                                    }
                                                                                                    int i317 = iN;
                                                                                                    i12 = 0;
                                                                                                    i13 = 0;
                                                                                                    while (i12 < arrayList32.size()) {
                                                                                                        ArrayList arrayList514 = arrayList32;
                                                                                                        int i318 = i12;
                                                                                                        fVar = (f) arrayList514.get(i12);
                                                                                                        i20 = i13;
                                                                                                        str18 = fVar.f18354a;
                                                                                                        ArrayList arrayList515 = arrayList12;
                                                                                                        str19 = fVar.b;
                                                                                                        if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                            iN2 = n(str19);
                                                                                                        } else {
                                                                                                            if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                                i13 = i20;
                                                                                                            } else if (str19 == null) {
                                                                                                                switch (str19.hashCode()) {
                                                                                                                    case 49:
                                                                                                                        if (str19.equals("1")) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 0;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 50:
                                                                                                                        if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 1;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 51:
                                                                                                                        if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 52:
                                                                                                                        if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 53:
                                                                                                                    default:
                                                                                                                        b2 = -1;
                                                                                                                        break;
                                                                                                                    case 54:
                                                                                                                        if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 4;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                switch (b2) {
                                                                                                                    case 0:
                                                                                                                        iN2 = 512;
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        iN2 = Barcode.FORMAT_PDF417;
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        iN2 = 4;
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        iN2 = 8;
                                                                                                                        break;
                                                                                                                    case 4:
                                                                                                                        iN2 = 1;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        iN2 = 0;
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                iN2 = 0;
                                                                                                            }
                                                                                                            i12 = i318 + 1;
                                                                                                            arrayList32 = arrayList514;
                                                                                                            arrayList12 = arrayList515;
                                                                                                        }
                                                                                                        i13 = i20 | iN2;
                                                                                                        i12 = i318 + 1;
                                                                                                        arrayList32 = arrayList514;
                                                                                                        arrayList12 = arrayList515;
                                                                                                    }
                                                                                                    arrayList33 = arrayList12;
                                                                                                    arrayList13 = arrayList32;
                                                                                                    int iO4 = i317 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                    n0Var = new n0();
                                                                                                    n0Var.f18058a = attributeValue21;
                                                                                                    n0Var.f18066j = str14;
                                                                                                    n0Var.f18067k = strD;
                                                                                                    n0Var.f18064h = str15;
                                                                                                    n0Var.f18063g = i3;
                                                                                                    n0Var.f18060d = i10;
                                                                                                    n0Var.f18061e = iO4;
                                                                                                    String str615 = str59;
                                                                                                    n0Var.f18059c = str615;
                                                                                                    if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                        n0Var.p = i4;
                                                                                                        n0Var.q = i5;
                                                                                                        n0Var.r = fJ2;
                                                                                                    } else {
                                                                                                        i14 = i4;
                                                                                                        i15 = i5;
                                                                                                        if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                            n0Var.x = iC2;
                                                                                                            n0Var.y = i7;
                                                                                                        } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                                i18 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i18 < arrayList13.size()) {
                                                                                                                        f fVar13 = (f) arrayList13.get(i18);
                                                                                                                        str17 = fVar13.f18354a;
                                                                                                                        String str616 = fVar13.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                        }
                                                                                                                        i18++;
                                                                                                                    } else {
                                                                                                                        i17 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                                i16 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i16 < arrayList13.size()) {
                                                                                                                        f fVar14 = (f) arrayList13.get(i16);
                                                                                                                        str16 = fVar14.f18354a;
                                                                                                                        String str617 = fVar14.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                        }
                                                                                                                        i16++;
                                                                                                                    } else {
                                                                                                                        i17 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i17 = -1;
                                                                                                            }
                                                                                                            n0Var.C = i17;
                                                                                                        } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                            n0Var.p = i14;
                                                                                                            n0Var.q = i15;
                                                                                                        }
                                                                                                    }
                                                                                                    o0 o0Var5 = new o0(n0Var);
                                                                                                    if (sVarQ != null) {
                                                                                                        rVar = sVarQ;
                                                                                                    } else {
                                                                                                        rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                    }
                                                                                                    if (arrayList47.isEmpty()) {
                                                                                                        arrayList14 = arrayList47;
                                                                                                    } else {
                                                                                                        arrayList14 = arrayList42;
                                                                                                    }
                                                                                                    d dVar4 = new d(o0Var5, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                    iH = com.google.android.exoplayer2.util.m.h(o0Var5.f18089l);
                                                                                                    i19 = i32;
                                                                                                    if (i19 != -1) {
                                                                                                        if (iH != -1) {
                                                                                                            if (i19 == iH) {
                                                                                                                z4 = true;
                                                                                                            } else {
                                                                                                                z4 = false;
                                                                                                            }
                                                                                                            com.google.android.exoplayer2.util.c.i(z4);
                                                                                                        }
                                                                                                        iH = i19;
                                                                                                    }
                                                                                                    ArrayList arrayList516 = arrayList36;
                                                                                                    arrayList516.add(dVar4);
                                                                                                    str7 = str615;
                                                                                                    arrayList36 = arrayList516;
                                                                                                    arrayList7 = arrayList13;
                                                                                                    j9 = j314;
                                                                                                    arrayList8 = arrayList31;
                                                                                                    str40 = str9;
                                                                                                } else {
                                                                                                    long j40 = j10;
                                                                                                    arrayList46 = arrayList10;
                                                                                                    arrayList43 = arrayList43;
                                                                                                    str59 = str59;
                                                                                                    iC2 = iC2;
                                                                                                    str51 = str51;
                                                                                                    i32 = i32;
                                                                                                    jD4 = j11;
                                                                                                    str54 = str10;
                                                                                                    str49 = str11;
                                                                                                    arrayList42 = arrayList42;
                                                                                                    str48 = str48;
                                                                                                    str37 = str37;
                                                                                                    arrayList35 = arrayList6;
                                                                                                    arrayList37 = arrayList37;
                                                                                                    str42 = str42;
                                                                                                    j30 = j12;
                                                                                                    str60 = str13;
                                                                                                    arrayList45 = arrayList9;
                                                                                                    arrayList24 = arrayList24;
                                                                                                    arrayList25 = arrayList25;
                                                                                                    arrayList30 = arrayList30;
                                                                                                    arrayList31 = arrayList31;
                                                                                                    i31 = i7;
                                                                                                    str38 = str38;
                                                                                                    str40 = str9;
                                                                                                    str39 = str6;
                                                                                                    str52 = str12;
                                                                                                    arrayList29 = arrayList22;
                                                                                                    arrayList5 = arrayList5;
                                                                                                    i3 = i3;
                                                                                                    sVarP = sVarQ;
                                                                                                    str24 = str24;
                                                                                                    str36 = str36;
                                                                                                    str35 = str35;
                                                                                                    arrayList47 = arrayList47;
                                                                                                    arrayList21 = arrayList3;
                                                                                                    j24 = j24;
                                                                                                    jI7 = j40;
                                                                                                    str43 = str43;
                                                                                                    str56 = str56;
                                                                                                    j26 = j7;
                                                                                                    arrayList36 = arrayList36;
                                                                                                    str46 = str46;
                                                                                                    str44 = str44;
                                                                                                    arrayList28 = arrayList2;
                                                                                                    j25 = j3;
                                                                                                    arrayList32 = arrayList32;
                                                                                                    z2 = z2;
                                                                                                    str3 = str3;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        str6 = str39;
                                                                                        str9 = str40;
                                                                                        str12 = str52;
                                                                                        sVarQ = sVarP;
                                                                                        arrayList10 = arrayList46;
                                                                                        i7 = i6;
                                                                                        j12 = j30;
                                                                                        z2 = z2;
                                                                                        str51 = str51;
                                                                                        str13 = str60;
                                                                                        iC2 = iC2;
                                                                                        j11 = jD4;
                                                                                        j10 = jI7;
                                                                                        arrayList3 = arrayList21;
                                                                                        str11 = str49;
                                                                                        str35 = str35;
                                                                                        j7 = j26;
                                                                                        arrayList9 = arrayList45;
                                                                                        str10 = str54;
                                                                                        ArrayList arrayList60 = arrayList29;
                                                                                        arrayList6 = arrayList35;
                                                                                        arrayList43 = arrayList43;
                                                                                        j3 = j25;
                                                                                        arrayList2 = arrayList28;
                                                                                        arrayList22 = arrayList60;
                                                                                        if (com.google.android.exoplayer2.util.c.p(xmlPullParser, str51)) {
                                                                                            if (com.google.android.exoplayer2.util.m.j(str56)) {
                                                                                                strD = com.google.android.exoplayer2.util.m.a(str57);
                                                                                            } else {
                                                                                                if (com.google.android.exoplayer2.util.m.l(str56)) {
                                                                                                    strD = com.google.android.exoplayer2.util.m.i(str57);
                                                                                                } else if (com.google.android.exoplayer2.util.m.k(str56)) {
                                                                                                    str14 = str56;
                                                                                                    if ("application/x-rawcc".equals(str14)) {
                                                                                                        strD = str14;
                                                                                                    } else if (str57 == null) {
                                                                                                        strD = null;
                                                                                                    } else {
                                                                                                        strArrL = x.L(str57);
                                                                                                        length = strArrL.length;
                                                                                                        i8 = 0;
                                                                                                        while (true) {
                                                                                                            if (i8 >= length) {
                                                                                                                strD = null;
                                                                                                            } else {
                                                                                                                strD2 = com.google.android.exoplayer2.util.m.d(strArrL[i8]);
                                                                                                                if (strD2 == null) {
                                                                                                                }
                                                                                                                i8++;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    str14 = str56;
                                                                                                    if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(str14))) {
                                                                                                        strD = str14;
                                                                                                    } else if ("application/mp4".equals(str14)) {
                                                                                                        strD = com.google.android.exoplayer2.util.m.d(str57);
                                                                                                        if ("text/vtt".equals(strD)) {
                                                                                                            strD = "application/x-mp4-vtt";
                                                                                                        }
                                                                                                    } else {
                                                                                                        strD = null;
                                                                                                    }
                                                                                                }
                                                                                                if ("audio/eac3".equals(strD)) {
                                                                                                    i22 = 0;
                                                                                                    while (true) {
                                                                                                        str15 = "ec+3";
                                                                                                        if (i22 < arrayList10.size()) {
                                                                                                            f fVar15 = (f) arrayList10.get(i22);
                                                                                                            arrayList11 = arrayList10;
                                                                                                            str21 = fVar15.f18354a;
                                                                                                            String str618 = fVar15.b;
                                                                                                            i23 = i22;
                                                                                                            if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str21)) {
                                                                                                                i22 = i23 + 1;
                                                                                                                arrayList10 = arrayList11;
                                                                                                            } else {
                                                                                                                i22 = i23 + 1;
                                                                                                                arrayList10 = arrayList11;
                                                                                                            }
                                                                                                            strD = "audio/eac3-joc";
                                                                                                        } else {
                                                                                                            arrayList11 = arrayList10;
                                                                                                            strD = "audio/eac3";
                                                                                                        }
                                                                                                    }
                                                                                                    if (!"audio/eac3-joc".equals(strD)) {
                                                                                                    }
                                                                                                    i9 = 0;
                                                                                                    i10 = 0;
                                                                                                    while (i9 < arrayList33.size()) {
                                                                                                        ArrayList arrayList517 = arrayList33;
                                                                                                        int i319 = i9;
                                                                                                        fVar3 = (f) arrayList517.get(i9);
                                                                                                        long j315 = j10;
                                                                                                        if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                            str20 = fVar3.b;
                                                                                                            if (str20 == null) {
                                                                                                                i21 = 0;
                                                                                                            } else {
                                                                                                                i21 = 2;
                                                                                                            }
                                                                                                            i10 |= i21;
                                                                                                        }
                                                                                                        i9 = i319 + 1;
                                                                                                        arrayList33 = arrayList517;
                                                                                                        j10 = j315;
                                                                                                    }
                                                                                                    long j316 = j10;
                                                                                                    arrayList12 = arrayList33;
                                                                                                    i11 = 0;
                                                                                                    iN = 0;
                                                                                                    while (i11 < arrayList12.size()) {
                                                                                                        fVar2 = (f) arrayList12.get(i11);
                                                                                                        int i3110 = i11;
                                                                                                        if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                            iN |= n(fVar2.b);
                                                                                                        }
                                                                                                        i11 = i3110 + 1;
                                                                                                    }
                                                                                                    int i3111 = iN;
                                                                                                    i12 = 0;
                                                                                                    i13 = 0;
                                                                                                    while (i12 < arrayList32.size()) {
                                                                                                        ArrayList arrayList518 = arrayList32;
                                                                                                        int i3112 = i12;
                                                                                                        fVar = (f) arrayList518.get(i12);
                                                                                                        i20 = i13;
                                                                                                        str18 = fVar.f18354a;
                                                                                                        ArrayList arrayList519 = arrayList12;
                                                                                                        str19 = fVar.b;
                                                                                                        if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                            iN2 = n(str19);
                                                                                                        } else {
                                                                                                            if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                                i13 = i20;
                                                                                                            } else if (str19 == null) {
                                                                                                                switch (str19.hashCode()) {
                                                                                                                    case 49:
                                                                                                                        if (str19.equals("1")) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 0;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 50:
                                                                                                                        if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 1;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 51:
                                                                                                                        if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 2;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 52:
                                                                                                                        if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 3;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                    case 53:
                                                                                                                    default:
                                                                                                                        b2 = -1;
                                                                                                                        break;
                                                                                                                    case 54:
                                                                                                                        if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                            b2 = -1;
                                                                                                                        } else {
                                                                                                                            b2 = 4;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                switch (b2) {
                                                                                                                    case 0:
                                                                                                                        iN2 = 512;
                                                                                                                        break;
                                                                                                                    case 1:
                                                                                                                        iN2 = Barcode.FORMAT_PDF417;
                                                                                                                        break;
                                                                                                                    case 2:
                                                                                                                        iN2 = 4;
                                                                                                                        break;
                                                                                                                    case 3:
                                                                                                                        iN2 = 8;
                                                                                                                        break;
                                                                                                                    case 4:
                                                                                                                        iN2 = 1;
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        iN2 = 0;
                                                                                                                        break;
                                                                                                                }
                                                                                                            } else {
                                                                                                                iN2 = 0;
                                                                                                            }
                                                                                                            i12 = i3112 + 1;
                                                                                                            arrayList32 = arrayList518;
                                                                                                            arrayList12 = arrayList519;
                                                                                                        }
                                                                                                        i13 = i20 | iN2;
                                                                                                        i12 = i3112 + 1;
                                                                                                        arrayList32 = arrayList518;
                                                                                                        arrayList12 = arrayList519;
                                                                                                    }
                                                                                                    arrayList33 = arrayList12;
                                                                                                    arrayList13 = arrayList32;
                                                                                                    int iO5 = i3111 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                    n0Var = new n0();
                                                                                                    n0Var.f18058a = attributeValue21;
                                                                                                    n0Var.f18066j = str14;
                                                                                                    n0Var.f18067k = strD;
                                                                                                    n0Var.f18064h = str15;
                                                                                                    n0Var.f18063g = i3;
                                                                                                    n0Var.f18060d = i10;
                                                                                                    n0Var.f18061e = iO5;
                                                                                                    String str619 = str59;
                                                                                                    n0Var.f18059c = str619;
                                                                                                    if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                        n0Var.p = i4;
                                                                                                        n0Var.q = i5;
                                                                                                        n0Var.r = fJ2;
                                                                                                    } else {
                                                                                                        i14 = i4;
                                                                                                        i15 = i5;
                                                                                                        if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                            n0Var.x = iC2;
                                                                                                            n0Var.y = i7;
                                                                                                        } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                            if ("application/cea-608".equals(strD)) {
                                                                                                                i18 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i18 < arrayList13.size()) {
                                                                                                                        f fVar16 = (f) arrayList13.get(i18);
                                                                                                                        str17 = fVar16.f18354a;
                                                                                                                        String str6110 = fVar16.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                        }
                                                                                                                        i18++;
                                                                                                                    } else {
                                                                                                                        i17 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else if ("application/cea-708".equals(strD)) {
                                                                                                                i16 = 0;
                                                                                                                while (true) {
                                                                                                                    if (i16 < arrayList13.size()) {
                                                                                                                        f fVar17 = (f) arrayList13.get(i16);
                                                                                                                        str16 = fVar17.f18354a;
                                                                                                                        String str6111 = fVar17.b;
                                                                                                                        if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                        }
                                                                                                                        i16++;
                                                                                                                    } else {
                                                                                                                        i17 = -1;
                                                                                                                    }
                                                                                                                }
                                                                                                            } else {
                                                                                                                i17 = -1;
                                                                                                            }
                                                                                                            n0Var.C = i17;
                                                                                                        } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                            n0Var.p = i14;
                                                                                                            n0Var.q = i15;
                                                                                                        }
                                                                                                    }
                                                                                                    o0 o0Var6 = new o0(n0Var);
                                                                                                    if (sVarQ != null) {
                                                                                                        rVar = sVarQ;
                                                                                                    } else {
                                                                                                        rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                    }
                                                                                                    if (arrayList47.isEmpty()) {
                                                                                                        arrayList14 = arrayList47;
                                                                                                    } else {
                                                                                                        arrayList14 = arrayList42;
                                                                                                    }
                                                                                                    d dVar5 = new d(o0Var6, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                    iH = com.google.android.exoplayer2.util.m.h(o0Var6.f18089l);
                                                                                                    i19 = i32;
                                                                                                    if (i19 != -1) {
                                                                                                        if (iH != -1) {
                                                                                                            if (i19 == iH) {
                                                                                                                z4 = true;
                                                                                                            } else {
                                                                                                                z4 = false;
                                                                                                            }
                                                                                                            com.google.android.exoplayer2.util.c.i(z4);
                                                                                                        }
                                                                                                        iH = i19;
                                                                                                    }
                                                                                                    ArrayList arrayList5110 = arrayList36;
                                                                                                    arrayList5110.add(dVar5);
                                                                                                    str7 = str619;
                                                                                                    arrayList36 = arrayList5110;
                                                                                                    arrayList7 = arrayList13;
                                                                                                    j9 = j316;
                                                                                                    arrayList8 = arrayList31;
                                                                                                    str40 = str9;
                                                                                                } else {
                                                                                                    arrayList11 = arrayList10;
                                                                                                }
                                                                                                str15 = str57;
                                                                                                i9 = 0;
                                                                                                i10 = 0;
                                                                                                while (i9 < arrayList33.size()) {
                                                                                                    ArrayList arrayList5111 = arrayList33;
                                                                                                    int i3113 = i9;
                                                                                                    fVar3 = (f) arrayList5111.get(i9);
                                                                                                    long j317 = j10;
                                                                                                    if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                        str20 = fVar3.b;
                                                                                                        if (str20 == null) {
                                                                                                            i21 = 0;
                                                                                                        } else {
                                                                                                            i21 = 2;
                                                                                                        }
                                                                                                        i10 |= i21;
                                                                                                    }
                                                                                                    i9 = i3113 + 1;
                                                                                                    arrayList33 = arrayList5111;
                                                                                                    j10 = j317;
                                                                                                }
                                                                                                long j318 = j10;
                                                                                                arrayList12 = arrayList33;
                                                                                                i11 = 0;
                                                                                                iN = 0;
                                                                                                while (i11 < arrayList12.size()) {
                                                                                                    fVar2 = (f) arrayList12.get(i11);
                                                                                                    int i3114 = i11;
                                                                                                    if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                        iN |= n(fVar2.b);
                                                                                                    }
                                                                                                    i11 = i3114 + 1;
                                                                                                }
                                                                                                int i3115 = iN;
                                                                                                i12 = 0;
                                                                                                i13 = 0;
                                                                                                while (i12 < arrayList32.size()) {
                                                                                                    ArrayList arrayList5112 = arrayList32;
                                                                                                    int i3116 = i12;
                                                                                                    fVar = (f) arrayList5112.get(i12);
                                                                                                    i20 = i13;
                                                                                                    str18 = fVar.f18354a;
                                                                                                    ArrayList arrayList5113 = arrayList12;
                                                                                                    str19 = fVar.b;
                                                                                                    if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                        iN2 = n(str19);
                                                                                                    } else {
                                                                                                        if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                            i13 = i20;
                                                                                                        } else if (str19 == null) {
                                                                                                            switch (str19.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str19.equals("1")) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 0;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 50:
                                                                                                                    if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    b2 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 4;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (b2) {
                                                                                                                case 0:
                                                                                                                    iN2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iN2 = Barcode.FORMAT_PDF417;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iN2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iN2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iN2 = 1;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iN2 = 0;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iN2 = 0;
                                                                                                        }
                                                                                                        i12 = i3116 + 1;
                                                                                                        arrayList32 = arrayList5112;
                                                                                                        arrayList12 = arrayList5113;
                                                                                                    }
                                                                                                    i13 = i20 | iN2;
                                                                                                    i12 = i3116 + 1;
                                                                                                    arrayList32 = arrayList5112;
                                                                                                    arrayList12 = arrayList5113;
                                                                                                }
                                                                                                arrayList33 = arrayList12;
                                                                                                arrayList13 = arrayList32;
                                                                                                int iO6 = i3115 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                n0Var = new n0();
                                                                                                n0Var.f18058a = attributeValue21;
                                                                                                n0Var.f18066j = str14;
                                                                                                n0Var.f18067k = strD;
                                                                                                n0Var.f18064h = str15;
                                                                                                n0Var.f18063g = i3;
                                                                                                n0Var.f18060d = i10;
                                                                                                n0Var.f18061e = iO6;
                                                                                                String str6112 = str59;
                                                                                                n0Var.f18059c = str6112;
                                                                                                if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                    n0Var.p = i4;
                                                                                                    n0Var.q = i5;
                                                                                                    n0Var.r = fJ2;
                                                                                                } else {
                                                                                                    i14 = i4;
                                                                                                    i15 = i5;
                                                                                                    if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                        n0Var.x = iC2;
                                                                                                        n0Var.y = i7;
                                                                                                    } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                                            i18 = 0;
                                                                                                            while (true) {
                                                                                                                if (i18 < arrayList13.size()) {
                                                                                                                    f fVar18 = (f) arrayList13.get(i18);
                                                                                                                    str17 = fVar18.f18354a;
                                                                                                                    String str6113 = fVar18.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                    }
                                                                                                                    i18++;
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                                            i16 = 0;
                                                                                                            while (true) {
                                                                                                                if (i16 < arrayList13.size()) {
                                                                                                                    f fVar19 = (f) arrayList13.get(i16);
                                                                                                                    str16 = fVar19.f18354a;
                                                                                                                    String str6114 = fVar19.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                    }
                                                                                                                    i16++;
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            i17 = -1;
                                                                                                        }
                                                                                                        n0Var.C = i17;
                                                                                                    } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                        n0Var.p = i14;
                                                                                                        n0Var.q = i15;
                                                                                                    }
                                                                                                }
                                                                                                o0 o0Var7 = new o0(n0Var);
                                                                                                if (sVarQ != null) {
                                                                                                    rVar = sVarQ;
                                                                                                } else {
                                                                                                    rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                }
                                                                                                if (arrayList47.isEmpty()) {
                                                                                                    arrayList14 = arrayList47;
                                                                                                } else {
                                                                                                    arrayList14 = arrayList42;
                                                                                                }
                                                                                                d dVar6 = new d(o0Var7, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                iH = com.google.android.exoplayer2.util.m.h(o0Var7.f18089l);
                                                                                                i19 = i32;
                                                                                                if (i19 != -1) {
                                                                                                    if (iH != -1) {
                                                                                                        if (i19 == iH) {
                                                                                                            z4 = true;
                                                                                                        } else {
                                                                                                            z4 = false;
                                                                                                        }
                                                                                                        com.google.android.exoplayer2.util.c.i(z4);
                                                                                                    }
                                                                                                    iH = i19;
                                                                                                }
                                                                                                ArrayList arrayList5114 = arrayList36;
                                                                                                arrayList5114.add(dVar6);
                                                                                                str7 = str6112;
                                                                                                arrayList36 = arrayList5114;
                                                                                                arrayList7 = arrayList13;
                                                                                                j9 = j318;
                                                                                                arrayList8 = arrayList31;
                                                                                                str40 = str9;
                                                                                            }
                                                                                            str14 = str56;
                                                                                            if ("audio/eac3".equals(strD)) {
                                                                                                i22 = 0;
                                                                                                while (true) {
                                                                                                    str15 = "ec+3";
                                                                                                    if (i22 < arrayList10.size()) {
                                                                                                        f fVar110 = (f) arrayList10.get(i22);
                                                                                                        arrayList11 = arrayList10;
                                                                                                        str21 = fVar110.f18354a;
                                                                                                        String str6115 = fVar110.b;
                                                                                                        i23 = i22;
                                                                                                        if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(str21)) {
                                                                                                            i22 = i23 + 1;
                                                                                                            arrayList10 = arrayList11;
                                                                                                        } else {
                                                                                                            i22 = i23 + 1;
                                                                                                            arrayList10 = arrayList11;
                                                                                                        }
                                                                                                        strD = "audio/eac3-joc";
                                                                                                    } else {
                                                                                                        arrayList11 = arrayList10;
                                                                                                        strD = "audio/eac3";
                                                                                                    }
                                                                                                }
                                                                                                if (!"audio/eac3-joc".equals(strD)) {
                                                                                                }
                                                                                                i9 = 0;
                                                                                                i10 = 0;
                                                                                                while (i9 < arrayList33.size()) {
                                                                                                    ArrayList arrayList5115 = arrayList33;
                                                                                                    int i3117 = i9;
                                                                                                    fVar3 = (f) arrayList5115.get(i9);
                                                                                                    long j319 = j10;
                                                                                                    if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                        str20 = fVar3.b;
                                                                                                        if (str20 == null) {
                                                                                                            i21 = 0;
                                                                                                        } else {
                                                                                                            i21 = 2;
                                                                                                        }
                                                                                                        i10 |= i21;
                                                                                                    }
                                                                                                    i9 = i3117 + 1;
                                                                                                    arrayList33 = arrayList5115;
                                                                                                    j10 = j319;
                                                                                                }
                                                                                                long j3110 = j10;
                                                                                                arrayList12 = arrayList33;
                                                                                                i11 = 0;
                                                                                                iN = 0;
                                                                                                while (i11 < arrayList12.size()) {
                                                                                                    fVar2 = (f) arrayList12.get(i11);
                                                                                                    int i3118 = i11;
                                                                                                    if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                        iN |= n(fVar2.b);
                                                                                                    }
                                                                                                    i11 = i3118 + 1;
                                                                                                }
                                                                                                int i3119 = iN;
                                                                                                i12 = 0;
                                                                                                i13 = 0;
                                                                                                while (i12 < arrayList32.size()) {
                                                                                                    ArrayList arrayList5116 = arrayList32;
                                                                                                    int i31110 = i12;
                                                                                                    fVar = (f) arrayList5116.get(i12);
                                                                                                    i20 = i13;
                                                                                                    str18 = fVar.f18354a;
                                                                                                    ArrayList arrayList5117 = arrayList12;
                                                                                                    str19 = fVar.b;
                                                                                                    if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                        iN2 = n(str19);
                                                                                                    } else {
                                                                                                        if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                            i13 = i20;
                                                                                                        } else if (str19 == null) {
                                                                                                            switch (str19.hashCode()) {
                                                                                                                case 49:
                                                                                                                    if (str19.equals("1")) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 0;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 50:
                                                                                                                    if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 1;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 51:
                                                                                                                    if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 2;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 52:
                                                                                                                    if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 3;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                case 53:
                                                                                                                default:
                                                                                                                    b2 = -1;
                                                                                                                    break;
                                                                                                                case 54:
                                                                                                                    if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                        b2 = -1;
                                                                                                                    } else {
                                                                                                                        b2 = 4;
                                                                                                                    }
                                                                                                                    break;
                                                                                                            }
                                                                                                            switch (b2) {
                                                                                                                case 0:
                                                                                                                    iN2 = 512;
                                                                                                                    break;
                                                                                                                case 1:
                                                                                                                    iN2 = Barcode.FORMAT_PDF417;
                                                                                                                    break;
                                                                                                                case 2:
                                                                                                                    iN2 = 4;
                                                                                                                    break;
                                                                                                                case 3:
                                                                                                                    iN2 = 8;
                                                                                                                    break;
                                                                                                                case 4:
                                                                                                                    iN2 = 1;
                                                                                                                    break;
                                                                                                                default:
                                                                                                                    iN2 = 0;
                                                                                                                    break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            iN2 = 0;
                                                                                                        }
                                                                                                        i12 = i31110 + 1;
                                                                                                        arrayList32 = arrayList5116;
                                                                                                        arrayList12 = arrayList5117;
                                                                                                    }
                                                                                                    i13 = i20 | iN2;
                                                                                                    i12 = i31110 + 1;
                                                                                                    arrayList32 = arrayList5116;
                                                                                                    arrayList12 = arrayList5117;
                                                                                                }
                                                                                                arrayList33 = arrayList12;
                                                                                                arrayList13 = arrayList32;
                                                                                                int iO7 = i3119 | i13 | o(arrayList9) | o(arrayList11);
                                                                                                n0Var = new n0();
                                                                                                n0Var.f18058a = attributeValue21;
                                                                                                n0Var.f18066j = str14;
                                                                                                n0Var.f18067k = strD;
                                                                                                n0Var.f18064h = str15;
                                                                                                n0Var.f18063g = i3;
                                                                                                n0Var.f18060d = i10;
                                                                                                n0Var.f18061e = iO7;
                                                                                                String str6116 = str59;
                                                                                                n0Var.f18059c = str6116;
                                                                                                if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                    n0Var.p = i4;
                                                                                                    n0Var.q = i5;
                                                                                                    n0Var.r = fJ2;
                                                                                                } else {
                                                                                                    i14 = i4;
                                                                                                    i15 = i5;
                                                                                                    if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                        n0Var.x = iC2;
                                                                                                        n0Var.y = i7;
                                                                                                    } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                        if ("application/cea-608".equals(strD)) {
                                                                                                            i18 = 0;
                                                                                                            while (true) {
                                                                                                                if (i18 < arrayList13.size()) {
                                                                                                                    f fVar111 = (f) arrayList13.get(i18);
                                                                                                                    str17 = fVar111.f18354a;
                                                                                                                    String str6117 = fVar111.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                    }
                                                                                                                    i18++;
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else if ("application/cea-708".equals(strD)) {
                                                                                                            i16 = 0;
                                                                                                            while (true) {
                                                                                                                if (i16 < arrayList13.size()) {
                                                                                                                    f fVar112 = (f) arrayList13.get(i16);
                                                                                                                    str16 = fVar112.f18354a;
                                                                                                                    String str6118 = fVar112.b;
                                                                                                                    if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                    }
                                                                                                                    i16++;
                                                                                                                } else {
                                                                                                                    i17 = -1;
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            i17 = -1;
                                                                                                        }
                                                                                                        n0Var.C = i17;
                                                                                                    } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                        n0Var.p = i14;
                                                                                                        n0Var.q = i15;
                                                                                                    }
                                                                                                }
                                                                                                o0 o0Var8 = new o0(n0Var);
                                                                                                if (sVarQ != null) {
                                                                                                    rVar = sVarQ;
                                                                                                } else {
                                                                                                    rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                                }
                                                                                                if (arrayList47.isEmpty()) {
                                                                                                    arrayList14 = arrayList47;
                                                                                                } else {
                                                                                                    arrayList14 = arrayList42;
                                                                                                }
                                                                                                d dVar7 = new d(o0Var8, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                                iH = com.google.android.exoplayer2.util.m.h(o0Var8.f18089l);
                                                                                                i19 = i32;
                                                                                                if (i19 != -1) {
                                                                                                    if (iH != -1) {
                                                                                                        if (i19 == iH) {
                                                                                                            z4 = true;
                                                                                                        } else {
                                                                                                            z4 = false;
                                                                                                        }
                                                                                                        com.google.android.exoplayer2.util.c.i(z4);
                                                                                                    }
                                                                                                    iH = i19;
                                                                                                }
                                                                                                ArrayList arrayList5118 = arrayList36;
                                                                                                arrayList5118.add(dVar7);
                                                                                                str7 = str6116;
                                                                                                arrayList36 = arrayList5118;
                                                                                                arrayList7 = arrayList13;
                                                                                                j9 = j3110;
                                                                                                arrayList8 = arrayList31;
                                                                                                str40 = str9;
                                                                                            } else {
                                                                                                arrayList11 = arrayList10;
                                                                                            }
                                                                                            str15 = str57;
                                                                                            i9 = 0;
                                                                                            i10 = 0;
                                                                                            while (i9 < arrayList33.size()) {
                                                                                                ArrayList arrayList5119 = arrayList33;
                                                                                                int i31111 = i9;
                                                                                                fVar3 = (f) arrayList5119.get(i9);
                                                                                                long j3111 = j10;
                                                                                                if (!com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar3.f18354a)) {
                                                                                                    str20 = fVar3.b;
                                                                                                    if (str20 == null) {
                                                                                                        i21 = 0;
                                                                                                    } else {
                                                                                                        i21 = 2;
                                                                                                    }
                                                                                                    i10 |= i21;
                                                                                                }
                                                                                                i9 = i31111 + 1;
                                                                                                arrayList33 = arrayList5119;
                                                                                                j10 = j3111;
                                                                                            }
                                                                                            long j3112 = j10;
                                                                                            arrayList12 = arrayList33;
                                                                                            i11 = 0;
                                                                                            iN = 0;
                                                                                            while (i11 < arrayList12.size()) {
                                                                                                fVar2 = (f) arrayList12.get(i11);
                                                                                                int i31112 = i11;
                                                                                                if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", fVar2.f18354a)) {
                                                                                                    iN |= n(fVar2.b);
                                                                                                }
                                                                                                i11 = i31112 + 1;
                                                                                            }
                                                                                            int i31113 = iN;
                                                                                            i12 = 0;
                                                                                            i13 = 0;
                                                                                            while (i12 < arrayList32.size()) {
                                                                                                ArrayList arrayList51110 = arrayList32;
                                                                                                int i31114 = i12;
                                                                                                fVar = (f) arrayList51110.get(i12);
                                                                                                i20 = i13;
                                                                                                str18 = fVar.f18354a;
                                                                                                ArrayList arrayList51111 = arrayList12;
                                                                                                str19 = fVar.b;
                                                                                                if (com.google.common.base.n.c("urn:mpeg:dash:role:2011", str18)) {
                                                                                                    iN2 = n(str19);
                                                                                                } else {
                                                                                                    if (com.google.common.base.n.c("urn:tva:metadata:cs:AudioPurposeCS:2007", fVar.f18354a)) {
                                                                                                        i13 = i20;
                                                                                                    } else if (str19 == null) {
                                                                                                        switch (str19.hashCode()) {
                                                                                                            case 49:
                                                                                                                if (str19.equals("1")) {
                                                                                                                    b2 = -1;
                                                                                                                } else {
                                                                                                                    b2 = 0;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 50:
                                                                                                                if (str19.equals(APIConstants.AUTH_OUTSIDE_PAYU)) {
                                                                                                                    b2 = -1;
                                                                                                                } else {
                                                                                                                    b2 = 1;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 51:
                                                                                                                if (str19.equals(LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT)) {
                                                                                                                    b2 = -1;
                                                                                                                } else {
                                                                                                                    b2 = 2;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 52:
                                                                                                                if (str19.equals(APIConstants.TXN_S2S_FLOW_VALUE)) {
                                                                                                                    b2 = -1;
                                                                                                                } else {
                                                                                                                    b2 = 3;
                                                                                                                }
                                                                                                                break;
                                                                                                            case 53:
                                                                                                            default:
                                                                                                                b2 = -1;
                                                                                                                break;
                                                                                                            case 54:
                                                                                                                if (str19.equals(CLConstants.CREDTYPE_DEBIT_DLENGTH)) {
                                                                                                                    b2 = -1;
                                                                                                                } else {
                                                                                                                    b2 = 4;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        switch (b2) {
                                                                                                            case 0:
                                                                                                                iN2 = 512;
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                iN2 = Barcode.FORMAT_PDF417;
                                                                                                                break;
                                                                                                            case 2:
                                                                                                                iN2 = 4;
                                                                                                                break;
                                                                                                            case 3:
                                                                                                                iN2 = 8;
                                                                                                                break;
                                                                                                            case 4:
                                                                                                                iN2 = 1;
                                                                                                                break;
                                                                                                            default:
                                                                                                                iN2 = 0;
                                                                                                                break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        iN2 = 0;
                                                                                                    }
                                                                                                    i12 = i31114 + 1;
                                                                                                    arrayList32 = arrayList51110;
                                                                                                    arrayList12 = arrayList51111;
                                                                                                }
                                                                                                i13 = i20 | iN2;
                                                                                                i12 = i31114 + 1;
                                                                                                arrayList32 = arrayList51110;
                                                                                                arrayList12 = arrayList51111;
                                                                                            }
                                                                                            arrayList33 = arrayList12;
                                                                                            arrayList13 = arrayList32;
                                                                                            int iO8 = i31113 | i13 | o(arrayList9) | o(arrayList11);
                                                                                            n0Var = new n0();
                                                                                            n0Var.f18058a = attributeValue21;
                                                                                            n0Var.f18066j = str14;
                                                                                            n0Var.f18067k = strD;
                                                                                            n0Var.f18064h = str15;
                                                                                            n0Var.f18063g = i3;
                                                                                            n0Var.f18060d = i10;
                                                                                            n0Var.f18061e = iO8;
                                                                                            String str6119 = str59;
                                                                                            n0Var.f18059c = str6119;
                                                                                            if (com.google.android.exoplayer2.util.m.l(strD)) {
                                                                                                n0Var.p = i4;
                                                                                                n0Var.q = i5;
                                                                                                n0Var.r = fJ2;
                                                                                            } else {
                                                                                                i14 = i4;
                                                                                                i15 = i5;
                                                                                                if (com.google.android.exoplayer2.util.m.j(strD)) {
                                                                                                    n0Var.x = iC2;
                                                                                                    n0Var.y = i7;
                                                                                                } else if (com.google.android.exoplayer2.util.m.k(strD)) {
                                                                                                    if ("application/cea-608".equals(strD)) {
                                                                                                        i18 = 0;
                                                                                                        while (true) {
                                                                                                            if (i18 < arrayList13.size()) {
                                                                                                                f fVar113 = (f) arrayList13.get(i18);
                                                                                                                str17 = fVar113.f18354a;
                                                                                                                String str61110 = fVar113.b;
                                                                                                                if (!"urn:scte:dash:cc:cea-608:2015".equals(str17)) {
                                                                                                                }
                                                                                                                i18++;
                                                                                                            } else {
                                                                                                                i17 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else if ("application/cea-708".equals(strD)) {
                                                                                                        i16 = 0;
                                                                                                        while (true) {
                                                                                                            if (i16 < arrayList13.size()) {
                                                                                                                f fVar114 = (f) arrayList13.get(i16);
                                                                                                                str16 = fVar114.f18354a;
                                                                                                                String str61111 = fVar114.b;
                                                                                                                if (!"urn:scte:dash:cc:cea-708:2015".equals(str16)) {
                                                                                                                }
                                                                                                                i16++;
                                                                                                            } else {
                                                                                                                i17 = -1;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        i17 = -1;
                                                                                                    }
                                                                                                    n0Var.C = i17;
                                                                                                } else if (CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE.equals(com.google.android.exoplayer2.util.m.g(strD))) {
                                                                                                    n0Var.p = i14;
                                                                                                    n0Var.q = i15;
                                                                                                }
                                                                                            }
                                                                                            o0 o0Var9 = new o0(n0Var);
                                                                                            if (sVarQ != null) {
                                                                                                rVar = sVarQ;
                                                                                            } else {
                                                                                                rVar = new r(null, 1L, 0L, 0L, 0L);
                                                                                            }
                                                                                            if (arrayList47.isEmpty()) {
                                                                                                arrayList14 = arrayList47;
                                                                                            } else {
                                                                                                arrayList14 = arrayList42;
                                                                                            }
                                                                                            d dVar8 = new d(o0Var9, arrayList14, rVar, str13, arrayList43, arrayList44, arrayList9, arrayList11);
                                                                                            iH = com.google.android.exoplayer2.util.m.h(o0Var9.f18089l);
                                                                                            i19 = i32;
                                                                                            if (i19 != -1) {
                                                                                                if (iH != -1) {
                                                                                                    if (i19 == iH) {
                                                                                                        z4 = true;
                                                                                                    } else {
                                                                                                        z4 = false;
                                                                                                    }
                                                                                                    com.google.android.exoplayer2.util.c.i(z4);
                                                                                                }
                                                                                                iH = i19;
                                                                                            }
                                                                                            ArrayList arrayList51112 = arrayList36;
                                                                                            arrayList51112.add(dVar8);
                                                                                            str7 = str6119;
                                                                                            arrayList36 = arrayList51112;
                                                                                            arrayList7 = arrayList13;
                                                                                            j9 = j3112;
                                                                                            arrayList8 = arrayList31;
                                                                                            str40 = str9;
                                                                                        } else {
                                                                                            long j41 = j10;
                                                                                            arrayList46 = arrayList10;
                                                                                            arrayList43 = arrayList43;
                                                                                            str59 = str59;
                                                                                            iC2 = iC2;
                                                                                            str51 = str51;
                                                                                            i32 = i32;
                                                                                            jD4 = j11;
                                                                                            str54 = str10;
                                                                                            str49 = str11;
                                                                                            arrayList42 = arrayList42;
                                                                                            str48 = str48;
                                                                                            str37 = str37;
                                                                                            arrayList35 = arrayList6;
                                                                                            arrayList37 = arrayList37;
                                                                                            str42 = str42;
                                                                                            j30 = j12;
                                                                                            str60 = str13;
                                                                                            arrayList45 = arrayList9;
                                                                                            arrayList24 = arrayList24;
                                                                                            arrayList25 = arrayList25;
                                                                                            arrayList30 = arrayList30;
                                                                                            arrayList31 = arrayList31;
                                                                                            i31 = i7;
                                                                                            str38 = str38;
                                                                                            str40 = str9;
                                                                                            str39 = str6;
                                                                                            str52 = str12;
                                                                                            arrayList29 = arrayList22;
                                                                                            arrayList5 = arrayList5;
                                                                                            i3 = i3;
                                                                                            sVarP = sVarQ;
                                                                                            str24 = str24;
                                                                                            str36 = str36;
                                                                                            str35 = str35;
                                                                                            arrayList47 = arrayList47;
                                                                                            arrayList21 = arrayList3;
                                                                                            j24 = j24;
                                                                                            jI7 = j41;
                                                                                            str43 = str43;
                                                                                            str56 = str56;
                                                                                            j26 = j7;
                                                                                            arrayList36 = arrayList36;
                                                                                            str46 = str46;
                                                                                            str44 = str44;
                                                                                            arrayList28 = arrayList2;
                                                                                            j25 = j3;
                                                                                            arrayList32 = arrayList32;
                                                                                            z2 = z2;
                                                                                            str3 = str3;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    arrayList30 = arrayList30;
                                                                                    str37 = str37;
                                                                                    String str70 = str45;
                                                                                    int i40 = iH;
                                                                                    str24 = str24;
                                                                                    ArrayList arrayList61 = arrayList32;
                                                                                    arrayList34 = arrayList34;
                                                                                    long j42 = jI7;
                                                                                    arrayList24 = arrayList24;
                                                                                    arrayList25 = arrayList25;
                                                                                    str35 = str35;
                                                                                    str36 = str36;
                                                                                    str3 = str3;
                                                                                    str38 = str38;
                                                                                    ArrayList arrayList62 = arrayList31;
                                                                                    str6 = str39;
                                                                                    String str71 = str40;
                                                                                    str41 = str41;
                                                                                    f5 = f5;
                                                                                    arrayList36 = arrayList36;
                                                                                    str44 = str44;
                                                                                    str43 = str43;
                                                                                    arrayList37 = arrayList37;
                                                                                    z2 = z2;
                                                                                    j24 = j24;
                                                                                    j3 = j25;
                                                                                    j7 = j26;
                                                                                    arrayList2 = arrayList28;
                                                                                    arrayList22 = arrayList29;
                                                                                    arrayList5 = arrayList27;
                                                                                    arrayList6 = arrayList35;
                                                                                    arrayList3 = arrayList21;
                                                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str71)) {
                                                                                        sVarR2 = p(xmlPullParser, (r) sVarR2);
                                                                                        str7 = str70;
                                                                                        str40 = str71;
                                                                                        arrayList7 = arrayList61;
                                                                                        iH = i40;
                                                                                        j9 = j42;
                                                                                        arrayList8 = arrayList62;
                                                                                    } else {
                                                                                        str39 = str6;
                                                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str39)) {
                                                                                            long jD7 = d(xmlPullParser, j29);
                                                                                            str7 = str70;
                                                                                            str40 = str71;
                                                                                            arrayList7 = arrayList61;
                                                                                            i2 = i40;
                                                                                            sVarR2 = q(xmlPullParser, (o) sVarR2, j7, j42, jD3, jD7, j3);
                                                                                            j3 = j3;
                                                                                            j9 = j42;
                                                                                            j7 = j7;
                                                                                            j29 = jD7;
                                                                                        } else {
                                                                                            str7 = str70;
                                                                                            str40 = str71;
                                                                                            arrayList7 = arrayList61;
                                                                                            i2 = i40;
                                                                                            long j43 = j7;
                                                                                            j8 = j29;
                                                                                            j9 = j42;
                                                                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, str35)) {
                                                                                                long jD8 = d(xmlPullParser, j8);
                                                                                                sVarR2 = r(xmlPullParser, (p) sVarR2, arrayList6, j43, j9, jD3, jD8, j3);
                                                                                                j7 = j43;
                                                                                                j29 = jD8;
                                                                                            } else {
                                                                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "InbandEventStream")) {
                                                                                                    arrayList8 = arrayList62;
                                                                                                    arrayList8.add(h(xmlPullParser, "InbandEventStream"));
                                                                                                    j7 = j43;
                                                                                                } else {
                                                                                                    arrayList8 = arrayList62;
                                                                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Label")) {
                                                                                                        text = "";
                                                                                                        while (true) {
                                                                                                            xmlPullParser.next();
                                                                                                            j7 = j43;
                                                                                                            if (xmlPullParser.getEventType() == 4) {
                                                                                                                text = xmlPullParser.getText();
                                                                                                            } else {
                                                                                                                b(xmlPullParser);
                                                                                                            }
                                                                                                            if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "Label")) {
                                                                                                                j29 = j8;
                                                                                                                iH = i2;
                                                                                                            } else {
                                                                                                                j43 = j7;
                                                                                                            }
                                                                                                        }
                                                                                                    } else {
                                                                                                        j7 = j43;
                                                                                                        if (xmlPullParser.getEventType() == 2) {
                                                                                                            b(xmlPullParser);
                                                                                                        }
                                                                                                    }
                                                                                                    jD3 = jD3;
                                                                                                }
                                                                                                j29 = j8;
                                                                                                iH = i2;
                                                                                                text = text;
                                                                                                jD3 = jD3;
                                                                                            }
                                                                                        }
                                                                                        iH = i2;
                                                                                        text = text;
                                                                                        jD3 = jD3;
                                                                                        arrayList8 = arrayList62;
                                                                                    }
                                                                                }
                                                                                str39 = str6;
                                                                            }
                                                                        }
                                                                        str36 = str36;
                                                                    }
                                                                }
                                                            }
                                                            str25 = str25;
                                                            arrayList24 = arrayList24;
                                                            arrayList25 = arrayList25;
                                                            str35 = str35;
                                                            str36 = str36;
                                                            str3 = str3;
                                                            str38 = str38;
                                                            str39 = str39;
                                                            str40 = str40;
                                                            str41 = str41;
                                                            f5 = f5;
                                                            arrayList36 = arrayList36;
                                                            str44 = str44;
                                                            str43 = str43;
                                                            str7 = str45;
                                                            arrayList37 = arrayList37;
                                                            z2 = z2;
                                                            j9 = jI7;
                                                            j7 = j26;
                                                            arrayList8 = arrayList31;
                                                            arrayList5 = arrayList27;
                                                            i2 = iH;
                                                            j24 = j24;
                                                            j8 = j29;
                                                            arrayList3 = arrayList21;
                                                            ArrayList arrayList410 = arrayList29;
                                                            arrayList6 = arrayList35;
                                                            ArrayList arrayList411 = arrayList28;
                                                            arrayList7 = arrayList32;
                                                            j3 = j25;
                                                            arrayList2 = arrayList411;
                                                            arrayList22 = arrayList410;
                                                            j29 = j8;
                                                            iH = i2;
                                                            text = text;
                                                            jD3 = jD3;
                                                            str36 = str36;
                                                        }
                                                        if (com.google.android.exoplayer2.util.c.p(xmlPullParser, str36)) {
                                                            arrayList15 = new ArrayList(arrayList36.size());
                                                            i24 = 0;
                                                            while (i24 < arrayList36.size()) {
                                                                arrayList16 = arrayList36;
                                                                d dVar9 = (d) arrayList16.get(i24);
                                                                n0VarA = dVar9.f18343a.a();
                                                                if (text != null) {
                                                                    n0VarA.b = text;
                                                                }
                                                                str22 = dVar9.f18345d;
                                                                if (str22 == null) {
                                                                    str22 = str47;
                                                                }
                                                                arrayList17 = dVar9.f18346e;
                                                                ArrayList arrayList63 = arrayList30;
                                                                arrayList17.addAll(arrayList63);
                                                                if (arrayList17.isEmpty()) {
                                                                    arrayList36 = arrayList16;
                                                                    j13 = j9;
                                                                } else {
                                                                    size = arrayList17.size() - 1;
                                                                    while (size >= 0) {
                                                                        ArrayList arrayList64 = arrayList16;
                                                                        schemeData = (DrmInitData.SchemeData) arrayList17.get(size);
                                                                        long j44 = j9;
                                                                        if (schemeData.f17172e != null) {
                                                                            i25 = 0;
                                                                            while (i25 < arrayList17.size()) {
                                                                                schemeData2 = (DrmInitData.SchemeData) arrayList17.get(i25);
                                                                                int i41 = i25;
                                                                                if (schemeData2.f17172e == null && schemeData.f17172e == null) {
                                                                                    UUID uuid = schemeData.b;
                                                                                    UUID uuid2 = com.google.android.exoplayer2.h.f17823a;
                                                                                    UUID uuid3 = schemeData2.b;
                                                                                    if (uuid2.equals(uuid3) || uuid.equals(uuid3)) {
                                                                                        arrayList17.remove(size);
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                i25 = i41 + 1;
                                                                                schemeData = schemeData;
                                                                            }
                                                                        }
                                                                        size--;
                                                                        j9 = j44;
                                                                        arrayList16 = arrayList64;
                                                                    }
                                                                    arrayList36 = arrayList16;
                                                                    j13 = j9;
                                                                    n0VarA.n = new DrmInitData(str22, arrayList17);
                                                                }
                                                                arrayList18 = dVar9.f18347f;
                                                                arrayList18.addAll(arrayList8);
                                                                o0Var = new o0(n0VarA);
                                                                immutableList = dVar9.b;
                                                                sVar = dVar9.f18344c;
                                                                arrayList19 = dVar9.f18348g;
                                                                arrayList20 = dVar9.f18349h;
                                                                if (sVar instanceof r) {
                                                                    kVar = new l(o0Var, immutableList, (r) sVar, arrayList18, arrayList19, arrayList20);
                                                                } else {
                                                                    if (sVar instanceof n) {
                                                                        com.google.gson.internal.c.t("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                        return null;
                                                                    }
                                                                    kVar = new k(o0Var, immutableList, (n) sVar, arrayList18, arrayList19, arrayList20);
                                                                }
                                                                arrayList15.add(kVar);
                                                                i24++;
                                                                arrayList30 = arrayList63;
                                                                j9 = j13;
                                                            }
                                                            z3 = true;
                                                            arrayList24.add(new a(i27, iH, arrayList15, arrayList7, arrayList34, arrayList6));
                                                            j5 = j7;
                                                            j6 = j9;
                                                            str = str38;
                                                            str2 = str43;
                                                        } else {
                                                            long j45 = j9;
                                                            str36 = str36;
                                                            arrayList31 = arrayList8;
                                                            text = text;
                                                            str40 = str40;
                                                            arrayList21 = arrayList3;
                                                            j24 = j24;
                                                            arrayList27 = arrayList5;
                                                            str45 = str7;
                                                            str37 = str37;
                                                            str44 = str44;
                                                            arrayList35 = arrayList6;
                                                            arrayList37 = arrayList37;
                                                            j26 = j7;
                                                            str25 = str25;
                                                            jI7 = j45;
                                                            f5 = f5;
                                                            str41 = str41;
                                                            str24 = str24;
                                                            arrayList24 = arrayList24;
                                                            arrayList25 = arrayList25;
                                                            arrayList30 = arrayList30;
                                                            arrayList36 = arrayList36;
                                                            str38 = str38;
                                                            str43 = str43;
                                                            str39 = str39;
                                                            str35 = str35;
                                                            arrayList29 = arrayList22;
                                                            arrayList33 = arrayList33;
                                                            arrayList34 = arrayList34;
                                                            ArrayList arrayList65 = arrayList7;
                                                            arrayList28 = arrayList2;
                                                            j25 = j3;
                                                            arrayList32 = arrayList65;
                                                            z2 = z2;
                                                            str3 = str3;
                                                        }
                                                    }
                                                }
                                                jD3 = jD3;
                                                str7 = str45;
                                                arrayList37 = arrayList37;
                                                z2 = z2;
                                                j9 = jI7;
                                                j7 = j26;
                                                arrayList8 = arrayList31;
                                                arrayList5 = arrayList27;
                                                j24 = j24;
                                                arrayList3 = arrayList21;
                                                ArrayList arrayList310 = arrayList29;
                                                arrayList6 = arrayList35;
                                                ArrayList arrayList311 = arrayList28;
                                                arrayList7 = arrayList32;
                                                j3 = j25;
                                                arrayList2 = arrayList311;
                                                arrayList22 = arrayList310;
                                                if (com.google.android.exoplayer2.util.c.p(xmlPullParser, str36)) {
                                                    arrayList15 = new ArrayList(arrayList36.size());
                                                    i24 = 0;
                                                    while (i24 < arrayList36.size()) {
                                                        arrayList16 = arrayList36;
                                                        d dVar10 = (d) arrayList16.get(i24);
                                                        n0VarA = dVar10.f18343a.a();
                                                        if (text != null) {
                                                            n0VarA.b = text;
                                                        }
                                                        str22 = dVar10.f18345d;
                                                        if (str22 == null) {
                                                            str22 = str47;
                                                        }
                                                        arrayList17 = dVar10.f18346e;
                                                        ArrayList arrayList66 = arrayList30;
                                                        arrayList17.addAll(arrayList66);
                                                        if (arrayList17.isEmpty()) {
                                                            size = arrayList17.size() - 1;
                                                            while (size >= 0) {
                                                                ArrayList arrayList67 = arrayList16;
                                                                schemeData = (DrmInitData.SchemeData) arrayList17.get(size);
                                                                long j46 = j9;
                                                                if (schemeData.f17172e != null) {
                                                                    i25 = 0;
                                                                    while (i25 < arrayList17.size()) {
                                                                        schemeData2 = (DrmInitData.SchemeData) arrayList17.get(i25);
                                                                        int i42 = i25;
                                                                        if (schemeData2.f17172e == null) {
                                                                        }
                                                                        i25 = i42 + 1;
                                                                        schemeData = schemeData;
                                                                    }
                                                                }
                                                                size--;
                                                                j9 = j46;
                                                                arrayList16 = arrayList67;
                                                            }
                                                            arrayList36 = arrayList16;
                                                            j13 = j9;
                                                            n0VarA.n = new DrmInitData(str22, arrayList17);
                                                        } else {
                                                            arrayList36 = arrayList16;
                                                            j13 = j9;
                                                        }
                                                        arrayList18 = dVar10.f18347f;
                                                        arrayList18.addAll(arrayList8);
                                                        o0Var = new o0(n0VarA);
                                                        immutableList = dVar10.b;
                                                        sVar = dVar10.f18344c;
                                                        arrayList19 = dVar10.f18348g;
                                                        arrayList20 = dVar10.f18349h;
                                                        if (sVar instanceof r) {
                                                            kVar = new l(o0Var, immutableList, (r) sVar, arrayList18, arrayList19, arrayList20);
                                                        } else {
                                                            if (sVar instanceof n) {
                                                                com.google.gson.internal.c.t("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
                                                                return null;
                                                            }
                                                            kVar = new k(o0Var, immutableList, (n) sVar, arrayList18, arrayList19, arrayList20);
                                                        }
                                                        arrayList15.add(kVar);
                                                        i24++;
                                                        arrayList30 = arrayList66;
                                                        j9 = j13;
                                                    }
                                                    z3 = true;
                                                    arrayList24.add(new a(i27, iH, arrayList15, arrayList7, arrayList34, arrayList6));
                                                    j5 = j7;
                                                    j6 = j9;
                                                    str = str38;
                                                    str2 = str43;
                                                } else {
                                                    long j47 = j9;
                                                    str36 = str36;
                                                    arrayList31 = arrayList8;
                                                    text = text;
                                                    str40 = str40;
                                                    arrayList21 = arrayList3;
                                                    j24 = j24;
                                                    arrayList27 = arrayList5;
                                                    str45 = str7;
                                                    str37 = str37;
                                                    str44 = str44;
                                                    arrayList35 = arrayList6;
                                                    arrayList37 = arrayList37;
                                                    j26 = j7;
                                                    str25 = str25;
                                                    jI7 = j47;
                                                    f5 = f5;
                                                    str41 = str41;
                                                    str24 = str24;
                                                    arrayList24 = arrayList24;
                                                    arrayList25 = arrayList25;
                                                    arrayList30 = arrayList30;
                                                    arrayList36 = arrayList36;
                                                    str38 = str38;
                                                    str43 = str43;
                                                    str39 = str39;
                                                    str35 = str35;
                                                    arrayList29 = arrayList22;
                                                    arrayList33 = arrayList33;
                                                    arrayList34 = arrayList34;
                                                    ArrayList arrayList68 = arrayList7;
                                                    arrayList28 = arrayList2;
                                                    j25 = j3;
                                                    arrayList32 = arrayList68;
                                                    z2 = z2;
                                                    str3 = str3;
                                                }
                                            }
                                        } else {
                                            String str72 = str31;
                                            j15 = j15;
                                            str24 = str24;
                                            String str73 = str32;
                                            String str74 = str33;
                                            z2 = z2;
                                            str25 = str25;
                                            j3 = j25;
                                            long j48 = jI7;
                                            long j49 = j26;
                                            arrayList25 = arrayList25;
                                            z3 = true;
                                            arrayList2 = arrayList26;
                                            arrayList22 = arrayList22;
                                            j24 = j24;
                                            ArrayList arrayList69 = arrayList24;
                                            arrayList3 = arrayList21;
                                            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "EventStream")) {
                                                str34 = str34;
                                                String attributeValue28 = xmlPullParser.getAttributeValue(null, str34);
                                                String str75 = attributeValue28 == null ? "" : attributeValue28;
                                                String str76 = str74;
                                                String attributeValue29 = xmlPullParser.getAttributeValue(null, str76);
                                                String str77 = attributeValue29 == null ? "" : attributeValue29;
                                                String attributeValue30 = xmlPullParser.getAttributeValue(null, "timescale");
                                                long j50 = attributeValue30 == null ? 1L : Long.parseLong(attributeValue30);
                                                ArrayList arrayList70 = new ArrayList();
                                                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream(512);
                                                while (true) {
                                                    xmlPullParser.next();
                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Event")) {
                                                        str5 = str72;
                                                        String attributeValue31 = xmlPullParser.getAttributeValue(null, str5);
                                                        long j51 = attributeValue31 == null ? 0L : Long.parseLong(attributeValue31);
                                                        str4 = str73;
                                                        String attributeValue32 = xmlPullParser.getAttributeValue(null, str4);
                                                        long j52 = attributeValue32 == null ? -9223372036854775807L : Long.parseLong(attributeValue32);
                                                        String attributeValue33 = xmlPullParser.getAttributeValue(null, "presentationTime");
                                                        long j53 = attributeValue33 == null ? 0L : Long.parseLong(attributeValue33);
                                                        long J = x.J(j52, 1000L, j50);
                                                        long J2 = x.J(j53, com.newrelic.agent.android.util.Constants.Network.MAX_PAYLOAD_SIZE, j50);
                                                        String attributeValue34 = xmlPullParser.getAttributeValue(null, "messageData");
                                                        if (attributeValue34 == null) {
                                                            attributeValue34 = null;
                                                        }
                                                        byteArrayOutputStream3.reset();
                                                        XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                                                        xmlSerializerNewSerializer.setOutput(byteArrayOutputStream3, com.google.common.base.i.f22913c.name());
                                                        xmlPullParser.nextToken();
                                                        while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "Event")) {
                                                            switch (xmlPullParser.getEventType()) {
                                                                case 0:
                                                                    str76 = str76;
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.startDocument(null, Boolean.FALSE);
                                                                    break;
                                                                case 1:
                                                                    str76 = str76;
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    xmlSerializerNewSerializer.endDocument();
                                                                    break;
                                                                case 2:
                                                                    xmlSerializerNewSerializer.startTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    int i43 = 0;
                                                                    while (i43 < xmlPullParser.getAttributeCount()) {
                                                                        xmlSerializerNewSerializer.attribute(xmlPullParser.getAttributeNamespace(i43), xmlPullParser.getAttributeName(i43), xmlPullParser.getAttributeValue(i43));
                                                                        i43++;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream3;
                                                                        arrayList69 = arrayList69;
                                                                    }
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 3:
                                                                    xmlSerializerNewSerializer.endTag(xmlPullParser.getNamespace(), xmlPullParser.getName());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 4:
                                                                    xmlSerializerNewSerializer.text(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 5:
                                                                    xmlSerializerNewSerializer.cdsect(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 6:
                                                                    xmlSerializerNewSerializer.entityRef(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 7:
                                                                    xmlSerializerNewSerializer.ignorableWhitespace(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 8:
                                                                    xmlSerializerNewSerializer.processingInstruction(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 9:
                                                                    xmlSerializerNewSerializer.comment(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                case 10:
                                                                    xmlSerializerNewSerializer.docdecl(xmlPullParser.getText());
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                                default:
                                                                    arrayList4 = arrayList69;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream3;
                                                                    break;
                                                            }
                                                            xmlPullParser.nextToken();
                                                            byteArrayOutputStream3 = byteArrayOutputStream2;
                                                            str76 = str76;
                                                            arrayList69 = arrayList4;
                                                        }
                                                        str = str76;
                                                        arrayList24 = arrayList69;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        xmlSerializerNewSerializer.flush();
                                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                                        Long lValueOf = Long.valueOf(J2);
                                                        if (attributeValue34 != null) {
                                                            byteArray = attributeValue34.getBytes(com.google.common.base.i.f22913c);
                                                        }
                                                        arrayList70.add(Pair.create(lValueOf, new EventMessage(str75, str77, J, j51, byteArray)));
                                                    } else {
                                                        str = str76;
                                                        arrayList24 = arrayList69;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        str4 = str73;
                                                        str5 = str72;
                                                        b(xmlPullParser);
                                                    }
                                                    if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "EventStream")) {
                                                        long[] jArr = new long[arrayList70.size()];
                                                        EventMessage[] eventMessageArr = new EventMessage[arrayList70.size()];
                                                        for (int i44 = 0; i44 < arrayList70.size(); i44++) {
                                                            Pair pair = (Pair) arrayList70.get(i44);
                                                            jArr[i44] = ((Long) pair.first).longValue();
                                                            eventMessageArr[i44] = (EventMessage) pair.second;
                                                        }
                                                        arrayList25.add(new g(str75, str77, jArr, eventMessageArr));
                                                        str2 = str5;
                                                        str3 = str4;
                                                        j5 = j49;
                                                        j6 = j48;
                                                    } else {
                                                        str75 = str75;
                                                        str77 = str77;
                                                        str72 = str5;
                                                        str73 = str4;
                                                        byteArrayOutputStream3 = byteArrayOutputStream;
                                                        str34 = str34;
                                                        j50 = j50;
                                                        str76 = str;
                                                        arrayList69 = arrayList24;
                                                    }
                                                }
                                            } else {
                                                arrayList24 = arrayList69;
                                                str = str74;
                                                if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentBase")) {
                                                    sVarR = p(xmlPullParser, null);
                                                    arrayList25 = arrayList25;
                                                    str2 = str72;
                                                    str3 = str73;
                                                    jD2 = j28;
                                                    j5 = j49;
                                                    j6 = j48;
                                                    j4 = -9223372036854775807L;
                                                } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentList")) {
                                                    str2 = str72;
                                                    long jD9 = d(xmlPullParser, -9223372036854775807L);
                                                    j4 = -9223372036854775807L;
                                                    arrayList25 = arrayList25;
                                                    str3 = str73;
                                                    sVarR = q(xmlPullParser, null, j49, j48, j28, jD9, j3);
                                                    j5 = j49;
                                                    j6 = j48;
                                                    j27 = jD9;
                                                    jD2 = j28;
                                                    j3 = j3;
                                                } else {
                                                    arrayList25 = arrayList25;
                                                    str2 = str72;
                                                    str3 = str73;
                                                    j5 = j49;
                                                    j6 = j48;
                                                    if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentTemplate")) {
                                                        long jD10 = d(xmlPullParser, -9223372036854775807L);
                                                        j4 = -9223372036854775807L;
                                                        j3 = j3;
                                                        sVarR = r(xmlPullParser, null, ImmutableList.m(), j5, j6, j28, jD10, j3);
                                                        j5 = j5;
                                                        j27 = jD10;
                                                    } else {
                                                        j4 = -9223372036854775807L;
                                                        j3 = j3;
                                                        if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "AssetIdentifier")) {
                                                            h(xmlPullParser, "AssetIdentifier");
                                                        } else {
                                                            b(xmlPullParser);
                                                        }
                                                    }
                                                    jD2 = j28;
                                                }
                                            }
                                        }
                                        j4 = -9223372036854775807L;
                                        jD2 = j28;
                                    }
                                    if (com.google.android.exoplayer2.util.c.p(xmlPullParser, obj)) {
                                        Pair pairCreate = Pair.create(new h(attributeValue11, jI6, arrayList24, arrayList25), Long.valueOf(j6));
                                        h hVar = (h) pairCreate.first;
                                        if (hVar.b != j4) {
                                            long jLongValue = ((Long) pairCreate.second).longValue();
                                            long j54 = jLongValue == j4 ? j4 : jLongValue + hVar.b;
                                            arrayList21 = arrayList3;
                                            arrayList21.add(hVar);
                                            j15 = j54;
                                        } else {
                                            if (!zEquals) {
                                                int size2 = arrayList3.size();
                                                StringBuilder sb = new StringBuilder(47);
                                                sb.append("Unable to determine start of period ");
                                                sb.append(size2);
                                                throw ParserException.b(sb.toString(), null);
                                            }
                                            z6 = z3;
                                            arrayList21 = arrayList3;
                                        }
                                    } else {
                                        j26 = j5;
                                        obj = obj;
                                        arrayList21 = arrayList3;
                                        j24 = j24;
                                        arrayList23 = arrayList;
                                        j15 = j15;
                                        str31 = str2;
                                        str25 = str25;
                                        str24 = str24;
                                        arrayList24 = arrayList24;
                                        arrayList25 = arrayList25;
                                        str32 = str3;
                                        jI7 = j6;
                                        arrayList22 = arrayList22;
                                        arrayList26 = arrayList2;
                                        j25 = j3;
                                        z2 = z2;
                                        str33 = str;
                                    }
                                }
                            }
                            jD = j24;
                        }
                        if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "MPD")) {
                            if (jI == j4) {
                                if (j15 != j4) {
                                    jI = j15;
                                } else if (!zEquals) {
                                    throw ParserException.b("Unable to determine duration of static manifest.", null);
                                }
                            }
                            if (arrayList21.isEmpty()) {
                                throw ParserException.b("No periods found.", null);
                            }
                            return new c(jG, jI, jI2, zEquals, jI3, j3, jI5, jG2, iVar, fVar4, t0Var, uriP, arrayList21);
                        }
                        arrayList21 = arrayList21;
                        jI4 = j3;
                        z = z3;
                        arrayList22 = arrayList22;
                        arrayListL0 = arrayListL0;
                        j14 = j4;
                        j15 = j15;
                        z2 = z2;
                        str23 = null;
                    }
                }
                j4 = j2;
                z3 = true;
            }
            j3 = jI4;
            if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "MPD")) {
                if (jI == j4) {
                    if (j15 != j4) {
                        jI = j15;
                    } else if (!zEquals) {
                        throw ParserException.b("Unable to determine duration of static manifest.", null);
                    }
                }
                if (arrayList21.isEmpty()) {
                    return new c(jG, jI, jI2, zEquals, jI3, j3, jI5, jG2, iVar, fVar4, t0Var, uriP, arrayList21);
                }
                throw ParserException.b("No periods found.", null);
            }
            arrayList21 = arrayList21;
            jI4 = j3;
            z = z3;
            arrayList22 = arrayList22;
            arrayListL0 = arrayListL0;
            j14 = j4;
            j15 = j15;
            z2 = z2;
            str23 = null;
        }
    }

    public static j m(XmlPullParser xmlPullParser, String str, String str2) {
        long j2;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        String attributeValue2 = xmlPullParser.getAttributeValue(null, str2);
        long j3 = -1;
        if (attributeValue2 != null) {
            String[] strArrSplit = attributeValue2.split("-");
            j2 = Long.parseLong(strArrSplit[0]);
            if (strArrSplit.length == 2) {
                j3 = (Long.parseLong(strArrSplit[1]) - j2) + 1;
            }
        } else {
            j2 = 0;
        }
        return new j(attributeValue, j2, j3);
    }

    public static int n(String str) {
        if (str != null) {
            switch (str) {
                case "subtitle":
                case "forced_subtitle":
                case "forced-subtitle":
                    return 128;
                case "description":
                    return 512;
                case "enhanced-audio-intelligibility":
                    return Barcode.FORMAT_PDF417;
                case "alternate":
                    return 2;
                case "dub":
                    return 16;
                case "main":
                    return 1;
                case "sign":
                    return 256;
                case "caption":
                    return 64;
                case "commentary":
                    return 8;
                case "emergency":
                    return 32;
                case "supplementary":
                    return 4;
            }
        }
        return 0;
    }

    public static int o(ArrayList arrayList) {
        int i2 = 0;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (com.google.common.base.n.c("http://dashif.org/guidelines/trickmode", ((f) arrayList.get(i3)).f18354a)) {
                i2 = 16384;
            }
        }
        return i2;
    }

    public static r p(XmlPullParser xmlPullParser, r rVar) throws XmlPullParserException, IOException {
        long j2 = rVar != null ? rVar.b : 1L;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j2 = Long.parseLong(attributeValue);
        }
        long j3 = j2;
        long j4 = rVar != null ? rVar.f18392c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j4 = Long.parseLong(attributeValue2);
        }
        long j5 = j4;
        long j6 = rVar != null ? rVar.f18389d : 0L;
        long j7 = rVar != null ? rVar.f18390e : 0L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "indexRange");
        if (attributeValue3 != null) {
            String[] strArrSplit = attributeValue3.split("-");
            j6 = Long.parseLong(strArrSplit[0]);
            j7 = (Long.parseLong(strArrSplit[1]) - j6) + 1;
        }
        long j8 = j7;
        long j9 = j6;
        j jVarM = rVar != null ? rVar.f18391a : null;
        while (true) {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Initialization")) {
                jVarM = m(xmlPullParser, "sourceURL", "range");
            } else {
                b(xmlPullParser);
            }
            j jVar = jVarM;
            if (com.google.android.exoplayer2.util.c.p(xmlPullParser, "SegmentBase")) {
                return new r(jVar, j3, j5, j9, j8);
            }
            jVarM = jVar;
        }
    }

    public static o q(XmlPullParser xmlPullParser, o oVar, long j2, long j3, long j4, long j5, long j6) throws XmlPullParserException, IOException {
        long j7 = oVar != null ? oVar.b : 1L;
        List arrayList = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j7 = Long.parseLong(attributeValue);
        }
        long j8 = j7;
        long j9 = oVar != null ? oVar.f18392c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j9 = Long.parseLong(attributeValue2);
        }
        long j10 = j9;
        long j11 = oVar != null ? oVar.f18379e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j11 = Long.parseLong(attributeValue3);
        }
        long j12 = j11;
        long j13 = oVar != null ? oVar.f18378d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j13 = Long.parseLong(attributeValue4);
        }
        long j14 = j13;
        long j15 = j5 == -9223372036854775807L ? j4 : j5;
        long j16 = j15 == Long.MAX_VALUE ? -9223372036854775807L : j15;
        j jVarM = null;
        List listS = null;
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Initialization")) {
                jVarM = m(xmlPullParser, "sourceURL", "range");
            } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j8, j3);
            } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentURL")) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(m(xmlPullParser, "media", "mediaRange"));
            } else {
                b(xmlPullParser);
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "SegmentList"));
        if (oVar != null) {
            if (jVarM == null) {
                jVarM = oVar.f18391a;
            }
            if (listS == null) {
                listS = oVar.f18380f;
            }
            if (arrayList == null) {
                arrayList = oVar.f18384j;
            }
        }
        return new o(jVarM, j8, j10, j14, j12, listS, j16, arrayList, x.D(j6), x.D(j2));
    }

    public static p r(XmlPullParser xmlPullParser, p pVar, List list, long j2, long j3, long j4, long j5, long j6) throws XmlPullParserException, IOException {
        long j7;
        long j8 = pVar != null ? pVar.b : 1L;
        j jVarM = null;
        String attributeValue = xmlPullParser.getAttributeValue(null, "timescale");
        if (attributeValue != null) {
            j8 = Long.parseLong(attributeValue);
        }
        long j9 = j8;
        long j10 = pVar != null ? pVar.f18392c : 0L;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "presentationTimeOffset");
        if (attributeValue2 != null) {
            j10 = Long.parseLong(attributeValue2);
        }
        long j11 = j10;
        long j12 = pVar != null ? pVar.f18379e : -9223372036854775807L;
        String attributeValue3 = xmlPullParser.getAttributeValue(null, "duration");
        if (attributeValue3 != null) {
            j12 = Long.parseLong(attributeValue3);
        }
        long j13 = j12;
        long j14 = pVar != null ? pVar.f18378d : 1L;
        String attributeValue4 = xmlPullParser.getAttributeValue(null, "startNumber");
        if (attributeValue4 != null) {
            j14 = Long.parseLong(attributeValue4);
        }
        long j15 = j14;
        int i2 = 0;
        while (true) {
            if (i2 >= list.size()) {
                j7 = -1;
                break;
            }
            f fVar = (f) list.get(i2);
            if (com.google.common.base.n.c("http://dashif.org/guidelines/last-segment-number", fVar.f18354a)) {
                j7 = Long.parseLong(fVar.b);
                break;
            }
            i2++;
        }
        long j16 = j7;
        long j17 = j5 == -9223372036854775807L ? j4 : j5;
        long j18 = j17 == Long.MAX_VALUE ? -9223372036854775807L : j17;
        com.google.android.exoplayer2.util.r rVarT = t(xmlPullParser, "media", pVar != null ? pVar.f18386k : null);
        com.google.android.exoplayer2.util.r rVarT2 = t(xmlPullParser, "initialization", pVar != null ? pVar.f18385j : null);
        List listS = null;
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "Initialization")) {
                jVarM = m(xmlPullParser, "sourceURL", "range");
            } else if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "SegmentTimeline")) {
                listS = s(xmlPullParser, j9, j3);
            } else {
                b(xmlPullParser);
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "SegmentTemplate"));
        if (pVar != null) {
            if (jVarM == null) {
                jVarM = pVar.f18391a;
            }
            if (listS == null) {
                listS = pVar.f18380f;
            }
        }
        return new p(jVarM, j9, j11, j15, j16, j13, listS, j18, rVarT2, rVarT, x.D(j6), x.D(j2));
    }

    public static ArrayList s(XmlPullParser xmlPullParser, long j2, long j3) throws XmlPullParserException, IOException {
        long j4;
        ArrayList arrayList = new ArrayList();
        long jA = 0;
        long j5 = -9223372036854775807L;
        boolean z = false;
        int i2 = 0;
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, "S")) {
                String attributeValue = xmlPullParser.getAttributeValue(null, "t");
                long j6 = attributeValue == null ? -9223372036854775807L : Long.parseLong(attributeValue);
                if (z) {
                    int i3 = i2;
                    j4 = j6;
                    jA = a(arrayList, jA, j5, i3, j4);
                } else {
                    j4 = j6;
                }
                if (j4 != -9223372036854775807L) {
                    jA = j4;
                }
                String attributeValue2 = xmlPullParser.getAttributeValue(null, PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                j5 = attributeValue2 == null ? -9223372036854775807L : Long.parseLong(attributeValue2);
                String attributeValue3 = xmlPullParser.getAttributeValue(null, "r");
                i2 = attributeValue3 == null ? 0 : Integer.parseInt(attributeValue3);
                z = true;
            } else {
                b(xmlPullParser);
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, "SegmentTimeline"));
        if (!z) {
            return arrayList;
        }
        a(arrayList, jA, j5, i2, x.J(j3, j2, 1000L));
        return arrayList;
    }

    public static com.google.android.exoplayer2.util.r t(XmlPullParser xmlPullParser, String str, com.google.android.exoplayer2.util.r rVar) {
        String strSubstring;
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return rVar;
        }
        String[] strArr = new String[5];
        int[] iArr = new int[4];
        String[] strArr2 = new String[4];
        strArr[0] = "";
        int length = 0;
        int i2 = 0;
        while (length < attributeValue.length()) {
            int iIndexOf = attributeValue.indexOf("$", length);
            if (iIndexOf == -1) {
                String strValueOf = String.valueOf(strArr[i2]);
                String strSubstring2 = attributeValue.substring(length);
                strArr[i2] = strSubstring2.length() != 0 ? strValueOf.concat(strSubstring2) : new String(strValueOf);
                length = attributeValue.length();
            } else if (iIndexOf != length) {
                String strValueOf2 = String.valueOf(strArr[i2]);
                String strSubstring3 = attributeValue.substring(length, iIndexOf);
                strArr[i2] = strSubstring3.length() != 0 ? strValueOf2.concat(strSubstring3) : new String(strValueOf2);
                length = iIndexOf;
            } else if (attributeValue.startsWith("$$", length)) {
                strArr[i2] = String.valueOf(strArr[i2]).concat("$");
                length += 2;
            } else {
                int i3 = length + 1;
                int iIndexOf2 = attributeValue.indexOf("$", i3);
                String strSubstring4 = attributeValue.substring(i3, iIndexOf2);
                if (strSubstring4.equals("RepresentationID")) {
                    iArr[i2] = 1;
                } else {
                    int iIndexOf3 = strSubstring4.indexOf("%0");
                    if (iIndexOf3 != -1) {
                        strSubstring = strSubstring4.substring(iIndexOf3);
                        if (!strSubstring.endsWith(PayUAnalyticsConstant.PA_CT_DATA_PARAM) && !strSubstring.endsWith(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR) && !strSubstring.endsWith("X")) {
                            strSubstring = strSubstring.concat(PayUAnalyticsConstant.PA_CT_DATA_PARAM);
                        }
                        strSubstring4 = strSubstring4.substring(0, iIndexOf3);
                    } else {
                        strSubstring = "%01d";
                    }
                    switch (strSubstring4) {
                        case "Number":
                            iArr[i2] = 2;
                            break;
                        case "Time":
                            iArr[i2] = 4;
                            break;
                        case "Bandwidth":
                            iArr[i2] = 3;
                            break;
                        default:
                            throw new IllegalArgumentException(attributeValue.length() != 0 ? "Invalid template: ".concat(attributeValue) : new String("Invalid template: "));
                    }
                    strArr2[i2] = strSubstring;
                }
                i2++;
                strArr[i2] = "";
                length = iIndexOf2 + 1;
            }
        }
        return new com.google.android.exoplayer2.util.r(i2, strArr, iArr, strArr2);
    }

    @Override // com.google.android.exoplayer2.upstream.j0
    public final Object k(Uri uri, com.google.android.exoplayer2.upstream.k kVar) throws ParserException {
        try {
            XmlPullParser xmlPullParserNewPullParser = this.f18353a.newPullParser();
            xmlPullParserNewPullParser.setInput(kVar, null);
            if (xmlPullParserNewPullParser.next() == 2 && "MPD".equals(xmlPullParserNewPullParser.getName())) {
                return l(xmlPullParserNewPullParser, uri);
            }
            throw ParserException.b("inputStream does not contain a valid media presentation description", null);
        } catch (XmlPullParserException e2) {
            throw ParserException.b(null, e2);
        }
    }
}

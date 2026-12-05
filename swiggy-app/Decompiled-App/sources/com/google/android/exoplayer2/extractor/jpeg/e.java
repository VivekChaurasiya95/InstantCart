package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.ParserException;
import com.google.common.collect.ImmutableList;
import in.swiggy.android.network.interceptors.v;
import java.io.IOException;
import java.io.StringReader;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f17310a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f17311c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static c a(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!com.google.android.exoplayer2.util.c.q(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw ParserException.a("Couldn't find xmp metadata", null);
        }
        ImmutableList immutableListM = ImmutableList.m();
        long j2 = -9223372036854775807L;
        loop0: do {
            xmlPullParserNewPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParserNewPullParser, "rdf:Description")) {
                int i2 = 0;
                for (int i3 = 0; i3 < 4; i3++) {
                    String strN = com.google.android.exoplayer2.util.c.n(xmlPullParserNewPullParser, f17310a[i3]);
                    if (strN != null) {
                        if (Integer.parseInt(strN) != 1) {
                            break loop0;
                        }
                        int i4 = 0;
                        while (true) {
                            if (i4 < 4) {
                                String strN2 = com.google.android.exoplayer2.util.c.n(xmlPullParserNewPullParser, b[i4]);
                                if (strN2 != null) {
                                    j2 = Long.parseLong(strN2);
                                    if (j2 != -1) {
                                        break;
                                    }
                                    break;
                                }
                                i4++;
                            }
                            j2 = -9223372036854775807L;
                            break;
                        }
                        while (true) {
                            if (i2 >= 2) {
                                immutableListM = ImmutableList.m();
                                break;
                            }
                            String strN3 = com.google.android.exoplayer2.util.c.n(xmlPullParserNewPullParser, f17311c[i2]);
                            if (strN3 != null) {
                                immutableListM = ImmutableList.p(new b("image/jpeg", 0L, 0L), new b("video/mp4", Long.parseLong(strN3), 0L));
                                break;
                            }
                            i2++;
                        }
                    }
                }
                return null;
            }
            if (com.google.android.exoplayer2.util.c.q(xmlPullParserNewPullParser, "Container:Directory")) {
                immutableListM = b(xmlPullParserNewPullParser, "Container", "Item");
            } else if (com.google.android.exoplayer2.util.c.q(xmlPullParserNewPullParser, "GContainer:Directory")) {
                immutableListM = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (immutableListM.isEmpty()) {
            break loop0;
        }
        return new c(j2, immutableListM);
        return null;
    }

    public static ImmutableList b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        int i2 = ImmutableList.b;
        Object[] objArrCopyOf = new Object[4];
        String strConcat = str.concat(":Item");
        String strConcat2 = str.concat(":Directory");
        int i3 = 0;
        do {
            xmlPullParser.next();
            if (com.google.android.exoplayer2.util.c.q(xmlPullParser, strConcat)) {
                String strConcat3 = str2.concat(":Mime");
                String strConcat4 = str2.concat(":Semantic");
                String strConcat5 = str2.concat(":Length");
                String strConcat6 = str2.concat(":Padding");
                String strN = com.google.android.exoplayer2.util.c.n(xmlPullParser, strConcat3);
                String strN2 = com.google.android.exoplayer2.util.c.n(xmlPullParser, strConcat4);
                String strN3 = com.google.android.exoplayer2.util.c.n(xmlPullParser, strConcat5);
                String strN4 = com.google.android.exoplayer2.util.c.n(xmlPullParser, strConcat6);
                if (strN == null || strN2 == null) {
                    return ImmutableList.m();
                }
                b bVar = new b(strN, strN3 != null ? Long.parseLong(strN3) : 0L, strN4 != null ? Long.parseLong(strN4) : 0L);
                int i4 = i3 + 1;
                if (objArrCopyOf.length < i4) {
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, v.l(objArrCopyOf.length, i4));
                }
                objArrCopyOf[i3] = bVar;
                i3 = i4;
            }
        } while (!com.google.android.exoplayer2.util.c.p(xmlPullParser, strConcat2));
        return ImmutableList.i(i3, objArrCopyOf);
    }
}

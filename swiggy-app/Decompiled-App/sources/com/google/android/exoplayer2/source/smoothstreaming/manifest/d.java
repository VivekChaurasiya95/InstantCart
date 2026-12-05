package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.util.Pair;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.io.Serializable;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18888a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f18889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f18890d;

    public d(d dVar, String str, String str2) {
        this.f18889c = dVar;
        this.f18888a = str;
        this.b = str2;
        this.f18890d = new LinkedList();
    }

    public static int g(XmlPullParser xmlPullParser, String str) throws ParserException {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return -1;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e2) {
            throw ParserException.b(null, e2);
        }
    }

    public static long h(XmlPullParser xmlPullParser, String str, long j2) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            return j2;
        }
        try {
            return Long.parseLong(attributeValue);
        } catch (NumberFormatException e2) {
            throw ParserException.b(null, e2);
        }
    }

    public static int i(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (attributeValue == null) {
            throw new SsManifestParser$MissingFieldException(str);
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (NumberFormatException e2) {
            throw ParserException.b(null, e2);
        }
    }

    public void a(Object obj) {
    }

    public abstract Object b();

    public Object c(String str) {
        LinkedList linkedList = (LinkedList) this.f18890d;
        for (int i2 = 0; i2 < linkedList.size(); i2++) {
            Pair pair = (Pair) linkedList.get(i2);
            if (((String) pair.first).equals(str)) {
                return pair.second;
            }
        }
        d dVar = (d) this.f18889c;
        if (dVar == null) {
            return null;
        }
        return dVar.c(str);
    }

    public boolean d(String str) {
        return false;
    }

    public Object e(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        boolean z = false;
        int i2 = 0;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            d hVar = null;
            if (eventType == 1) {
                return null;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (this.b.equals(name)) {
                    j(xmlPullParser);
                    z = true;
                } else if (z) {
                    if (i2 > 0) {
                        i2++;
                    } else if (d(name)) {
                        j(xmlPullParser);
                    } else {
                        boolean zEquals = "QualityLevel".equals(name);
                        String str = this.f18888a;
                        if (zEquals) {
                            hVar = new f(this, str, "QualityLevel");
                        } else if ("Protection".equals(name)) {
                            hVar = new e(this, str, "Protection");
                        } else if ("StreamIndex".equals(name)) {
                            hVar = new h(this, str);
                        }
                        if (hVar == null) {
                            i2 = 1;
                        } else {
                            a(hVar.e(xmlPullParser));
                        }
                    }
                }
            } else if (eventType != 3) {
                if (eventType == 4 && z && i2 == 0) {
                    k(xmlPullParser);
                }
            } else if (!z) {
                continue;
            } else if (i2 > 0) {
                i2--;
            } else {
                String name2 = xmlPullParser.getName();
                f(xmlPullParser);
                if (!d(name2)) {
                    return b();
                }
            }
            xmlPullParser.next();
        }
    }

    public void f(XmlPullParser xmlPullParser) {
    }

    public abstract void j(XmlPullParser xmlPullParser);

    public void k(XmlPullParser xmlPullParser) {
    }

    public void l(Object obj, String str) {
        ((LinkedList) this.f18890d).add(Pair.create(str, obj));
    }

    public d(String str, String str2, String str3, String str4) {
        this.f18888a = str;
        this.b = str2;
        this.f18889c = str3;
        this.f18890d = str4;
    }
}

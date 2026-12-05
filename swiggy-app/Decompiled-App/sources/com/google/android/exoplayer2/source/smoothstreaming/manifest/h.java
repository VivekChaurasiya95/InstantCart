package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Constants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.util.ArrayList;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f18904e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedList f18905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f18907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18908i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f18909j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f18910k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f18911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18912m;
    public int n;
    public int o;
    public String p;
    public ArrayList q;
    public long r;

    public h(d dVar, String str) {
        super(dVar, str, "StreamIndex");
        this.f18904e = str;
        this.f18905f = new LinkedList();
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void a(Object obj) {
        if (obj instanceof o0) {
            this.f18905f.add((o0) obj);
        }
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final Object b() {
        LinkedList linkedList = this.f18905f;
        o0[] o0VarArr = new o0[linkedList.size()];
        linkedList.toArray(o0VarArr);
        String str = this.f18910k;
        int i2 = this.f18906g;
        String str2 = this.f18907h;
        long j2 = this.f18908i;
        String str3 = this.f18909j;
        int i3 = this.f18911l;
        int i4 = this.f18912m;
        int i5 = this.n;
        int i6 = this.o;
        String str4 = this.p;
        ArrayList arrayList = this.q;
        long j3 = this.r;
        int i7 = x.f19759a;
        int size = arrayList.size();
        long[] jArr = new long[size];
        if (j2 < Constants.Network.MAX_PAYLOAD_SIZE || j2 % Constants.Network.MAX_PAYLOAD_SIZE != 0) {
            if (j2 >= Constants.Network.MAX_PAYLOAD_SIZE || Constants.Network.MAX_PAYLOAD_SIZE % j2 != 0) {
                double d2 = 1000000.0d / j2;
                int i8 = 0;
                while (i8 < size) {
                    int i9 = i8;
                    jArr[i9] = (long) (((Long) arrayList.get(i8)).longValue() * d2);
                    i8 = i9 + 1;
                }
            } else {
                long j4 = Constants.Network.MAX_PAYLOAD_SIZE / j2;
                for (int i10 = 0; i10 < size; i10++) {
                    jArr[i10] = ((Long) arrayList.get(i10)).longValue() * j4;
                }
            }
            return new b(this.f18904e, str, i2, str2, j2, str3, i3, i4, i5, i6, str4, o0VarArr, arrayList, jArr, x.J(j3, Constants.Network.MAX_PAYLOAD_SIZE, j2));
        }
        long j5 = j2 / Constants.Network.MAX_PAYLOAD_SIZE;
        for (int i11 = 0; i11 < size; i11++) {
            jArr[i11] = ((Long) arrayList.get(i11)).longValue() / j5;
        }
        return new b(this.f18904e, str, i2, str2, j2, str3, i3, i4, i5, i6, str4, o0VarArr, arrayList, jArr, x.J(j3, Constants.Network.MAX_PAYLOAD_SIZE, j2));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final boolean d(String str) {
        return "c".equals(str);
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void j(XmlPullParser xmlPullParser) throws ParserException {
        int i2 = 1;
        if (!"c".equals(xmlPullParser.getName())) {
            String attributeValue = xmlPullParser.getAttributeValue(null, "Type");
            if (attributeValue == null) {
                throw new SsManifestParser$MissingFieldException("Type");
            }
            if (!"audio".equalsIgnoreCase(attributeValue)) {
                if (CardContainer.SubTypes.SUBTYPE_MEDIA_VIDEO.equalsIgnoreCase(attributeValue)) {
                    i2 = 2;
                } else {
                    if (!ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT.equalsIgnoreCase(attributeValue)) {
                        StringBuilder sb = new StringBuilder(attributeValue.length() + 19);
                        sb.append("Invalid key value[");
                        sb.append(attributeValue);
                        sb.append("]");
                        throw ParserException.b(sb.toString(), null);
                    }
                    i2 = 3;
                }
            }
            this.f18906g = i2;
            l(Integer.valueOf(i2), "Type");
            if (this.f18906g == 3) {
                String attributeValue2 = xmlPullParser.getAttributeValue(null, "Subtype");
                if (attributeValue2 == null) {
                    throw new SsManifestParser$MissingFieldException("Subtype");
                }
                this.f18907h = attributeValue2;
            } else {
                this.f18907h = xmlPullParser.getAttributeValue(null, "Subtype");
            }
            l(this.f18907h, "Subtype");
            String attributeValue3 = xmlPullParser.getAttributeValue(null, "Name");
            this.f18909j = attributeValue3;
            l(attributeValue3, "Name");
            String attributeValue4 = xmlPullParser.getAttributeValue(null, "Url");
            if (attributeValue4 == null) {
                throw new SsManifestParser$MissingFieldException("Url");
            }
            this.f18910k = attributeValue4;
            this.f18911l = d.g(xmlPullParser, "MaxWidth");
            this.f18912m = d.g(xmlPullParser, "MaxHeight");
            this.n = d.g(xmlPullParser, "DisplayWidth");
            this.o = d.g(xmlPullParser, "DisplayHeight");
            String attributeValue5 = xmlPullParser.getAttributeValue(null, "Language");
            this.p = attributeValue5;
            l(attributeValue5, "Language");
            long jG = d.g(xmlPullParser, "TimeScale");
            this.f18908i = jG;
            if (jG == -1) {
                this.f18908i = ((Long) c("TimeScale")).longValue();
            }
            this.q = new ArrayList();
            return;
        }
        int size = this.q.size();
        long jH = d.h(xmlPullParser, "t", -9223372036854775807L);
        if (jH == -9223372036854775807L) {
            if (size == 0) {
                jH = 0;
            } else {
                if (this.r == -1) {
                    throw ParserException.b("Unable to infer start time", null);
                }
                jH = this.r + ((Long) this.q.get(size - 1)).longValue();
            }
        }
        this.q.add(Long.valueOf(jH));
        this.r = d.h(xmlPullParser, PayUAnalyticsConstant.PA_CT_DATA_PARAM, -9223372036854775807L);
        long jH2 = d.h(xmlPullParser, "r", 1L);
        if (jH2 > 1 && this.r == -9223372036854775807L) {
            throw ParserException.b("Repeated chunk with unspecified duration", null);
        }
        while (true) {
            long j2 = i2;
            if (j2 >= jH2) {
                return;
            }
            this.q.add(Long.valueOf((this.r * j2) + jH));
            i2++;
        }
    }
}

package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import com.newrelic.agent.android.util.Constants;
import java.util.LinkedList;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedList f18895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f18899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f18900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f18902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public a f18903m;

    public g(String str) {
        super(null, str, "SmoothStreamingMedia");
        this.f18901k = -1;
        this.f18903m = null;
        this.f18895e = new LinkedList();
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void a(Object obj) {
        if (obj instanceof b) {
            this.f18895e.add((b) obj);
        } else if (obj instanceof a) {
            com.google.android.exoplayer2.util.c.i(this.f18903m == null);
            this.f18903m = (a) obj;
        }
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final Object b() {
        LinkedList linkedList = this.f18895e;
        int size = linkedList.size();
        b[] bVarArr = new b[size];
        linkedList.toArray(bVarArr);
        a aVar = this.f18903m;
        if (aVar != null) {
            DrmInitData drmInitData = new DrmInitData(new DrmInitData.SchemeData(aVar.f18867a, null, "video/mp4", aVar.b));
            for (int i2 = 0; i2 < size; i2++) {
                b bVar = bVarArr[i2];
                int i3 = bVar.f18869a;
                if (i3 == 2 || i3 == 1) {
                    o0[] o0VarArr = bVar.f18877j;
                    for (int i4 = 0; i4 < o0VarArr.length; i4++) {
                        n0 n0VarA = o0VarArr[i4].a();
                        n0VarA.n = drmInitData;
                        o0VarArr[i4] = new o0(n0VarA);
                    }
                }
            }
        }
        int i5 = this.f18896f;
        int i6 = this.f18897g;
        long j2 = this.f18898h;
        long j3 = this.f18899i;
        long j4 = this.f18900j;
        return new c(i5, i6, j3 == 0 ? -9223372036854775807L : x.J(j3, Constants.Network.MAX_PAYLOAD_SIZE, j2), j4 != 0 ? x.J(j4, Constants.Network.MAX_PAYLOAD_SIZE, j2) : -9223372036854775807L, this.f18901k, this.f18902l, this.f18903m, bVarArr);
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void j(XmlPullParser xmlPullParser) throws ParserException {
        this.f18896f = d.i(xmlPullParser, "MajorVersion");
        this.f18897g = d.i(xmlPullParser, "MinorVersion");
        this.f18898h = d.h(xmlPullParser, "TimeScale", 10000000L);
        String attributeValue = xmlPullParser.getAttributeValue(null, "Duration");
        if (attributeValue == null) {
            throw new SsManifestParser$MissingFieldException("Duration");
        }
        try {
            this.f18899i = Long.parseLong(attributeValue);
            this.f18900j = d.h(xmlPullParser, "DVRWindowLength", 0L);
            this.f18901k = d.g(xmlPullParser, "LookaheadCount");
            String attributeValue2 = xmlPullParser.getAttributeValue(null, "IsLive");
            this.f18902l = attributeValue2 != null ? Boolean.parseBoolean(attributeValue2) : false;
            l(Long.valueOf(this.f18898h), "TimeScale");
        } catch (NumberFormatException e2) {
            throw ParserException.b(null, e2);
        }
    }
}

package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.util.Base64;
import androidx.transition.o;
import com.google.android.exoplayer2.extractor.mp4.q;
import defpackage.w;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f18891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public UUID f18892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f18893g;

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final Object b() {
        UUID uuid = this.f18892f;
        byte[] bArrL = o.l(uuid, null, this.f18893g);
        byte[] bArr = this.f18893g;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < bArr.length; i2 += 2) {
            sb.append((char) bArr[i2]);
        }
        String string = sb.toString();
        byte[] bArrDecode = Base64.decode(string.substring(string.indexOf("<KID>") + 5, string.indexOf("</KID>")), 0);
        byte b = bArrDecode[0];
        bArrDecode[0] = bArrDecode[3];
        bArrDecode[3] = b;
        byte b2 = bArrDecode[1];
        bArrDecode[1] = bArrDecode[2];
        bArrDecode[2] = b2;
        byte b3 = bArrDecode[4];
        bArrDecode[4] = bArrDecode[5];
        bArrDecode[5] = b3;
        byte b4 = bArrDecode[6];
        bArrDecode[6] = bArrDecode[7];
        bArrDecode[7] = b4;
        return new a(uuid, bArrL, new q[]{new q(true, null, 8, bArrDecode, 0, 0, null)});
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final boolean d(String str) {
        return "ProtectionHeader".equals(str);
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void f(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f18891e = false;
        }
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void j(XmlPullParser xmlPullParser) {
        if ("ProtectionHeader".equals(xmlPullParser.getName())) {
            this.f18891e = true;
            String attributeValue = xmlPullParser.getAttributeValue(null, "SystemID");
            if (attributeValue.charAt(0) == '{' && attributeValue.charAt(attributeValue.length() - 1) == '}') {
                attributeValue = w.f(1, 1, attributeValue);
            }
            this.f18892f = UUID.fromString(attributeValue);
        }
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.manifest.d
    public final void k(XmlPullParser xmlPullParser) {
        if (this.f18891e) {
            this.f18893g = Base64.decode(xmlPullParser.getText(), 0);
        }
    }
}

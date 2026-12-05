package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18676a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18678d;

    public b(int i2, int i3, int i4, String str) {
        this.f18676a = i2;
        this.b = str;
        this.f18677c = i3;
        this.f18678d = i4;
    }

    public static b a(String str) throws ParserException {
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        String[] strArrSplit = str.split(" ", 2);
        com.google.android.exoplayer2.util.c.e(strArrSplit.length == 2);
        String str2 = strArrSplit[0];
        Pattern pattern = x.f18821a;
        try {
            int i3 = Integer.parseInt(str2);
            int i4 = -1;
            String[] strArrSplit2 = strArrSplit[1].trim().split(RemoteSettings.FORWARD_SLASH_STRING, -1);
            com.google.android.exoplayer2.util.c.e(strArrSplit2.length >= 2);
            String str3 = strArrSplit2[1];
            try {
                int i5 = Integer.parseInt(str3);
                if (strArrSplit2.length == 3) {
                    String str4 = strArrSplit2[2];
                    try {
                        i4 = Integer.parseInt(str4);
                    } catch (NumberFormatException e2) {
                        throw ParserException.b(str4, e2);
                    }
                }
                return new b(i3, i5, i4, strArrSplit2[0]);
            } catch (NumberFormatException e3) {
                throw ParserException.b(str3, e3);
            }
        } catch (NumberFormatException e4) {
            throw ParserException.b(str2, e4);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f18676a == bVar.f18676a && this.b.equals(bVar.b) && this.f18677c == bVar.f18677c && this.f18678d == bVar.f18678d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((defpackage.w.b((217 + this.f18676a) * 31, 31, this.b) + this.f18677c) * 31) + this.f18678d;
    }
}

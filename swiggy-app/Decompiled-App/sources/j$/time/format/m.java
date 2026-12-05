package j$.time.format;

import java.text.ParsePosition;

/* JADX INFO: compiled from: r8-map-id-6a07bccd9b735235aadf491cbb1ba4e1fc8055b679eb701dbd045cae7141428e */
/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f87091a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f87092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f87093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m f87094e;

    public m(String str, String str2, m mVar) {
        this.f87091a = str;
        this.b = str2;
        this.f87093d = mVar;
        if (str.isEmpty()) {
            this.f87092c = (char) 65535;
        } else {
            this.f87092c = this.f87091a.charAt(0);
        }
    }

    public final boolean a(String str, String str2) {
        int i2 = 0;
        while (i2 < str.length() && i2 < this.f87091a.length() && b(str.charAt(i2), this.f87091a.charAt(i2))) {
            i2++;
        }
        if (i2 != this.f87091a.length()) {
            m mVarD = d(this.f87091a.substring(i2), this.b, this.f87093d);
            this.f87091a = str.substring(0, i2);
            this.f87093d = mVarD;
            if (i2 >= str.length()) {
                this.b = str2;
                return true;
            }
            this.f87093d.f87094e = d(str.substring(i2), str2, null);
            this.b = null;
            return true;
        }
        if (i2 >= str.length()) {
            this.b = str2;
            return true;
        }
        String strSubstring = str.substring(i2);
        for (m mVar = this.f87093d; mVar != null; mVar = mVar.f87094e) {
            if (b(mVar.f87092c, strSubstring.charAt(0))) {
                return mVar.a(strSubstring, str2);
            }
        }
        m mVarD2 = d(strSubstring, str2, null);
        mVarD2.f87094e = this.f87093d;
        this.f87093d = mVarD2;
        return true;
    }

    public boolean b(char c2, char c3) {
        return c2 == c3;
    }

    public final String c(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int length = charSequence.length();
        if (!e(charSequence, index, length)) {
            return null;
        }
        int length2 = this.f87091a.length() + index;
        m mVar = this.f87093d;
        if (mVar != null && length2 != length) {
            while (!b(mVar.f87092c, charSequence.charAt(length2))) {
                mVar = mVar.f87094e;
                if (mVar == null) {
                }
            }
            parsePosition.setIndex(length2);
            String strC = mVar.c(charSequence, parsePosition);
            if (strC != null) {
                return strC;
            }
        }
        parsePosition.setIndex(length2);
        return this.b;
    }

    public m d(String str, String str2, m mVar) {
        return new m(str, str2, mVar);
    }

    public boolean e(CharSequence charSequence, int i2, int i3) {
        boolean z = charSequence instanceof String;
        String str = this.f87091a;
        if (z) {
            return ((String) charSequence).startsWith(str, i2);
        }
        int length = str.length();
        if (length > i3 - i2) {
            return false;
        }
        int i4 = 0;
        while (true) {
            int i5 = length - 1;
            if (length <= 0) {
                return true;
            }
            int i6 = i4 + 1;
            int i7 = i2 + 1;
            if (!b(this.f87091a.charAt(i4), charSequence.charAt(i2))) {
                return false;
            }
            i2 = i7;
            length = i5;
            i4 = i6;
        }
    }
}

package com.airbnb.lottie.parser.moshi;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import java.io.Closeable;
import java.util.Arrays;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f14492e = new String[128];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14493a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String[] f14494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f14495d;

    static {
        for (int i2 = 0; i2 <= 31; i2++) {
            f14492e[i2] = String.format("\\u%04x", Integer.valueOf(i2));
        }
        String[] strArr = f14492e;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public abstract String E();

    public abstract JsonReader$Token G();

    public final void H(int i2) {
        int i3 = this.f14493a;
        int[] iArr = this.b;
        if (i3 == iArr.length) {
            if (i3 == 256) {
                throw new JsonDataException("Nesting too deep at ".concat(q()));
            }
            this.b = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f14494c;
            this.f14494c = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.f14495d;
            this.f14495d = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.b;
        int i4 = this.f14493a;
        this.f14493a = i4 + 1;
        iArr3[i4] = i2;
    }

    public abstract int I(j jVar);

    public abstract void M();

    public abstract void P();

    public final void Q(String str) throws JsonEncodingException {
        StringBuilder sbZ = l.z(str, " at path ");
        sbZ.append(q());
        throw new JsonEncodingException(sbZ.toString());
    }

    public abstract void a();

    public abstract void d();

    public abstract void e();

    public abstract void k();

    public final String q() {
        int i2 = this.f14493a;
        int[] iArr = this.b;
        String[] strArr = this.f14494c;
        int[] iArr2 = this.f14495d;
        StringBuilder sb = new StringBuilder("$");
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i4 == 1 || i4 == 2) {
                sb.append('[');
                sb.append(iArr2[i3]);
                sb.append(']');
            } else if (i4 == 3 || i4 == 4 || i4 == 5) {
                sb.append(FilenameUtils.EXTENSION_SEPARATOR);
                String str = strArr[i3];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }

    public abstract boolean r();

    public abstract boolean s();

    public abstract double u();

    public abstract int v();
}

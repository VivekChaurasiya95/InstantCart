package androidx.core.provider;

import android.util.Base64;
import androidx.camera.camera2.internal.l;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9813a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9816e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9817f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9818g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9819h;

    public d(int i2) {
        this.f9813a = "com.google.android.gms.fonts";
        this.b = "com.google.android.gms";
        this.f9814c = "Noto Color Emoji Compat";
        this.f9815d = null;
        in.swiggy.android.feature.logout.a.i(i2 != 0);
        this.f9816e = i2;
        this.f9817f = null;
        this.f9818g = null;
        this.f9819h = a("com.google.android.gms.fonts", "com.google.android.gms", "Noto Color Emoji Compat", null, null);
    }

    public static String a(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("-");
        sb.append(str2);
        sb.append("-");
        sb.append(str3);
        return l.w(sb, "-", str4, "-", str5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FontRequest {mProviderAuthority: " + this.f9813a + ", mProviderPackage: " + this.b + ", mQuery: " + this.f9814c + ", mSystemFont: " + this.f9817f + ", mVariationSettings: " + this.f9818g + ", mCertificates:");
        int i2 = 0;
        while (true) {
            List list = this.f9815d;
            if (i2 >= list.size()) {
                sb.append("}");
                sb.append("mCertificatesArray: " + this.f9816e);
                return sb.toString();
            }
            sb.append(" [");
            List list2 = (List) list.get(i2);
            for (int i3 = 0; i3 < list2.size(); i3++) {
                sb.append(" \"");
                sb.append(Base64.encodeToString((byte[]) list2.get(i3), 0));
                sb.append("\"");
            }
            sb.append(" ]");
            i2++;
        }
    }

    public d(String str, String str2, String str3, String str4, String str5, List list) {
        str.getClass();
        this.f9813a = str;
        str2.getClass();
        this.b = str2;
        this.f9814c = str3;
        list.getClass();
        this.f9815d = list;
        this.f9816e = 0;
        this.f9817f = str4;
        this.f9818g = str5;
        this.f9819h = a(str, str2, str3, str4, str5);
    }
}

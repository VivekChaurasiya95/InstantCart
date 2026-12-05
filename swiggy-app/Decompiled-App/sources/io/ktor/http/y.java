package io.ktor.http;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Url f86231k = in.swiggy.android.instamart_widgets.di.b.j("http://localhost");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f86232a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public URLProtocol f86234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f86235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f86236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f86237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f86238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f86239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.v3.d f86240j;

    public y() throws Throwable {
        Throwable th;
        EmptyList emptyList = EmptyList.f87280a;
        w.b.getClass();
        h hVar = v.b;
        emptyList.getClass();
        hVar.getClass();
        this.f86232a = "";
        this.b = false;
        this.f86233c = 0;
        Throwable th2 = null;
        this.f86234d = null;
        this.f86235e = null;
        this.f86236f = null;
        Set set = a.f86120a;
        Charset charset = Charsets.UTF_8;
        charset.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        int length = "".length();
        kotlinx.io.b bVar = new kotlinx.io.b();
        if (length > 0) {
            int i2 = 0;
            do {
                byte[] bArrM = in.swiggy.android.widget.clustercard.di.a.m(charsetEncoderNewEncoder, "", i2, length);
                bVar.v(bArrM.length, bArrM);
                int length2 = bArrM.length;
                if (length2 < 0) {
                    defpackage.e.f("Check failed.");
                    throw null;
                }
                i2 += length2;
            } while (i2 < length);
        }
        a.f(bVar, new in.swiggy.dls.componentkit.orderitemcard.ui.c(sb, 17));
        this.f86237g = sb.toString();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(emptyList, 10));
        Iterator<E> it = emptyList.iterator();
        while (true) {
            int i3 = 1;
            if (!it.hasNext()) {
                this.f86238h = arrayList;
                n nVar = new n(i3);
                for (String str : EmptySet.f87282a) {
                    str.getClass();
                    EmptyList<String> emptyList2 = EmptyList.f87280a;
                    String strE = a.e(str, false);
                    ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(emptyList2, 10));
                    for (String str2 : emptyList2) {
                        str2.getClass();
                        arrayList2.add(a.e(str2, true));
                    }
                    nVar.b(strE, arrayList2);
                }
                this.f86239i = nVar;
                this.f86240j = new in.swiggy.dls.do_component_kit.offerwidget.v3.d(nVar, 4);
                return;
            }
            String str3 = (String) it.next();
            str3.getClass();
            StringBuilder sb2 = new StringBuilder();
            Charset charset2 = Charsets.UTF_8;
            int i4 = 0;
            while (i4 < str3.length()) {
                char cCharAt = str3.charAt(i4);
                if (a.b.contains(Character.valueOf(cCharAt)) || a.f86122d.contains(Character.valueOf(cCharAt))) {
                    th = th2;
                    sb2.append(cCharAt);
                    i4++;
                } else {
                    int i5 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                    CharsetEncoder charsetEncoderNewEncoder2 = charset2.newEncoder();
                    charsetEncoderNewEncoder2.getClass();
                    int i6 = i5 + i4;
                    kotlinx.io.b bVar2 = new kotlinx.io.b();
                    if (i4 >= i6) {
                        th = th2;
                        break;
                    }
                    while (true) {
                        byte[] bArrM2 = in.swiggy.android.widget.clustercard.di.a.m(charsetEncoderNewEncoder2, str3, i4, i6);
                        th = th2;
                        bVar2.v(bArrM2.length, bArrM2);
                        int length3 = bArrM2.length;
                        if (length3 < 0) {
                            defpackage.e.f("Check failed.");
                            throw th;
                        }
                        i4 += length3;
                        if (i4 >= i6) {
                            break;
                        } else {
                            th2 = th;
                        }
                    }
                    while (!bVar2.g()) {
                        while (!bVar2.g()) {
                            sb2.append(a.g(bVar2.readByte()));
                        }
                    }
                    i4 = i6;
                }
                th2 = th;
            }
            arrayList.add(sb2.toString());
            th2 = th2;
        }
    }

    public final void a() {
        if (this.f86232a.length() <= 0 && !d().f86106a.equals("file")) {
            Url url = f86231k;
            this.f86232a = url.f86107a;
            if (this.f86234d == null) {
                this.f86234d = url.f86112g;
            }
            if (this.f86233c == 0) {
                e(url.b);
            }
        }
    }

    public final Url b() {
        a();
        URLProtocol uRLProtocol = this.f86234d;
        String str = this.f86232a;
        int i2 = this.f86233c;
        List list = this.f86238h;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.c((String) it.next()));
        }
        w wVarP = in.swiggy.android.orderdetails.utils.b.p((n) this.f86240j.b);
        String strD = a.d(0, 0, 15, this.f86237g);
        String str2 = this.f86235e;
        String strC = str2 != null ? a.c(str2) : null;
        String str3 = this.f86236f;
        return new Url(uRLProtocol, str, i2, arrayList, wVarP, strD, strC, str3 != null ? a.c(str3) : null, c());
    }

    public final String c() {
        a();
        StringBuilder sb = new StringBuilder(256);
        in.swiggy.android.menupage.fragment.g.d(this, sb);
        return sb.toString();
    }

    public final URLProtocol d() {
        URLProtocol uRLProtocol = this.f86234d;
        if (uRLProtocol != null) {
            return uRLProtocol;
        }
        URLProtocol uRLProtocol2 = URLProtocol.f86104c;
        return URLProtocol.f86104c;
    }

    public final void e(int i2) {
        if (i2 < 0 || i2 >= 65536) {
            kotlinx.io.a.q(androidx.camera.camera2.internal.l.i(i2, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
        } else {
            this.f86233c = i2;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(256);
        in.swiggy.android.menupage.fragment.g.d(this, sb);
        return sb.toString();
    }
}

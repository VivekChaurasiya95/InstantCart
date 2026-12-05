package org.jose4j.jwx;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.nux.databinding.a0;
import java.security.Key;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.jose4j.jwa.d;
import org.jose4j.jwe.k;
import org.jose4j.jws.g;
import org.jose4j.lang.JoseException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f90249j = new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a0 f90250a = new a0((byte) 0, 23);
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f90251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Key f90252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f90253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f90254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f90255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f90256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.compose.factory.a f90257i;

    public c() {
        b bVar = new b();
        bVar.f90246a = new a0((byte) 0, 23);
        bVar.b = new LinkedHashMap();
        this.b = bVar;
        this.f90253e = true;
        this.f90255g = d.f90182c;
        this.f90256h = Collections.EMPTY_SET;
        this.f90257i = f90249j;
    }

    public static void b(String str, String str2) {
        if (str == null || str.length() == 0) {
            throw new JoseException(w.D("The ", str2, " cannot be empty."));
        }
    }

    public static c c(String str) throws JoseException {
        c gVar;
        if (str.startsWith("{")) {
            throw new JoseException("The JOSE Compact Serialization is period delimited series of base64url-encoded values, which cannot start with \"{\"");
        }
        String[] strArrA = a.a(str);
        if (strArrA.length == 5) {
            gVar = new k();
        } else {
            if (strArrA.length != 3) {
                throw new JoseException(l.r(new StringBuilder("Invalid JOSE Compact Serialization. Expecting either 3 or 5 parts for JWS or JWE respectively but was "), strArrA.length, CLConstants.DOT_SALT_DELIMETER));
            }
            gVar = new g();
        }
        gVar.g(strArrA);
        gVar.f90254f = str;
        return gVar;
    }

    public final void a() throws JoseException {
        List<String> listAsList;
        Object obj = this.b.b.get("crit");
        if (obj != null) {
            if (obj instanceof List) {
                listAsList = (List) obj;
            } else {
                if (!(obj instanceof String[])) {
                    throw new JoseException("crit header value not an array (" + obj.getClass() + ").");
                }
                listAsList = Arrays.asList((String[]) obj);
            }
            for (String str : listAsList) {
                if (!this.f90256h.contains(str) && !e(str)) {
                    throw new JoseException(w.D("Unrecognized header '", str, "' marked as critical."));
                }
            }
        }
    }

    public final String d() {
        b bVar = this.b;
        if (bVar.f90248d == null) {
            String strA = bVar.a();
            a0 a0Var = bVar.f90246a;
            a0Var.getClass();
            bVar.f90248d = ((org.jose4j.base64url.internal.apache.commons.codec.binary.a) a0Var.b).d(org.jose4j.lang.a.d(strA, "UTF-8"));
        }
        return bVar.f90248d;
    }

    public boolean e(String str) {
        return false;
    }

    public void f() {
    }

    public abstract void g(String[] strArr);

    public final void h(String str) {
        b(str, "Encoded Header");
        b bVar = this.b;
        bVar.f90248d = str;
        String strE = org.jose4j.lang.a.e("UTF-8", ((org.jose4j.base64url.internal.apache.commons.codec.binary.a) bVar.f90246a.b).b(str));
        bVar.f90247c = strE;
        bVar.b = org.jose4j.json.b.a(strE);
    }

    public final void i(Key key) {
        Key key2 = this.f90252d;
        if (key != null ? key2 == null || !key.equals(key2) : key2 != null) {
            f();
        }
        this.f90252d = key;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(this.b.a());
        if (this.f90254f != null) {
            sb.append("->");
            sb.append(this.f90254f);
        }
        return sb.toString();
    }
}

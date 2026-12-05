package in.swiggy.kmm.asseturlbuilder.util;

import androidx.compose.foundation.gestures.k0;
import com.google.firebase.sessions.settings.RemoteSettings;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f84702d = new f(null, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f84703e = new f("", "");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f84704c;

    public final String a() {
        if (this.f84693a != "NOT CACHED") {
            return this.f84693a;
        }
        int i2 = a.b;
        String strD = in.swiggy.dls.componentkit.view.recycler.c.d(this.b, RemoteSettings.FORWARD_SLASH_STRING);
        this.f84693a = strD;
        return strD;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g b() {
        g gVar;
        g gVar2 = this.f84704c;
        if (gVar2 != null) {
            return gVar2;
        }
        String strA = a();
        if (strA == null) {
            g gVar3 = g.f84705c;
            this.f84704c = gVar3;
            return gVar3;
        }
        int i2 = 0;
        k0 k0Var = new k0(15, (boolean) (0 == true ? 1 : 0));
        while (true) {
            int iQ = StringsKt.Q(strA, IOUtils.DIR_SEPARATOR_UNIX, i2, 4);
            if (iQ <= -1) {
                break;
            }
            if (i2 < iQ) {
                int i3 = a.b;
                String strB = in.swiggy.dls.componentkit.view.recycler.c.b(strA.substring(i2, iQ));
                if (strB != null) {
                    k0Var.d(strB);
                }
            }
            i2 = iQ + 1;
        }
        if (i2 < strA.length()) {
            int i4 = a.b;
            String strB2 = in.swiggy.dls.componentkit.view.recycler.c.b(strA.substring(i2));
            if (strB2 != null) {
                k0Var.d(strB2);
            }
        }
        if (((String[]) k0Var.f3388c) == null) {
            gVar = g.f84705c;
        } else {
            try {
                g gVar4 = new g((String[]) k0Var.f3388c, k0Var.b);
                k0Var.f3388c = null;
                gVar = gVar4;
            } catch (Throwable th) {
                k0Var.f3388c = null;
                throw th;
            }
        }
        this.f84704c = gVar;
        return gVar;
    }
}

package coil.fetch;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import coil.request.n;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13190a;

    public /* synthetic */ a(int i2) {
        this.f13190a = i2;
    }

    @Override // coil.fetch.g
    public final h a(Object obj, n nVar, coil.g gVar) {
        int i2 = 1;
        int i3 = 0;
        switch (this.f13190a) {
            case 0:
                Uri uri = (Uri) obj;
                if (coil.util.h.d(uri)) {
                    return new b(uri, nVar, i3);
                }
                return null;
            case 1:
                return new c((Bitmap) obj, nVar, i3);
            case 2:
                return new c((ByteBuffer) obj, nVar, i2);
            case 3:
                Uri uri2 = (Uri) obj;
                if (Intrinsics.e(uri2.getScheme(), FirebaseAnalytics.Param.CONTENT)) {
                    return new d(uri2, nVar);
                }
                return null;
            case 4:
                return new c((Drawable) obj, nVar, 2);
            case 5:
                return new i((File) obj);
            case 6:
                Uri uri3 = (Uri) obj;
                if (Intrinsics.e(uri3.getScheme(), "android.resource")) {
                    return new b(uri3, nVar, i2);
                }
                return null;
            case 7:
                String str = (String) obj;
                nVar.getClass();
                if (x.x(str, "http://", false) || x.x(str, "https://", false)) {
                    return new in.swiggy.android.commonsui.utils.coil.b(str, nVar);
                }
                return null;
            case 8:
                Uri uri4 = (Uri) obj;
                nVar.getClass();
                String string = uri4.toString();
                string.getClass();
                if (!x.x(string, "http://", false)) {
                    String string2 = uri4.toString();
                    string2.getClass();
                    if (!x.x(string2, "https://", false)) {
                        return null;
                    }
                }
                String string3 = uri4.toString();
                string3.getClass();
                return new in.swiggy.android.commonsui.utils.coil.b(string3, nVar);
            case 9:
                return b((String) obj, nVar, gVar);
            default:
                nVar.getClass();
                a aVar = new a(9);
                String string4 = ((Uri) obj).toString();
                string4.getClass();
                return aVar.b(string4, nVar, gVar);
        }
    }

    public h b(String str, n nVar, coil.g gVar) {
        int iQ;
        str.getClass();
        nVar.getClass();
        String str2 = null;
        if (x.x(str, "data:", false) && (iQ = StringsKt.Q(str, ',', 0, 6)) != -1) {
            String strSubstring = str.substring(5, iQ);
            String strN0 = StringsKt.n0(strSubstring, ';');
            if (x.x(strN0, "image/", false)) {
                if (strN0.equals("image/svg+xml")) {
                    str2 = "image/svg+xml";
                } else if (StringsKt.K(strSubstring, "base64", false)) {
                    str2 = strN0;
                }
                Context applicationContext = nVar.f13364a.getApplicationContext();
                applicationContext.getClass();
                return new in.swiggy.android.commonsui.utils.coil.c(applicationContext, str, str2);
            }
        }
        return null;
    }
}

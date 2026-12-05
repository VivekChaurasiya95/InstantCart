package coil.util;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.webkit.MimeTypeMap;
import androidx.work.impl.model.p;
import coil.request.w;
import coil.size.Scale;
import java.io.Closeable;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Headers;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Bitmap.Config[] f13422a;
    public static final Bitmap.Config b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Headers f13423c;

    static {
        int i2 = Build.VERSION.SDK_INT;
        f13422a = i2 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        b = i2 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
        f13423c = new Headers.Builder().build();
    }

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        String strO0 = StringsKt.o0(StringsKt.o0(str, '#'), '?');
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, StringsKt.k0(IOUtils.DIR_SEPARATOR_UNIX, strO0, strO0), ""));
    }

    public static final w c(View view) {
        w wVar;
        Object tag = view.getTag(coil.base.a.coil_request_manager);
        w wVar2 = tag instanceof w ? (w) tag : null;
        if (wVar2 != null) {
            return wVar2;
        }
        synchronized (view) {
            try {
                Object tag2 = view.getTag(coil.base.a.coil_request_manager);
                wVar = tag2 instanceof w ? (w) tag2 : null;
                if (wVar == null) {
                    wVar = new w(view);
                    view.addOnAttachStateChangeListener(wVar);
                    view.setTag(coil.base.a.coil_request_manager, wVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    public static final boolean d(Uri uri) {
        return Intrinsics.e(uri.getScheme(), "file") && Intrinsics.e((String) CollectionsKt.firstOrNull(uri.getPathSegments()), "android_asset");
    }

    public static final int e(in.swiggy.android.discovery.viewmodels.l lVar, Scale scale) {
        if (lVar instanceof coil.size.a) {
            return ((coil.size.a) lVar).f13397c;
        }
        int i2 = g.b[scale.ordinal()];
        if (i2 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i2 == 2) {
            return Integer.MAX_VALUE;
        }
        p.j();
        return 0;
    }
}

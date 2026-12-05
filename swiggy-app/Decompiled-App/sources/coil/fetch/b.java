package coil.fetch;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.util.TypedValue;
import android.webkit.MimeTypeMap;
import androidx.core.content.res.m;
import androidx.work.impl.model.p;
import coil.decode.DataSource;
import coil.decode.o;
import coil.request.n;
import com.facebook.internal.x;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.File;
import java.io.IOException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.k0;
import org.apache.commons.io.IOUtils;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13191a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n f13192c;

    public /* synthetic */ b(Uri uri, n nVar, int i2) {
        this.f13191a = i2;
        this.b = uri;
        this.f13192c = nVar;
    }

    @Override // coil.fetch.h
    public final Object a(kotlin.coroutines.d dVar) throws XmlPullParserException, IOException {
        Drawable drawable;
        int i2 = this.f13191a;
        Uri uri = this.b;
        n nVar = this.f13192c;
        boolean z = true;
        switch (i2) {
            case 0:
                String strB0 = CollectionsKt.b0(CollectionsKt.P(uri.getPathSegments(), 1), RemoteSettings.FORWARD_SLASH_STRING, null, null, null, 62);
                k0 k0Var = new k0(x.G0(nVar.f13364a.getAssets().open(strB0)));
                Context context = nVar.f13364a;
                uri.getLastPathSegment().getClass();
                coil.decode.a aVar = new coil.decode.a();
                Bitmap.Config[] configArr = coil.util.h.f13422a;
                File cacheDir = context.getCacheDir();
                cacheDir.mkdirs();
                return new l(new o(k0Var, cacheDir, aVar), coil.util.h.b(MimeTypeMap.getSingleton(), strB0), DataSource.DISK);
            default:
                String authority = uri.getAuthority();
                if (authority == null || StringsKt.T(authority)) {
                    authority = null;
                }
                if (authority == null) {
                    defpackage.e.f(Intrinsics.i(uri, "Invalid android.resource URI: "));
                    return null;
                }
                String str = (String) CollectionsKt.d0(uri.getPathSegments());
                Integer intOrNull = str == null ? null : StringsKt.toIntOrNull(str);
                if (intOrNull == null) {
                    defpackage.e.f(Intrinsics.i(uri, "Invalid android.resource URI: "));
                    return null;
                }
                int iIntValue = intOrNull.intValue();
                Context context2 = nVar.f13364a;
                Resources resources = authority.equals(context2.getPackageName()) ? context2.getResources() : context2.getPackageManager().getResourcesForApplication(authority);
                TypedValue typedValue = new TypedValue();
                resources.getValue(iIntValue, typedValue, true);
                CharSequence charSequence = typedValue.string;
                String strB = coil.util.h.b(MimeTypeMap.getSingleton(), charSequence.subSequence(StringsKt.V(charSequence, IOUtils.DIR_SEPARATOR_UNIX, 0, 6), charSequence.length()).toString());
                if (!Intrinsics.e(strB, "text/xml")) {
                    TypedValue typedValue2 = new TypedValue();
                    k0 k0Var2 = new k0(x.G0(resources.openRawResource(iIntValue, typedValue2)));
                    coil.decode.n nVar2 = new coil.decode.n(typedValue2.density);
                    File cacheDir2 = context2.getCacheDir();
                    cacheDir2.mkdirs();
                    return new l(new o(k0Var2, cacheDir2, nVar2), strB, DataSource.DISK);
                }
                if (authority.equals(context2.getPackageName())) {
                    drawable = com.bumptech.glide.e.q(context2, iIntValue);
                    if (drawable == null) {
                        p.g(Intrinsics.i(intOrNull, "Invalid resource ID: "));
                        return null;
                    }
                } else {
                    XmlResourceParser xml = resources.getXml(iIntValue);
                    int next = xml.next();
                    while (next != 2 && next != 1) {
                        next = xml.next();
                    }
                    if (next != 2) {
                        throw new XmlPullParserException("No start tag found.");
                    }
                    Resources.Theme theme = context2.getTheme();
                    ThreadLocal threadLocal = m.f9736a;
                    drawable = resources.getDrawable(iIntValue, theme);
                    if (drawable == null) {
                        p.g(Intrinsics.i(intOrNull, "Invalid resource ID: "));
                        return null;
                    }
                }
                if (!(drawable instanceof VectorDrawable) && !(drawable instanceof androidx.vectordrawable.graphics.drawable.p)) {
                    z = false;
                }
                if (z) {
                    drawable = new BitmapDrawable(context2.getResources(), coil.util.c.b(drawable, nVar.b, nVar.f13365c, nVar.f13366d, nVar.f13367e));
                }
                return new e(drawable, z, DataSource.DISK);
        }
    }
}

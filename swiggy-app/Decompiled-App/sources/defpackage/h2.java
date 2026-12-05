package defpackage;

import android.app.WallpaperInfo;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Base64;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.facebook.appevents.iap.t;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.ByteArrayOutputStream;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes5.dex */
public final class h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27493a;
    public final WallpaperManager b;

    public h2(Context context) {
        Deobfuscator$devicefingerprint$Release.getString(-14840962602371L);
        context.getClass();
        this.f27493a = context;
        this.b = WallpaperManager.getInstance(context);
    }

    public final WallpaperInfo a() {
        try {
            int i2 = Build.VERSION.SDK_INT;
            WallpaperManager wallpaperManager = this.b;
            if (i2 > 33) {
                return wallpaperManager.getWallpaperInfo();
            }
            a aVar = b2.z;
            Context context = this.f27493a;
            List listC = z.c(Deobfuscator$devicefingerprint$Release.getString(-15218919724419L));
            aVar.getClass();
            if (a.f(context, listC)) {
                return wallpaperManager.getWallpaperInfo();
            }
            return null;
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return null;
        }
    }

    public final String b() {
        String strEncodeToString;
        String string = Deobfuscator$devicefingerprint$Release.getString(-14875322340739L);
        try {
            int i2 = Build.VERSION.SDK_INT;
            WallpaperManager wallpaperManager = this.b;
            Context context = this.f27493a;
            if (i2 < 33) {
                a aVar = b2.z;
                List listC = z.c(Deobfuscator$devicefingerprint$Release.getString(-14879617308035L));
                aVar.getClass();
                if (a.f(context, listC)) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Drawable drawable = wallpaperManager.getDrawable();
                    Deobfuscator$devicefingerprint$Release.getString(-15382128481667L);
                    drawable.getClass();
                    t.S(drawable, 0, 0, 7).compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                    strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    Deobfuscator$devicefingerprint$Release.getString(-15493797631363L);
                    strEncodeToString.getClass();
                    return strEncodeToString;
                }
                return Deobfuscator$devicefingerprint$Release.getString(-15214624757123L);
            }
            a aVar2 = b2.z;
            List listC2 = z.c(Deobfuscator$devicefingerprint$Release.getString(-15055710967171L));
            aVar2.getClass();
            if (a.f(context, listC2)) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Drawable drawable2 = wallpaperManager.getDrawable();
                Deobfuscator$devicefingerprint$Release.getString(-15382128481667L);
                drawable2.getClass();
                t.S(drawable2, 0, 0, 7).compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 0);
                Deobfuscator$devicefingerprint$Release.getString(-15493797631363L);
                strEncodeToString.getClass();
                return strEncodeToString;
            }
            return Deobfuscator$devicefingerprint$Release.getString(-15214624757123L);
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return string;
        }
    }
}

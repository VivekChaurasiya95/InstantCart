package defpackage;

import android.content.Context;
import android.os.Build;
import com.bureau.devicefingerprint.tools.ExceptionSafeExecutorKt;
import com.bureau.devicefingerprint.tools.NDKMappers;
import in.swiggy.dls.componentkit.restaurantlist.usecase.a;
import io.michaelrocks.paranoid.Deobfuscator$devicefingerprint$Release;
import java.io.File;
import java.util.List;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27413a;
    public final NDKMappers b;

    public e2(Context context, NDKMappers nDKMappers) {
        Deobfuscator$devicefingerprint$Release.getString(-46022425171331L);
        context.getClass();
        Deobfuscator$devicefingerprint$Release.getString(-46056784909699L);
        nDKMappers.getClass();
        this.f27413a = context;
        this.b = nDKMappers;
    }

    public final boolean a() {
        try {
            String absolutePath = this.f27413a.getFilesDir().getAbsolutePath();
            return this.b.isPathReallyExist(absolutePath) == -1 || !new File(absolutePath).exists();
        } catch (Throwable th) {
            ExceptionSafeExecutorKt.logError(th);
            return false;
        }
    }

    public final boolean b() {
        int i2 = Build.VERSION.SDK_INT;
        Context context = this.f27413a;
        if (i2 >= 26) {
            a aVar = b2.z;
            List listC = z.c(Deobfuscator$devicefingerprint$Release.getString(-46104029549955L));
            aVar.getClass();
            return a.f(context, listC) || a.f(context, z.c(Deobfuscator$devicefingerprint$Release.getString(-46288713143683L)));
        }
        a aVar2 = b2.z;
        List listC2 = z.c(Deobfuscator$devicefingerprint$Release.getString(-46477691704707L));
        aVar2.getClass();
        return a.f(context, listC2);
    }
}

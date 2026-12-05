package in.swiggy.android.screenshotcapture.internal.image;

import android.graphics.Bitmap;
import android.os.Build;
import androidx.work.impl.model.p;
import in.swiggy.android.screenshotcapture.kit.ImageFormat;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.z;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f63105a = a0.j(60, 45, 35, 25);

    public static a a(Bitmap bitmap, in.swiggy.android.screenshotcapture.kit.a aVar) {
        Bitmap.CompressFormat compressFormat;
        byte[] byteArray;
        bitmap.getClass();
        aVar.getClass();
        ImageFormat imageFormat = aVar.f63318e;
        int i2 = aVar.f63317d;
        int i3 = b.f63104a[imageFormat.ordinal()];
        if (i3 == 1) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else {
            if (i3 != 2) {
                p.j();
                return null;
            }
            compressFormat = Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
        }
        int iD = r.d(i2, 10, 100);
        List listC = z.c(Integer.valueOf(iD));
        List list = f63105a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Number) obj).intValue() < iD) {
                arrayList.add(obj);
            }
        }
        Iterator it = CollectionsKt.j0(arrayList, listC).iterator();
        byte[] bArr = null;
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(131072);
                try {
                    byteArray = bitmap.compress(compressFormat, iIntValue, byteArrayOutputStream) ? byteArrayOutputStream.toByteArray() : null;
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(byteArrayOutputStream, th);
                        throw th2;
                    }
                }
            } catch (Exception unused) {
                byteArray = null;
            }
            if (byteArray != null) {
                if (bArr == null || byteArray.length < bArr.length) {
                    bArr = byteArray;
                }
                if (byteArray.length <= aVar.f63319f) {
                    return new a(byteArray, imageFormat);
                }
            }
        }
        return bArr == null ? new a(new byte[0], imageFormat) : new a(bArr, imageFormat);
    }
}

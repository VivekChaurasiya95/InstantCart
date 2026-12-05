package coil3.fetch;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.work.impl.model.p;
import coil3.decode.DataSource;
import coil3.request.l;
import coil3.t;
import com.facebook.internal.x;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f13601a;
    public final l b;

    public f(t tVar, l lVar) {
        this.f13601a = tVar;
        this.b = lVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a2  */
    @Override // coil3.fetch.i
    public final Object a(kotlin.coroutines.d dVar) throws FileNotFoundException {
        AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor;
        List listC;
        int size;
        Bundle bundle;
        t tVar = this.f13601a;
        Uri uri = Uri.parse(tVar.f13870a);
        l lVar = this.b;
        ContentResolver contentResolver = lVar.f13830a.getContentResolver();
        String str = tVar.f13872d;
        if (Intrinsics.e(str, "com.android.contacts") && Intrinsics.e(CollectionsKt.d0(coil3.l.c(tVar)), "display_photo")) {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                p.h(uri, "Unable to find a contact photo associated with '", "'.");
                return null;
            }
        } else if (Build.VERSION.SDK_INT >= 29 && Intrinsics.e(str, "media") && (size = (listC = coil3.l.c(tVar)).size()) >= 3 && Intrinsics.e(listC.get(size - 3), "audio") && Intrinsics.e(listC.get(size - 2), "albums")) {
            coil3.size.f fVar = lVar.b;
            coil3.size.c cVar = fVar.f13849a;
            coil3.size.a aVar = cVar instanceof coil3.size.a ? (coil3.size.a) cVar : null;
            if (aVar != null) {
                int i2 = aVar.f13846a;
                coil3.size.c cVar2 = fVar.b;
                coil3.size.a aVar2 = cVar2 instanceof coil3.size.a ? (coil3.size.a) cVar2 : null;
                if (aVar2 != null) {
                    int i3 = aVar2.f13846a;
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(i2, i3));
                } else {
                    bundle = null;
                }
            } else {
                bundle = null;
            }
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                p.h(uri, "Unable to find a music thumbnail associated with '", "'.");
                return null;
            }
        } else {
            assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                p.h(uri, "Unable to open '", "'.");
                return null;
            }
        }
        return new k(new coil3.decode.p(new k0(x.G0(assetFileDescriptorOpenAssetFileDescriptor.createInputStream())), lVar.f13834f, new coil3.decode.e(assetFileDescriptorOpenAssetFileDescriptor)), contentResolver.getType(uri), DataSource.DISK);
    }
}

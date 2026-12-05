package coil.fetch;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.work.impl.model.p;
import coil.decode.DataSource;
import coil.decode.o;
import coil.request.n;
import com.facebook.internal.x;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.k0;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f13195a;
    public final n b;

    public d(Uri uri, n nVar) {
        this.f13195a = uri;
        this.b = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0090  */
    @Override // coil.fetch.h
    public final Object a(kotlin.coroutines.d dVar) throws FileNotFoundException {
        InputStream inputStreamOpenInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        n nVar = this.b;
        Context context = nVar.f13364a;
        coil.size.f fVar = nVar.f13365c;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = this.f13195a;
        if (Intrinsics.e(uri.getAuthority(), "com.android.contacts") && Intrinsics.e(uri.getLastPathSegment(), "display_photo")) {
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
            inputStreamOpenInputStream = assetFileDescriptorOpenAssetFileDescriptor == null ? null : assetFileDescriptorOpenAssetFileDescriptor.createInputStream();
            if (inputStreamOpenInputStream == null) {
                p.h(uri, "Unable to find a contact photo associated with '", "'.");
                return null;
            }
        } else if (Build.VERSION.SDK_INT >= 29 && Intrinsics.e(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && Intrinsics.e(pathSegments.get(size - 3), "audio") && Intrinsics.e(pathSegments.get(size - 2), "albums")) {
            in.swiggy.android.discovery.viewmodels.l lVar = fVar.f13400a;
            coil.size.a aVar = lVar instanceof coil.size.a ? (coil.size.a) lVar : null;
            Integer numValueOf = aVar == null ? null : Integer.valueOf(aVar.f13397c);
            if (numValueOf == null) {
                bundle = null;
            } else {
                int iIntValue = numValueOf.intValue();
                in.swiggy.android.discovery.viewmodels.l lVar2 = fVar.b;
                coil.size.a aVar2 = lVar2 instanceof coil.size.a ? (coil.size.a) lVar2 : null;
                Integer numValueOf2 = aVar2 == null ? null : Integer.valueOf(aVar2.f13397c);
                if (numValueOf2 == null) {
                    bundle = null;
                } else {
                    int iIntValue2 = numValueOf2.intValue();
                    bundle = new Bundle(1);
                    bundle.putParcelable("android.content.extra.SIZE", new Point(iIntValue, iIntValue2));
                }
            }
            AssetFileDescriptor assetFileDescriptorOpenTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
            inputStreamOpenInputStream = assetFileDescriptorOpenTypedAssetFile == null ? null : assetFileDescriptorOpenTypedAssetFile.createInputStream();
            if (inputStreamOpenInputStream == null) {
                p.h(uri, "Unable to find a music thumbnail associated with '", "'.");
                return null;
            }
        } else {
            inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                p.h(uri, "Unable to open '", "'.");
                return null;
            }
        }
        k0 k0Var = new k0(x.G0(inputStreamOpenInputStream));
        Context context2 = nVar.f13364a;
        coil.decode.a aVar3 = new coil.decode.a();
        Bitmap.Config[] configArr = coil.util.h.f13422a;
        File cacheDir = context2.getCacheDir();
        cacheDir.mkdirs();
        return new l(new o(k0Var, cacheDir, aVar3), contentResolver.getType(uri), DataSource.DISK);
    }
}

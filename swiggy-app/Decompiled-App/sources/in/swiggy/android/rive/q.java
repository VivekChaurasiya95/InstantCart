package in.swiggy.android.rive;

import app.rive.runtime.kotlin.core.FileAsset;
import app.rive.runtime.kotlin.core.FileAssetLoader;
import defpackage.w;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends FileAssetLoader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.service.a f62955a;
    public final d0 b;

    public q(in.swiggy.android.tejas.feature.home.grid.service.a aVar, d0 d0Var) {
        aVar.getClass();
        d0Var.getClass();
        this.f62955a = aVar;
        this.b = d0Var;
    }

    @Override // app.rive.runtime.kotlin.core.FileAssetLoader
    public final boolean loadContents(FileAsset fileAsset, byte[] bArr) {
        fileAsset.getClass();
        bArr.getClass();
        if (bArr.length != 0) {
            try {
                fileAsset.decode(bArr);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
        int length = fileAsset.getCdnUrl().length();
        d0 d0Var = this.b;
        if (length > 0) {
            kotlinx.coroutines.n.w(d0Var, null, null, new SwiggyRiveAssetLoader$loadContents$1(fileAsset, this, null), 3);
            return true;
        }
        if (fileAsset.getUniqueFilename().length() <= 0) {
            return false;
        }
        kotlinx.coroutines.n.w(d0Var, null, null, new SwiggyRiveAssetLoader$loadContents$2(fileAsset, this, w.k("https://media-assets.swiggy.com/android/static-assets/hcms/remoterive/", fileAsset.getUniqueFilename()), null), 3);
        return true;
    }
}

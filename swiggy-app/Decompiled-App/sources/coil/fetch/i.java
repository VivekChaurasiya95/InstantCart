package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.decode.DataSource;
import java.io.File;
import kotlin.text.StringsKt;
import okio.e0;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f13198a;

    public i(File file) {
        this.f13198a = file;
    }

    @Override // coil.fetch.h
    public final Object a(kotlin.coroutines.d dVar) {
        String str = e0.b;
        File file = this.f13198a;
        coil.decode.l lVarR = in.swiggy.android.feature.egregiouscart.d.r(in.swiggy.dls.componentkit.view.recycler.c.g(file), null, 14);
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String name = file.getName();
        name.getClass();
        return new l(lVarR, singleton.getMimeTypeFromExtension(StringsKt.k0(FilenameUtils.EXTENSION_SEPARATOR, name, "")), DataSource.DISK);
    }
}

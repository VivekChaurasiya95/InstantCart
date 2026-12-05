package in.swiggy.android.cachemanager.datacleaner;

import android.content.Context;
import com.google.android.gms.common.api.internal.e0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.nio.file.LinkOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.a0;
import kotlin.jvm.internal.q;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.m;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okio.b0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30834a;
    public final IFeatureFlags b;

    public c(Context context, IFeatureFlags iFeatureFlags) {
        context.getClass();
        iFeatureFlags.getClass();
        this.f30834a = context;
        this.b = iFeatureFlags;
    }

    @Override // in.swiggy.android.cachemanager.datacleaner.a
    public final void clean() {
        Iterable<String> iterable;
        File file;
        String value = this.b.getValue("paths_to_be_cleaned");
        if (value != null) {
            try {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                e0 e0Var = aVar.b;
                m mVar = KTypeProjection.f87500c;
                a0 a0VarC = q.c(String.class);
                mVar.getClass();
                iterable = (List) aVar.b(value, b0.f(e0Var, q.d(List.class, m.a(a0VarC))));
            } catch (Exception unused) {
                iterable = EmptyList.f87280a;
            }
            if (iterable != null) {
                ArrayList<File> arrayList = new ArrayList();
                for (String str : iterable) {
                    if (str == null) {
                        file = null;
                    } else {
                        boolean zX = x.x(str, "cache", false);
                        Context context = this.f30834a;
                        file = zX ? new File(context.getCacheDir(), StringsKt.j0(str, "cache/", str)) : x.x(str, "files", false) ? new File(context.getFilesDir(), StringsKt.j0(str, "files/", str)) : new File(context.getDataDir(), str);
                    }
                    if (file != null) {
                        arrayList.add(file);
                    }
                }
                for (File file2 : arrayList) {
                    try {
                        if (FileUtils.isDirectory(file2, new LinkOption[0])) {
                            FileUtils.deleteDirectory(file2);
                        } else if (file2.exists()) {
                            FileUtils.delete(file2);
                        }
                    } catch (Exception e2) {
                        w.i("PathCleaner", "Error deleting file: " + file2.getAbsolutePath(), e2);
                    }
                }
            }
        }
    }
}

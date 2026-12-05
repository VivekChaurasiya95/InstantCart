package in.swiggy.android.cachemanager.datacleaner;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.text.x;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30833a;

    public b(Context context) {
        context.getClass();
        this.f30833a = context;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    @Override // in.swiggy.android.cachemanager.datacleaner.a
    public final void clean() throws IOException {
        File[] fileArrListFiles;
        File cacheDir = this.f30833a.getCacheDir();
        if (cacheDir == null || (fileArrListFiles = cacheDir.listFiles()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file != null && !file.isDirectory()) {
                String name = file.getName();
                name.getClass();
                if (x.p(name, ".0", false)) {
                    arrayList.add(file);
                } else {
                    String name2 = file.getName();
                    name2.getClass();
                    if (x.p(name2, ".1", false)) {
                        arrayList.add(file);
                    }
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            FileUtils.delete((File) it.next());
        }
    }
}

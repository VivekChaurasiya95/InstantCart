package androidx.datastore.core;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements v {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f10318c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f10319d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f10320a = FileStorage$1.b;
    public final Function0 b;

    public m(Function0 function0) {
        this.b = function0;
    }

    @Override // androidx.datastore.core.v
    public final w a() throws IOException {
        File canonicalFile = ((File) this.b.invoke()).getCanonicalFile();
        synchronized (f10319d) {
            String absolutePath = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = f10318c;
            if (linkedHashSet.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            absolutePath.getClass();
            linkedHashSet.add(absolutePath);
        }
        return new n(canonicalFile, (t) this.f10320a.invoke(canonicalFile), new FileStorage$createConnection$2(canonicalFile));
    }
}

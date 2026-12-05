package in.swiggy.android.tejas.network;

import java.io.File;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    @NotNull
    private final File cacheDirectory;
    private final long cacheMaxAgeInSeconds;
    private final long cacheSizeInMb;

    public d(File file) {
        file.getClass();
        this.cacheDirectory = file;
        this.cacheSizeInMb = 15728640L;
        this.cacheMaxAgeInSeconds = 30L;
    }

    public final File a() {
        return this.cacheDirectory;
    }

    public final long b() {
        return this.cacheSizeInMb;
    }
}

package androidx.core.os;

import android.os.ext.SdkExtensions;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f9795a = new a();

    private a() {
    }

    public final int a(int i2) {
        return SdkExtensions.getExtensionVersion(i2);
    }
}

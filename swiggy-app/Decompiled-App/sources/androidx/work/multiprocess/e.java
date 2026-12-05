package androidx.work.multiprocess;

import android.os.IInterface;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public interface e extends IInterface {
    public static final String W0 = "androidx$work$multiprocess$IWorkManagerImpl".replace('$', FilenameUtils.EXTENSION_SEPARATOR);

    void A(byte[] bArr, g gVar);

    void c(String str, g gVar);

    void f(byte[] bArr, g gVar);

    void w0(String str, g gVar);

    void y(String str, byte[] bArr, g gVar);
}

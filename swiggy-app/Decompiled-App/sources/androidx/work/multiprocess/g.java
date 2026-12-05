package androidx.work.multiprocess;

import android.os.IInterface;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes.dex */
public interface g extends IInterface {
    public static final String X0 = "androidx$work$multiprocess$IWorkManagerImplCallback".replace('$', FilenameUtils.EXTENSION_SEPARATOR);

    void d0(String str);

    void p0(byte[] bArr);
}

package androidx.room;

import android.os.IInterface;
import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes3.dex */
public interface f extends IInterface {
    public static final String O0 = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', FilenameUtils.EXTENSION_SEPARATOR);

    void i(String[] strArr);
}

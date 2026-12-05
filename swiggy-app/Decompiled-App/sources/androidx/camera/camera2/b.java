package androidx.camera.camera2;

import android.content.Context;
import androidx.camera.camera2.internal.e;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b {
    public static e a(Context context, Object obj, LinkedHashSet linkedHashSet) throws InitializationException {
        try {
            return new e(context, obj, linkedHashSet);
        } catch (CameraUnavailableException e2) {
            throw new InitializationException(e2);
        }
    }
}

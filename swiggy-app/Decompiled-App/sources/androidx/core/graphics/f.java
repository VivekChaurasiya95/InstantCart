package androidx.core.graphics;

import android.content.Context;
import android.graphics.fonts.Font;
import android.media.MediaRecorder;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class f {
    public static /* synthetic */ Font.Builder a(Font font) {
        return new Font.Builder(font);
    }

    public static /* synthetic */ MediaRecorder b(Context context) {
        return new MediaRecorder(context);
    }
}

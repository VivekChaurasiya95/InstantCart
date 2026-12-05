package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import in.swiggy.android.utils.c0;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements androidx.startup.a {
    @Override // androidx.startup.a
    public final Object create(Context context) {
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback(this) { // from class: androidx.profileinstaller.e
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j2) {
                (Build.VERSION.SDK_INT >= 28 ? c0.c(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new f(applicationContext, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new com.google.android.material.shape.e(7);
    }

    @Override // androidx.startup.a
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}

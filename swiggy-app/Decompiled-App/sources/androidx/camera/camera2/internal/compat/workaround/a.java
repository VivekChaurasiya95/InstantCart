package androidx.camera.camera2.internal.compat.workaround;

import androidx.camera.camera2.internal.compat.quirk.AutoFlashUnderExposedQuirk;
import androidx.camera.camera2.internal.compat.quirk.CaptureIntentPreviewQuirk;
import androidx.camera.camera2.internal.compat.quirk.CrashWhenTakingPhotoWithAutoFlashAEModeQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailWithAutoFlashQuirk;
import androidx.camera.camera2.internal.compat.quirk.ImageCaptureFailedForVideoSnapshotQuirk;
import androidx.camera.core.impl.c1;
import androidx.camera.core.impl.f1;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1032a;
    public boolean b;

    public a(f1 f1Var, int i2) {
        boolean z = true;
        switch (i2) {
            case 1:
                this.b = false;
                this.f1032a = f1Var.b(AutoFlashUnderExposedQuirk.class) != null;
                break;
            case 2:
                f1Var.getClass();
                ArrayList arrayList = new ArrayList();
                for (c1 c1Var : f1Var.f1450a) {
                    if (CaptureIntentPreviewQuirk.class.isAssignableFrom(c1Var.getClass())) {
                        arrayList.add(c1Var);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((CaptureIntentPreviewQuirk) it.next()).a()) {
                        this.f1032a = z;
                        this.b = f1Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
                        break;
                    }
                }
                z = false;
                this.f1032a = z;
                this.b = f1Var.a(ImageCaptureFailedForVideoSnapshotQuirk.class);
                break;
            default:
                this.f1032a = f1Var.a(ImageCaptureFailWithAutoFlashQuirk.class);
                this.b = androidx.camera.camera2.internal.compat.quirk.b.f1028a.b(CrashWhenTakingPhotoWithAutoFlashAEModeQuirk.class) != null;
                break;
        }
    }

    public a(boolean z, boolean z2) {
        this.f1032a = z;
        this.b = z2;
    }
}

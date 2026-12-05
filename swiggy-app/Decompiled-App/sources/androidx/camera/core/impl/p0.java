package androidx.camera.core.impl;

import android.util.Size;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface p0 extends g1 {
    public static final c k0 = new c("camerax.core.imageOutput.targetAspectRatio", androidx.camera.core.c.class, null);
    public static final c l0;
    public static final c m0;
    public static final c n0;
    public static final c o0;
    public static final c q0;
    public static final c r0;
    public static final c s0;
    public static final c t0;
    public static final c u0;

    static {
        Class cls = Integer.TYPE;
        l0 = new c("camerax.core.imageOutput.targetRotation", cls, null);
        m0 = new c("camerax.core.imageOutput.appTargetRotation", cls, null);
        n0 = new c("camerax.core.imageOutput.mirrorMode", cls, null);
        o0 = new c("camerax.core.imageOutput.targetResolution", Size.class, null);
        q0 = new c("camerax.core.imageOutput.defaultResolution", Size.class, null);
        r0 = new c("camerax.core.imageOutput.maxResolution", Size.class, null);
        s0 = new c("camerax.core.imageOutput.supportedResolutions", List.class, null);
        t0 = new c("camerax.core.imageOutput.resolutionSelector", androidx.camera.core.resolutionselector.b.class, null);
        u0 = new c("camerax.core.imageOutput.customOrderedResolutions", List.class, null);
    }

    static void n(p0 p0Var) {
        boolean zC = p0Var.c(k0);
        boolean z = ((Size) p0Var.i(o0, null)) != null;
        if (zC && z) {
            com.google.gson.internal.c.t("Cannot use both setTargetResolution and setTargetAspectRatio on the same config.");
        } else if (((androidx.camera.core.resolutionselector.b) p0Var.i(t0, null)) != null) {
            if (zC || z) {
                com.google.gson.internal.c.t("Cannot use setTargetResolution or setTargetAspectRatio with setResolutionSelector on the same config.");
            }
        }
    }

    default int o() {
        return ((Integer) i(l0, 0)).intValue();
    }
}

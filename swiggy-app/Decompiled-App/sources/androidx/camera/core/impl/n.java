package androidx.camera.core.impl;

/* JADX INFO: loaded from: classes3.dex */
public interface n extends g1 {
    public static final c d0 = new c("camerax.core.camera.useCaseConfigFactory", y1.class, null);
    public static final c e0 = new c("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class, null);
    public static final c f0 = new c("camerax.core.camera.SessionProcessor", p1.class, null);
    public static final c g0 = new c("camerax.core.camera.isPostviewSupported", Boolean.class, null);
    public static final c h0 = new c("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class, null);

    default void q() {
        if (i(f0, null) == null) {
            return;
        }
        defpackage.e.c();
    }
}

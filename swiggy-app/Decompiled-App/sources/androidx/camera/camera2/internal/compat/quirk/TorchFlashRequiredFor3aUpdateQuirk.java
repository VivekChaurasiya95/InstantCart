package androidx.camera.camera2.internal.compat.quirk;

import androidx.camera.camera2.internal.compat.l;
import androidx.camera.core.impl.c1;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class TorchFlashRequiredFor3aUpdateQuirk implements c1 {
    public static final List b = Arrays.asList("PIXEL 6A", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7A", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f1024a;

    public TorchFlashRequiredFor3aUpdateQuirk(l lVar) {
        this.f1024a = lVar;
    }
}

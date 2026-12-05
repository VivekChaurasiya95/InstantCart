package androidx.camera.view;

/* JADX INFO: loaded from: classes3.dex */
public enum PreviewView$ImplementationMode {
    PERFORMANCE(0),
    COMPATIBLE(1);

    private final int mId;

    PreviewView$ImplementationMode(int i2) {
        this.mId = i2;
    }

    public static PreviewView$ImplementationMode fromId(int i2) {
        for (PreviewView$ImplementationMode previewView$ImplementationMode : values()) {
            if (previewView$ImplementationMode.mId == i2) {
                return previewView$ImplementationMode;
            }
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown implementation mode id "));
        return null;
    }

    public int getId() {
        return this.mId;
    }
}

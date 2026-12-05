package androidx.camera.view;

/* JADX INFO: loaded from: classes3.dex */
public enum PreviewView$ScaleType {
    FILL_START(0),
    FILL_CENTER(1),
    FILL_END(2),
    FIT_START(3),
    FIT_CENTER(4),
    FIT_END(5);

    private final int mId;

    PreviewView$ScaleType(int i2) {
        this.mId = i2;
    }

    public static PreviewView$ScaleType fromId(int i2) {
        for (PreviewView$ScaleType previewView$ScaleType : values()) {
            if (previewView$ScaleType.mId == i2) {
                return previewView$ScaleType;
            }
        }
        com.google.gson.internal.c.t(androidx.camera.camera2.internal.l.i(i2, "Unknown scale type id "));
        return null;
    }

    public int getId() {
        return this.mId;
    }
}

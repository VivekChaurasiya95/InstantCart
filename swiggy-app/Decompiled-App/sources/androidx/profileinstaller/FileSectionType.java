package androidx.profileinstaller;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes3.dex */
enum FileSectionType {
    DEX_FILES(0),
    EXTRA_DESCRIPTORS(1),
    CLASSES(2),
    METHODS(3),
    AGGREGATION_COUNT(4);

    private final long mValue;

    FileSectionType(long j2) {
        this.mValue = j2;
    }

    public static FileSectionType fromValue(long j2) {
        FileSectionType[] fileSectionTypeArrValues = values();
        for (int i2 = 0; i2 < fileSectionTypeArrValues.length; i2++) {
            if (fileSectionTypeArrValues[i2].getValue() == j2) {
                return fileSectionTypeArrValues[i2];
            }
        }
        com.google.gson.internal.c.t(l.k(j2, "Unsupported FileSection Type "));
        return null;
    }

    public long getValue() {
        return this.mValue;
    }
}

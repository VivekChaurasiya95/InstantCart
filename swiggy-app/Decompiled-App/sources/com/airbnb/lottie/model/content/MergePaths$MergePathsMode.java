package com.airbnb.lottie.model.content;

/* JADX INFO: loaded from: classes3.dex */
public enum MergePaths$MergePathsMode {
    MERGE,
    ADD,
    SUBTRACT,
    INTERSECT,
    EXCLUDE_INTERSECTIONS;

    public static MergePaths$MergePathsMode forId(int i2) {
        if (i2 == 1) {
            return MERGE;
        }
        if (i2 == 2) {
            return ADD;
        }
        if (i2 == 3) {
            return SUBTRACT;
        }
        if (i2 != 4) {
            return i2 != 5 ? MERGE : EXCLUDE_INTERSECTIONS;
        }
        return INTERSECT;
    }
}

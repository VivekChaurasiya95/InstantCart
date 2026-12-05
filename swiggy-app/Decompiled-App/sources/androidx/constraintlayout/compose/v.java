package androidx.constraintlayout.compose;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8940a;

    static {
        int[] iArr = new int[ConstraintWidget$DimensionBehaviour.values().length];
        iArr[ConstraintWidget$DimensionBehaviour.FIXED.ordinal()] = 1;
        iArr[ConstraintWidget$DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
        iArr[ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 3;
        iArr[ConstraintWidget$DimensionBehaviour.MATCH_PARENT.ordinal()] = 4;
        f8940a = iArr;
    }
}

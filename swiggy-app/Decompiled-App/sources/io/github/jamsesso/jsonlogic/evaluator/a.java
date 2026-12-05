package io.github.jamsesso.jsonlogic.evaluator;

import io.github.jamsesso.jsonlogic.ast.JsonLogicNodeType;
import io.github.jamsesso.jsonlogic.ast.JsonLogicPrimitiveType;

/* JADX INFO: loaded from: classes8.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f85740a;
    public static final /* synthetic */ int[] b;

    static {
        int[] iArr = new int[JsonLogicPrimitiveType.values().length];
        b = iArr;
        try {
            iArr[JsonLogicPrimitiveType.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        int[] iArr2 = new int[JsonLogicNodeType.values().length];
        f85740a = iArr2;
        try {
            iArr2[JsonLogicNodeType.PRIMITIVE.ordinal()] = 1;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f85740a[JsonLogicNodeType.VARIABLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f85740a[JsonLogicNodeType.ARRAY.ordinal()] = 3;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

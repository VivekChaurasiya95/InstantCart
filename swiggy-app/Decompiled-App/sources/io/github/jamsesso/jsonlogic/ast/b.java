package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements h {
    public static final b b = new b(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f85732c = new b(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f85733a;

    public b(boolean z) {
        this.f85733a = z;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final JsonLogicPrimitiveType a() {
        return JsonLogicPrimitiveType.BOOLEAN;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final Object getValue() {
        return Boolean.valueOf(this.f85733a);
    }
}

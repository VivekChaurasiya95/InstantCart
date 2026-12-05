package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Number f85735a;

    public e(Number number) {
        this.f85735a = number;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final JsonLogicPrimitiveType a() {
        return JsonLogicPrimitiveType.NUMBER;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final Object getValue() {
        return Double.valueOf(this.f85735a.doubleValue());
    }
}

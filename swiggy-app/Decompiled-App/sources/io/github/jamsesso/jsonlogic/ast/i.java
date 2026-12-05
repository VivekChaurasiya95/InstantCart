package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85738a;

    public i(String str) {
        this.f85738a = str;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final JsonLogicPrimitiveType a() {
        return JsonLogicPrimitiveType.STRING;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.h
    public final Object getValue() {
        return this.f85738a;
    }
}

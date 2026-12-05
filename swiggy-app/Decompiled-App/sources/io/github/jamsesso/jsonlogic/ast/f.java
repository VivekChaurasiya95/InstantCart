package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public final class f implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f85736a;
    public final a b;

    public f(String str, a aVar) {
        this.f85736a = str;
        this.b = aVar;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.c
    public final JsonLogicNodeType getType() {
        return JsonLogicNodeType.OPERATION;
    }
}

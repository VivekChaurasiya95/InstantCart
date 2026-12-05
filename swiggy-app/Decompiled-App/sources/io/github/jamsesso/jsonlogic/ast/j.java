package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f85739a;
    public final c b;

    public j(c cVar, c cVar2) {
        this.f85739a = cVar;
        this.b = cVar2;
    }

    @Override // io.github.jamsesso.jsonlogic.ast.c
    public final JsonLogicNodeType getType() {
        return JsonLogicNodeType.VARIABLE;
    }
}

package io.github.jamsesso.jsonlogic.ast;

/* JADX INFO: loaded from: classes8.dex */
public interface h extends c {
    JsonLogicPrimitiveType a();

    @Override // io.github.jamsesso.jsonlogic.ast.c
    default JsonLogicNodeType getType() {
        return JsonLogicNodeType.PRIMITIVE;
    }

    Object getValue();
}

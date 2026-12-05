package androidx.compose.runtime;

/* JADX INFO: loaded from: classes.dex */
public interface g1 extends h1, y2 {
    @Override // androidx.compose.runtime.y2
    default Object getValue() {
        return Integer.valueOf(((s2) this).i());
    }

    @Override // androidx.compose.runtime.h1
    default void setValue(Object obj) {
        ((s2) this).j(((Number) obj).intValue());
    }
}

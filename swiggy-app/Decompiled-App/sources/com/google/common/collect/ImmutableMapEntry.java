package com.google.common.collect;

/* JADX INFO: loaded from: classes.dex */
class ImmutableMapEntry<K, V> extends ImmutableEntry<K, V> {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class NonTerminalImmutableBiMapEntry<K, V> extends NonTerminalImmutableMapEntry<K, V> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final transient ImmutableMapEntry f22950d;

        public NonTerminalImmutableBiMapEntry(Object obj, Object obj2, ImmutableMapEntry immutableMapEntry, ImmutableMapEntry immutableMapEntry2) {
            super(obj, obj2, immutableMapEntry);
            this.f22950d = immutableMapEntry2;
        }

        @Override // com.google.common.collect.ImmutableMapEntry
        public final ImmutableMapEntry b() {
            return this.f22950d;
        }
    }

    public static class NonTerminalImmutableMapEntry<K, V> extends ImmutableMapEntry<K, V> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final transient ImmutableMapEntry f22951c;

        public NonTerminalImmutableMapEntry(Object obj, Object obj2, ImmutableMapEntry immutableMapEntry) {
            super(obj, obj2);
            this.f22951c = immutableMapEntry;
        }

        @Override // com.google.common.collect.ImmutableMapEntry
        public final ImmutableMapEntry a() {
            return this.f22951c;
        }

        @Override // com.google.common.collect.ImmutableMapEntry
        public final boolean c() {
            return false;
        }
    }

    public ImmutableMapEntry(Object obj, Object obj2) {
        super(obj, obj2);
        com.google.android.play.core.appupdate.b.L(obj, obj2);
    }

    public ImmutableMapEntry a() {
        return null;
    }

    public ImmutableMapEntry b() {
        return null;
    }

    public boolean c() {
        return true;
    }
}

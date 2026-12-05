package com.google.common.collect;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map.Entry f23030a;

    public d1(Map.Entry entry) {
        this.f23030a = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f23030a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f23030a.getValue();
    }
}

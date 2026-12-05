package com.google.firebase.components;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new h();

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}

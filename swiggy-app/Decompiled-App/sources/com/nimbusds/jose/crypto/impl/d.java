package com.nimbusds.jose.crypto.impl;

import com.nimbusds.jose.JWEAlgorithm;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends com.moengage.pushbase.model.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Set f24995d;

    static {
        Set set = a.f24989a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(JWEAlgorithm.f24959c);
        linkedHashSet.add(JWEAlgorithm.f24960d);
        linkedHashSet.add(JWEAlgorithm.f24961e);
        f24995d = Collections.unmodifiableSet(linkedHashSet);
    }
}

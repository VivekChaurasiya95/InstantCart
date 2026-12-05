package com.google.android.exoplayer2.upstream;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements com.google.common.base.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19679a;

    @Override // com.google.common.base.m
    public final boolean apply(Object obj) {
        switch (this.f19679a) {
            case 0:
                return ((String) obj) != null;
            default:
                return ((Map.Entry) obj).getKey() != null;
        }
    }
}

package com.bumptech.glide.load.model;

import android.net.Uri;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i0 implements v {
    public static final Set b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", FirebaseAnalytics.Param.CONTENT, "android.resource")));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f15342a;

    public i0(h0 h0Var) {
        this.f15342a = h0Var;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        return b.contains(((Uri) obj).getScheme());
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        com.bumptech.glide.load.data.d aVar;
        Uri uri = (Uri) obj;
        com.bumptech.glide.signature.d dVar = new com.bumptech.glide.signature.d(uri);
        h0 h0Var = this.f15342a;
        switch (h0Var.f15340a) {
            case 0:
                aVar = new com.bumptech.glide.load.data.a(h0Var.b, uri);
                break;
            case 1:
                aVar = new com.bumptech.glide.load.data.l(h0Var.b, uri);
                break;
            default:
                aVar = new com.bumptech.glide.load.data.p(h0Var.b, uri);
                break;
        }
        return new u(dVar, aVar);
    }
}

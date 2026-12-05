package com.google.accompanist.pager;

import androidx.compose.ui.unit.q;
import androidx.transition.h;
import com.facebook.appevents.codeless.i;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16593a;

    public a(boolean z) {
        this.f16593a = z;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long R(int i2, long j2, long j3) {
        if (i2 == 2) {
            return h.m(this.f16593a ? androidx.compose.ui.geometry.b.d(j3) : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        return 0L;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o(long j2, long j3, kotlin.coroutines.d dVar) {
        return new q(i.k(this.f16593a ? q.c(j3) : 0.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
    }
}

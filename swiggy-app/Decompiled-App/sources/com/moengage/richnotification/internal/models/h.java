package com.moengage.richnotification.internal.models;

import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ImageView.ScaleType f24828g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(n nVar, ImageView.ScaleType scaleType) {
        super(nVar);
        scaleType.getClass();
        this.f24828g = scaleType;
    }

    @Override // com.moengage.richnotification.internal.models.n
    public final String toString() {
        return "ImageWidget(widget= " + super.toString() + ",scaleType= " + this.f24828g + ')';
    }
}

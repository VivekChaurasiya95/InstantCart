package com.bumptech.glide.load.model;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15332a;
    public final Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f15332a = i2;
        this.b = obj;
    }

    @Override // com.bumptech.glide.load.model.v
    public final boolean a(Object obj) {
        switch (this.f15332a) {
            case 0:
                return true;
            default:
                return com.facebook.appevents.internal.e.K((Uri) obj);
        }
    }

    @Override // com.bumptech.glide.load.model.v
    public final u b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) {
        int i4 = this.f15332a;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new u(new com.bumptech.glide.signature.d(bArr), new r(1, bArr, (c) obj2));
            default:
                Uri uri = (Uri) obj;
                return new u(new com.bumptech.glide.signature.d(uri), new r(0, (Context) obj2, uri));
        }
    }
}

package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19494a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19497e;

    public c0(int i2, int i3) {
        this.f19494a = 2;
        this.b = i2;
        this.f19495c = i3;
        this.f19496d = i2;
        this.f19497e = i3;
    }

    public boolean a(int i2) {
        if (i2 == 1) {
            if (this.b - this.f19495c <= 1) {
                return false;
            }
        } else if (this.f19496d - this.f19497e <= 1) {
            return false;
        }
        return true;
    }

    public String toString() {
        switch (this.f19494a) {
            case 1:
                StringBuilder sb = new StringBuilder("CardWidget(cardId=");
                sb.append(this.b);
                sb.append(", verticalImageId=");
                sb.append(this.f19495c);
                sb.append(", horizontalCenterCropImageId=");
                sb.append(this.f19496d);
                sb.append(", horizontalFitCenterImageId=");
                return defpackage.w.o(sb, this.f19497e, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c0(int i2, int i3, int i4, int i5, int i6) {
        this.f19494a = i6;
        this.b = i2;
        this.f19495c = i3;
        this.f19496d = i4;
        this.f19497e = i5;
    }
}

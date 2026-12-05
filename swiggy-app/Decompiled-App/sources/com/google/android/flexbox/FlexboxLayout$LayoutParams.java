package com.google.android.flexbox;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class FlexboxLayout$LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
    public static final Parcelable.Creator<FlexboxLayout$LayoutParams> CREATOR = new com.google.android.exoplayer2.scheduler.a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19953a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f19954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f19956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19959h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19960i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f19961j;

    public FlexboxLayout$LayoutParams(int i2, int i3) {
        super(new ViewGroup.LayoutParams(i2, i3));
        this.f19953a = 1;
        this.b = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.f19954c = 1.0f;
        this.f19955d = -1;
        this.f19956e = -1.0f;
        this.f19957f = -1;
        this.f19958g = -1;
        this.f19959h = 16777215;
        this.f19960i = 16777215;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final void D0(int i2) {
        this.f19957f = i2;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int E0() {
        return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int H0() {
        return ((ViewGroup.MarginLayoutParams) this).leftMargin;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int P() {
        return ((ViewGroup.MarginLayoutParams) this).topMargin;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final void S(int i2) {
        this.f19958g = i2;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final float U() {
        return this.b;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final float X() {
        return this.f19956e;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final boolean b0() {
        return this.f19961j;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int g0() {
        return this.f19959h;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int g1() {
        return ((ViewGroup.MarginLayoutParams) this).rightMargin;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int getHeight() {
        return ((ViewGroup.MarginLayoutParams) this).height;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int getOrder() {
        return this.f19953a;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int getWidth() {
        return ((ViewGroup.MarginLayoutParams) this).width;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int j1() {
        return this.f19958g;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int k() {
        return this.f19955d;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int n1() {
        return this.f19960i;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final float q() {
        return this.f19954c;
    }

    @Override // com.google.android.flexbox.FlexItem
    public final int v() {
        return this.f19957f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f19953a);
        parcel.writeFloat(this.b);
        parcel.writeFloat(this.f19954c);
        parcel.writeInt(this.f19955d);
        parcel.writeFloat(this.f19956e);
        parcel.writeInt(this.f19957f);
        parcel.writeInt(this.f19958g);
        parcel.writeInt(this.f19959h);
        parcel.writeInt(this.f19960i);
        parcel.writeByte(this.f19961j ? (byte) 1 : (byte) 0);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
        parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
    }
}

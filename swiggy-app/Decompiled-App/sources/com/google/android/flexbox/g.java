package com.google.android.flexbox;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        FlexboxLayoutManager.LayoutParams layoutParams = new FlexboxLayoutManager.LayoutParams(-2, -2);
        layoutParams.f19962e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        layoutParams.f19963f = 1.0f;
        layoutParams.f19964g = -1;
        layoutParams.f19965h = -1.0f;
        layoutParams.f19968k = 16777215;
        layoutParams.f19969l = 16777215;
        layoutParams.f19962e = parcel.readFloat();
        layoutParams.f19963f = parcel.readFloat();
        layoutParams.f19964g = parcel.readInt();
        layoutParams.f19965h = parcel.readFloat();
        layoutParams.f19966i = parcel.readInt();
        layoutParams.f19967j = parcel.readInt();
        layoutParams.f19968k = parcel.readInt();
        layoutParams.f19969l = parcel.readInt();
        layoutParams.f19970m = parcel.readByte() != 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = parcel.readInt();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = parcel.readInt();
        return layoutParams;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new FlexboxLayoutManager.LayoutParams[i2];
    }
}

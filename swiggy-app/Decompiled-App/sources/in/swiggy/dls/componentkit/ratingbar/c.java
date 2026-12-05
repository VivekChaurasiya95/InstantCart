package in.swiggy.dls.componentkit.ratingbar;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes8.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        SimpleRatingBar$SavedState simpleRatingBar$SavedState = new SimpleRatingBar$SavedState(parcel);
        simpleRatingBar$SavedState.f81570a = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        simpleRatingBar$SavedState.f81570a = parcel.readFloat();
        return simpleRatingBar$SavedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new SimpleRatingBar$SavedState[i2];
    }
}

package in.swiggy.android.dagger;

import in.swiggy.android.dash.additionaldetail.AdditionalDetailFragment;
import in.swiggy.android.dash.alternativeselection.AlternativeSelectionFragment;
import in.swiggy.android.dash.bulletText.BulletTextFragment;
import in.swiggy.android.dash.expandedImage.ExpandedImageFragment;
import in.swiggy.android.dash.feedback.FeedbackFragment;
import in.swiggy.android.dash.itemdetail.ItemDetailFragment;
import in.swiggy.android.dash.orderdetails.OrderDetailsFragment;
import in.swiggy.android.dash.photosdetailbottomsheet.PhotosDetailFragment;
import in.swiggy.android.dash.timeline.TimeLineFragment;
import in.swiggy.android.dash.tracking.ExpandedMapFragment;
import in.swiggy.android.dash.tracking.TrackingFragment;
import in.swiggy.android.dash.tracking.bottomsheet.CalloutBottomSheetFragment;
import in.swiggy.android.feature.kycDownloader.KycDownloaderBottomSheetFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class o implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40043a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y1 f40044c;

    public /* synthetic */ o(w1 w1Var, y1 y1Var, int i2) {
        this.f40043a = i2;
        this.b = w1Var;
        this.f40044c = y1Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40043a;
        y1 y1Var = this.f40044c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                AdditionalDetailFragment additionalDetailFragment = (AdditionalDetailFragment) obj;
                additionalDetailFragment.getClass();
                return new q(w1Var, y1Var, additionalDetailFragment);
            case 1:
                AlternativeSelectionFragment alternativeSelectionFragment = (AlternativeSelectionFragment) obj;
                alternativeSelectionFragment.getClass();
                return new x(w1Var, y1Var, alternativeSelectionFragment);
            case 2:
                BulletTextFragment bulletTextFragment = (BulletTextFragment) obj;
                bulletTextFragment.getClass();
                return new a0(w1Var, y1Var, bulletTextFragment);
            case 3:
                CalloutBottomSheetFragment calloutBottomSheetFragment = (CalloutBottomSheetFragment) obj;
                calloutBottomSheetFragment.getClass();
                return new a0(w1Var, y1Var, calloutBottomSheetFragment);
            case 4:
                OrderDetailsFragment orderDetailsFragment = (OrderDetailsFragment) obj;
                orderDetailsFragment.getClass();
                return new l(w1Var, y1Var, orderDetailsFragment);
            case 5:
                ExpandedImageFragment expandedImageFragment = (ExpandedImageFragment) obj;
                expandedImageFragment.getClass();
                return new f0(w1Var, y1Var, expandedImageFragment);
            case 6:
                ExpandedMapFragment expandedMapFragment = (ExpandedMapFragment) obj;
                expandedMapFragment.getClass();
                return new q0(w1Var, y1Var, expandedMapFragment);
            case 7:
                FeedbackFragment feedbackFragment = (FeedbackFragment) obj;
                feedbackFragment.getClass();
                return new a0(w1Var, y1Var, feedbackFragment);
            case 8:
                ItemDetailFragment itemDetailFragment = (ItemDetailFragment) obj;
                itemDetailFragment.getClass();
                return new f0(w1Var, y1Var, itemDetailFragment);
            case 9:
                ((KycDownloaderBottomSheetFragment) obj).getClass();
                return new o3(w1Var, y1Var);
            case 10:
                PhotosDetailFragment photosDetailFragment = (PhotosDetailFragment) obj;
                photosDetailFragment.getClass();
                return new f0(w1Var, y1Var, photosDetailFragment);
            case 11:
                TimeLineFragment timeLineFragment = (TimeLineFragment) obj;
                timeLineFragment.getClass();
                return new f6(w1Var, y1Var, timeLineFragment);
            default:
                TrackingFragment trackingFragment = (TrackingFragment) obj;
                trackingFragment.getClass();
                return new j6(w1Var, y1Var, trackingFragment);
        }
    }
}
